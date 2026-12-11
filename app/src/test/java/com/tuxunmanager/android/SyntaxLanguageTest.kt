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

    @Test
    fun autoJavaScriptExtension() {
        assertEquals(
            SyntaxLanguage.JAVASCRIPT,
            resolveSyntaxLanguage("app.js", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.JAVASCRIPT,
            resolveSyntaxLanguage("APP.JS", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.JAVASCRIPT,
            resolveSyntaxLanguage("lib.mjs", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.JAVASCRIPT,
            resolveSyntaxLanguage("lib.cjs", SyntaxLanguage.AUTO)
        )
        // Java still wins its own extension.
        assertEquals(
            SyntaxLanguage.JAVA,
            resolveSyntaxLanguage("Main.java", SyntaxLanguage.AUTO)
        )
        // Kotlin still wins its own extension.
        assertEquals(
            SyntaxLanguage.KOTLIN,
            resolveSyntaxLanguage("Main.kt", SyntaxLanguage.AUTO)
        )
    }

    @Test
    fun manualJavaScriptBeatsExtension() {
        // A .txt read as JavaScript, for a look.
        assertEquals(
            SyntaxLanguage.JAVASCRIPT,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.JAVASCRIPT)
        )
        // A .js read as plain text, colors off.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("app.js", SyntaxLanguage.PLAIN)
        )
        // A .py read as JavaScript.
        assertEquals(
            SyntaxLanguage.JAVASCRIPT,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.JAVASCRIPT)
        )
    }

    @Test
    fun javaScriptSpansCoverKeywordStringComment() {
        val text = "const x = 'hi' // hello"
        val spans = spansForLanguage(text, SyntaxLanguage.JAVASCRIPT)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "const"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "'hi'"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// hello"
            }
        )
        val doubleQuoted = "let s = \"hi\""
        val doubleSpans = spansForLanguage(doubleQuoted, SyntaxLanguage.JAVASCRIPT)
        assertTrue(
            doubleSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    doubleQuoted.substring(it.start, it.end) == "let"
            }
        )
        assertTrue(
            doubleSpans.any {
                it.kind == PythonSpanKind.String &&
                    doubleQuoted.substring(it.start, it.end) == "\"hi\""
            }
        )
    }

    @Test
    fun javaScriptBlockCommentDoesNotNest() {
        // JavaScript block comments do not nest: the first closing
        // mark ends it, and the const after it is dyed.
        val text = "/* a /* b */ const y"
        val spans = spansForLanguage(text, SyntaxLanguage.JAVASCRIPT)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    it.start == 0 && it.end == 12
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "const"
            }
        )
        // An unclosed block comment runs to the end of the file.
        val unclosed = "/* oops const y"
        val unclosedSpans = spansForLanguage(unclosed, SyntaxLanguage.JAVASCRIPT)
        assertTrue(unclosedSpans.size == 1)
        assertTrue(unclosedSpans[0].kind == PythonSpanKind.Comment)
        assertTrue(unclosedSpans[0].start == 0)
        assertTrue(unclosedSpans[0].end == unclosed.length)
    }

    @Test
    fun javaScriptTemplateStringSpansLines() {
        // The interpolation stays inside the one green span.
        val text = "`a\nb \${name} c` const z"
        val spans = spansForLanguage(text, SyntaxLanguage.JAVASCRIPT)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    it.start == 0 && it.end == 15
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "const"
            }
        )
        // An unclosed template runs to the end of the file.
        val unclosed = "`hello const z"
        val unclosedSpans = spansForLanguage(unclosed, SyntaxLanguage.JAVASCRIPT)
        assertTrue(unclosedSpans.size == 1)
        assertTrue(unclosedSpans[0].kind == PythonSpanKind.String)
        assertTrue(unclosedSpans[0].start == 0)
        assertTrue(unclosedSpans[0].end == unclosed.length)
    }

    @Test
    fun javaScriptEscapedQuote() {
        // An escaped quote does not end the string.
        val text = "const s = \"a\\\"b\" const t"
        val spans = spansForLanguage(text, SyntaxLanguage.JAVASCRIPT)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"a\\\"b\""
            }
        )
        val singleQuoted = "const s = 'a\\'b' const t"
        val singleSpans = spansForLanguage(singleQuoted, SyntaxLanguage.JAVASCRIPT)
        assertTrue(
            singleSpans.any {
                it.kind == PythonSpanKind.String &&
                    singleQuoted.substring(it.start, it.end) == "'a\\'b'"
            }
        )
    }

    @Test
    fun javaScriptWordBoundaryAndRegex() {
        // "const" inside "constant" is not dyed.
        val constant = "constant"
        assertTrue(
            spansForLanguage(constant, SyntaxLanguage.JAVASCRIPT)
                .none { it.kind == PythonSpanKind.Keyword }
        )
        // A keyword inside a string is not dyed.
        val inString = "\"const\""
        val stringSpans = spansForLanguage(inString, SyntaxLanguage.JAVASCRIPT)
        assertTrue(stringSpans.size == 1)
        assertTrue(stringSpans[0].kind == PythonSpanKind.String)
        // A regex is not dyed as a regex: the slash is only ever
        // division here, so the const after it is still dyed.
        // The class inside /class/ is dyed too, as ordinary code
        // — a known small flaw, pending an MT .js screenshot.
        val regex = "/class/ const y"
        val regexSpans = spansForLanguage(regex, SyntaxLanguage.JAVASCRIPT)
        assertTrue(
            regexSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    regex.substring(it.start, it.end) == "const"
            }
        )
    }

    @Test
    fun resolvedLanguageDrivesJavaScriptSpans() {
        val text = "const x = 1"
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("app.js", SyntaxLanguage.AUTO)
            ).isNotEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("app.js", SyntaxLanguage.PLAIN)
            ).isEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("notes.txt", SyntaxLanguage.JAVASCRIPT)
            ).isNotEmpty()
        )
    }

    @Test
    fun autoTypeScriptExtension() {
        assertEquals(
            SyntaxLanguage.TYPESCRIPT,
            resolveSyntaxLanguage("app.ts", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.TYPESCRIPT,
            resolveSyntaxLanguage("APP.TS", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.TYPESCRIPT,
            resolveSyntaxLanguage("view.tsx", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.TYPESCRIPT,
            resolveSyntaxLanguage("lib.mts", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.TYPESCRIPT,
            resolveSyntaxLanguage("lib.cts", SyntaxLanguage.AUTO)
        )
        // JavaScript still wins its own extension.
        assertEquals(
            SyntaxLanguage.JAVASCRIPT,
            resolveSyntaxLanguage("app.js", SyntaxLanguage.AUTO)
        )
        // Java still wins its own extension.
        assertEquals(
            SyntaxLanguage.JAVA,
            resolveSyntaxLanguage("Main.java", SyntaxLanguage.AUTO)
        )
    }

    @Test
    fun manualTypeScriptBeatsExtension() {
        // A .txt read as TypeScript, for a look.
        assertEquals(
            SyntaxLanguage.TYPESCRIPT,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.TYPESCRIPT)
        )
        // A .ts read as plain text, colors off.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("app.ts", SyntaxLanguage.PLAIN)
        )
        // A .py read as TypeScript.
        assertEquals(
            SyntaxLanguage.TYPESCRIPT,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.TYPESCRIPT)
        )
    }

    @Test
    fun typeScriptSpansCoverKeywordStringComment() {
        val text = "interface Foo // hello"
        val spans = spansForLanguage(text, SyntaxLanguage.TYPESCRIPT)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "interface"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// hello"
            }
        )
        val withType = "type Age = number"
        val typeSpans = spansForLanguage(withType, SyntaxLanguage.TYPESCRIPT)
        assertTrue(
            typeSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    withType.substring(it.start, it.end) == "type"
            }
        )
        assertTrue(
            typeSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    withType.substring(it.start, it.end) == "number"
            }
        )
        val withString = "const s = \"hi\" readonly x"
        val stringSpans = spansForLanguage(withString, SyntaxLanguage.TYPESCRIPT)
        assertTrue(
            stringSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    withString.substring(it.start, it.end) == "const"
            }
        )
        assertTrue(
            stringSpans.any {
                it.kind == PythonSpanKind.String &&
                    withString.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            stringSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    withString.substring(it.start, it.end) == "readonly"
            }
        )
        val withTypeKeys = "keyof T infer U"
        val keySpans = spansForLanguage(withTypeKeys, SyntaxLanguage.TYPESCRIPT)
        assertTrue(
            keySpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    withTypeKeys.substring(it.start, it.end) == "keyof"
            }
        )
        assertTrue(
            keySpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    withTypeKeys.substring(it.start, it.end) == "infer"
            }
        )
    }

    @Test
    fun typeScriptBlockCommentDoesNotNest() {
        // TypeScript block comments do not nest: the first closing
        // mark ends it, and the interface after it is dyed.
        val text = "/* a /* b */ interface Foo"
        val spans = spansForLanguage(text, SyntaxLanguage.TYPESCRIPT)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    it.start == 0 && it.end == 12
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "interface"
            }
        )
        // An unclosed block comment runs to the end of the file.
        val unclosed = "/* oops interface Foo"
        val unclosedSpans = spansForLanguage(unclosed, SyntaxLanguage.TYPESCRIPT)
        assertTrue(unclosedSpans.size == 1)
        assertTrue(unclosedSpans[0].kind == PythonSpanKind.Comment)
        assertTrue(unclosedSpans[0].start == 0)
        assertTrue(unclosedSpans[0].end == unclosed.length)
    }

    @Test
    fun typeScriptTemplateStringSpansLines() {
        // The interpolation stays inside the one green span.
        val text = "`a\nb \${name} c` const z"
        val spans = spansForLanguage(text, SyntaxLanguage.TYPESCRIPT)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    it.start == 0 && it.end == 15
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "const"
            }
        )
        // An unclosed template runs to the end of the file.
        val unclosed = "`hello const z"
        val unclosedSpans = spansForLanguage(unclosed, SyntaxLanguage.TYPESCRIPT)
        assertTrue(unclosedSpans.size == 1)
        assertTrue(unclosedSpans[0].kind == PythonSpanKind.String)
        assertTrue(unclosedSpans[0].start == 0)
        assertTrue(unclosedSpans[0].end == unclosed.length)
    }

    @Test
    fun typeScriptEscapedQuote() {
        // An escaped quote does not end the string.
        val text = "const s = \"a\\\"b\" const t"
        val spans = spansForLanguage(text, SyntaxLanguage.TYPESCRIPT)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"a\\\"b\""
            }
        )
        val singleQuoted = "const s = 'a\\'b' const t"
        val singleSpans = spansForLanguage(singleQuoted, SyntaxLanguage.TYPESCRIPT)
        assertTrue(
            singleSpans.any {
                it.kind == PythonSpanKind.String &&
                    singleQuoted.substring(it.start, it.end) == "'a\\'b'"
            }
        )
    }

    @Test
    fun typeScriptDecoratorAndWordBoundary() {
        // A decorator is dyed like a keyword.
        val text = "@Component class Foo"
        val spans = spansForLanguage(text, SyntaxLanguage.TYPESCRIPT)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "@Component"
            }
        )
        // "type" inside "typed" is not dyed.
        val typed = "typed"
        assertTrue(
            spansForLanguage(typed, SyntaxLanguage.TYPESCRIPT)
                .none { it.kind == PythonSpanKind.Keyword }
        )
        // A keyword inside a string is not dyed.
        val inString = "\"interface\""
        val stringSpans = spansForLanguage(inString, SyntaxLanguage.TYPESCRIPT)
        assertTrue(stringSpans.size == 1)
        assertTrue(stringSpans[0].kind == PythonSpanKind.String)
        // A regex is not dyed as a regex: the slash is only ever
        // division here, so the const after it is still dyed.
        // The class inside /class/ is dyed too, as ordinary code
        // — a known small flaw, pending an MT .ts screenshot.
        val regex = "/class/ const y"
        val regexSpans = spansForLanguage(regex, SyntaxLanguage.TYPESCRIPT)
        assertTrue(
            regexSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    regex.substring(it.start, it.end) == "const"
            }
        )
    }

    @Test
    fun resolvedLanguageDrivesTypeScriptSpans() {
        val text = "interface Foo"
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("app.ts", SyntaxLanguage.AUTO)
            ).isNotEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("app.ts", SyntaxLanguage.PLAIN)
            ).isEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("notes.txt", SyntaxLanguage.TYPESCRIPT)
            ).isNotEmpty()
        )
    }

    @Test
    fun autoCPlusPlusExtension() {
        // .c / .h moved to C in v0.1.145 (see autoCExtension):
        // C++ keeps only .cpp / .cc / .cxx / .hpp.
        assertEquals(
            SyntaxLanguage.CPLUSPLUS,
            resolveSyntaxLanguage("main.cpp", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.CPLUSPLUS,
            resolveSyntaxLanguage("main.CPP", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.CPLUSPLUS,
            resolveSyntaxLanguage("main.cc", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.CPLUSPLUS,
            resolveSyntaxLanguage("main.cxx", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.CPLUSPLUS,
            resolveSyntaxLanguage("util.hpp", SyntaxLanguage.AUTO)
        )
        // TypeScript still wins its own extension.
        assertEquals(
            SyntaxLanguage.TYPESCRIPT,
            resolveSyntaxLanguage("app.ts", SyntaxLanguage.AUTO)
        )
        // Java still wins its own extension.
        assertEquals(
            SyntaxLanguage.JAVA,
            resolveSyntaxLanguage("Main.java", SyntaxLanguage.AUTO)
        )
    }

    @Test
    fun manualCPlusPlusBeatsExtension() {
        // A .txt read as C/C++, for a look.
        assertEquals(
            SyntaxLanguage.CPLUSPLUS,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.CPLUSPLUS)
        )
        // A .cpp read as plain text, colors off.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("main.cpp", SyntaxLanguage.PLAIN)
        )
        // A .py read as C/C++.
        assertEquals(
            SyntaxLanguage.CPLUSPLUS,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.CPLUSPLUS)
        )
    }

    @Test
    fun cPlusPlusSpansCoverKeywordStringComment() {
        val text = "int x // hello"
        val spans = spansForLanguage(text, SyntaxLanguage.CPLUSPLUS)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "int"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// hello"
            }
        )
        val withClass = "class Foo template T"
        val classSpans = spansForLanguage(withClass, SyntaxLanguage.CPLUSPLUS)
        assertTrue(
            classSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    withClass.substring(it.start, it.end) == "class"
            }
        )
        assertTrue(
            classSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    withClass.substring(it.start, it.end) == "template"
            }
        )
        val withNull = "return nullptr"
        val nullSpans = spansForLanguage(withNull, SyntaxLanguage.CPLUSPLUS)
        assertTrue(
            nullSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    withNull.substring(it.start, it.end) == "return"
            }
        )
        assertTrue(
            nullSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    withNull.substring(it.start, it.end) == "nullptr"
            }
        )
        val withString = "const char s = \"hi\""
        val stringSpans = spansForLanguage(withString, SyntaxLanguage.CPLUSPLUS)
        assertTrue(
            stringSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    withString.substring(it.start, it.end) == "const"
            }
        )
        assertTrue(
            stringSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    withString.substring(it.start, it.end) == "char"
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
    fun cPlusPlusBlockCommentDoesNotNest() {
        // C/C++ block comments do not nest: the first closing
        // mark ends it, and the int after it is dyed.
        val text = "/* a /* b */ int x"
        val spans = spansForLanguage(text, SyntaxLanguage.CPLUSPLUS)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    it.start == 0 && it.end == 12
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "int"
            }
        )
        // An unclosed block comment runs to the end of the file.
        val unclosed = "/* oops int x"
        val unclosedSpans = spansForLanguage(unclosed, SyntaxLanguage.CPLUSPLUS)
        assertTrue(unclosedSpans.size == 1)
        assertTrue(unclosedSpans[0].kind == PythonSpanKind.Comment)
        assertTrue(unclosedSpans[0].start == 0)
        assertTrue(unclosedSpans[0].end == unclosed.length)
    }

    @Test
    fun cPlusPlusEscapedQuoteAndCharLiteral() {
        // An escaped quote does not end the string.
        val text = "const char s = \"a\\\"b\" int y"
        val spans = spansForLanguage(text, SyntaxLanguage.CPLUSPLUS)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"a\\\"b\""
            }
        )
        // A plain char literal is dyed as a string.
        val plainChar = "char c = 'a' int y"
        val charSpans = spansForLanguage(plainChar, SyntaxLanguage.CPLUSPLUS)
        assertTrue(
            charSpans.any {
                it.kind == PythonSpanKind.String &&
                    plainChar.substring(it.start, it.end) == "'a'"
            }
        )
        // An escaped quote inside a char literal does not end it.
        val escapedChar = "char c = '\\'' int y"
        val escapedSpans = spansForLanguage(escapedChar, SyntaxLanguage.CPLUSPLUS)
        assertTrue(
            escapedSpans.any {
                it.kind == PythonSpanKind.String &&
                    escapedChar.substring(it.start, it.end) == "'\\''"
            }
        )
        // A newline escape inside a char literal.
        val newlineChar = "char c = '\\n' int y"
        val newlineSpans = spansForLanguage(newlineChar, SyntaxLanguage.CPLUSPLUS)
        assertTrue(
            newlineSpans.any {
                it.kind == PythonSpanKind.String &&
                    newlineChar.substring(it.start, it.end) == "'\\n'"
            }
        )
        // An unclosed char literal dyes nothing: no string span,
        // and the int after it is still dyed.
        val unclosedChar = "char c = 'ab int y"
        val unclosedSpans = spansForLanguage(unclosedChar, SyntaxLanguage.CPLUSPLUS)
        assertTrue(unclosedSpans.none { it.kind == PythonSpanKind.String })
        assertTrue(
            unclosedSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    unclosedChar.substring(it.start, it.end) == "int"
            }
        )
    }

    @Test
    fun cPlusPlusPreprocessorLines() {
        // #include with a system header: the directive is a
        // keyword, the <…> header name is a string.
        val systemHeader = "#include <stdio.h>"
        val systemSpans = spansForLanguage(systemHeader, SyntaxLanguage.CPLUSPLUS)
        assertTrue(
            systemSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    systemHeader.substring(it.start, it.end) == "#include"
            }
        )
        assertTrue(
            systemSpans.any {
                it.kind == PythonSpanKind.String &&
                    systemHeader.substring(it.start, it.end) == "<stdio.h>"
            }
        )
        // #include with a quoted header: the "…" name is a string.
        val ownHeader = "#include \"util.h\""
        val ownSpans = spansForLanguage(ownHeader, SyntaxLanguage.CPLUSPLUS)
        assertTrue(
            ownSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    ownHeader.substring(it.start, it.end) == "#include"
            }
        )
        assertTrue(
            ownSpans.any {
                it.kind == PythonSpanKind.String &&
                    ownHeader.substring(it.start, it.end) == "\"util.h\""
            }
        )
        // #define: the directive is dyed, the macro name stays plain.
        val define = "#define MAX 10"
        val defineSpans = spansForLanguage(define, SyntaxLanguage.CPLUSPLUS)
        assertTrue(
            defineSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    define.substring(it.start, it.end) == "#define"
            }
        )
        assertTrue(
            defineSpans.none {
                it.kind == PythonSpanKind.Keyword &&
                    define.substring(it.start, it.end) == "MAX"
            }
        )
        // #ifdef / #endif lines are dyed too.
        val guards = "#ifdef DEBUG\n#endif"
        val guardSpans = spansForLanguage(guards, SyntaxLanguage.CPLUSPLUS)
        assertTrue(
            guardSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    guards.substring(it.start, it.end) == "#ifdef"
            }
        )
        assertTrue(
            guardSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    guards.substring(it.start, it.end) == "#endif"
            }
        )
        // An indented directive still counts: the '#' only has
        // blanks before it on its line.
        val indented = "  #include <stdio.h>"
        val indentedSpans = spansForLanguage(indented, SyntaxLanguage.CPLUSPLUS)
        assertTrue(
            indentedSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    indented.substring(it.start, it.end) == "#include"
            }
        )
        // A misspelled directive is not dyed at all.
        val typo = "#includ <stdio.h>"
        val typoSpans = spansForLanguage(typo, SyntaxLanguage.CPLUSPLUS)
        assertTrue(typoSpans.none { it.kind == PythonSpanKind.Keyword })
    }

    @Test
    fun cPlusPlusWordBoundary() {
        // "int" inside "integer" is not dyed.
        val integer = "integer"
        assertTrue(
            spansForLanguage(integer, SyntaxLanguage.CPLUSPLUS)
                .none { it.kind == PythonSpanKind.Keyword }
        )
        // A keyword inside a string is not dyed.
        val inString = "\"int\""
        val stringSpans = spansForLanguage(inString, SyntaxLanguage.CPLUSPLUS)
        assertTrue(stringSpans.size == 1)
        assertTrue(stringSpans[0].kind == PythonSpanKind.String)
        // A keyword inside a comment is not dyed.
        val inComment = "/* int */"
        val commentSpans = spansForLanguage(inComment, SyntaxLanguage.CPLUSPLUS)
        assertTrue(commentSpans.size == 1)
        assertTrue(commentSpans[0].kind == PythonSpanKind.Comment)
        // A type name is not dyed: this version dyes keywords only.
        val typeName = "std::string x"
        assertTrue(
            spansForLanguage(typeName, SyntaxLanguage.CPLUSPLUS)
                .none { it.kind == PythonSpanKind.Keyword }
        )
    }

    @Test
    fun resolvedLanguageDrivesCPlusPlusSpans() {
        val text = "int x"
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("main.cpp", SyntaxLanguage.AUTO)
            ).isNotEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("main.cpp", SyntaxLanguage.PLAIN)
            ).isEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("notes.txt", SyntaxLanguage.CPLUSPLUS)
            ).isNotEmpty()
        )
    }

    @Test
    fun autoJsonExtension() {
        assertEquals(
            SyntaxLanguage.JSON,
            resolveSyntaxLanguage("data.json", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.JSON,
            resolveSyntaxLanguage("DATA.JSON", SyntaxLanguage.AUTO)
        )
        // Only the trailing extension counts: a backup of a
        // .json file is plain text.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("data.json.bak", SyntaxLanguage.AUTO)
        )
        // TypeScript still wins its own extension.
        assertEquals(
            SyntaxLanguage.TYPESCRIPT,
            resolveSyntaxLanguage("app.ts", SyntaxLanguage.AUTO)
        )
        // C/C++ still wins its own extension.
        assertEquals(
            SyntaxLanguage.CPLUSPLUS,
            resolveSyntaxLanguage("main.cpp", SyntaxLanguage.AUTO)
        )
    }

    @Test
    fun manualJsonBeatsExtension() {
        // A .txt read as JSON, for a look.
        assertEquals(
            SyntaxLanguage.JSON,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.JSON)
        )
        // A .json read as plain text, colors off.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("data.json", SyntaxLanguage.PLAIN)
        )
        // A .py read as JSON.
        assertEquals(
            SyntaxLanguage.JSON,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.JSON)
        )
    }

    @Test
    fun jsonSpansCoverKeyValueStringAndKeyword() {
        val text = "{\"name\": \"x\", \"ok\": true, \"n\": null, \"off\": false}"
        val spans = spansForLanguage(text, SyntaxLanguage.JSON)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"name\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"x\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "true"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "null"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "false"
            }
        )
    }

    @Test
    fun jsonEscapedQuoteAndUnclosedString() {
        // An escaped quote does not end the string.
        val text = "{\"a\": \"x\\\"y\"}"
        val spans = spansForLanguage(text, SyntaxLanguage.JSON)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"x\\\"y\""
            }
        )
        // An unclosed string runs to the end of the line.
        val unclosed = "{\"a\": \"oops"
        val unclosedSpans = spansForLanguage(unclosed, SyntaxLanguage.JSON)
        assertTrue(unclosedSpans.size == 2)
        assertTrue(unclosedSpans[1].kind == PythonSpanKind.String)
        assertTrue(unclosedSpans[1].start == 6)
        assertTrue(unclosedSpans[1].end == unclosed.length)
    }

    @Test
    fun jsonDoubleSlashIsNotAComment() {
        // JSON has no comments: a '//' dyes nothing as a
        // comment, and there is no Comment span at all.
        val text = "// true"
        val spans = spansForLanguage(text, SyntaxLanguage.JSON)
        assertTrue(spans.none { it.kind == PythonSpanKind.Comment })
        // Known small flaw: the word after '//' that looks like
        // a keyword is still dyed as ordinary code.
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "true"
            }
        )
        // A '//' inside a string is part of the string.
        val inString = "{\"a\": \"// not a comment\"}"
        val stringSpans = spansForLanguage(inString, SyntaxLanguage.JSON)
        assertTrue(stringSpans.none { it.kind == PythonSpanKind.Comment })
        assertTrue(
            stringSpans.any {
                it.kind == PythonSpanKind.String &&
                    inString.substring(it.start, it.end) == "\"// not a comment\""
            }
        )
    }

    @Test
    fun jsonNumbersStayPlain() {
        // Numbers are not dyed: this version dyes strings and
        // the three literals only.
        val text = "{\"n\": 123, \"f\": -4.5}"
        val spans = spansForLanguage(text, SyntaxLanguage.JSON)
        assertTrue(spans.none { it.kind == PythonSpanKind.Keyword })
        assertTrue(spans.all { it.kind == PythonSpanKind.String })
        // A literal next to a number is still dyed; the number
        // itself is not covered by any span.
        val mixed = "123 true"
        val mixedSpans = spansForLanguage(mixed, SyntaxLanguage.JSON)
        assertTrue(mixedSpans.size == 1)
        assertTrue(mixedSpans[0].kind == PythonSpanKind.Keyword)
        assertTrue(mixed.substring(mixedSpans[0].start, mixedSpans[0].end) == "true")
    }

    @Test
    fun jsonWordBoundary() {
        // A literal inside a longer word is not dyed.
        assertTrue(
            spansForLanguage("truex", SyntaxLanguage.JSON)
                .none { it.kind == PythonSpanKind.Keyword }
        )
        assertTrue(
            spansForLanguage("nullable", SyntaxLanguage.JSON)
                .none { it.kind == PythonSpanKind.Keyword }
        )
        assertTrue(
            spansForLanguage("falsely", SyntaxLanguage.JSON)
                .none { it.kind == PythonSpanKind.Keyword }
        )
        // A literal inside a string is not dyed as a keyword.
        val inString = "\"true\""
        val stringSpans = spansForLanguage(inString, SyntaxLanguage.JSON)
        assertTrue(stringSpans.size == 1)
        assertTrue(stringSpans[0].kind == PythonSpanKind.String)
    }

    @Test
    fun resolvedLanguageDrivesJsonSpans() {
        val text = "{\"a\": true}"
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("data.json", SyntaxLanguage.AUTO)
            ).isNotEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("data.json", SyntaxLanguage.PLAIN)
            ).isEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("notes.txt", SyntaxLanguage.JSON)
            ).isNotEmpty()
        )
    }

    @Test
    fun autoXmlExtension() {
        assertEquals(
            SyntaxLanguage.XML,
            resolveSyntaxLanguage("layout.xml", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.XML,
            resolveSyntaxLanguage("LAYOUT.XML", SyntaxLanguage.AUTO)
        )
        // Only the trailing extension counts: a backup of a
        // .xml file is plain text.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("layout.xml.bak", SyntaxLanguage.AUTO)
        )
        // JSON still wins its own extension.
        assertEquals(
            SyntaxLanguage.JSON,
            resolveSyntaxLanguage("data.json", SyntaxLanguage.AUTO)
        )
        // C/C++ still wins its own extension.
        assertEquals(
            SyntaxLanguage.CPLUSPLUS,
            resolveSyntaxLanguage("main.cpp", SyntaxLanguage.AUTO)
        )
    }

    @Test
    fun manualXmlBeatsExtension() {
        // A .txt read as XML, for a look.
        assertEquals(
            SyntaxLanguage.XML,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.XML)
        )
        // A .xml read as plain text, colors off.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("layout.xml", SyntaxLanguage.PLAIN)
        )
        // A .py read as XML.
        assertEquals(
            SyntaxLanguage.XML,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.XML)
        )
    }

    @Test
    fun xmlSpansCoverTagAttributeAndText() {
        val text = "<LinearLayout android:layout_width=\"match_parent\">Hello</LinearLayout>"
        val spans = spansForLanguage(text, SyntaxLanguage.XML)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "<LinearLayout"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "android:layout_width"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"match_parent\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "</LinearLayout"
            }
        )
        // The text between the tags stays plain: no span
        // covers the H of Hello.
        assertTrue(spans.none { it.start <= 50 && 50 < it.end })
        // A single-quoted attribute value is a string too.
        val single = "<a title='yes'/>"
        val singleSpans = spansForLanguage(single, SyntaxLanguage.XML)
        assertTrue(
            singleSpans.any {
                it.kind == PythonSpanKind.String &&
                    single.substring(it.start, it.end) == "'yes'"
            }
        )
    }

    @Test
    fun xmlCommentAndUnclosedComment() {
        val text = "<!-- a note --><a/>"
        val spans = spansForLanguage(text, SyntaxLanguage.XML)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "<!-- a note -->"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "<a"
            }
        )
        // A keyword-looking word inside a comment is not dyed.
        val inComment = "<!-- true class -->"
        val commentSpans = spansForLanguage(inComment, SyntaxLanguage.XML)
        assertTrue(commentSpans.none { it.kind == PythonSpanKind.Keyword })
        // An unclosed comment runs to the end of the file.
        val unclosed = "<a><!-- never closed"
        val unclosedSpans = spansForLanguage(unclosed, SyntaxLanguage.XML)
        assertTrue(unclosedSpans.size == 2)
        assertTrue(unclosedSpans[1].kind == PythonSpanKind.Comment)
        assertTrue(unclosedSpans[1].start == 3)
        assertTrue(unclosedSpans[1].end == unclosed.length)
    }

    @Test
    fun xmlCdataProcessingInstructionAndDoctype() {
        // A CDATA section is one String span, angle brackets
        // and all.
        val cdata = "<![CDATA[ some <text> ]]>"
        val cdataSpans = spansForLanguage(cdata, SyntaxLanguage.XML)
        assertTrue(cdataSpans.size == 1)
        assertTrue(cdataSpans[0].kind == PythonSpanKind.String)
        assertTrue(cdataSpans[0].start == 0)
        assertTrue(cdataSpans[0].end == cdata.length)
        // A processing instruction is one Keyword span: what
        // looks like an attribute inside it is not split out.
        val pi = "<?xml version=\"1.0\"?>"
        val piSpans = spansForLanguage(pi, SyntaxLanguage.XML)
        assertTrue(piSpans.size == 1)
        assertTrue(piSpans[0].kind == PythonSpanKind.Keyword)
        assertTrue(piSpans[0].start == 0)
        assertTrue(piSpans[0].end == pi.length)
        // A DOCTYPE runs to the first '>' as one Keyword span.
        val doctype = "<!DOCTYPE manifest>"
        val doctypeSpans = spansForLanguage(doctype, SyntaxLanguage.XML)
        assertTrue(doctypeSpans.size == 1)
        assertTrue(doctypeSpans[0].kind == PythonSpanKind.Keyword)
        assertTrue(doctypeSpans[0].start == 0)
        assertTrue(doctypeSpans[0].end == doctype.length)
    }

    @Test
    fun xmlAttributeValueEscapes() {
        // An entity never ends the value early: the whole
        // value, entity included, is one String span.
        val text = "<a title=\"a &quot; b\"/>"
        val spans = spansForLanguage(text, SyntaxLanguage.XML)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"a &quot; b\""
            }
        )
        // XML has no backslash escapes: a backslash before a
        // quote does not save it, unlike C++.
        val backslash = "<a title=\"a\\\"b\"/>"
        val backslashSpans = spansForLanguage(backslash, SyntaxLanguage.XML)
        assertTrue(
            backslashSpans.any {
                it.kind == PythonSpanKind.String &&
                    backslash.substring(it.start, it.end) == "\"a\\\""
            }
        )
        assertTrue(backslashSpans.count { it.kind == PythonSpanKind.String } == 2)
        // An unclosed value runs to the end of the line.
        val unclosed = "<a title=\"oops"
        val unclosedSpans = spansForLanguage(unclosed, SyntaxLanguage.XML)
        assertTrue(unclosedSpans.size == 3)
        assertTrue(unclosedSpans[2].kind == PythonSpanKind.String)
        assertTrue(unclosedSpans[2].start == 9)
        assertTrue(unclosedSpans[2].end == unclosed.length)
    }

    @Test
    fun xmlNumbersStayPlain() {
        // Numbers are not dyed: this version dyes tags,
        // attribute names and attribute values only. A number
        // inside quotes is a string and is dyed green.
        val text = "<a n=\"1\" count=\"42\">123</a>"
        val spans = spansForLanguage(text, SyntaxLanguage.XML)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"42\""
            }
        )
        // The 123 text content is covered by no span at all.
        assertTrue(spans.none { it.start <= 20 && 20 < it.end })
        assertTrue(spans.none { it.start <= 21 && 21 < it.end })
        assertTrue(spans.none { it.start <= 22 && 22 < it.end })
    }

    @Test
    fun resolvedLanguageDrivesXmlSpans() {
        val text = "<a title=\"x\"/>"
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("layout.xml", SyntaxLanguage.AUTO)
            ).isNotEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("layout.xml", SyntaxLanguage.PLAIN)
            ).isEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("notes.txt", SyntaxLanguage.XML)
            ).isNotEmpty()
        )
    }

    @Test
    fun autoHtmlExtension() {
        assertEquals(
            SyntaxLanguage.HTML,
            resolveSyntaxLanguage("index.html", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.HTML,
            resolveSyntaxLanguage("INDEX.HTML", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.HTML,
            resolveSyntaxLanguage("page.htm", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.HTML,
            resolveSyntaxLanguage("PAGE.HTM", SyntaxLanguage.AUTO)
        )
        // Only the trailing extension counts: a backup of a
        // .html file is plain text.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("index.html.bak", SyntaxLanguage.AUTO)
        )
        // XML still wins its own extension.
        assertEquals(
            SyntaxLanguage.XML,
            resolveSyntaxLanguage("layout.xml", SyntaxLanguage.AUTO)
        )
        // JSON still wins its own extension.
        assertEquals(
            SyntaxLanguage.JSON,
            resolveSyntaxLanguage("data.json", SyntaxLanguage.AUTO)
        )
    }

    @Test
    fun manualHtmlBeatsExtension() {
        // A .txt read as HTML, for a look.
        assertEquals(
            SyntaxLanguage.HTML,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.HTML)
        )
        // A .html read as plain text, colors off.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("index.html", SyntaxLanguage.PLAIN)
        )
        // A .py read as HTML.
        assertEquals(
            SyntaxLanguage.HTML,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.HTML)
        )
    }

    @Test
    fun htmlSpansCoverTagAttributeAndText() {
        val text = "<div id=\"main\" class=box>Hello</div>"
        val spans = spansForLanguage(text, SyntaxLanguage.HTML)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "<div"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "id"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"main\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "class"
            }
        )
        // An unquoted value is a string too, quotes or not.
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "box"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "</div"
            }
        )
        // The text between the tags stays plain: no span
        // covers the e of Hello.
        assertTrue(spans.none { it.start <= 27 && 27 < it.end })
    }

    @Test
    fun htmlBooleanAttributeAndVoidTag() {
        // A boolean attribute has a name and no value: the
        // name is dyed, nothing is waited for after it.
        val text = "<input type=text disabled>"
        val spans = spansForLanguage(text, SyntaxLanguage.HTML)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "type"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "text"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "disabled"
            }
        )
        // A void element needs no closing tag: the text after
        // <br> is plain, not swallowed into the tag.
        val br = "<br>after"
        val brSpans = spansForLanguage(br, SyntaxLanguage.HTML)
        assertTrue(
            brSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    br.substring(it.start, it.end) == "<br"
            }
        )
        assertTrue(brSpans.none { it.start <= 5 && 5 < it.end })
        // An unquoted value runs to '>' — the '/' of <img
        // src=x/> is part of the value, as HTML reads it.
        val img = "<img src=x/>"
        val imgSpans = spansForLanguage(img, SyntaxLanguage.HTML)
        assertTrue(
            imgSpans.any {
                it.kind == PythonSpanKind.String &&
                    img.substring(it.start, it.end) == "x/"
            }
        )
    }

    @Test
    fun htmlCommentAndUnclosedComment() {
        val text = "<!-- a note --><a/>"
        val spans = spansForLanguage(text, SyntaxLanguage.HTML)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "<!-- a note -->"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "<a"
            }
        )
        // A keyword-looking word inside a comment is not dyed.
        val inComment = "<!-- true class -->"
        val commentSpans = spansForLanguage(inComment, SyntaxLanguage.HTML)
        assertTrue(commentSpans.none { it.kind == PythonSpanKind.Keyword })
        // An unclosed comment runs to the end of the file.
        val unclosed = "<a><!-- never closed"
        val unclosedSpans = spansForLanguage(unclosed, SyntaxLanguage.HTML)
        assertTrue(unclosedSpans.size == 2)
        assertTrue(unclosedSpans[1].kind == PythonSpanKind.Comment)
        assertTrue(unclosedSpans[1].start == 3)
        assertTrue(unclosedSpans[1].end == unclosed.length)
    }

    @Test
    fun htmlDoctypeAndMarkup() {
        // A DOCTYPE runs to the first '>' as one Keyword span.
        val doctype = "<!DOCTYPE html>"
        val doctypeSpans = spansForLanguage(doctype, SyntaxLanguage.HTML)
        assertTrue(doctypeSpans.size == 1)
        assertTrue(doctypeSpans[0].kind == PythonSpanKind.Keyword)
        assertTrue(doctypeSpans[0].start == 0)
        assertTrue(doctypeSpans[0].end == doctype.length)
        // HTML has no real processing instructions: <?...
        // runs to the first '>' like any other markup.
        val pi = "<?xml version=\"1.0\"?>"
        val piSpans = spansForLanguage(pi, SyntaxLanguage.HTML)
        assertTrue(piSpans.size == 1)
        assertTrue(piSpans[0].kind == PythonSpanKind.Keyword)
        assertTrue(piSpans[0].start == 0)
        assertTrue(piSpans[0].end == pi.length)
        // CDATA is not split out the way XML does it: <!...
        // stops at the first '>', so the section ends early
        // at the '>' inside <text>.
        val cdata = "<![CDATA[ some <text> ]]>"
        val cdataSpans = spansForLanguage(cdata, SyntaxLanguage.HTML)
        assertTrue(
            cdataSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    cdata.substring(it.start, it.end) == "<![CDATA[ some <text>"
            }
        )
        assertTrue(cdataSpans.none { it.kind == PythonSpanKind.String })
    }

    @Test
    fun htmlAttributeValueEscapes() {
        // An entity never ends the value early: the whole
        // value, entity included, is one String span.
        val text = "<a title=\"a &quot; b\"/>"
        val spans = spansForLanguage(text, SyntaxLanguage.HTML)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"a &quot; b\""
            }
        )
        // HTML has no backslash escapes either: a backslash
        // before a quote does not save it, unlike C++.
        val backslash = "<a title=\"a\\\"b\"/>"
        val backslashSpans = spansForLanguage(backslash, SyntaxLanguage.HTML)
        assertTrue(
            backslashSpans.any {
                it.kind == PythonSpanKind.String &&
                    backslash.substring(it.start, it.end) == "\"a\\\""
            }
        )
        assertTrue(backslashSpans.count { it.kind == PythonSpanKind.String } == 2)
        // An unclosed value runs to the end of the line.
        val unclosed = "<a title=\"oops"
        val unclosedSpans = spansForLanguage(unclosed, SyntaxLanguage.HTML)
        assertTrue(unclosedSpans.size == 3)
        assertTrue(unclosedSpans[2].kind == PythonSpanKind.String)
        assertTrue(unclosedSpans[2].start == 9)
        assertTrue(unclosedSpans[2].end == unclosed.length)
    }

    @Test
    fun htmlScriptAndStyleArePlainText() {
        // Everything between <script> and </script> is plain
        // text: the <div inside a JS string, the < before b,
        // none of it gets a span. Only the two tags do.
        val script = "<script>var x = \"<div>\"; var y = a < b;</script>"
        val scriptSpans = spansForLanguage(script, SyntaxLanguage.HTML)
        assertTrue(scriptSpans.size == 2)
        assertTrue(
            scriptSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    script.substring(it.start, it.end) == "<script"
            }
        )
        assertTrue(
            scriptSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    script.substring(it.start, it.end) == "</script"
            }
        )
        assertTrue(scriptSpans.none { it.start <= 20 && 20 < it.end })
        assertTrue(scriptSpans.none { it.start <= 35 && 35 < it.end })
        // Same for <style>: the CSS inside stays plain.
        val style = "<style>div { color: red; }</style>"
        val styleSpans = spansForLanguage(style, SyntaxLanguage.HTML)
        assertTrue(styleSpans.size == 2)
        assertTrue(
            styleSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    style.substring(it.start, it.end) == "</style"
            }
        )
        assertTrue(styleSpans.none { it.start <= 13 && 13 < it.end })
        // A script that never closes runs plain to the end
        // of the file.
        val unclosed = "<script>var x = 1;"
        val unclosedSpans = spansForLanguage(unclosed, SyntaxLanguage.HTML)
        assertTrue(unclosedSpans.size == 1)
        assertTrue(unclosedSpans[0].kind == PythonSpanKind.Keyword)
        assertTrue(
            unclosed.substring(unclosedSpans[0].start, unclosedSpans[0].end) == "<script"
        )
    }

    @Test
    fun htmlCaseInsensitiveTags() {
        // Tag and attribute names dye the same in any case.
        val text = "<DIV CLASS=\"x\">Hi</DIV>"
        val spans = spansForLanguage(text, SyntaxLanguage.HTML)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "<DIV"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "CLASS"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"x\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "</DIV"
            }
        )
        assertTrue(spans.none { it.start <= 15 && 15 < it.end })
    }

    @Test
    fun htmlNumbersStayPlain() {
        // Numbers are not dyed: this version dyes tags,
        // attribute names and attribute values only. A number
        // inside quotes is a string and is dyed green.
        val text = "<a n=\"1\">123</a>"
        val spans = spansForLanguage(text, SyntaxLanguage.HTML)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"1\""
            }
        )
        // The 123 text content is covered by no span at all.
        assertTrue(spans.none { it.start <= 9 && 9 < it.end })
        assertTrue(spans.none { it.start <= 10 && 10 < it.end })
        assertTrue(spans.none { it.start <= 11 && 11 < it.end })
    }

    @Test
    fun autoCssExtension() {
        assertEquals(
            SyntaxLanguage.CSS,
            resolveSyntaxLanguage("style.css", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.CSS,
            resolveSyntaxLanguage("STYLE.CSS", SyntaxLanguage.AUTO)
        )
        // Only the trailing extension counts: a backup of a
        // .css file is plain text.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("style.css.bak", SyntaxLanguage.AUTO)
        )
        // HTML still wins its own extension.
        assertEquals(
            SyntaxLanguage.HTML,
            resolveSyntaxLanguage("index.html", SyntaxLanguage.AUTO)
        )
        // JSON still wins its own extension.
        assertEquals(
            SyntaxLanguage.JSON,
            resolveSyntaxLanguage("data.json", SyntaxLanguage.AUTO)
        )
    }

    @Test
    fun manualCssBeatsExtension() {
        // A .txt read as CSS, for a look.
        assertEquals(
            SyntaxLanguage.CSS,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.CSS)
        )
        // A .css read as plain text, colors off.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("style.css", SyntaxLanguage.PLAIN)
        )
        // A .py read as CSS.
        assertEquals(
            SyntaxLanguage.CSS,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.CSS)
        )
    }

    @Test
    fun cssSpansCoverSelectorPropertyAndValue() {
        val text = "div { color: \"red\"; margin: 10px; }"
        val spans = spansForLanguage(text, SyntaxLanguage.CSS)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "div"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "color"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"red\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "margin"
            }
        )
        // A number with its unit stays plain: no span covers
        // the p of 10px.
        assertTrue(spans.none { it.start <= 30 && 30 < it.end })
    }

    @Test
    fun cssClassIdAndPseudo() {
        val text = ".box #main a:hover::before { display: block; }"
        val spans = spansForLanguage(text, SyntaxLanguage.CSS)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == ".box"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "#main"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "a"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == ":hover"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "::before"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "display"
            }
        )
        // A value word stays plain: no span covers the o of block.
        assertTrue(spans.none { it.start <= 40 && 40 < it.end })
    }

    @Test
    fun cssUrlValues() {
        val text = "div { background: url(bg.png); }"
        val spans = spansForLanguage(text, SyntaxLanguage.CSS)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "background"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "bg.png"
            }
        )
        // A quoted url is a string too, quotes included.
        val quoted = "div { background: url(\"http://x/y.png\"); }"
        val quotedSpans = spansForLanguage(quoted, SyntaxLanguage.CSS)
        assertTrue(
            quotedSpans.any {
                it.kind == PythonSpanKind.String &&
                    quoted.substring(it.start, it.end) == "\"http://x/y.png\""
            }
        )
        // The :// inside an unquoted url never ends it early.
        val bare = "div { background: url(http://x/y.png); }"
        val bareSpans = spansForLanguage(bare, SyntaxLanguage.CSS)
        assertTrue(
            bareSpans.any {
                it.kind == PythonSpanKind.String &&
                    bare.substring(it.start, it.end) == "http://x/y.png"
            }
        )
    }

    @Test
    fun cssCommentAndAtRules() {
        val text = "/* note */ @media screen and (max-width: 600px) { .a { color: red; } }"
        val spans = spansForLanguage(text, SyntaxLanguage.CSS)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "/* note */"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "@media"
            }
        )
        // The words in an @-rule prelude stay plain: no span
        // covers the c of screen or the a of max-width.
        assertTrue(spans.none { it.start <= 20 && 20 < it.end })
        assertTrue(spans.none { it.start <= 33 && 33 < it.end })
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == ".a"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "color"
            }
        )
        // An unclosed comment runs to the end of the file.
        val unclosed = "div { color: red; } /* never closed"
        val unclosedSpans = spansForLanguage(unclosed, SyntaxLanguage.CSS)
        assertEquals(3, unclosedSpans.size)
        assertEquals(PythonSpanKind.Comment, unclosedSpans[2].kind)
        assertEquals(unclosed.length, unclosedSpans[2].end)
        // CSS has no // line comment: nothing here is a comment.
        val slashes = "div { // color: red; }"
        val slashSpans = spansForLanguage(slashes, SyntaxLanguage.CSS)
        assertTrue(slashSpans.none { it.kind == PythonSpanKind.Comment })
        // The string in an @import is green.
        val import = "@import \"x.css\";"
        val importSpans = spansForLanguage(import, SyntaxLanguage.CSS)
        assertTrue(
            importSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    import.substring(it.start, it.end) == "@import"
            }
        )
        assertTrue(
            importSpans.any {
                it.kind == PythonSpanKind.String &&
                    import.substring(it.start, it.end) == "\"x.css\""
            }
        )
    }

    @Test
    fun cssCustomPropertyAndImportant() {
        val text = "div { --my-var: 10px; color: red !important; }"
        val spans = spansForLanguage(text, SyntaxLanguage.CSS)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "--my-var"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "!important"
            }
        )
        // The number in the custom property value stays plain.
        assertTrue(spans.none { it.start <= 18 && 18 < it.end })
    }

    @Test
    fun cssNumbersAndColorWordsStayPlain() {
        val text = "div { width: 10px; color: #fff; background: red; font-size: 1.5em; }"
        val spans = spansForLanguage(text, SyntaxLanguage.CSS)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "width"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "color"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "background"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "font-size"
            }
        )
        // Numbers, a hex color and a color word stay plain.
        assertTrue(spans.none { it.start <= 14 && 14 < it.end })
        assertTrue(spans.none { it.start <= 27 && 27 < it.end })
        assertTrue(spans.none { it.start <= 45 && 45 < it.end })
        assertTrue(spans.none { it.start <= 62 && 62 < it.end })
    }

    @Test
    fun cssNestedRules() {
        val text = ".a { color: red; .b { margin: 0; } }"
        val spans = spansForLanguage(text, SyntaxLanguage.CSS)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == ".a"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "color"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == ".b"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "margin"
            }
        )
        // @keyframes: from is a nested selector, 0% is a number.
        val frames = "@keyframes spin { from { opacity: 0; } 0% { opacity: 0; } }"
        val frameSpans = spansForLanguage(frames, SyntaxLanguage.CSS)
        assertTrue(
            frameSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    frames.substring(it.start, it.end) == "@keyframes"
            }
        )
        assertTrue(
            frameSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    frames.substring(it.start, it.end) == "from"
            }
        )
        assertTrue(
            frameSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    frames.substring(it.start, it.end) == "opacity"
            }
        )
        assertTrue(frameSpans.none { it.start <= 13 && 13 < it.end })
        assertTrue(frameSpans.none { it.start <= 39 && 39 < it.end })
        // A nested a:hover is a selector, not a property: the
        // colon must not flip the scanner into value mode.
        val nested = ".a { a:hover { color: red; } }"
        val nestedSpans = spansForLanguage(nested, SyntaxLanguage.CSS)
        assertTrue(
            nestedSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    nested.substring(it.start, it.end) == "a"
            }
        )
        assertTrue(
            nestedSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    nested.substring(it.start, it.end) == ":hover"
            }
        )
        assertTrue(
            nestedSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    nested.substring(it.start, it.end) == "color"
            }
        )
        assertTrue(nestedSpans.none { it.start <= 23 && 23 < it.end })
    }

    @Test
    fun cssValueSpansLinesAndStrings() {
        // A value runs past a line break: red is still a value.
        val across = "div { color:\n red; }"
        val acrossSpans = spansForLanguage(across, SyntaxLanguage.CSS)
        assertTrue(
            acrossSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    across.substring(it.start, it.end) == "color"
            }
        )
        assertTrue(acrossSpans.none { it.start <= 15 && 15 < it.end })
        // A } inside a string does not close the block: color
        // after it is still a property.
        val brace = "div { content: \"}\"; color: red; }"
        val braceSpans = spansForLanguage(brace, SyntaxLanguage.CSS)
        assertTrue(
            braceSpans.any {
                it.kind == PythonSpanKind.String &&
                    brace.substring(it.start, it.end) == "\"}\""
            }
        )
        assertTrue(
            braceSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    brace.substring(it.start, it.end) == "color"
            }
        )
        // An unclosed string runs to the end of the line, and
        // the next line starts fresh as a property.
        val unclosed = "div { content: \"abc\n color: red; }"
        val unclosedSpans = spansForLanguage(unclosed, SyntaxLanguage.CSS)
        assertTrue(
            unclosedSpans.any {
                it.kind == PythonSpanKind.String &&
                    unclosed.substring(it.start, it.end) == "\"abc"
            }
        )
        assertTrue(
            unclosedSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    unclosed.substring(it.start, it.end) == "color"
            }
        )
        // A single-quoted value is a string too.
        val single = "div { content: 'hi'; }"
        val singleSpans = spansForLanguage(single, SyntaxLanguage.CSS)
        assertTrue(
            singleSpans.any {
                it.kind == PythonSpanKind.String &&
                    single.substring(it.start, it.end) == "'hi'"
            }
        )
        // A space between the property name and the colon still
        // enters value mode.
        val spaced = "div { color : red; }"
        val spacedSpans = spansForLanguage(spaced, SyntaxLanguage.CSS)
        assertTrue(
            spacedSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    spaced.substring(it.start, it.end) == "color"
            }
        )
        assertTrue(spacedSpans.none { it.start <= 15 && 15 < it.end })
    }

    @Test
    fun resolvedLanguageDrivesCssSpans() {
        val text = "div { color: \"red\"; }"
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("style.css", SyntaxLanguage.AUTO)
            ).isNotEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("page.css", SyntaxLanguage.AUTO)
            ).isNotEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("style.css", SyntaxLanguage.PLAIN)
            ).isEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("notes.txt", SyntaxLanguage.CSS)
            ).isNotEmpty()
        )
    }

    @Test
    fun resolvedLanguageDrivesHtmlSpans() {
        val text = "<a title=\"x\"/>"
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("index.html", SyntaxLanguage.AUTO)
            ).isNotEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("page.htm", SyntaxLanguage.AUTO)
            ).isNotEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("index.html", SyntaxLanguage.PLAIN)
            ).isEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("notes.txt", SyntaxLanguage.HTML)
            ).isNotEmpty()
        )
    }

    @Test
    fun autoYamlExtension() {
        assertEquals(
            SyntaxLanguage.YAML,
            resolveSyntaxLanguage("config.yaml", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.YAML,
            resolveSyntaxLanguage("CONFIG.YAML", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.YAML,
            resolveSyntaxLanguage("app.yml", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.YAML,
            resolveSyntaxLanguage("APP.YML", SyntaxLanguage.AUTO)
        )
        // Only the trailing extension counts: a backup of a
        // .yaml file is plain text.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("config.yaml.bak", SyntaxLanguage.AUTO)
        )
        // CSS still wins its own extension.
        assertEquals(
            SyntaxLanguage.CSS,
            resolveSyntaxLanguage("style.css", SyntaxLanguage.AUTO)
        )
        // JSON still wins its own extension.
        assertEquals(
            SyntaxLanguage.JSON,
            resolveSyntaxLanguage("data.json", SyntaxLanguage.AUTO)
        )
    }

    @Test
    fun manualYamlBeatsExtension() {
        // A .txt read as YAML, for a look.
        assertEquals(
            SyntaxLanguage.YAML,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.YAML)
        )
        // A .yaml read as plain text, colors off.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("config.yaml", SyntaxLanguage.PLAIN)
        )
        // A .py read as YAML.
        assertEquals(
            SyntaxLanguage.YAML,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.YAML)
        )
    }

    @Test
    fun yamlSpansCoverKeyValueStringAndComment() {
        val text = "name: \"app\"\nversion: 1\n# note\nenabled: true"
        val spans = spansForLanguage(text, SyntaxLanguage.YAML)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "name"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"app\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "version"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "# note"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "enabled"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "true"
            }
        )
        // A number stays plain: no span covers the 1 of version 1.
        assertTrue(spans.none { it.start <= 21 && 21 < it.end })
    }

    @Test
    fun yamlKeys() {
        // A key may hold spaces.
        val multi = "my key: v"
        val multiSpans = spansForLanguage(multi, SyntaxLanguage.YAML)
        assertTrue(
            multiSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    multi.substring(it.start, it.end) == "my key"
            }
        )
        // A key with nothing after it is still a key.
        val empty = "key:\nnext: 1"
        val emptySpans = spansForLanguage(empty, SyntaxLanguage.YAML)
        assertTrue(
            emptySpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    empty.substring(it.start, it.end) == "key"
            }
        )
        assertTrue(
            emptySpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    empty.substring(it.start, it.end) == "next"
            }
        )
        // A quoted key is a keyword, not a string.
        val quoted = "\"name\": v"
        val quotedSpans = spansForLanguage(quoted, SyntaxLanguage.YAML)
        assertTrue(
            quotedSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    quoted.substring(it.start, it.end) == "\"name\""
            }
        )
        val single = "'name': v"
        val singleSpans = spansForLanguage(single, SyntaxLanguage.YAML)
        assertTrue(
            singleSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    single.substring(it.start, it.end) == "'name'"
            }
        )
        // A key after a sequence dash, and a nested key.
        val item = "- name: x"
        val itemSpans = spansForLanguage(item, SyntaxLanguage.YAML)
        assertTrue(
            itemSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    item.substring(it.start, it.end) == "name"
            }
        )
        val nested = "server:\n  port: 8080"
        val nestedSpans = spansForLanguage(nested, SyntaxLanguage.YAML)
        assertTrue(
            nestedSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    nested.substring(it.start, it.end) == "server"
            }
        )
        assertTrue(
            nestedSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    nested.substring(it.start, it.end) == "port"
            }
        )
        // A blank between the key and the colon still counts.
        val spaced = "key : v"
        val spacedSpans = spansForLanguage(spaced, SyntaxLanguage.YAML)
        assertTrue(
            spacedSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    spaced.substring(it.start, it.end) == "key"
            }
        )
    }

    @Test
    fun yamlQuotedStrings() {
        // A single-quoted string takes '' as an escaped quote.
        val single = "msg: 'it''s'"
        val singleSpans = spansForLanguage(single, SyntaxLanguage.YAML)
        assertTrue(
            singleSpans.any {
                it.kind == PythonSpanKind.String &&
                    single.substring(it.start, it.end) == "'it''s'"
            }
        )
        // A backslash saves the next quote in a double-quoted
        // string.
        val escaped = "msg: \"say \\\"hi\\\"\""
        val escapedSpans = spansForLanguage(escaped, SyntaxLanguage.YAML)
        assertTrue(
            escapedSpans.any {
                it.kind == PythonSpanKind.String &&
                    escaped.substring(it.start, it.end) == "\"say \\\"hi\\\"\""
            }
        )
        // An unclosed string runs to the end of the line, and
        // the next line starts fresh as a key.
        val unclosed = "msg: \"abc\nnext: 1"
        val unclosedSpans = spansForLanguage(unclosed, SyntaxLanguage.YAML)
        assertTrue(
            unclosedSpans.any {
                it.kind == PythonSpanKind.String &&
                    unclosed.substring(it.start, it.end) == "\"abc"
            }
        )
        assertTrue(
            unclosedSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    unclosed.substring(it.start, it.end) == "next"
            }
        )
        // A '#' inside a string is not a comment.
        val hash = "msg: \"a#b\""
        val hashSpans = spansForLanguage(hash, SyntaxLanguage.YAML)
        assertTrue(
            hashSpans.any {
                it.kind == PythonSpanKind.String &&
                    hash.substring(it.start, it.end) == "\"a#b\""
            }
        )
        assertTrue(hashSpans.none { it.kind == PythonSpanKind.Comment })
        // A string after an anchor is still a string.
        val anchored = "a: &x \"hello\""
        val anchoredSpans = spansForLanguage(anchored, SyntaxLanguage.YAML)
        assertTrue(
            anchoredSpans.any {
                it.kind == PythonSpanKind.String &&
                    anchored.substring(it.start, it.end) == "\"hello\""
            }
        )
    }

    @Test
    fun yamlCommentRules() {
        // A '#' glued to a word is part of the scalar, and the
        // whole a#b is the key.
        val glued = "a#b: 1"
        val gluedSpans = spansForLanguage(glued, SyntaxLanguage.YAML)
        assertTrue(
            gluedSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    glued.substring(it.start, it.end) == "a#b"
            }
        )
        assertTrue(gluedSpans.none { it.kind == PythonSpanKind.Comment })
        // A comment after a value, with the value left plain.
        val trailing = "key: value # comment"
        val trailingSpans = spansForLanguage(trailing, SyntaxLanguage.YAML)
        assertTrue(
            trailingSpans.any {
                it.kind == PythonSpanKind.Comment &&
                    trailing.substring(it.start, it.end) == "# comment"
            }
        )
        assertTrue(trailingSpans.none { it.start <= 5 && 5 < it.end })
        // A whole-line comment.
        val whole = "# hello"
        val wholeSpans = spansForLanguage(whole, SyntaxLanguage.YAML)
        assertEquals(1, wholeSpans.size)
        assertEquals(PythonSpanKind.Comment, wholeSpans[0].kind)
        assertEquals(whole, whole.substring(wholeSpans[0].start, wholeSpans[0].end))
        // A comment after a sequence item.
        val item = "- item # note"
        val itemSpans = spansForLanguage(item, SyntaxLanguage.YAML)
        assertTrue(
            itemSpans.any {
                it.kind == PythonSpanKind.Comment &&
                    item.substring(it.start, it.end) == "# note"
            }
        )
    }

    @Test
    fun yamlBlockScalars() {
        // Inside a | block, a key-looking line and a # line are
        // literal text, and the next dedented line is a key again.
        val text = "description: |\n  some text: here\n  # not a comment\nnext: 1"
        val spans = spansForLanguage(text, SyntaxLanguage.YAML)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "description"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "next"
            }
        )
        // No span covers the s of some, or the # of the literal line.
        assertTrue(spans.none { it.start <= 17 && 17 < it.end })
        assertTrue(spans.none { it.start <= 35 && 35 < it.end })
        // A folded > block reads the same way.
        val folded = "description: >\n  folded text\nnext: 1"
        val foldedSpans = spansForLanguage(folded, SyntaxLanguage.YAML)
        assertTrue(
            foldedSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    folded.substring(it.start, it.end) == "next"
            }
        )
        assertTrue(foldedSpans.none { it.start <= 17 && 17 < it.end })
        // A chomping indicator after the | still opens a block.
        val chomped = "description: |-\n  text\nnext: 1"
        val chompedSpans = spansForLanguage(chomped, SyntaxLanguage.YAML)
        assertTrue(
            chompedSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    chomped.substring(it.start, it.end) == "next"
            }
        )
        assertTrue(chompedSpans.none { it.start <= 18 && 18 < it.end })
    }

    @Test
    fun yamlFlowCollections() {
        val mapping = "{name: \"x\", enabled: true}"
        val mappingSpans = spansForLanguage(mapping, SyntaxLanguage.YAML)
        assertTrue(
            mappingSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    mapping.substring(it.start, it.end) == "name"
            }
        )
        assertTrue(
            mappingSpans.any {
                it.kind == PythonSpanKind.String &&
                    mapping.substring(it.start, it.end) == "\"x\""
            }
        )
        assertTrue(
            mappingSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    mapping.substring(it.start, it.end) == "true"
            }
        )
        val sequence = "[1, \"a\", false]"
        val sequenceSpans = spansForLanguage(sequence, SyntaxLanguage.YAML)
        assertTrue(
            sequenceSpans.any {
                it.kind == PythonSpanKind.String &&
                    sequence.substring(it.start, it.end) == "\"a\""
            }
        )
        assertTrue(
            sequenceSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    sequence.substring(it.start, it.end) == "false"
            }
        )
        // A number inside a flow collection stays plain.
        assertTrue(sequenceSpans.none { it.start <= 1 && 1 < it.end })
        // '{a:1}' is one scalar, not a key: nothing dyes.
        val nospace = "{a:1}"
        assertTrue(spansForLanguage(nospace, SyntaxLanguage.YAML).isEmpty())
        // '[http://x]' is one scalar too: http is not a key.
        val url = "[http://x]"
        assertTrue(spansForLanguage(url, SyntaxLanguage.YAML).isEmpty())
        // A flow collection may span lines.
        val multi = "key: {\n  a: 1,\n  b: \"x\"\n}"
        val multiSpans = spansForLanguage(multi, SyntaxLanguage.YAML)
        assertTrue(
            multiSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    multi.substring(it.start, it.end) == "a"
            }
        )
        assertTrue(
            multiSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    multi.substring(it.start, it.end) == "b"
            }
        )
        assertTrue(
            multiSpans.any {
                it.kind == PythonSpanKind.String &&
                    multi.substring(it.start, it.end) == "\"x\""
            }
        )
        // A flow mapping after a sequence dash.
        val item = "- {a: 1}"
        val itemSpans = spansForLanguage(item, SyntaxLanguage.YAML)
        assertTrue(
            itemSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    item.substring(it.start, it.end) == "a"
            }
        )
    }

    @Test
    fun yamlLiteralsAndNumbersStayPlain() {
        val text = "count: 42\nratio: 1.5\npath: /usr/bin\nname: John"
        val spans = spansForLanguage(text, SyntaxLanguage.YAML)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "count"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "ratio"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "path"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "name"
            }
        )
        // Numbers, a path and a plain name stay plain.
        assertTrue(spans.none { it.start <= 7 && 7 < it.end })
        assertTrue(spans.none { it.start <= 17 && 17 < it.end })
        assertTrue(spans.none { it.start <= 27 && 27 < it.end })
        assertTrue(spans.none { it.start <= 42 && 42 < it.end })
        // 'true false' is one plain scalar, not a literal: only
        // the key dyes.
        val twoWords = "key: true false"
        val twoWordSpans = spansForLanguage(twoWords, SyntaxLanguage.YAML)
        assertEquals(1, twoWordSpans.size)
        assertEquals(PythonSpanKind.Keyword, twoWordSpans[0].kind)
        assertEquals("key", twoWords.substring(twoWordSpans[0].start, twoWordSpans[0].end))
        // Literals dye in any case.
        val cases = "a: True\nb: FALSE\nc: Null"
        val caseSpans = spansForLanguage(cases, SyntaxLanguage.YAML)
        assertTrue(
            caseSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    cases.substring(it.start, it.end) == "True"
            }
        )
        assertTrue(
            caseSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    cases.substring(it.start, it.end) == "FALSE"
            }
        )
        assertTrue(
            caseSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    cases.substring(it.start, it.end) == "Null"
            }
        )
    }

    @Test
    fun yamlAnchorsTagsAndMarkersStayPlain() {
        val text = "a: &x 1\nb: *x\nc: !!str 5\nd: \"s\""
        val spans = spansForLanguage(text, SyntaxLanguage.YAML)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "a"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "b"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "c"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "d"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"s\""
            }
        )
        // The anchor, the alias, the tag and the tagged number
        // stay plain.
        assertTrue(spans.none { it.start <= 3 && 3 < it.end })
        assertTrue(spans.none { it.start <= 11 && 11 < it.end })
        assertTrue(spans.none { it.start <= 17 && 17 < it.end })
        assertTrue(spans.none { it.start <= 23 && 23 < it.end })
        // A document marker stays plain, and the key after it
        // still dyes.
        val marked = "---\nkey: value"
        val markedSpans = spansForLanguage(marked, SyntaxLanguage.YAML)
        assertTrue(
            markedSpans.none {
                marked.substring(it.start, it.end) == "---"
            }
        )
        assertTrue(
            markedSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    marked.substring(it.start, it.end) == "key"
            }
        )
        // '--- key: value' is not valid YAML: no key dyes.
        val badMarker = "--- key: value"
        assertTrue(spansForLanguage(badMarker, SyntaxLanguage.YAML).isEmpty())
        // yes and ~ stay plain this version.
        val plainWords = "a: yes\nb: ~"
        val plainSpans = spansForLanguage(plainWords, SyntaxLanguage.YAML)
        assertEquals(2, plainSpans.size)
        assertTrue(plainSpans.none { it.kind == PythonSpanKind.String })
    }

    @Test
    fun resolvedLanguageDrivesYamlSpans() {
        val text = "name: \"app\""
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("config.yaml", SyntaxLanguage.AUTO)
            ).isNotEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("app.yml", SyntaxLanguage.AUTO)
            ).isNotEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("config.yaml", SyntaxLanguage.PLAIN)
            ).isEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("notes.txt", SyntaxLanguage.YAML)
            ).isNotEmpty()
        )
    }

    @Test
    fun autoShellExtension() {
        assertEquals(
            SyntaxLanguage.SHELL,
            resolveSyntaxLanguage("setup.sh", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.SHELL,
            resolveSyntaxLanguage("SETUP.SH", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("setup.sh.bak", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.YAML,
            resolveSyntaxLanguage("config.yaml", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PYTHON,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.AUTO)
        )
    }

    @Test
    fun manualShellBeatsExtension() {
        // A .txt read as Shell, for a look.
        assertEquals(
            SyntaxLanguage.SHELL,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.SHELL)
        )
        // A .sh read as plain text, colors off.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("setup.sh", SyntaxLanguage.PLAIN)
        )
        // A .py read as Shell.
        assertEquals(
            SyntaxLanguage.SHELL,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.SHELL)
        )
    }

    @Test
    fun resolvedLanguageDrivesShellSpans() {
        val text = "echo \"hi\" # c"
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("setup.sh", SyntaxLanguage.AUTO)
            ).isNotEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("setup.sh", SyntaxLanguage.PLAIN)
            ).isEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("notes.txt", SyntaxLanguage.SHELL)
            ).isNotEmpty()
        )
    }

    @Test
    fun shellCommandsAndKeywords() {
        val text = "echo hello\nif [ -f x ]; then\nfor i in a b; do\nwhile read line; do"
        val spans = highlightShell(text)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "echo"
            }
        )
        // An argument stays plain.
        assertTrue(spans.none { text.substring(it.start, it.end) == "hello" })
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "if"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "["
            }
        )
        assertTrue(spans.none { text.substring(it.start, it.end) == "-f" })
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "then"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "for"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "in"
            }
        )
        assertTrue(spans.none { text.substring(it.start, it.end) == "i" })
        assertTrue(spans.none { text.substring(it.start, it.end) == "a" })
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "do"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "while"
            }
        )
        assertTrue(spans.none { text.substring(it.start, it.end) == "line" })
    }

    @Test
    fun shellInOnlyAfterForOrCase() {
        val plain = "grep in file"
        assertTrue(
            highlightShell(plain).none {
                plain.substring(it.start, it.end) == "in"
            }
        )
        val caseText = "case \$x in\nfoo) echo hi;;\nesac"
        val caseSpans = highlightShell(caseText)
        assertTrue(
            caseSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    caseText.substring(it.start, it.end) == "case"
            }
        )
        assertTrue(
            caseSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    caseText.substring(it.start, it.end) == "in"
            }
        )
        // A pattern word stays plain.
        assertTrue(
            caseSpans.none { caseText.substring(it.start, it.end) == "foo" }
        )
        assertTrue(
            caseSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    caseText.substring(it.start, it.end) == "echo"
            }
        )
        assertTrue(
            caseSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    caseText.substring(it.start, it.end) == "esac"
            }
        )
    }

    @Test
    fun shellAssignmentsStayPlain() {
        val text = "FOO=bar cmd args\nexport FOO=bar\narr[0]=x"
        val spans = highlightShell(text)
        assertTrue(spans.none { text.substring(it.start, it.end) == "FOO=bar" })
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "cmd"
            }
        )
        assertTrue(spans.none { text.substring(it.start, it.end) == "args" })
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "export"
            }
        )
        assertTrue(spans.none { text.substring(it.start, it.end) == "arr[0]=x" })
    }

    @Test
    fun shellComments() {
        val text = "#!/bin/sh\necho hi # tail\na#b"
        val spans = highlightShell(text)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "#!/bin/sh"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "# tail"
            }
        )
        // A '#' glued to a word is part of the word, not a comment.
        val gluedAt = text.indexOf("a#b") + 1
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Comment &&
                    it.start <= gluedAt && gluedAt < it.end
            }
        )
        val quoted = "echo \"a#b\""
        val quotedSpans = highlightShell(quoted)
        assertTrue(
            quotedSpans.any {
                it.kind == PythonSpanKind.String &&
                    quoted.substring(it.start, it.end) == "\"a#b\""
            }
        )
        assertTrue(quotedSpans.none { it.kind == PythonSpanKind.Comment })
    }

    @Test
    fun shellStrings() {
        val text = "echo \"a \\\"b\\\" c\" 'single \$HOME'"
        val spans = highlightShell(text)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"a \\\"b\\\" c\""
            }
        )
        // A single-quoted string is one span: the '$' inside is
        // not a separate variable span.
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "'single \$HOME'"
            }
        )
        assertEquals(2, spans.count { it.kind == PythonSpanKind.String })
        // An unclosed string runs to the end of the file.
        val open = "echo \"abc"
        val openSpans = highlightShell(open)
        assertTrue(
            openSpans.any {
                it.kind == PythonSpanKind.String &&
                    it.start == 5 && it.end == open.length
            }
        )
    }

    @Test
    fun shellVariables() {
        val text = "echo \$HOME \${HOME} \${HOME:-/tmp} \$1 \$@ \$\$ \$? \$#"
        val spans = highlightShell(text)
        for (word in listOf("\$HOME", "\${HOME}", "\${HOME:-/tmp}", "\$1", "\$@", "\$\$", "\$?", "\$#")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.String &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        // '$#' is a variable, not a comment.
        assertTrue(spans.none { it.kind == PythonSpanKind.Comment })
    }

    @Test
    fun shellExpansions() {
        val text = "echo \$(ls -la) \$((1 + 2)) `date`"
        val spans = highlightShell(text)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\$(ls -la)"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\$((1 + 2))"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "`date`"
            }
        )
        // Nothing inside an expansion is tokenized on its own.
        assertTrue(spans.none { text.substring(it.start, it.end) == "ls" })
    }

    @Test
    fun shellHeredoc() {
        val text = "cat <<EOF\nhello \$HOME\nEOF\necho done"
        val spans = highlightShell(text)
        // The heredoc body line has no spans at all.
        val bodyAt = text.indexOf("hello")
        assertTrue(spans.none { it.start <= bodyAt && bodyAt < it.end })
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "echo"
            }
        )
        assertTrue(spans.none { text.substring(it.start, it.end) == "done" })
        // '<<-' strips leading tabs from the delimiter line.
        val dash = "cat <<-EOF\n\t\tbody\n\tEOF\necho x"
        val dashSpans = highlightShell(dash)
        val dashBodyAt = dash.indexOf("body")
        assertTrue(dashSpans.none { it.start <= dashBodyAt && dashBodyAt < it.end })
        assertTrue(
            dashSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    dash.substring(it.start, it.end) == "echo"
            }
        )
        // '<<<' is a herestring, not a heredoc: no body follows.
        val here = "cat <<<hello\necho x"
        val hereSpans = highlightShell(here)
        assertTrue(
            hereSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    here.substring(it.start, it.end) == "echo"
            }
        )
    }

    @Test
    fun shellTestBrackets() {
        val text = "[[ -f \$x ]]\n[ -f x ]"
        val spans = highlightShell(text)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "[["
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "]]"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\$x"
            }
        )
        assertTrue(spans.none { text.substring(it.start, it.end) == "-f" })
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "["
            }
        )
        // The closing ']' of the single-bracket test stays plain.
        val closeAt = text.lastIndexOf("]")
        assertTrue(spans.none { it.start <= closeAt && closeAt < it.end })
        // A [[ ]] test can span lines: the ']]' on the next line
        // is still the closer, not a command.
        val multi = "[[ -f \$x\n]]"
        val multiSpans = highlightShell(multi)
        assertTrue(
            multiSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    multi.substring(it.start, it.end) == "]]"
            }
        )
    }

    @Test
    fun shellFunctionDefinition() {
        val text = "foo() { echo hi; }\nfunction bar { echo hi; }"
        val spans = highlightShell(text)
        // A function name is a definition, not a call.
        assertTrue(spans.none { text.substring(it.start, it.end) == "foo" })
        assertTrue(spans.none { text.substring(it.start, it.end) == "bar" })
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "function"
            }
        )
        assertEquals(2, spans.count { text.substring(it.start, it.end) == "echo" })
    }

    @Test
    fun shellOperatorsAndNumbers() {
        val text = "ls -la /tmp\na && b\ncmd 2>&1\necho 42\ntime ls\n! cmd"
        val spans = highlightShell(text)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "ls"
            }
        )
        assertTrue(spans.none { text.substring(it.start, it.end) == "-la" })
        assertTrue(spans.none { text.substring(it.start, it.end) == "/tmp" })
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "a"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "b"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "cmd"
            }
        )
        // A bare fd number before a redirect stays plain.
        val fdAt = text.indexOf("2>&1")
        assertTrue(spans.none { it.start <= fdAt && fdAt < it.end })
        // A number stays plain.
        val numAt = text.indexOf("42")
        assertTrue(spans.none { it.start <= numAt && numAt < it.end })
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "time"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "!"
            }
        )
    }

    @Test
    fun shellLineContinuation() {
        val text = "echo foo \\\nbar"
        val spans = highlightShell(text)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "echo"
            }
        )
        // 'bar' continues the same logical line: an argument,
        // not a new command.
        assertTrue(spans.none { text.substring(it.start, it.end) == "bar" })
    }

    @Test
    fun shellArithmetic() {
        val text = "((i++))"
        val spans = highlightShell(text)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "((i++))"
            }
        )
        assertEquals(1, spans.size)
    }

    @Test
    fun autoTomlExtension() {
        assertEquals(
            SyntaxLanguage.TOML,
            resolveSyntaxLanguage("config.toml", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.TOML,
            resolveSyntaxLanguage("CONFIG.TOML", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("config.toml.bak", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.SHELL,
            resolveSyntaxLanguage("setup.sh", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.YAML,
            resolveSyntaxLanguage("config.yaml", SyntaxLanguage.AUTO)
        )
    }

    @Test
    fun manualTomlBeatsExtension() {
        // A .txt read as TOML, for a look.
        assertEquals(
            SyntaxLanguage.TOML,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.TOML)
        )
        // A .toml read as plain text, colors off.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("config.toml", SyntaxLanguage.PLAIN)
        )
        // A .py read as TOML.
        assertEquals(
            SyntaxLanguage.TOML,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.TOML)
        )
    }

    @Test
    fun resolvedLanguageDrivesTomlSpans() {
        val text = "[server]\ntitle = \"x\" # c"
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("config.toml", SyntaxLanguage.AUTO)
            ).isNotEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("config.toml", SyntaxLanguage.PLAIN)
            ).isEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("notes.txt", SyntaxLanguage.TOML)
            ).isNotEmpty()
        )
    }

    @Test
    fun tomlTableHeaders() {
        val text = "[server]\n[[products]]\n[a.b.c]\n[ x.y ]"
        val spans = highlightToml(text)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "[server]"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "[[products]]"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "[a.b.c]"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "[ x.y ]"
            }
        )
        // An array value is not a table header.
        val valueText = "key = [1, 2]"
        val valueSpans = highlightToml(valueText)
        assertTrue(
            valueSpans.none {
                it.kind == PythonSpanKind.Keyword &&
                    valueText.substring(it.start, it.end).startsWith("[")
            }
        )
    }

    @Test
    fun tomlKeys() {
        val text = "title = \"x\"\na.b.c = 1\n\"my key\" = 1\n'lit key' = 1\nspaced  = 1"
        val spans = highlightToml(text)
        for (key in listOf("title", "a", "b", "c", "\"my key\"", "'lit key'", "spaced")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == key
                }
            )
        }
        // A quoted key dyes Keyword, not String.
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"my key\""
            }
        )
        // A line with no '=' has no key.
        val plainText = "no equals here"
        assertTrue(highlightToml(plainText).none { it.kind == PythonSpanKind.Keyword })
    }

    @Test
    fun tomlStrings() {
        val text = "a = \"x\\\"y\"\nb = 'lit'\nc = \"unclosed\nd = 1"
        val spans = highlightToml(text)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"x\\\"y\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "'lit'"
            }
        )
        // Unclosed single-line string runs to the end of its line
        // only: the next line still dyes its key.
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"unclosed"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "d"
            }
        )
        // Multiline basic string spans lines in one span.
        val multi = "a = \"\"\"one\n# not a comment\n[not a table]\ntwo\"\"\"\nb = 1"
        val multiSpans = highlightToml(multi)
        assertTrue(
            multiSpans.any {
                it.kind == PythonSpanKind.String &&
                    multi.substring(it.start, it.end).startsWith("\"\"\"one") &&
                    multi.substring(it.start, it.end).endsWith("two\"\"\"")
            }
        )
        // Nothing inside a multiline string dyes as comment or header.
        assertTrue(multiSpans.none { it.kind == PythonSpanKind.Comment })
        assertTrue(
            multiSpans.none {
                it.kind == PythonSpanKind.Keyword &&
                    multi.substring(it.start, it.end).startsWith("[")
            }
        )
        // Multiline literal string, same story.
        val lit = "a = '''one\ntwo'''\nb = 1"
        val litSpans = highlightToml(lit)
        assertTrue(
            litSpans.any {
                it.kind == PythonSpanKind.String &&
                    lit.substring(it.start, it.end) == "'''one\ntwo'''"
            }
        )
        // Unclosed multiline string runs to the end of the file.
        val open = "a = \"\"\"never\nclosed"
        val openSpans = highlightToml(open)
        assertTrue(
            openSpans.any {
                it.kind == PythonSpanKind.String &&
                    open.substring(it.start, it.end) == "\"\"\"never\nclosed"
            }
        )
    }

    @Test
    fun tomlComments() {
        val text = "# whole line\nkey = 1 # trailing\nkey2=2# no space"
        val spans = highlightToml(text)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "# whole line"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "# trailing"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "# no space"
            }
        )
        // A '#' inside a string is not a comment.
        val inString = "key = \"a#b\""
        assertTrue(highlightToml(inString).none { it.kind == PythonSpanKind.Comment })
    }

    @Test
    fun tomlBooleansAndBareValues() {
        val text = "a = true\nb = false\nc = True\nd = FALSE\ne = 1979-05-27T07:32:00Z\nf = 42\ng = 3.14"
        val spans = highlightToml(text)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "true"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "false"
            }
        )
        // Capitalized booleans are not legal TOML: plain.
        assertTrue(spans.none { text.substring(it.start, it.end) == "True" })
        assertTrue(spans.none { text.substring(it.start, it.end) == "FALSE" })
        // A date-time stays plain.
        val dateAt = text.indexOf("1979-05-27T07:32:00Z")
        assertTrue(spans.none { it.start <= dateAt && dateAt < it.end })
        // Numbers stay plain.
        val numAt = text.indexOf("42")
        assertTrue(spans.none { it.start <= numAt && numAt < it.end })
        val floatAt = text.indexOf("3.14")
        assertTrue(spans.none { it.start <= floatAt && floatAt < it.end })
    }

    @Test
    fun tomlArraysAndInlineTables() {
        val text = "key = [1, \"two\", true]"
        val spans = highlightToml(text)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"two\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "true"
            }
        )
        // A multiline array: element lines dye strings, never keys.
        val multi = "key = [\n  \"a\",\n  \"b\",\n]"
        val multiSpans = highlightToml(multi)
        assertTrue(
            multiSpans.any {
                it.kind == PythonSpanKind.String &&
                    multi.substring(it.start, it.end) == "\"a\""
            }
        )
        assertTrue(
            multiSpans.any {
                it.kind == PythonSpanKind.String &&
                    multi.substring(it.start, it.end) == "\"b\""
            }
        )
        // Inline table: keys dye Keyword, values dye as usual.
        val table = "key = { a = 1, b = \"x\" }"
        val tableSpans = highlightToml(table)
        assertTrue(
            tableSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    table.substring(it.start, it.end) == "a"
            }
        )
        assertTrue(
            tableSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    table.substring(it.start, it.end) == "b"
            }
        )
        assertTrue(
            tableSpans.any {
                it.kind == PythonSpanKind.String &&
                    table.substring(it.start, it.end) == "\"x\""
            }
        )
    }

    @Test
    fun autoIniExtension() {
        assertEquals(
            SyntaxLanguage.INI,
            resolveSyntaxLanguage("config.ini", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.INI,
            resolveSyntaxLanguage("CONFIG.INI", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.INI,
            resolveSyntaxLanguage("app.properties", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.INI,
            resolveSyntaxLanguage("APP.PROPERTIES", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("config.ini.bak", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.TOML,
            resolveSyntaxLanguage("config.toml", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PYTHON,
            resolveSyntaxLanguage("setup.py", SyntaxLanguage.AUTO)
        )
    }

    @Test
    fun manualIniBeatsExtension() {
        // A .txt read as INI, for a look.
        assertEquals(
            SyntaxLanguage.INI,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.INI)
        )
        // A .ini read as plain text, colors off.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("config.ini", SyntaxLanguage.PLAIN)
        )
        // A .py read as INI.
        assertEquals(
            SyntaxLanguage.INI,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.INI)
        )
    }

    @Test
    fun resolvedLanguageDrivesIniSpans() {
        val text = "[app]\ndebug = true ; c"
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("config.ini", SyntaxLanguage.AUTO)
            ).isNotEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("config.ini", SyntaxLanguage.PLAIN)
            ).isEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("notes.txt", SyntaxLanguage.INI)
            ).isNotEmpty()
        )
    }

    @Test
    fun iniSectionHeaders() {
        val text = "[section]\n[[x]]\n[ a.b ]"
        val spans = highlightIni(text)
        for (header in listOf("[section]", "[[x]]", "[ a.b ]")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == header
                }
            )
        }
        // Trailing text after a header is ignored by the parser:
        // only the header dyes.
        val trailing = "[s] junk"
        val trailingSpans = highlightIni(trailing)
        assertEquals(1, trailingSpans.size)
        assertTrue(
            trailingSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    trailing.substring(it.start, it.end) == "[s]"
            }
        )
        // An array-looking value is not a table header.
        val valueText = "key = [1, 2]"
        val valueSpans = highlightIni(valueText)
        assertTrue(
            valueSpans.none {
                it.kind == PythonSpanKind.Keyword &&
                    valueText.substring(it.start, it.end).startsWith("[")
            }
        )
        // A header without a closing bracket is not a header.
        assertTrue(highlightIni("[abc").isEmpty())
    }

    @Test
    fun iniKeys() {
        val text = "title = \"x\"\nmy key = v\nkey:value\nspaced  = 1"
        val spans = highlightIni(text)
        for (key in listOf("title", "my key", "key", "spaced")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == key
                }
            )
        }
        // A bare line with no delimiter is not a key.
        assertTrue(highlightIni("justwords").isEmpty())
        // An empty key is not a key.
        assertTrue(highlightIni("=v").isEmpty())
    }

    @Test
    fun iniStringsInValues() {
        val text = "path = \"C:/app\"\nname = 'John'\ngreeting = say \"hi\" now"
        val spans = highlightIni(text)
        for (str in listOf("\"C:/app\"", "'John'", "\"hi\"")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.String &&
                        text.substring(it.start, it.end) == str
                }
            )
        }
        // An apostrophe inside a word is not a string.
        val apostrophe = "message = don't panic"
        val apostropheSpans = highlightIni(apostrophe)
        assertTrue(apostropheSpans.none { it.kind == PythonSpanKind.String })
        // Only one single-quoted run dyes: the second pair opens
        // mid-value, where a lone quote is not a string start.
        val twoPairs = "key = 'a' + 'b'"
        val twoPairSpans = highlightIni(twoPairs)
        assertEquals(
            1,
            twoPairSpans.count { it.kind == PythonSpanKind.String }
        )
        assertTrue(
            twoPairSpans.any {
                it.kind == PythonSpanKind.String &&
                    twoPairs.substring(it.start, it.end) == "'a'"
            }
        )
        // An unclosed quote runs to the end of its line.
        val unclosed = "path = \"abc"
        val unclosedSpans = highlightIni(unclosed)
        assertTrue(
            unclosedSpans.any {
                it.kind == PythonSpanKind.String &&
                    unclosed.substring(it.start, it.end) == "\"abc"
            }
        )
    }

    @Test
    fun iniComments() {
        val text = "; c1\n# c2\n! c3"
        val spans = highlightIni(text)
        assertEquals(3, spans.count { it.kind == PythonSpanKind.Comment })
        // An indented comment is still a comment.
        val indented = "   ; indented"
        val indentedSpans = highlightIni(indented)
        assertTrue(
            indentedSpans.any {
                it.kind == PythonSpanKind.Comment &&
                    indented.substring(it.start, it.end) == "; indented"
            }
        )
        // Inline ';' and '#' after a value are part of the value,
        // not comments: the default configparser has no inline
        // comments.
        val inlineSemi = "k = v ; trailing"
        assertTrue(
            highlightIni(inlineSemi).none {
                it.kind == PythonSpanKind.Comment
            }
        )
        val inlineHash = "k = v # trailing"
        assertTrue(
            highlightIni(inlineHash).none {
                it.kind == PythonSpanKind.Comment
            }
        )
        // A '#' inside a quoted value is not a comment either.
        val inString = "k = \"a#b\""
        assertTrue(
            highlightIni(inString).none {
                it.kind == PythonSpanKind.Comment
            }
        )
    }

    @Test
    fun iniBooleans() {
        // Whole-value true / false dye Keyword, any case:
        // configparser getboolean is case-insensitive.
        for (word in listOf("true", "True", "TRUE", "false", "False")) {
            val text = "enabled = $word"
            val spans = highlightIni(text)
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        // A bare true mid-sentence is not a boolean.
        val midSentence = "description = this is true"
        assertTrue(
            highlightIni(midSentence).none {
                it.kind == PythonSpanKind.Keyword &&
                    midSentence.substring(it.start, it.end) == "true"
            }
        )
        // A value with a trailing inline comment is not
        // whole-value true: the comment is part of the value.
        val withComment = "key = true ; comment"
        assertTrue(
            highlightIni(withComment).none {
                it.kind == PythonSpanKind.Keyword &&
                    withComment.substring(it.start, it.end) == "true"
            }
        )
        // yes is a configparser boolean too, but this version
        // only dyes true / false.
        val yes = "answer = yes"
        assertTrue(
            highlightIni(yes).none {
                it.kind == PythonSpanKind.Keyword &&
                    yes.substring(it.start, it.end) == "yes"
            }
        )
        // Numbers stay plain.
        val number = "n = 42"
        assertTrue(
            highlightIni(number).none {
                number.substring(it.start, it.end) == "42"
            }
        )
    }

    @Test
    fun iniContinuations() {
        // A deeper-indented line is a continuation of the value,
        // not a new key.
        val cont = "k = first\n  second"
        assertTrue(
            highlightIni(cont).none {
                it.kind == PythonSpanKind.Keyword &&
                    cont.substring(it.start, it.end) == "second"
            }
        )
        // Even when the continuation line carries '='.
        val contEquals = "k = first\n  c2 = x"
        assertTrue(
            highlightIni(contEquals).none {
                it.kind == PythonSpanKind.Keyword &&
                    contEquals.substring(it.start, it.end) == "c2"
            }
        )
        // A string inside a continuation line still dyes green.
        val contString = "k = first\n  \"quoted\""
        assertTrue(
            highlightIni(contString).any {
                it.kind == PythonSpanKind.String &&
                    contString.substring(it.start, it.end) == "\"quoted\""
            }
        )
        // A line at the same indent as the option is a new key.
        val sameIndent = "  k = first\n  other = x"
        assertTrue(
            highlightIni(sameIndent).any {
                it.kind == PythonSpanKind.Keyword &&
                    sameIndent.substring(it.start, it.end) == "other"
            }
        )
        // Right after a section header there is no current
        // option, so an indented line is a new key.
        val afterHeader = "[s]\n  k = 1"
        assertTrue(
            highlightIni(afterHeader).any {
                it.kind == PythonSpanKind.Keyword &&
                    afterHeader.substring(it.start, it.end) == "k"
            }
        )
        // An indented header-looking line after an option is
        // swallowed as a continuation, not a new section.
        val swallowed = "k = first\n  [t]"
        assertTrue(
            highlightIni(swallowed).none {
                it.kind == PythonSpanKind.Keyword &&
                    swallowed.substring(it.start, it.end) == "[t]"
            }
        )
    }

    @Test
    fun iniBooleanWithContinuation() {
        // true followed by a continuation is a multiline value,
        // not a boolean.
        val cont = "enabled = true\n  cont"
        assertTrue(
            highlightIni(cont).none {
                it.kind == PythonSpanKind.Keyword &&
                    cont.substring(it.start, it.end) == "true"
            }
        )
        // A blank line does not break the continuation.
        val blankCont = "enabled = true\n\n  cont"
        assertTrue(
            highlightIni(blankCont).none {
                it.kind == PythonSpanKind.Keyword &&
                    blankCont.substring(it.start, it.end) == "true"
            }
        )
        // A comment line does not break it either, but a plain
        // next option does: the value stays just true.
        val plainNext = "enabled = true\n; cmt\nj = 2"
        assertTrue(
            highlightIni(plainNext).any {
                it.kind == PythonSpanKind.Keyword &&
                    plainNext.substring(it.start, it.end) == "true"
            }
        )
    }

    @Test
    fun markdownResolvesByExtension() {
        for (name in listOf("README.md", "README.MD", "doc.markdown", "DOC.MARKDOWN")) {
            assertEquals(
                SyntaxLanguage.MARKDOWN,
                resolveSyntaxLanguage(name, SyntaxLanguage.AUTO)
            )
        }
        // Only the suffix counts: a backup stays plain.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("README.md.bak", SyntaxLanguage.AUTO)
        )
        // The older languages still resolve.
        assertEquals(
            SyntaxLanguage.INI,
            resolveSyntaxLanguage("config.ini", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PYTHON,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.AUTO)
        )
    }

    @Test
    fun manualMarkdownBeatsExtension() {
        // A .txt read as Markdown, for a look.
        assertEquals(
            SyntaxLanguage.MARKDOWN,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.MARKDOWN)
        )
        // A .md read as plain text, colors off.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("README.md", SyntaxLanguage.PLAIN)
        )
        // A .py read as Markdown.
        assertEquals(
            SyntaxLanguage.MARKDOWN,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.MARKDOWN)
        )
    }

    @Test
    fun resolvedLanguageDrivesMarkdownSpans() {
        val text = "# 标题\n> 引用"
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("README.md", SyntaxLanguage.AUTO)
            ).isNotEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("README.md", SyntaxLanguage.PLAIN)
            ).isEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("notes.txt", SyntaxLanguage.MARKDOWN)
            ).isNotEmpty()
        )
    }

    @Test
    fun markdownHeadings() {
        val text = "# 标题\n## 标题 ##"
        val spans = highlightMarkdown(text)
        for (heading in listOf("# 标题", "## 标题 ##")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == heading
                }
            )
        }
        // A '#' with no space after it is a plain paragraph.
        assertTrue(highlightMarkdown("#标题").isEmpty())
        // Seven '#' is not a heading either.
        assertTrue(highlightMarkdown("####### x").isEmpty())
        // Four spaces of indent is an indented code block.
        assertTrue(highlightMarkdown("    # 标题").isEmpty())
        // A lone '#' is an empty heading.
        val lone = highlightMarkdown("#")
        assertEquals(1, lone.size)
        assertEquals(PythonSpanKind.Keyword, lone[0].kind)
        // A heading line dyes whole: the link inside it is
        // not tokenized a second time.
        val linkInHeading = "# [链]" + '(' + "u" + ')'
        val headingSpans = highlightMarkdown(linkInHeading)
        assertEquals(1, headingSpans.size)
        assertEquals(PythonSpanKind.Keyword, headingSpans[0].kind)
    }

    @Test
    fun markdownBlockQuotes() {
        for (quote in listOf("> 引用", ">引用", ">> 嵌套")) {
            val spans = highlightMarkdown(quote)
            assertEquals(1, spans.size)
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Comment &&
                        quote.substring(it.start, it.end) == quote
                }
            )
        }
        // A lazy continuation line has no '>' of its own, so
        // it stays plain.
        val lazy = "> a\nb"
        val lazySpans = highlightMarkdown(lazy)
        assertEquals(1, lazySpans.size)
        assertTrue(
            lazySpans.any {
                it.kind == PythonSpanKind.Comment &&
                    lazy.substring(it.start, it.end) == "> a"
            }
        )
        // A heading inside a quote dyes gray as a quote line,
        // not teal as a heading.
        val headingInQuote = "> # 标题"
        val quoteSpans = highlightMarkdown(headingInQuote)
        assertEquals(1, quoteSpans.size)
        assertEquals(PythonSpanKind.Comment, quoteSpans[0].kind)
    }

    @Test
    fun markdownFencedCode() {
        val text = "```python\nx = 1\n```"
        val spans = highlightMarkdown(text)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "```python"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "x = 1"
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "```"
            }
        )
        // A heading inside a fence is code, not a heading.
        val headingInFence = "```\n# 标题\n```"
        val fenceSpans = highlightMarkdown(headingInFence)
        assertTrue(fenceSpans.none { it.kind == PythonSpanKind.Keyword })
        assertTrue(
            fenceSpans.any {
                it.kind == PythonSpanKind.String &&
                    headingInFence.substring(it.start, it.end) == "# 标题"
            }
        )
        // Tilde fences work the same way.
        val tilde = "~~~js\nx\n~~~"
        val tildeSpans = highlightMarkdown(tilde)
        assertTrue(
            tildeSpans.any {
                it.kind == PythonSpanKind.String &&
                    tilde.substring(it.start, it.end) == "x"
            }
        )
        // An unclosed fence runs to the end of the file.
        val unclosed = "```\nx\ny"
        val unclosedSpans = highlightMarkdown(unclosed)
        assertTrue(
            unclosedSpans.any {
                it.kind == PythonSpanKind.String &&
                    unclosed.substring(it.start, it.end) == "y"
            }
        )
        // A backtick fence whose info string holds a backtick
        // is not a fence at all — but the double-backtick code
        // span inside it still dyes.
        val backtickInfo = "``` ``x``\ncode\n```"
        val infoSpans = highlightMarkdown(backtickInfo)
        assertTrue(
            infoSpans.none {
                it.kind == PythonSpanKind.Comment &&
                    backtickInfo.substring(it.start, it.end).startsWith("``` ")
            }
        )
        assertTrue(
            infoSpans.any {
                it.kind == PythonSpanKind.String &&
                    backtickInfo.substring(it.start, it.end) == "``x``"
            }
        )
        // A closing fence with an info string does not close.
        val closeInfo = "```\nx\n``` js"
        val closeInfoSpans = highlightMarkdown(closeInfo)
        assertTrue(
            closeInfoSpans.any {
                it.kind == PythonSpanKind.String &&
                    closeInfo.substring(it.start, it.end) == "``` js"
            }
        )
        // A four-backtick fence only closes on four or more.
        val four = "````\n```\n````"
        val fourSpans = highlightMarkdown(four)
        assertTrue(
            fourSpans.any {
                it.kind == PythonSpanKind.String &&
                    four.substring(it.start, it.end) == "```"
            }
        )
    }

    @Test
    fun markdownInlineCode() {
        val text = "a `code` b"
        val spans = highlightMarkdown(text)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "`code`"
            }
        )
        // Double backticks can hold a single one inside.
        val double = "``a ` b``"
        val doubleSpans = highlightMarkdown(double)
        assertEquals(1, doubleSpans.size)
        assertEquals(PythonSpanKind.String, doubleSpans[0].kind)
        // An unclosed backtick is plain text.
        assertTrue(highlightMarkdown("`code").isEmpty())
        // Two backticks alone are plain text too.
        assertTrue(highlightMarkdown("``").isEmpty())
    }

    @Test
    fun markdownLinks() {
        val link = "[t]" + '(' + "u" + ')'
        val linkSpans = highlightMarkdown(link)
        assertTrue(
            linkSpans.any {
                it.kind == PythonSpanKind.String &&
                    link.substring(it.start, it.end) == "[t]"
            }
        )
        assertTrue(
            linkSpans.any {
                it.kind == PythonSpanKind.Comment &&
                    link.substring(it.start, it.end) == '(' + "u" + ')'
            }
        )
        // An angle destination may hold a space.
        val angle = "[t]" + '(' + "<a b>" + ')'
        assertTrue(
            highlightMarkdown(angle).any {
                it.kind == PythonSpanKind.Comment &&
                    angle.substring(it.start, it.end) == '(' + "<a b>" + ')'
            }
        )
        // A title after the destination is part of the gray span.
        val titled = "[t]" + '(' + "u \"T\"" + ')'
        assertTrue(
            highlightMarkdown(titled).any {
                it.kind == PythonSpanKind.Comment &&
                    titled.substring(it.start, it.end) == '(' + "u \"T\"" + ')'
            }
        )
        // One level of balanced parens inside the destination.
        val balanced = "[t]" + '(' + "a(b)c" + ')'
        assertTrue(
            highlightMarkdown(balanced).any {
                it.kind == PythonSpanKind.Comment &&
                    balanced.substring(it.start, it.end) == '(' + "a(b)c" + ')'
            }
        )
        // No closing paren, no link.
        assertTrue(highlightMarkdown("[t]" + '(' + "u").isEmpty())
        // A space between the brackets and the paren, no link.
        assertTrue(highlightMarkdown("[t] " + '(' + "u" + ')').isEmpty())
        // A reference link dyes both bracket groups green.
        val ref = "[t][ref]"
        val refSpans = highlightMarkdown(ref)
        assertEquals(2, refSpans.count { it.kind == PythonSpanKind.String })
        // A collapsed reference link dyes both groups too.
        val collapsed = "[t][]"
        assertEquals(
            2,
            highlightMarkdown(collapsed).count { it.kind == PythonSpanKind.String }
        )
        // A definition line dyes the label green, the rest gray.
        val def = "[ref]: /url"
        val defSpans = highlightMarkdown(def)
        assertTrue(
            defSpans.any {
                it.kind == PythonSpanKind.String &&
                    def.substring(it.start, it.end) == "[ref]:"
            }
        )
        assertTrue(
            defSpans.any {
                it.kind == PythonSpanKind.Comment &&
                    def.substring(it.start, it.end) == "/url"
            }
        )
        // A blank label is not a definition.
        assertTrue(highlightMarkdown("[ ]: /u").isEmpty())
        // A lone '[text]' is a shortcut reference — this
        // version does not dye it.
        assertTrue(highlightMarkdown("[ref]").isEmpty())
        // An image dyes like a link; the '!' itself stays plain.
        val image = "![alt]" + '(' + "src.png" + ')'
        val imageSpans = highlightMarkdown(image)
        assertEquals(2, imageSpans.size)
        assertTrue(
            imageSpans.any {
                it.kind == PythonSpanKind.String &&
                    image.substring(it.start, it.end) == "[alt]"
            }
        )
        assertTrue(
            imageSpans.any {
                it.kind == PythonSpanKind.Comment &&
                    image.substring(it.start, it.end) == '(' + "src.png" + ')'
            }
        )
        // Autolinks dye green whole.
        val web = "<https://example.com>"
        val webSpans = highlightMarkdown(web)
        assertEquals(1, webSpans.size)
        assertEquals(PythonSpanKind.String, webSpans[0].kind)
        val mail = "<a@b.com>"
        assertEquals(1, highlightMarkdown(mail).size)
        // A plain tag is not an autolink.
        assertTrue(highlightMarkdown("<b>c</b>").isEmpty())
    }

    @Test
    fun markdownEmphasis() {
        for (emph in listOf("**粗体**", "__粗体__", "*斜体*", "_斜体_")) {
            val spans = highlightMarkdown(emph)
            assertEquals(1, spans.size)
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        emph.substring(it.start, it.end) == emph
                }
            )
        }
        // An underscore inside a word never opens emphasis.
        assertTrue(highlightMarkdown("foo_bar_baz").isEmpty())
        // A star inside a word does open it.
        val starWord = highlightMarkdown("a*b*c")
        assertEquals(1, starWord.size)
        assertEquals(PythonSpanKind.Keyword, starWord[0].kind)
        // A space right after the opener is not emphasis.
        // (A bare '* 斜体 *' line is a list item, not
        // emphasis — the marker dyes, so it is tested under
        // lists, not here.)
        assertTrue(highlightMarkdown("a * 斜体 * b").isEmpty())
        // Stars around spaces are not emphasis either.
        assertTrue(highlightMarkdown("a * b * c").isEmpty())
        // An unclosed opener is plain text.
        assertTrue(highlightMarkdown("**粗体").isEmpty())
        // Three stars dye up to the second pair; the tail
        // star stays plain.
        val triple = "***x***"
        val tripleSpans = highlightMarkdown(triple)
        assertTrue(
            tripleSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    triple.substring(it.start, it.end) == "***x**"
            }
        )
        assertTrue(
            tripleSpans.none {
                it.start <= 6 && 6 < it.end
            }
        )
        // Nested emphasis dyes as one outer span.
        val nested = "*a **b** c*"
        val nestedSpans = highlightMarkdown(nested)
        assertEquals(1, nestedSpans.size)
        assertEquals(PythonSpanKind.Keyword, nestedSpans[0].kind)
        assertEquals(0, nestedSpans[0].start)
        assertEquals(nested.length, nestedSpans[0].end)
        // An underscore closes on the last one when the
        // earlier ones sit inside a word.
        val under = "_a_b_c_"
        val underSpans = highlightMarkdown(under)
        assertEquals(1, underSpans.size)
        assertEquals(PythonSpanKind.Keyword, underSpans[0].kind)
    }

    @Test
    fun markdownLists() {
        for (marker in listOf("-", "*", "+", "1.", "1)", "2024.")) {
            val text = "$marker item"
            val spans = highlightMarkdown(text)
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == marker
                }
            )
        }
        // No space after the marker, no list.
        assertTrue(highlightMarkdown("*item").isEmpty())
        // Four spaces of indent is a code block, not a list.
        assertTrue(highlightMarkdown("    - item").isEmpty())
        // Bold inside a list item still dyes.
        val boldItem = "- **粗**"
        val itemSpans = highlightMarkdown(boldItem)
        assertEquals(2, itemSpans.count { it.kind == PythonSpanKind.Keyword })
    }

    @Test
    fun markdownBreaksAndSetext() {
        for (br in listOf("---", "***", "___", "* * *", "===")) {
            val spans = highlightMarkdown(br)
            assertEquals(1, spans.size)
            assertEquals(PythonSpanKind.Keyword, spans[0].kind)
        }
        // Spaces between '=' are not a setext underline.
        assertTrue(highlightMarkdown("= = =").isEmpty())
        // One or two dashes are not a break either.
        assertTrue(highlightMarkdown("--").isEmpty())
        // A '---' under a paragraph is a setext underline: the
        // line itself dyes, the text above it stays plain.
        val setext = "foo\n---"
        val setextSpans = highlightMarkdown(setext)
        assertEquals(1, setextSpans.size)
        assertTrue(
            setextSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    setext.substring(it.start, it.end) == "---"
            }
        )
        // '- - -' is a break, not a list: one whole-line span.
        val spaced = "- - -"
        val spacedSpans = highlightMarkdown(spaced)
        assertEquals(1, spacedSpans.size)
        assertEquals(0, spacedSpans[0].start)
        assertEquals(spaced.length, spacedSpans[0].end)
    }

    @Test
    fun markdownHtmlComments() {
        val comment = "<!-- 注释 -->"
        val spans = highlightMarkdown(comment)
        assertEquals(1, spans.size)
        assertEquals(PythonSpanKind.Comment, spans[0].kind)
        // A comment may run across lines.
        val multi = "<!-- a\nb -->"
        val multiSpans = highlightMarkdown(multi)
        assertEquals(2, multiSpans.count { it.kind == PythonSpanKind.Comment })
        // An unclosed comment runs to the end of the file.
        val unclosed = "<!-- x\ny"
        val unclosedSpans = highlightMarkdown(unclosed)
        assertEquals(2, unclosedSpans.count { it.kind == PythonSpanKind.Comment })
        // A plain tag is not a comment.
        assertTrue(highlightMarkdown("<b>c</b>").isEmpty())
    }

    @Test
    fun markdownEscapes() {
        // An escaped star never opens emphasis.
        assertTrue(highlightMarkdown("\\*not italic\\*").isEmpty())
        // An escaped '#' never opens a heading.
        assertTrue(highlightMarkdown("\\# not heading").isEmpty())
        // An escaped '[' never opens a link.
        val escaped = "\\[t]" + '(' + "u" + ')'
        assertTrue(highlightMarkdown(escaped).isEmpty())
    }

    @Test
    fun markdownTablesAndNumbersPlain() {
        // CommonMark has no table syntax: pipes are plain text.
        assertTrue(highlightMarkdown("| a | b |").isEmpty())
        // Numbers stay plain, like every other language.
        assertTrue(highlightMarkdown("port = 42").isEmpty())
    }

    @Test
    fun diffResolvesByExtension() {
        for (name in listOf("fix.diff", "FIX.DIFF", "fix.patch", "FIX.PATCH")) {
            assertEquals(
                SyntaxLanguage.DIFF,
                resolveSyntaxLanguage(name, SyntaxLanguage.AUTO)
            )
        }
        // Only the suffix counts: a backup stays plain.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("fix.diff.bak", SyntaxLanguage.AUTO)
        )
        // The older languages still resolve.
        assertEquals(
            SyntaxLanguage.MARKDOWN,
            resolveSyntaxLanguage("README.md", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PYTHON,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.AUTO)
        )
    }

    @Test
    fun manualDiffBeatsExtension() {
        // A .txt read as Diff, for a look.
        assertEquals(
            SyntaxLanguage.DIFF,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.DIFF)
        )
        // A .diff read as plain text, colors off.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("fix.diff", SyntaxLanguage.PLAIN)
        )
        // A .py read as Diff.
        assertEquals(
            SyntaxLanguage.DIFF,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.DIFF)
        )
    }

    @Test
    fun resolvedLanguageDrivesDiffSpans() {
        val text = "diff --git a/x b/y\n--- a/x\n+++ b/y"
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("fix.diff", SyntaxLanguage.AUTO)
            ).isNotEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("fix.diff", SyntaxLanguage.PLAIN)
            ).isEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("notes.txt", SyntaxLanguage.DIFF)
            ).isNotEmpty()
        )
    }

    @Test
    fun diffFileHeaders() {
        for (header in listOf(
            "diff --git a/x b/y",
            "diff --cc x",
            "--- a/x",
            "+++ b/y",
            "--- /dev/null",
            "+++ /dev/null",
            "--- /tmp/f1.txt\t2026-12-09 03:06:00 +0000",
            "+++ /tmp/f2.txt\t2026-12-09 03:06:00 +0000"
        )) {
            val spans = highlightDiff(header)
            assertEquals(1, spans.size)
            assertEquals(PythonSpanKind.Keyword, spans[0].kind)
            assertEquals(0, spans[0].start)
            assertEquals(header.length, spans[0].end)
        }
    }

    @Test
    fun diffHunkHeaders() {
        for (header in listOf(
            "@@ -1,3 +1,4 @@",
            "@@ -1 +0,0 @@",
            "@@ -9,3 +9,4 @@ new line",
            "@@@ -1,2 -1,2 +1,3 @@@"
        )) {
            val spans = highlightDiff(header)
            assertEquals(1, spans.size)
            assertEquals(PythonSpanKind.Keyword, spans[0].kind)
            assertEquals(0, spans[0].start)
            assertEquals(header.length, spans[0].end)
        }
    }

    @Test
    fun diffAddedAndRemovedLines() {
        // Added and removed lines only dye inside a hunk, so the
        // sample carries a hunk header first.
        val text = "@@ -1,3 +1,4 @@\n+hello\n+\n-old\n-"
        val spans = highlightDiff(text)
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "+hello"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "+"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Removed &&
                text.substring(it.start, it.end) == "-old"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Removed &&
                text.substring(it.start, it.end) == "-"
        })
    }

    @Test
    fun diffContextAndEmptyLinesPlain() {
        assertTrue(highlightDiff(" context").isEmpty())
        assertTrue(highlightDiff("").isEmpty())
        assertTrue(highlightDiff("\n").isEmpty())
        // A hunk of only context lines dyes nothing but the header.
        assertTrue(highlightDiff("@@ -1,2 +1,2 @@\n a\n b").all {
            it.kind == PythonSpanKind.Keyword
        })
    }

    @Test
    fun diffMetaLines() {
        for (line in listOf(
            "index abc1234..def5678 100644",
            "index 0000000..975fbec",
            "new file mode 100644",
            "deleted file mode 100644",
            "old mode 100644",
            "new mode 100755",
            "similarity index 100%",
            "dissimilarity index 42%",
            "rename from old.txt",
            "rename to new.txt",
            "copy from old.txt",
            "copy to new.txt",
            "Binary files a/x and b/y differ",
            "GIT binary patch",
            "literal 3",
            "delta 3",
            "Index: old.txt"
        )) {
            val spans = highlightDiff(line)
            assertEquals(1, spans.size)
            assertEquals(PythonSpanKind.Comment, spans[0].kind)
            assertEquals(0, spans[0].start)
            assertEquals(line.length, spans[0].end)
        }
    }

    @Test
    fun diffNoNewlineMarker() {
        val marker = "\\ No newline at end of file"
        // Inside a hunk, after a removed line.
        val inHunk = "@@ -1 +1 @@\n-x\n" + marker
        val spans = highlightDiff(inHunk)
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Comment &&
                inHunk.substring(it.start, it.end) == marker
        })
        // On its own it dyes gray too.
        val alone = highlightDiff(marker)
        assertEquals(1, alone.size)
        assertEquals(PythonSpanKind.Comment, alone[0].kind)
    }

    @Test
    fun diffHunkStateDisambiguates() {
        // The real git output that forces the state machine:
        // content lines that look exactly like file headers.
        val text = "diff --git a/x b/y\n" +
            "index abc..def 100644\n" +
            "--- a/x\n" +
            "+++ b/y\n" +
            "@@ -1,3 +1,4 @@\n" +
            " context\n" +
            "-old\n" +
            "+new\n" +
            "--- x\n" +
            "+++ y\n" +
            "---- dashes\n" +
            "++++ pluses\n" +
            "+@@ at\n" +
            "-@@ at\n" +
            "+diff --git a/p b/q\n" +
            "diff --git a/z b/z\n" +
            "--- a/z\n" +
            "+++ b/z\n" +
            "@@ -1 +1 @@\n" +
            "-a\n" +
            "+b"
        val spans = highlightDiff(text)
        fun kindOf(line: String): PythonSpanKind? {
            return spans.firstOrNull {
                text.substring(it.start, it.end) == line
            }?.kind
        }
        // File headers before the first hunk: teal.
        assertEquals(PythonSpanKind.Keyword, kindOf("diff --git a/x b/y"))
        assertEquals(PythonSpanKind.Keyword, kindOf("--- a/x"))
        assertEquals(PythonSpanKind.Keyword, kindOf("+++ b/y"))
        assertEquals(PythonSpanKind.Keyword, kindOf("@@ -1,3 +1,4 @@"))
        // Metadata gray.
        assertEquals(PythonSpanKind.Comment, kindOf("index abc..def 100644"))
        // Context stays plain.
        assertEquals(null, kindOf(" context"))
        // Inside the hunk, '--- x' is a removed line, not a header.
        assertEquals(PythonSpanKind.Removed, kindOf("--- x"))
        assertEquals(PythonSpanKind.String, kindOf("+++ y"))
        assertEquals(PythonSpanKind.Removed, kindOf("---- dashes"))
        assertEquals(PythonSpanKind.String, kindOf("++++ pluses"))
        assertEquals(PythonSpanKind.String, kindOf("+@@ at"))
        assertEquals(PythonSpanKind.Removed, kindOf("-@@ at"))
        // An added line that looks like a file header stays green.
        assertEquals(PythonSpanKind.String, kindOf("+diff --git a/p b/q"))
        // The next real header drops back outside the hunk...
        assertEquals(PythonSpanKind.Keyword, kindOf("diff --git a/z b/z"))
        // ...so '--- a/z' is a header again.
        assertEquals(PythonSpanKind.Keyword, kindOf("--- a/z"))
        assertEquals(PythonSpanKind.Keyword, kindOf("+++ b/z"))
        assertEquals(PythonSpanKind.Keyword, kindOf("@@ -1 +1 @@"))
        assertEquals(PythonSpanKind.Removed, kindOf("-a"))
        assertEquals(PythonSpanKind.String, kindOf("+b"))
    }

    @Test
    fun diffRenameOnly() {
        // A pure rename has no hunks at all: only a file header
        // and metadata lines.
        val text = "diff --git a/moved.txt b/renamed2.txt\n" +
            "similarity index 100%\n" +
            "rename from moved.txt\n" +
            "rename to renamed2.txt"
        val spans = highlightDiff(text)
        assertTrue(spans.none { it.kind == PythonSpanKind.String })
        assertTrue(spans.none { it.kind == PythonSpanKind.Removed })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "diff --git a/moved.txt b/renamed2.txt"
        })
        assertEquals(3, spans.count { it.kind == PythonSpanKind.Comment })
    }

    @Test
    fun diffBinaryPatchDataPlain() {
        val text = "diff --git a/bin.dat b/bin.dat\n" +
            "index 0000000..a0bd3ce\n" +
            "Binary files /dev/null and b/bin.dat differ"
        val spans = highlightDiff(text)
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Comment &&
                text.substring(it.start, it.end) == "Binary files /dev/null and b/bin.dat differ"
        })
        // The base85 data lines after GIT binary patch stay plain.
        val patch = "GIT binary patch\nliteral 3\nabc\n"
        val patchSpans = highlightDiff(patch)
        assertEquals(2, patchSpans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(patchSpans.none {
            patch.substring(it.start, it.end) == "abc"
        })
    }

    @Test
    fun diffCombinedBodyMarkers() {
        // Combined diff bodies fall through to the ordinary
        // added / removed rules: close, not exact.
        val text = "@@@ -1,2 -1,2 +1,3 @@@\n++ added\n-- removed\n  context"
        val spans = highlightDiff(text)
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "++ added"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Removed &&
                text.substring(it.start, it.end) == "-- removed"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "  context"
        })
    }

    @Test
    fun sqlAutoResolve() {
        assertEquals(
            SyntaxLanguage.SQL,
            resolveSyntaxLanguage("query.sql", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.SQL,
            resolveSyntaxLanguage("QUERY.SQL", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("query.sql.bak", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.DIFF,
            resolveSyntaxLanguage("fix.diff", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PYTHON,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.SQL,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.SQL)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("query.sql", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            SyntaxLanguage.SQL,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.SQL)
        )
        val text = "SELECT name FROM users"
        assertTrue(spansForLanguage(text, SyntaxLanguage.SQL).isNotEmpty())
        assertTrue(spansForLanguage(text, SyntaxLanguage.PLAIN).isEmpty())
    }

    @Test
    fun sqlKeywords() {
        val text = "SELECT id, name FROM users WHERE age >= 18 " +
            "ORDER BY age DESC LIMIT 10"
        val spans = highlightSql(text)
        fun kindOf(word: String): PythonSpanKind? {
            return spans.firstOrNull {
                text.substring(it.start, it.end) == word
            }?.kind
        }
        assertEquals(PythonSpanKind.Keyword, kindOf("SELECT"))
        assertEquals(PythonSpanKind.Keyword, kindOf("FROM"))
        assertEquals(PythonSpanKind.Keyword, kindOf("WHERE"))
        assertEquals(PythonSpanKind.Keyword, kindOf("ORDER"))
        assertEquals(PythonSpanKind.Keyword, kindOf("BY"))
        assertEquals(PythonSpanKind.Keyword, kindOf("DESC"))
        assertEquals(PythonSpanKind.Keyword, kindOf("LIMIT"))
        // Keywords are case-insensitive.
        val lower = "select id from users where age > 1"
        val lowerSpans = highlightSql(lower)
        assertEquals(3, lowerSpans.count { it.kind == PythonSpanKind.Keyword })
        // JOIN / GROUP BY / HAVING.
        val join = "SELECT u.name FROM users u LEFT JOIN orders o " +
            "ON o.user_id = u.id GROUP BY u.name HAVING COUNT" +
            '(' + '*' + ')' + " > 1"
        val joinSpans = highlightSql(join)
        assertTrue(joinSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                join.substring(it.start, it.end) == "LEFT"
        })
        assertTrue(joinSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                join.substring(it.start, it.end) == "JOIN"
        })
        assertTrue(joinSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                join.substring(it.start, it.end) == "GROUP"
        })
        assertTrue(joinSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                join.substring(it.start, it.end) == "HAVING"
        })
    }

    @Test
    fun sqlDmlAndDdl() {
        val text = "INSERT INTO users " + '(' + "id, name" + ')' +
            " VALUES " + '(' + "1, 'x'" + ')' + ";\n" +
            "UPDATE users SET age = 22 WHERE id = 1;\n" +
            "DELETE FROM users WHERE id = 2;\n" +
            "CREATE TABLE orders " + '(' + "id INTEGER PRIMARY KEY, " +
            "user_id INTEGER NOT NULL, FOREIGN KEY " +
            '(' + "user_id" + ')' + " REFERENCES users " +
            '(' + "id" + ')' + ", total REAL DEFAULT 0.0" + ')' + ";\n" +
            "DROP TABLE IF EXISTS temp;\n" +
            "ALTER TABLE users ADD COLUMN email TEXT UNIQUE;"
        val spans = highlightSql(text)
        fun kindOf(word: String): PythonSpanKind? {
            return spans.firstOrNull {
                text.substring(it.start, it.end) == word
            }?.kind
        }
        assertEquals(PythonSpanKind.Keyword, kindOf("INSERT"))
        assertEquals(PythonSpanKind.Keyword, kindOf("INTO"))
        assertEquals(PythonSpanKind.Keyword, kindOf("VALUES"))
        assertEquals(PythonSpanKind.Keyword, kindOf("UPDATE"))
        assertEquals(PythonSpanKind.Keyword, kindOf("SET"))
        assertEquals(PythonSpanKind.Keyword, kindOf("DELETE"))
        assertEquals(PythonSpanKind.Keyword, kindOf("CREATE"))
        assertEquals(PythonSpanKind.Keyword, kindOf("TABLE"))
        assertEquals(PythonSpanKind.Keyword, kindOf("DROP"))
        assertEquals(PythonSpanKind.Keyword, kindOf("ALTER"))
        assertEquals(PythonSpanKind.Keyword, kindOf("ADD"))
        assertEquals(PythonSpanKind.Keyword, kindOf("COLUMN"))
        assertEquals(PythonSpanKind.Keyword, kindOf("PRIMARY"))
        assertEquals(PythonSpanKind.Keyword, kindOf("KEY"))
        assertEquals(PythonSpanKind.Keyword, kindOf("FOREIGN"))
        assertEquals(PythonSpanKind.Keyword, kindOf("REFERENCES"))
        assertEquals(PythonSpanKind.Keyword, kindOf("UNIQUE"))
        assertEquals(PythonSpanKind.Keyword, kindOf("DEFAULT"))
        assertEquals(PythonSpanKind.Keyword, kindOf("IF"))
        assertEquals(PythonSpanKind.Keyword, kindOf("EXISTS"))
    }

    @Test
    fun sqlTypesAndFunctions() {
        val text = "CREATE TABLE t " + '(' + "id INTEGER, name TEXT, " +
            "price REAL, data BLOB" + ')' + ";\n" +
            "SELECT COUNT" + '(' + '*' + ')' + ", SUM" + '(' + "price" + ')' +
            ", COALESCE" + '(' + "name, 'n/a'" + ')' + " FROM t"
        val spans = highlightSql(text)
        fun kindOf(word: String): PythonSpanKind? {
            return spans.firstOrNull {
                text.substring(it.start, it.end) == word
            }?.kind
        }
        assertEquals(PythonSpanKind.Keyword, kindOf("INTEGER"))
        assertEquals(PythonSpanKind.Keyword, kindOf("TEXT"))
        assertEquals(PythonSpanKind.Keyword, kindOf("REAL"))
        assertEquals(PythonSpanKind.Keyword, kindOf("BLOB"))
        assertEquals(PythonSpanKind.Keyword, kindOf("COUNT"))
        assertEquals(PythonSpanKind.Keyword, kindOf("SUM"))
        assertEquals(PythonSpanKind.Keyword, kindOf("COALESCE"))
    }

    @Test
    fun sqlStrings() {
        val text = "SELECT name FROM users WHERE city LIKE 'Beijing%'"
        val spans = highlightSql(text)
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "'Beijing%'"
        })
        // A doubled quote is an escape, not the end of the string.
        val escaped = "SELECT 'it''s' FROM users"
        val escapedSpans = highlightSql(escaped)
        assertEquals(1, escapedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(escapedSpans.any {
            it.kind == PythonSpanKind.String &&
                escaped.substring(it.start, it.end) == "'it''s'"
        })
        // A keyword, a line comment and a block comment inside a
        // string are just string text.
        val inside = "SELECT 'SELECT -- /*' FROM users"
        val insideSpans = highlightSql(inside)
        assertEquals(1, insideSpans.count {
            it.kind == PythonSpanKind.String
        })
        assertEquals(1, insideSpans.count {
            it.kind == PythonSpanKind.Keyword &&
                inside.substring(it.start, it.end) == "SELECT"
        })
        assertTrue(insideSpans.none { it.kind == PythonSpanKind.Comment })
        // An unclosed string runs to the end of the file.
        val unclosed = "SELECT 'oops"
        val unclosedSpans = highlightSql(unclosed)
        assertTrue(unclosedSpans.any {
            it.kind == PythonSpanKind.String &&
                unclosed.substring(it.start, it.end) == "'oops"
        })
    }

    @Test
    fun sqlComments() {
        // A line comment dyes whole gray; a keyword or a quote
        // inside it is not real code.
        val text = "-- SELECT 'x'\nSELECT 1"
        val spans = highlightSql(text)
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Comment &&
                text.substring(it.start, it.end) == "-- SELECT 'x'"
        })
        assertEquals(1, spans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(spans.none { it.kind == PythonSpanKind.String })
        // A block comment may span lines and does not nest: the
        // first close ends it, and the code after it dyes again.
        val block = "/* SELECT\nFROM */ SELECT id FROM t"
        val blockSpans = highlightSql(block)
        assertTrue(blockSpans.any {
            it.kind == PythonSpanKind.Comment &&
                block.substring(it.start, it.end) == "/* SELECT\nFROM */"
        })
        assertEquals(2, blockSpans.count { it.kind == PythonSpanKind.Keyword })
        // An unclosed block comment runs to the end of the file.
        val unclosed = "SELECT 1 /* never closed"
        val unclosedSpans = highlightSql(unclosed)
        assertTrue(unclosedSpans.any {
            it.kind == PythonSpanKind.Comment &&
                unclosed.substring(it.start, it.end) == "/* never closed"
        })
    }

    @Test
    fun sqlQuotedIdentifiersPlain() {
        // Backtick, double-quoted and bracket identifiers are
        // identifiers, not strings — they stay the default color,
        // even when they spell a keyword.
        val text = "SELECT `select`, \"from\", [where] FROM users"
        val spans = highlightSql(text)
        assertEquals(2, spans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(spans.none { it.kind == PythonSpanKind.String })
        assertTrue(spans.none { it.kind == PythonSpanKind.Comment })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "select"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "from"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "where"
        })
    }

    @Test
    fun sqlWholeWordOnly() {
        val text = "SELECT selected, ordering, whereabouts, fromage, " +
            "select1, select_1 FROM t"
        val spans = highlightSql(text)
        assertEquals(2, spans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "selected"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "ordering"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "whereabouts"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "fromage"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "select1"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "select_1"
        })
    }

    @Test
    fun sqlNumbersPlain() {
        val text = "SELECT age FROM users WHERE age = 20 AND score > 1.5"
        val spans = highlightSql(text)
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "20"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "1.5"
        })
    }

    @Test
    fun sqlEmptyAndTrailingKeyword() {
        assertTrue(highlightSql("").isEmpty())
        assertTrue(highlightSql("   ").isEmpty())
        // A keyword at the end of the file, with no trailing
        // space, still dyes.
        val spans = highlightSql("SELECT")
        assertEquals(1, spans.size)
        assertEquals(PythonSpanKind.Keyword, spans[0].kind)
        assertEquals(0, spans[0].start)
        assertEquals(6, spans[0].end)
    }

    @Test
    fun rustResolve() {
        assertEquals(
            SyntaxLanguage.RUST,
            resolveSyntaxLanguage("main.rs", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.RUST,
            resolveSyntaxLanguage("MAIN.RS", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("main.rs.bak", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.SQL,
            resolveSyntaxLanguage("query.sql", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PYTHON,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.RUST,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.RUST)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("main.rs", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            SyntaxLanguage.RUST,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.RUST)
        )
        val text = "fn main" + '(' + ')' + " { let x = 1; }"
        assertTrue(spansForLanguage(text, SyntaxLanguage.RUST).isNotEmpty())
        assertTrue(spansForLanguage(text, SyntaxLanguage.PLAIN).isEmpty())
    }

    @Test
    fun rustKeywords() {
        val text = "pub fn new" + '(' + "name: &str" + ')' +
            " -> Self { let mut x = 0; match x { _ => return } }"
        val spans = highlightRust(text)
        fun kindOf(word: String): PythonSpanKind? {
            return spans.firstOrNull {
                text.substring(it.start, it.end) == word
            }?.kind
        }
        assertEquals(PythonSpanKind.Keyword, kindOf("pub"))
        assertEquals(PythonSpanKind.Keyword, kindOf("fn"))
        assertEquals(PythonSpanKind.Keyword, kindOf("Self"))
        assertEquals(PythonSpanKind.Keyword, kindOf("let"))
        assertEquals(PythonSpanKind.Keyword, kindOf("mut"))
        assertEquals(PythonSpanKind.Keyword, kindOf("match"))
        assertEquals(PythonSpanKind.Keyword, kindOf("return"))
        // impl / trait / struct / enum / use / where / async /
        // await / dyn / self / crate / super.
        val more = "use std::collections::HashMap;\n" +
            "impl<'a> Point<'a> { }\n" +
            "trait Greet { fn hello" + '(' + "&self" + ')' + " -> String; }\n" +
            "struct S { x: i32 }\n" +
            "enum E { A }\n" +
            "async fn fetch" + '(' + ')' + " -> i32 { foo" + '(' + ')' + ".await }\n" +
            "fn shout" + '(' + "g: &dyn Greet" + ')' + " -> String { g.hello" + '(' + ')' + " }\n" +
            "fn first<T>" + '(' + "items: &[T]" + ')' + " -> Option<&T> where T: Clone { items.first" + '(' + ')' + " }"
        val moreSpans = highlightRust(more)
        fun moreKindOf(word: String): PythonSpanKind? {
            return moreSpans.firstOrNull {
                more.substring(it.start, it.end) == word
            }?.kind
        }
        assertEquals(PythonSpanKind.Keyword, moreKindOf("use"))
        assertEquals(PythonSpanKind.Keyword, moreKindOf("impl"))
        assertEquals(PythonSpanKind.Keyword, moreKindOf("trait"))
        assertEquals(PythonSpanKind.Keyword, moreKindOf("struct"))
        assertEquals(PythonSpanKind.Keyword, moreKindOf("enum"))
        assertEquals(PythonSpanKind.Keyword, moreKindOf("async"))
        assertEquals(PythonSpanKind.Keyword, moreKindOf("await"))
        assertEquals(PythonSpanKind.Keyword, moreKindOf("dyn"))
        assertEquals(PythonSpanKind.Keyword, moreKindOf("self"))
        assertEquals(PythonSpanKind.Keyword, moreKindOf("where"))
        // Keywords are case-sensitive: a capital first letter
        // is not a keyword.
        assertTrue(highlightRust("Fn Let").isEmpty())
    }

    @Test
    fun rustTypes() {
        val text = "let n: i32 = 0;\n" +
            "let s: String = String::new" + '(' + ')' + ";\n" +
            "let v: Vec<String> = Vec::new" + '(' + ')' + ";\n" +
            "let o: Option<i32> = None;\n" +
            "let r: Result<i32, String> = Ok" + '(' + "1" + ')' + ";"
        val spans = highlightRust(text)
        fun kindOf(word: String): PythonSpanKind? {
            return spans.firstOrNull {
                text.substring(it.start, it.end) == word
            }?.kind
        }
        assertEquals(PythonSpanKind.Keyword, kindOf("i32"))
        assertEquals(PythonSpanKind.Keyword, kindOf("String"))
        assertEquals(PythonSpanKind.Keyword, kindOf("Vec"))
        assertEquals(PythonSpanKind.Keyword, kindOf("Option"))
        assertEquals(PythonSpanKind.Keyword, kindOf("Result"))
    }

    @Test
    fun rustMacros() {
        val text = "println!" + '(' + "\"hi\"" + ')' + ";\n" +
            "let v = vec!" + '[' + "1, 2" + ']' + ";\n" +
            "let s = format!" + '(' + "\"{}\" " + ',' + " 1" + ')' + ";"
        val spans = highlightRust(text)
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "println!"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "vec!"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "format!"
        })
        // != is not a macro, and a lone ! is not a macro either.
        val notMacro = "let ok = a != b;\nlet x = !ok;"
        val notMacroSpans = highlightRust(notMacro)
        assertEquals(2, notMacroSpans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(notMacroSpans.none {
            notMacro.substring(it.start, it.end).endsWith("!")
        })
    }

    @Test
    fun rustAttributes() {
        val text = "#[derive" + '(' + "Debug" + ')' + "]" +
            "\npub struct Point { x: i32 }"
        val spans = highlightRust(text)
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) ==
                "#[derive" + '(' + "Debug" + ')' + "]"
        })
        assertEquals(4, spans.count { it.kind == PythonSpanKind.Keyword })
        // An inner attribute dyes whole too.
        val inner = "#![allow" + '(' + "unused" + ')' + "]" +
            "\nfn main" + '(' + ')' + " { }"
        val innerSpans = highlightRust(inner)
        assertTrue(innerSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                inner.substring(it.start, it.end) ==
                "#![allow" + '(' + "unused" + ')' + "]"
        })
    }

    @Test
    fun rustLifetimesAndChars() {
        // A lifetime dyes Keyword; a char literal dyes String.
        val text = "fn get<'a>" + '(' + "x: &'a str" + ')' +
            " -> &'a str { x }"
        val spans = highlightRust(text)
        assertEquals(3, spans.count {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "'a"
        })
        assertEquals(6, spans.count { it.kind == PythonSpanKind.Keyword })
        val chars = "let c = 'x';\nlet e = '\\n';\nlet u = '\\u{1F600}';"
        val charSpans = highlightRust(chars)
        assertEquals(3, charSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(charSpans.any {
            it.kind == PythonSpanKind.String &&
                chars.substring(it.start, it.end) == "'x'"
        })
        assertTrue(charSpans.any {
            it.kind == PythonSpanKind.String &&
                chars.substring(it.start, it.end) == "'\\n'"
        })
        assertTrue(charSpans.any {
            it.kind == PythonSpanKind.String &&
                chars.substring(it.start, it.end) == "'\\u{1F600}'"
        })
    }

    @Test
    fun rustStrings() {
        val text = "let s = \"hello\";"
        val spans = highlightRust(text)
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"hello\""
        })
        // An escaped quote does not end the string early.
        val escaped = "let s = \"it\\\"s\";"
        val escapedSpans = highlightRust(escaped)
        assertEquals(1, escapedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(escapedSpans.any {
            it.kind == PythonSpanKind.String &&
                escaped.substring(it.start, it.end) == "\"it\\\"s\""
        })
        // A keyword and a comment opener inside a string are
        // just string text.
        val inside = "let s = \"fn let //\";"
        val insideSpans = highlightRust(inside)
        assertEquals(1, insideSpans.count { it.kind == PythonSpanKind.Keyword })
        assertEquals(1, insideSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(insideSpans.none { it.kind == PythonSpanKind.Comment })
        // A raw string is one span even when it holds quotes.
        val raw = "let r = r#\"say \"hi\"\"#;"
        val rawSpans = highlightRust(raw)
        assertEquals(1, rawSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(rawSpans.any {
            it.kind == PythonSpanKind.String &&
                raw.substring(it.start, it.end) == "r#\"say \"hi\"\"#"
        })
        // A byte string dyes String too.
        val bytes = "let b = b\"bytes\";"
        val byteSpans = highlightRust(bytes)
        assertTrue(byteSpans.any {
            it.kind == PythonSpanKind.String &&
                bytes.substring(it.start, it.end) == "b\"bytes\""
        })
        // An unclosed string runs to the end of the file.
        val unclosed = "let s = \"oops"
        val unclosedSpans = highlightRust(unclosed)
        assertTrue(unclosedSpans.any {
            it.kind == PythonSpanKind.String &&
                unclosed.substring(it.start, it.end) == "\"oops"
        })
    }

    @Test
    fun rustRawIdentifiersPlain() {
        // r#type and r#fn are raw identifiers — the words after
        // r# are names, not keywords.
        val text = "let r#type = 3;\nlet r#fn = 2;"
        val spans = highlightRust(text)
        assertEquals(2, spans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "type"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "fn"
        })
    }

    @Test
    fun rustComments() {
        // A line comment dyes whole gray; a keyword or a quote
        // inside it is not real code.
        val text = "// fn let 'x' \"s\"\nlet a = 1"
        val spans = highlightRust(text)
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Comment &&
                text.substring(it.start, it.end) == "// fn let 'x' \"s\""
        })
        assertEquals(1, spans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(spans.none { it.kind == PythonSpanKind.String })
        // A doc comment is a line comment too.
        val doc = "/// match println!\nlet a = 1"
        val docSpans = highlightRust(doc)
        assertTrue(docSpans.any {
            it.kind == PythonSpanKind.Comment &&
                doc.substring(it.start, it.end) == "/// match println!"
        })
        assertEquals(1, docSpans.count { it.kind == PythonSpanKind.Keyword })
        // A block comment may span lines; the code after it
        // dyes again.
        val block = "/* fn\nlet */ let a = 1"
        val blockSpans = highlightRust(block)
        assertTrue(blockSpans.any {
            it.kind == PythonSpanKind.Comment &&
                block.substring(it.start, it.end) == "/* fn\nlet */"
        })
        assertEquals(1, blockSpans.count { it.kind == PythonSpanKind.Keyword })
        // Block comments nest: the first close only ends the
        // inner level, the whole thing is one gray span.
        val nested = "/* a /* b */ c */ let x = 1"
        val nestedSpans = highlightRust(nested)
        assertTrue(nestedSpans.any {
            it.kind == PythonSpanKind.Comment &&
                nested.substring(it.start, it.end) == "/* a /* b */ c */"
        })
        assertEquals(1, nestedSpans.count { it.kind == PythonSpanKind.Keyword })
        // An unclosed block comment runs to the end of the file.
        val unclosed = "let a = 1 /* never closed"
        val unclosedSpans = highlightRust(unclosed)
        assertTrue(unclosedSpans.any {
            it.kind == PythonSpanKind.Comment &&
                unclosed.substring(it.start, it.end) == "/* never closed"
        })
    }

    @Test
    fun rustWholeWordOnly() {
        val text = "let letter = 1;\nlet mutant = 2;\nlet f = fn1;\n" +
            "let r = reformat;"
        val spans = highlightRust(text)
        assertEquals(4, spans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "letter"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "mutant"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "fn1"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "reformat"
        })
    }

    @Test
    fun rustNumbersPlain() {
        val text = "let a = 42;\nlet b = 1_000;\nlet c = 0xFF;\nlet d = 1.5;"
        val spans = highlightRust(text)
        assertEquals(4, spans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "42"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "1_000"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "0xFF"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "1.5"
        })
    }

    @Test
    fun rustEmptyAndTrailingKeyword() {
        assertTrue(highlightRust("").isEmpty())
        assertTrue(highlightRust("   ").isEmpty())
        // A keyword at the end of the file, with no trailing
        // space, still dyes.
        val spans = highlightRust("fn")
        assertEquals(1, spans.size)
        assertEquals(PythonSpanKind.Keyword, spans[0].kind)
        assertEquals(0, spans[0].start)
        assertEquals(2, spans[0].end)
    }

    @Test
    fun goResolve() {
        assertEquals(
            SyntaxLanguage.GO,
            resolveSyntaxLanguage("main.go", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.GO,
            resolveSyntaxLanguage("MAIN.GO", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("main.go.bak", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.RUST,
            resolveSyntaxLanguage("main.rs", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PYTHON,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.GO,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.GO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("main.go", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            SyntaxLanguage.GO,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.GO)
        )
        val text = "package main\nfunc main" + '(' + ')' + " { var x = 1 }"
        assertTrue(spansForLanguage(text, SyntaxLanguage.GO).isNotEmpty())
        assertTrue(spansForLanguage(text, SyntaxLanguage.PLAIN).isEmpty())
    }

    @Test
    fun goKeywords() {
        val text = "package main\n" +
            "import \"fmt\"\n" +
            "func main" + '(' + ')' + " { var x = 0; const y = 1; " +
            "type T struct { f string }; " +
            "var m map[string]int; " +
            "ch := make" + '(' + "chan int" + ')' + "; defer close" + '(' + "ch" + ')' + "; " +
            "go func" + '(' + ')' + " { }" + '(' + ')' + "; " +
            "for i, v := range m { if v > 0 { return } else { continue } }; " +
            "select { case v := <-ch: _ = v; default: }; " +
            "switch x { case 0: fallthrough; default: }; " +
            "goto end; end: break }"
        val spans = highlightGo(text)
        fun kindOf(word: String): PythonSpanKind? {
            return spans.firstOrNull {
                text.substring(it.start, it.end) == word
            }?.kind
        }
        assertEquals(PythonSpanKind.Keyword, kindOf("package"))
        assertEquals(PythonSpanKind.Keyword, kindOf("import"))
        assertEquals(PythonSpanKind.Keyword, kindOf("func"))
        assertEquals(PythonSpanKind.Keyword, kindOf("var"))
        assertEquals(PythonSpanKind.Keyword, kindOf("const"))
        assertEquals(PythonSpanKind.Keyword, kindOf("type"))
        assertEquals(PythonSpanKind.Keyword, kindOf("struct"))
        assertEquals(PythonSpanKind.Keyword, kindOf("map"))
        assertEquals(PythonSpanKind.Keyword, kindOf("chan"))
        assertEquals(PythonSpanKind.Keyword, kindOf("defer"))
        assertEquals(PythonSpanKind.Keyword, kindOf("go"))
        assertEquals(PythonSpanKind.Keyword, kindOf("for"))
        assertEquals(PythonSpanKind.Keyword, kindOf("range"))
        assertEquals(PythonSpanKind.Keyword, kindOf("if"))
        assertEquals(PythonSpanKind.Keyword, kindOf("else"))
        assertEquals(PythonSpanKind.Keyword, kindOf("return"))
        assertEquals(PythonSpanKind.Keyword, kindOf("continue"))
        assertEquals(PythonSpanKind.Keyword, kindOf("select"))
        assertEquals(PythonSpanKind.Keyword, kindOf("case"))
        assertEquals(PythonSpanKind.Keyword, kindOf("default"))
        assertEquals(PythonSpanKind.Keyword, kindOf("switch"))
        assertEquals(PythonSpanKind.Keyword, kindOf("fallthrough"))
        assertEquals(PythonSpanKind.Keyword, kindOf("goto"))
        assertEquals(PythonSpanKind.Keyword, kindOf("break"))
        // interface is a keyword too.
        val more = "type G interface { Greet" + '(' + "name string" + ')' + " string }"
        val moreSpans = highlightGo(more)
        assertTrue(moreSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                more.substring(it.start, it.end) == "interface"
        })
    }

    @Test
    fun goTypesAndBuiltins() {
        val text = "var s string = \"\";\n" +
            "var n int = 0;\n" +
            "var ok bool = true;\n" +
            "var e error;\n" +
            "var a any;\n" +
            "var c comparable;\n" +
            "var l = len" + '(' + "s" + ')' + ";\n" +
            "var m = make" + '(' + "[]int, 0" + ')' + ";\n" +
            "m = append" + '(' + "m, 1" + ')' + ";\n" +
            "var p = new" + '(' + "int" + ')' + ";\n" +
            "var n2 = cap" + '(' + "m" + ')' + ";\n" +
            "const i = iota;\n" +
            "var z = nil;\n" +
            "panic" + '(' + "\"x\"" + ')' + ";"
        val spans = highlightGo(text)
        fun kindOf(word: String): PythonSpanKind? {
            return spans.firstOrNull {
                text.substring(it.start, it.end) == word
            }?.kind
        }
        assertEquals(PythonSpanKind.Keyword, kindOf("string"))
        assertEquals(PythonSpanKind.Keyword, kindOf("int"))
        assertEquals(PythonSpanKind.Keyword, kindOf("bool"))
        assertEquals(PythonSpanKind.Keyword, kindOf("error"))
        assertEquals(PythonSpanKind.Keyword, kindOf("any"))
        assertEquals(PythonSpanKind.Keyword, kindOf("comparable"))
        assertEquals(PythonSpanKind.Keyword, kindOf("len"))
        assertEquals(PythonSpanKind.Keyword, kindOf("make"))
        assertEquals(PythonSpanKind.Keyword, kindOf("append"))
        assertEquals(PythonSpanKind.Keyword, kindOf("new"))
        assertEquals(PythonSpanKind.Keyword, kindOf("cap"))
        assertEquals(PythonSpanKind.Keyword, kindOf("iota"))
        assertEquals(PythonSpanKind.Keyword, kindOf("nil"))
        assertEquals(PythonSpanKind.Keyword, kindOf("panic"))
        assertEquals(PythonSpanKind.Keyword, kindOf("true"))
    }

    @Test
    fun goStrings() {
        val text = "var s = \"hello\";"
        val spans = highlightGo(text)
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"hello\""
        })
        // An escaped quote does not end the string early.
        val escaped = "var s = \"it\\\"s\";"
        val escapedSpans = highlightGo(escaped)
        assertEquals(1, escapedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(escapedSpans.any {
            it.kind == PythonSpanKind.String &&
                escaped.substring(it.start, it.end) == "\"it\\\"s\""
        })
        // A keyword and a comment opener inside a string are
        // just string text.
        val inside = "var s = \"func //\";"
        val insideSpans = highlightGo(inside)
        assertEquals(1, insideSpans.count { it.kind == PythonSpanKind.Keyword })
        assertEquals(1, insideSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(insideSpans.none { it.kind == PythonSpanKind.Comment })
        // An unclosed interpreted string ends at the end of
        // the line — the next line dyes again.
        val unclosed = "var s = \"oops\nvar t = 1"
        val unclosedSpans = highlightGo(unclosed)
        assertTrue(unclosedSpans.any {
            it.kind == PythonSpanKind.String &&
                unclosed.substring(it.start, it.end) == "\"oops"
        })
        assertEquals(2, unclosedSpans.count { it.kind == PythonSpanKind.Keyword })
    }

    @Test
    fun goRawStrings() {
        // A raw string is one span even when it holds quotes,
        // and a backslash inside is just a backslash.
        val raw = "var r = `say \"hi\"`;"
        val rawSpans = highlightGo(raw)
        assertEquals(1, rawSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(rawSpans.any {
            it.kind == PythonSpanKind.String &&
                raw.substring(it.start, it.end) == "`say \"hi\"`"
        })
        // A raw string may span lines.
        val multi = "var r = `first\nsecond \"q\"`;\nvar x = 1"
        val multiSpans = highlightGo(multi)
        assertEquals(1, multiSpans.count { it.kind == PythonSpanKind.String })
        assertEquals(2, multiSpans.count { it.kind == PythonSpanKind.Keyword })
        // A struct tag is a raw string too.
        val tag = "type U struct { Name string `json:\"name\"` }"
        val tagSpans = highlightGo(tag)
        assertTrue(tagSpans.any {
            it.kind == PythonSpanKind.String &&
                tag.substring(it.start, it.end) == "`json:\"name\"`"
        })
        // An unclosed raw string runs to the end of the file.
        val unclosed = "var r = `oops"
        val unclosedSpans = highlightGo(unclosed)
        assertTrue(unclosedSpans.any {
            it.kind == PythonSpanKind.String &&
                unclosed.substring(it.start, it.end) == "`oops"
        })
    }

    @Test
    fun goRunes() {
        // A rune literal dyes String, like a Rust char.
        val chars = "var c = 'x';\nvar e = '\\n';\nvar u = '\\U0001F600';"
        val charSpans = highlightGo(chars)
        assertEquals(3, charSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(charSpans.any {
            it.kind == PythonSpanKind.String &&
                chars.substring(it.start, it.end) == "'x'"
        })
        assertTrue(charSpans.any {
            it.kind == PythonSpanKind.String &&
                chars.substring(it.start, it.end) == "'\\n'"
        })
        assertTrue(charSpans.any {
            it.kind == PythonSpanKind.String &&
                chars.substring(it.start, it.end) == "'\\U0001F600'"
        })
        // A quote with no closing quote on the line is not a
        // rune — it must not swallow the rest of the line.
        val unclosed = "var c = 'a\nvar x = 1"
        val unclosedSpans = highlightGo(unclosed)
        assertTrue(unclosedSpans.none { it.kind == PythonSpanKind.String })
        assertEquals(2, unclosedSpans.count { it.kind == PythonSpanKind.Keyword })
    }

    @Test
    fun goComments() {
        // A line comment dyes whole gray; a keyword or a quote
        // inside it is not real code.
        val text = "// func var 'x' \"s\"\nvar a = 1"
        val spans = highlightGo(text)
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Comment &&
                text.substring(it.start, it.end) == "// func var 'x' \"s\""
        })
        assertEquals(1, spans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(spans.none { it.kind == PythonSpanKind.String })
        // A go:generate directive is a line comment too.
        val directive = "//go:generate echo hi\nvar a = 1"
        val directiveSpans = highlightGo(directive)
        assertTrue(directiveSpans.any {
            it.kind == PythonSpanKind.Comment &&
                directive.substring(it.start, it.end) == "//go:generate echo hi"
        })
        assertEquals(1, directiveSpans.count { it.kind == PythonSpanKind.Keyword })
        // A block comment may span lines; the code after it
        // dyes again.
        val block = "/* func\nvar */ var a = 1"
        val blockSpans = highlightGo(block)
        assertTrue(blockSpans.any {
            it.kind == PythonSpanKind.Comment &&
                block.substring(it.start, it.end) == "/* func\nvar */"
        })
        assertEquals(1, blockSpans.count { it.kind == PythonSpanKind.Keyword })
        // Block comments do NOT nest in Go: the first close
        // ends the comment, and the code after it dyes again.
        // (Rust nests — Go does not.)
        val nonNested = "/* a /* b */ var x = 1"
        val nonNestedSpans = highlightGo(nonNested)
        assertTrue(nonNestedSpans.any {
            it.kind == PythonSpanKind.Comment &&
                nonNested.substring(it.start, it.end) == "/* a /* b */"
        })
        assertEquals(1, nonNestedSpans.count { it.kind == PythonSpanKind.Keyword })
        // An unclosed block comment runs to the end of the file.
        val unclosed = "var a = 1 /* never closed"
        val unclosedSpans = highlightGo(unclosed)
        assertTrue(unclosedSpans.any {
            it.kind == PythonSpanKind.Comment &&
                unclosed.substring(it.start, it.end) == "/* never closed"
        })
    }

    @Test
    fun goWholeWordOnly() {
        val text = "var package1 = 1;\nvar formatted = 2;\nvar go1 = 3;\n" +
            "var mapping = 4;\nvar range1 = 5;"
        val spans = highlightGo(text)
        assertEquals(5, spans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "package1"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "formatted"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "go1"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "mapping"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "range1"
        })
        // Keywords are case-sensitive: a capital first letter
        // is not a keyword.
        assertTrue(highlightGo("Func Package").isEmpty())
    }

    @Test
    fun goNumbersPlain() {
        val text = "var a = 42;\nvar b = 1_000;\nvar c = 0xFF;\n" +
            "var d = 0b101;\nvar e = 1.5;\nvar f = 1e10;"
        val spans = highlightGo(text)
        assertEquals(6, spans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "42"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "1_000"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "0xFF"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "0b101"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "1.5"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "1e10"
        })
    }

    @Test
    fun goEmptyAndTrailingKeyword() {
        assertTrue(highlightGo("").isEmpty())
        assertTrue(highlightGo("   ").isEmpty())
        // A keyword at the end of the file, with no trailing
        // space, still dyes.
        val spans = highlightGo("func")
        assertEquals(1, spans.size)
        assertEquals(PythonSpanKind.Keyword, spans[0].kind)
        assertEquals(0, spans[0].start)
        assertEquals(4, spans[0].end)
    }

    @Test
    fun phpResolve() {
        assertEquals(
            SyntaxLanguage.PHP,
            resolveSyntaxLanguage("index.php", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PHP,
            resolveSyntaxLanguage("INDEX.PHP", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("index.php.bak", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.GO,
            resolveSyntaxLanguage("main.go", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PYTHON,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PHP,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.PHP)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("index.php", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            SyntaxLanguage.PHP,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.PHP)
        )
        val text = "<?php echo \$x;"
        assertTrue(spansForLanguage(text, SyntaxLanguage.PHP).isNotEmpty())
        assertTrue(spansForLanguage(text, SyntaxLanguage.PLAIN).isEmpty())
    }

    @Test
    fun phpKeywords() {
        val text = "<?php\n" +
            "namespace App;\n" +
            "use App\\User;\n" +
            "class Greeter {\n" +
            "public function greet" + '(' + ')' + ": string {\n" +
            "if " + '(' + "\$ok" + ')' + " { return 'hi'; } else { continue; }\n" +
            "foreach " + '(' + "\$items as \$v" + ')' + " { echo \$v; }\n" +
            "try { throw new Exception" + '(' + "'x'" + ')' + "; }\n" +
            "catch " + '(' + "Exception \$e" + ')' + " { echo \$e; }\n" +
            "finally { echo 'done'; }\n" +
            "switch " + '(' + "\$n" + ')' + " { case 0: break; default: }\n" +
            "while " + '(' + "false" + ')' + " { }\n" +
            "}\n" +
            "}"
        val spans = highlightPhp(text)
        fun kindOf(word: String): PythonSpanKind? {
            return spans.firstOrNull {
                text.substring(it.start, it.end) == word
            }?.kind
        }
        assertEquals(PythonSpanKind.Keyword, kindOf("namespace"))
        assertEquals(PythonSpanKind.Keyword, kindOf("use"))
        assertEquals(PythonSpanKind.Keyword, kindOf("class"))
        assertEquals(PythonSpanKind.Keyword, kindOf("public"))
        assertEquals(PythonSpanKind.Keyword, kindOf("function"))
        assertEquals(PythonSpanKind.Keyword, kindOf("if"))
        assertEquals(PythonSpanKind.Keyword, kindOf("return"))
        assertEquals(PythonSpanKind.Keyword, kindOf("else"))
        assertEquals(PythonSpanKind.Keyword, kindOf("continue"))
        assertEquals(PythonSpanKind.Keyword, kindOf("foreach"))
        assertEquals(PythonSpanKind.Keyword, kindOf("as"))
        assertEquals(PythonSpanKind.Keyword, kindOf("echo"))
        assertEquals(PythonSpanKind.Keyword, kindOf("try"))
        assertEquals(PythonSpanKind.Keyword, kindOf("throw"))
        assertEquals(PythonSpanKind.Keyword, kindOf("new"))
        assertEquals(PythonSpanKind.Keyword, kindOf("catch"))
        assertEquals(PythonSpanKind.Keyword, kindOf("finally"))
        assertEquals(PythonSpanKind.Keyword, kindOf("switch"))
        assertEquals(PythonSpanKind.Keyword, kindOf("case"))
        assertEquals(PythonSpanKind.Keyword, kindOf("break"))
        assertEquals(PythonSpanKind.Keyword, kindOf("default"))
        assertEquals(PythonSpanKind.Keyword, kindOf("while"))
        assertEquals(PythonSpanKind.Keyword, kindOf("false"))
        // Keywords do not care about case in PHP — unlike
        // Go and Rust, a capital first letter still dyes.
        val upper = "<?php ECHO \$x;\nFUNCTION f" + '(' + ')' + " { }\nCLASS C { }\nIF \$ok { }"
        val upperSpans = highlightPhp(upper)
        assertTrue(upperSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                upper.substring(it.start, it.end) == "ECHO"
        })
        assertTrue(upperSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                upper.substring(it.start, it.end) == "FUNCTION"
        })
        assertTrue(upperSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                upper.substring(it.start, it.end) == "CLASS"
        })
        assertTrue(upperSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                upper.substring(it.start, it.end) == "IF"
        })
    }

    @Test
    fun phpVariables() {
        val text = "<?php \$name = 'a'; \$_GET['k']; \$this->name; \$user_name = 1;"
        val spans = highlightPhp(text)
        fun kindOf(word: String): PythonSpanKind? {
            return spans.firstOrNull {
                text.substring(it.start, it.end) == word
            }?.kind
        }
        assertEquals(PythonSpanKind.Keyword, kindOf("\$name"))
        assertEquals(PythonSpanKind.Keyword, kindOf("\$_GET"))
        assertEquals(PythonSpanKind.Keyword, kindOf("\$this"))
        assertEquals(PythonSpanKind.Keyword, kindOf("\$user_name"))
        // A variable-variable only dyes the second dollar
        // word — the first '$' stays plain.
        val vv = "<?php \$\$var = 'x';"
        val vvSpans = highlightPhp(vv)
        assertTrue(vvSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                vv.substring(it.start, it.end) == "\$var"
        })
        assertEquals(1, vvSpans.count {
            it.kind == PythonSpanKind.Keyword &&
                vv.substring(it.start, it.end).startsWith("\$")
        })
        // '$1x' is not a variable name at all.
        val bad = "<?php \$1x = 1;"
        assertTrue(highlightPhp(bad).none {
            it.kind == PythonSpanKind.Keyword &&
                bad.substring(it.start, it.end) == "\$1x"
        })
    }

    @Test
    fun phpTags() {
        // HTML before the tag stays plain; the open tag, the
        // close tag and the short echo tag dye keyword.
        val text = "<p>hi</p>\n<?php echo \$x; ?>\n<p>bye</p>\n<?= \$y ?>"
        val spans = highlightPhp(text)
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "<?php"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "<?="
        })
        assertEquals(2, spans.count {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "?>"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "hi"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "bye"
        })
        // A bare short tag is not an open tag — short tags
        // are off by default, so this whole line stays plain.
        val short = "<? echo \$x; ?>"
        assertTrue(highlightPhp(short).isEmpty())
        // An uppercase open tag counts too.
        val upper = "<?PHP echo \$x; ?>"
        assertTrue(highlightPhp(upper).any {
            it.kind == PythonSpanKind.Keyword &&
                upper.substring(it.start, it.end) == "<?PHP"
        })
    }

    @Test
    fun phpStrings() {
        val text = "<?php \$s = \"hello\";"
        val spans = highlightPhp(text)
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"hello\""
        })
        // An escaped quote does not end the string early.
        val escaped = "<?php \$s = \"it\\\"s\";"
        val escapedSpans = highlightPhp(escaped)
        assertEquals(1, escapedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(escapedSpans.any {
            it.kind == PythonSpanKind.String &&
                escaped.substring(it.start, it.end) == "\"it\\\"s\""
        })
        // A keyword, a comment opener and a variable inside a
        // string are just string text.
        val inside = "<?php \$s = \"echo // \$x\";"
        val insideSpans = highlightPhp(inside)
        assertEquals(1, insideSpans.count { it.kind == PythonSpanKind.String })
        assertEquals(2, insideSpans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(insideSpans.none { it.kind == PythonSpanKind.Comment })
        // A double-quoted string may span lines in PHP —
        // unlike Go, the next line does not dye again.
        val multi = "<?php \$s = \"first\nsecond\";\n\$x = 1"
        val multiSpans = highlightPhp(multi)
        assertEquals(1, multiSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(multiSpans.any {
            it.kind == PythonSpanKind.String &&
                multi.substring(it.start, it.end) == "\"first\nsecond\""
        })
        // A single-quoted string only escapes backslash and
        // quote — a backslash before any other char is just a
        // backslash, so 'C:\temp' stays one string.
        val single = "<?php \$s = 'it\\'s';"
        val singleSpans = highlightPhp(single)
        assertEquals(1, singleSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(singleSpans.any {
            it.kind == PythonSpanKind.String &&
                single.substring(it.start, it.end) == "'it\\'s'"
        })
        val path = "<?php \$s = 'C:\\temp\\new';"
        val pathSpans = highlightPhp(path)
        assertEquals(1, pathSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(pathSpans.any {
            it.kind == PythonSpanKind.String &&
                path.substring(it.start, it.end) == "'C:\\temp\\new'"
        })
        // An unclosed string runs to the end of the file.
        val unclosed = "<?php \$s = \"oops"
        val unclosedSpans = highlightPhp(unclosed)
        assertTrue(unclosedSpans.any {
            it.kind == PythonSpanKind.String &&
                unclosed.substring(it.start, it.end) == "\"oops"
        })
    }

    @Test
    fun phpHeredoc() {
        // A heredoc is one green span; the ';' after the
        // closing label is code again, not string.
        val text = "<?php \$s = <<<EOT\nHello \$name,\nsecond line\nEOT;\n\$x = 1"
        val spans = highlightPhp(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "<<<EOT\nHello \$name,\nsecond line\nEOT"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "\$x"
        })
        // A nowdoc dyes the same green.
        val nowdoc = "<?php \$s = <<<'SQL'\nSELECT 1;\nSQL;\n\$x = 1"
        val nowdocSpans = highlightPhp(nowdoc)
        assertEquals(1, nowdocSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(nowdocSpans.any {
            it.kind == PythonSpanKind.String &&
                nowdoc.substring(it.start, it.end) == "<<<'SQL'\nSELECT 1;\nSQL"
        })
        // A quoted heredoc label dyes too.
        val quoted = "<?php \$s = <<<\"HTML\"\n<p>x</p>\nHTML;\n\$x = 1"
        val quotedSpans = highlightPhp(quoted)
        assertEquals(1, quotedSpans.count { it.kind == PythonSpanKind.String })
        // An indented closing label ends the heredoc.
        val indented = "<?php \$s = <<<EOT\nbody\n  EOT;\n\$x = 1"
        val indentedSpans = highlightPhp(indented)
        assertEquals(1, indentedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(indentedSpans.any {
            it.kind == PythonSpanKind.String &&
                indented.substring(it.start, it.end) == "<<<EOT\nbody\n  EOT"
        })
        // An unclosed heredoc runs to the end of the file.
        val unclosed = "<?php \$s = <<<EOT\nnever closed"
        val unclosedSpans = highlightPhp(unclosed)
        assertTrue(unclosedSpans.any {
            it.kind == PythonSpanKind.String &&
                unclosed.substring(it.start, it.end) == "<<<EOT\nnever closed"
        })
        // '<<<' followed by no label is a shift, not a heredoc.
        val shift = "<?php \$a = \$b << 2;"
        assertTrue(highlightPhp(shift).none { it.kind == PythonSpanKind.String })
    }

    @Test
    fun phpComments() {
        // A line comment dyes whole gray; a keyword or a quote
        // inside it is not real code.
        val text = "<?php // echo \$x \"s\"\n\$a = 1"
        val spans = highlightPhp(text)
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Comment &&
                text.substring(it.start, it.end) == "// echo \$x \"s\""
        })
        assertEquals(2, spans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(spans.none { it.kind == PythonSpanKind.String })
        // A '#' comment is a line comment too in PHP.
        val hash = "<?php # echo \$x\n\$a = 1"
        val hashSpans = highlightPhp(hash)
        assertTrue(hashSpans.any {
            it.kind == PythonSpanKind.Comment &&
                hash.substring(it.start, it.end) == "# echo \$x"
        })
        assertEquals(2, hashSpans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(hashSpans.none { it.kind == PythonSpanKind.String })
        // A block comment may span lines; the code after it
        // dyes again.
        val block = "<?php /* echo\n\$x */ \$a = 1"
        val blockSpans = highlightPhp(block)
        assertTrue(blockSpans.any {
            it.kind == PythonSpanKind.Comment &&
                block.substring(it.start, it.end) == "/* echo\n\$x */"
        })
        assertEquals(2, blockSpans.count { it.kind == PythonSpanKind.Keyword })
        // Block comments do NOT nest in PHP: the first close
        // ends the comment, and the code after it dyes again.
        val nonNested = "<?php /* a /* b */ \$x = 1"
        val nonNestedSpans = highlightPhp(nonNested)
        assertTrue(nonNestedSpans.any {
            it.kind == PythonSpanKind.Comment &&
                nonNested.substring(it.start, it.end) == "/* a /* b */"
        })
        assertEquals(2, nonNestedSpans.count { it.kind == PythonSpanKind.Keyword })
        // An unclosed block comment runs to the end of the file.
        val unclosed = "<?php \$a = 1 /* never closed"
        val unclosedSpans = highlightPhp(unclosed)
        assertTrue(unclosedSpans.any {
            it.kind == PythonSpanKind.Comment &&
                unclosed.substring(it.start, it.end) == "/* never closed"
        })
    }

    @Test
    fun phpWholeWordOnly() {
        val text = "<?php echoing = 1;\nformat = 2;\n\$echo = 3;\n\$x = 1;"
        val spans = highlightPhp(text)
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "echo"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "for"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "\$echo"
        })
        // Keywords are case-insensitive in PHP: a capital
        // first letter still dyes — unlike Go and Rust.
        val upper = "<?php ECHO \$x; EcHo \$y;"
        val upperSpans = highlightPhp(upper)
        assertEquals(2, upperSpans.count {
            it.kind == PythonSpanKind.Keyword &&
                (upper.substring(it.start, it.end) == "ECHO" ||
                    upper.substring(it.start, it.end) == "EcHo")
        })
    }

    @Test
    fun phpNumbersPlain() {
        val text = "<?php \$a = 42;\n\$b = 1_000;\n\$c = 0xFF;\n\$d = 1.5;\n\$e = 1.5e10;"
        val spans = highlightPhp(text)
        assertEquals(6, spans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "42"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "1_000"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "0xFF"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "1.5"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "1.5e10"
        })
    }

    @Test
    fun phpEmptyAndTrailingKeyword() {
        assertTrue(highlightPhp("").isEmpty())
        assertTrue(highlightPhp("   ").isEmpty())
        // HTML with no open tag has no spans at all.
        assertTrue(highlightPhp("<p>hello</p>").isEmpty())
        // A keyword at the end of the file, with no trailing
        // space, still dyes.
        val spans = highlightPhp("<?php echo")
        assertEquals(2, spans.size)
        assertEquals(PythonSpanKind.Keyword, spans[1].kind)
        assertEquals(6, spans[1].start)
        assertEquals(10, spans[1].end)
    }

    @Test
    fun swiftResolve() {
        assertEquals(
            SyntaxLanguage.SWIFT,
            resolveSyntaxLanguage("main.swift", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.SWIFT,
            resolveSyntaxLanguage("MAIN.SWIFT", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("main.swift.bak", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.SWIFT,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.SWIFT)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("main.swift", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            SyntaxLanguage.SWIFT,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.SWIFT)
        )
        val text = "func greet" + '(' + ')' + " -> String { return \"hi\" }"
        assertTrue(spansForLanguage(text, SyntaxLanguage.SWIFT).isNotEmpty())
        assertTrue(spansForLanguage(text, SyntaxLanguage.PLAIN).isEmpty())
    }

    @Test
    fun swiftKeywords() {
        val text = "import Foundation\n" +
            "func greet" + '(' + ')' + " -> String {\n" +
            "    guard let name = name else { return \"stranger\" }\n" +
            "    if name.count > 0 { return name }\n" +
            "    switch value {\n" +
            "    case 0: return \"zero\"\n" +
            "    default: return \"other\"\n" +
            "    }\n" +
            "}\n" +
            "struct Point { var x: Int; let y: Int }\n" +
            "enum Color { case red }\n" +
            "class Box { }\n" +
            "protocol Drawable { func draw" + '(' + ')' + " }\n" +
            "extension Point { }\n" +
            "actor Counter { }\n" +
            "async func fetch" + '(' + ')' + " async throws -> String { return \"t\" }"
        val spans = highlightSwift(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        for (word in listOf(
            "import", "func", "guard", "let", "else", "return",
            "if", "switch", "case", "default", "struct", "var",
            "enum", "class", "protocol", "extension", "actor",
            "async", "throws"
        )) {
            assertTrue(words.contains(word))
        }
        // Type names stay plain this version, like C++ types.
        assertTrue(!words.contains("Foundation"))
        assertTrue(!words.contains("Point"))
        assertTrue(!words.contains("Int"))
        assertTrue(!words.contains("String"))
        assertTrue(!words.contains("name"))
        assertTrue(!words.contains("value"))
    }

    @Test
    fun swiftStrings() {
        val text = "let s = \"hello\"; let t = \"echo //\";"
        val spans = highlightSwift(text)
        assertEquals(2, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"hello\""
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"echo //\""
        })
        assertTrue(spans.none { it.kind == PythonSpanKind.Comment })
        // An escaped quote does not end the string early.
        val escaped = "let s = \"it\\\"s\";"
        val escapedSpans = highlightSwift(escaped)
        assertEquals(1, escapedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(escapedSpans.any {
            it.kind == PythonSpanKind.String &&
                escaped.substring(it.start, it.end) == "\"it\\\"s\""
        })
        // A keyword inside a string is not code.
        val inside = "let s = \"func guard\";"
        val insideSpans = highlightSwift(inside)
        assertEquals(1, insideSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(insideSpans.none {
            inside.substring(it.start, it.end) == "func"
        })
        // An unclosed single-line string only dyes to the end
        // of its line — unlike PHP, the next line dyes as code
        // again.
        val unclosed = "let s = \"oops\nlet x = 1"
        val unclosedSpans = highlightSwift(unclosed)
        assertTrue(unclosedSpans.any {
            it.kind == PythonSpanKind.String &&
                unclosed.substring(it.start, it.end) == "\"oops"
        })
        assertEquals(2, unclosedSpans.count {
            it.kind == PythonSpanKind.Keyword &&
                unclosed.substring(it.start, it.end) == "let"
        })
        // Interpolation stays inside the green span whole.
        val interp = "let s = \"Hello, " + "\\" + '(' + "name" + ')' + "!\""
        val interpSpans = highlightSwift(interp)
        assertEquals(1, interpSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(interpSpans.any {
            it.kind == PythonSpanKind.String &&
                interp.substring(it.start, it.end) ==
                "\"Hello, " + "\\" + '(' + "name" + ')' + "!\""
        })
        assertTrue(interpSpans.none { it.kind == PythonSpanKind.Keyword &&
            interp.substring(it.start, it.end) == "name" })
        // Nested parens inside the interpolation stay inside too.
        val nested = "let s = \"x" + "\\" + '(' + "foo" + '(' + "bar" + ')' + ')' + "\""
        val nestedSpans = highlightSwift(nested)
        assertEquals(1, nestedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(nestedSpans.any {
            it.kind == PythonSpanKind.String &&
                nested.substring(it.start, it.end) ==
                "\"x" + "\\" + '(' + "foo" + '(' + "bar" + ')' + ')' + "\""
        })
        // A paren inside a string nested in the interpolation
        // is not a paren at all.
        val nestedStr = "let s = \"x" + "\\" + '(' + " \"a" + '(' + "b" + "\" " + ')' + "\""
        val nestedStrSpans = highlightSwift(nestedStr)
        assertEquals(1, nestedStrSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(nestedStrSpans.any {
            it.kind == PythonSpanKind.String &&
                nestedStr.substring(it.start, it.end) ==
                "\"x" + "\\" + '(' + " \"a" + '(' + "b" + "\" " + ')' + "\""
        })
        // An unclosed interpolation runs to the end of the file.
        val openInterp = "let s = \"x" + "\\" + '(' + "foo"
        val openInterpSpans = highlightSwift(openInterp)
        assertTrue(openInterpSpans.any {
            it.kind == PythonSpanKind.String &&
                openInterp.substring(it.start, it.end) == openInterp.substring(8)
        })
    }

    @Test
    fun swiftMultilineStrings() {
        // A triple-quoted string is one green span across lines.
        val text = "let s = \"\"\"first\nsecond\"\"\"; let x = 1"
        val spans = highlightSwift(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"\"\"first\nsecond\"\"\""
        })
        assertEquals(2, spans.count {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "let"
        })
        // Interpolation inside a multiline string stays green too.
        val interp = "let s = \"\"\"Hello, " + "\\" + '(' + "name" + ')' + "!\"\"\"\nlet x = 1"
        val interpSpans = highlightSwift(interp)
        assertEquals(1, interpSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(interpSpans.any {
            it.kind == PythonSpanKind.String &&
                interp.substring(it.start, it.end) ==
                "\"\"\"Hello, " + "\\" + '(' + "name" + ')' + "!\"\"\""
        })
        // An unclosed multiline string runs to the end of the file.
        val unclosed = "let s = \"\"\"never closed"
        val unclosedSpans = highlightSwift(unclosed)
        assertTrue(unclosedSpans.any {
            it.kind == PythonSpanKind.String &&
                unclosed.substring(it.start, it.end) == "\"\"\"never closed"
        })
    }

    @Test
    fun swiftComments() {
        // A line comment dyes whole gray; a keyword or a quote
        // inside it is not real code.
        val text = "// func let \"s\"\nlet a = 1"
        val spans = highlightSwift(text)
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Comment &&
                text.substring(it.start, it.end) == "// func let \"s\""
        })
        assertEquals(1, spans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(spans.none { it.kind == PythonSpanKind.String })
        // A block comment may span lines; the code after it
        // dyes again.
        val block = "/* func\nlet */ let a = 1"
        val blockSpans = highlightSwift(block)
        assertTrue(blockSpans.any {
            it.kind == PythonSpanKind.Comment &&
                block.substring(it.start, it.end) == "/* func\nlet */"
        })
        assertEquals(1, blockSpans.count { it.kind == PythonSpanKind.Keyword })
        // Block comments DO nest in Swift, unlike Java, Go and
        // PHP: only the second close ends the comment.
        val nested = "/* a /* b */ c */ let x = 1"
        val nestedSpans = highlightSwift(nested)
        assertTrue(nestedSpans.any {
            it.kind == PythonSpanKind.Comment &&
                nested.substring(it.start, it.end) == "/* a /* b */ c */"
        })
        assertEquals(1, nestedSpans.count { it.kind == PythonSpanKind.Keyword })
        // An unclosed block comment runs to the end of the file.
        val unclosed = "let a = 1 /* never closed"
        val unclosedSpans = highlightSwift(unclosed)
        assertTrue(unclosedSpans.any {
            it.kind == PythonSpanKind.Comment &&
                unclosed.substring(it.start, it.end) == "/* never closed"
        })
    }

    @Test
    fun swiftAttributesAndDirectives() {
        val text = "@available" + '(' + "macOS 10.15, *" + ')' + "\n" +
            "@IBAction func tap" + '(' + ')' + " { }\n" +
            "#if os" + '(' + "macOS" + ')' + "\nlet x = 1\n#endif"
        val spans = highlightSwift(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        assertTrue(words.contains("@available"))
        assertTrue(words.contains("@IBAction"))
        assertTrue(words.contains("#if"))
        assertTrue(words.contains("#endif"))
        assertTrue(words.contains("func"))
        assertTrue(words.contains("let"))
        assertTrue(!words.contains("macOS"))
        // A '#' that does not start a directive is not dyed:
        // the '#' of an extended-delimiter raw string stays plain
        // and the string itself dyes as a plain string.
        val raw = "let s = #\"hi\"#"
        val rawSpans = highlightSwift(raw)
        assertEquals(1, rawSpans.count { it.kind == PythonSpanKind.Keyword })
        assertEquals(1, rawSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(rawSpans.any {
            it.kind == PythonSpanKind.String &&
                raw.substring(it.start, it.end) == "\"hi\""
        })
    }

    @Test
    fun swiftOptionalPunctuation() {
        val text = "var name: String?\nlet unwrapped = forced!\nlet count = forced?.count ?? 0"
        val spans = highlightSwift(text)
        assertEquals(3, spans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "?"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "!"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "??"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "String"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "forced"
        })
    }

    @Test
    fun swiftWholeWordOnly() {
        val text = "functional = 1\nvariable = 2\nclassify = 3\nguardian = 4\nlet x = 1"
        val spans = highlightSwift(text)
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "func"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "var"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "class"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "guard"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "let"
        })
        // Keywords are case-sensitive in Swift: a capital
        // first letter still stays plain — unlike PHP.
        val upper = "Func foo\nLet x = 1\nFUNC = 2"
        assertTrue(highlightSwift(upper).none { it.kind == PythonSpanKind.Keyword })
    }

    @Test
    fun swiftNumbersPlain() {
        val text = "let a = 42\nlet b = 1_000\nlet c = 0xFF\nlet d = 1.5\nlet e = 1e10"
        val spans = highlightSwift(text)
        assertEquals(5, spans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "42"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "1_000"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "0xFF"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "1.5"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "1e10"
        })
    }

    @Test
    fun swiftEmptyAndTrailingKeyword() {
        assertTrue(highlightSwift("").isEmpty())
        assertTrue(highlightSwift("   ").isEmpty())
        // A keyword at the end of the file, with no trailing
        // space, still dyes.
        val spans = highlightSwift("let x = 1\nreturn")
        assertEquals(2, spans.size)
        assertEquals(PythonSpanKind.Keyword, spans[1].kind)
        assertEquals(10, spans[1].start)
        assertEquals(16, spans[1].end)
    }

    @Test
    fun rubyResolve() {
        assertEquals(
            SyntaxLanguage.RUBY,
            resolveSyntaxLanguage("main.rb", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.RUBY,
            resolveSyntaxLanguage("MAIN.RB", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("main.rb.bak", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.RUBY,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.RUBY)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("main.rb", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            SyntaxLanguage.RUBY,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.RUBY)
        )
        val text = "def greet() -> String { return \"hi\" }"
        assertTrue(spansForLanguage(text, SyntaxLanguage.RUBY).isNotEmpty())
        assertTrue(spansForLanguage(text, SyntaxLanguage.PLAIN).isEmpty())
    }

    @Test
    fun rubyKeywords() {
        val text = "require 'json'\n" +
            "require_relative 'helper'\n" +
            "class Greeter\n" +
            "  def greet()\n" +
            "    if @name.nil?\n" +
            "      puts \"hi\"\n" +
            "    else\n" +
            "      return \"bye\"\n" +
            "    end\n" +
            "  end\n" +
            "  module Inner\n" +
            "  end\n" +
            "end\n" +
            "begin\n" +
            "  raise \"boom\"\n" +
            "rescue StandardError => e\n" +
            "  puts e.message\n" +
            "ensure\n" +
            "  puts \"always\"\n" +
            "end\n" +
            "case x\n" +
            "when 1 then puts \"one\"\n" +
            "else puts \"other\"\n" +
            "end\n" +
            "unless done\n" +
            "  while false\n" +
            "    break\n" +
            "  end\n" +
            "end\n" +
            "until done\n" +
            "  next\n" +
            "end\n" +
            "for i in 1..3\n" +
            "  puts i\n" +
            "end\n" +
            "yield 1\n" +
            "lambda { |n| n * 2 }\n" +
            "proc { |n| n + 1 }\n" +
            "BEGIN { puts \"start\" }\n" +
            "END { puts \"end\" }"
        val spans = highlightRuby(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        for (word in listOf(
            "require", "require_relative", "class", "def", "if",
            "nil", "puts", "else", "return", "end", "module",
            "begin", "raise", "rescue", "ensure", "case", "when",
            "then", "unless", "while", "break", "until", "next",
            "for", "in", "yield", "lambda", "proc", "BEGIN", "END"
        )) {
            assertTrue(words.contains(word))
        }
        // Type names and constants stay plain this version,
        // like Swift types.
        assertTrue(!words.contains("Greeter"))
        assertTrue(!words.contains("Inner"))
        assertTrue(!words.contains("StandardError"))
        assertTrue(!words.contains("String"))
        assertTrue(!words.contains("name"))
        assertTrue(!words.contains("x"))
    }

    @Test
    fun rubyStrings() {
        val text = "s = \"hello\"; t = \"echo #\";"
        val spans = highlightRuby(text)
        assertEquals(2, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"hello\""
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"echo #\""
        })
        assertTrue(spans.none { it.kind == PythonSpanKind.Comment })
        // An escaped quote does not end the string early.
        val escaped = "s = \"it\\\"s\";"
        val escapedSpans = highlightRuby(escaped)
        assertEquals(1, escapedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(escapedSpans.any {
            it.kind == PythonSpanKind.String &&
                escaped.substring(it.start, it.end) == "\"it\\\"s\""
        })
        // A keyword inside a string is not code.
        val inside = "s = \"def end\";"
        val insideSpans = highlightRuby(inside)
        assertEquals(1, insideSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(insideSpans.none {
            inside.substring(it.start, it.end) == "def"
        })
        // Unlike Swift and Go, a Ruby double-quoted string may
        // span lines: the next line stays green, and the code
        // after the close dyes again.
        val multi = "s = \"first\nsecond\"; puts 1"
        val multiSpans = highlightRuby(multi)
        assertEquals(1, multiSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(multiSpans.any {
            it.kind == PythonSpanKind.String &&
                multi.substring(it.start, it.end) == "\"first\nsecond\""
        })
        assertTrue(multiSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                multi.substring(it.start, it.end) == "puts"
        })
        // Interpolation stays inside the green span whole.
        val interp = "s = \"Hello, #{name}!\""
        val interpSpans = highlightRuby(interp)
        assertEquals(1, interpSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(interpSpans.any {
            it.kind == PythonSpanKind.String &&
                interp.substring(it.start, it.end) == "\"Hello, #{name}!\""
        })
        assertTrue(interpSpans.none { it.kind == PythonSpanKind.Keyword &&
            interp.substring(it.start, it.end) == "name" })
        // Nested parens inside the interpolation stay inside too.
        val nested = "s = \"x#{foo(bar)}\""
        val nestedSpans = highlightRuby(nested)
        assertEquals(1, nestedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(nestedSpans.any {
            it.kind == PythonSpanKind.String &&
                nested.substring(it.start, it.end) == "\"x#{foo(bar)}\""
        })
        // A brace inside a string nested in the interpolation
        // is not a brace at all.
        val nestedStr = "s = \"x#{ \"}\" } ok\""
        val nestedStrSpans = highlightRuby(nestedStr)
        assertEquals(1, nestedStrSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(nestedStrSpans.any {
            it.kind == PythonSpanKind.String &&
                nestedStr.substring(it.start, it.end) == "\"x#{ \"}\" } ok\""
        })
        // An unclosed interpolation runs to the end of the file.
        val openInterp = "s = \"x#{foo"
        val openInterpSpans = highlightRuby(openInterp)
        assertTrue(openInterpSpans.any {
            it.kind == PythonSpanKind.String &&
                openInterp.substring(it.start, it.end) == openInterp.substring(4)
        })
    }

    @Test
    fun rubySingleStrings() {
        // A single-quoted string dyes green, and '#{' inside
        // it is literal text, not an interpolation.
        val text = "s = 'plain #{name} here'; t = 'it\\'s'"
        val spans = highlightRuby(text)
        assertEquals(2, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "'plain #{name} here'"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "'it\\'s'"
        })
        assertTrue(spans.none { it.kind == PythonSpanKind.Keyword })
        // A single-quoted string may span lines too.
        val multi = "s = 'first\nsecond'; puts 1"
        val multiSpans = highlightRuby(multi)
        assertEquals(1, multiSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(multiSpans.any {
            it.kind == PythonSpanKind.String &&
                multi.substring(it.start, it.end) == "'first\nsecond'"
        })
        assertTrue(multiSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                multi.substring(it.start, it.end) == "puts"
        })
        // A backslash-n inside a single-quoted string is literal.
        val backslash = "s = 'a\\nb'"
        val backslashSpans = highlightRuby(backslash)
        assertEquals(1, backslashSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(backslashSpans.any {
            it.kind == PythonSpanKind.String &&
                backslash.substring(it.start, it.end) == "'a\\nb'"
        })
        // A backtick command string dyes green whole.
        val backtick = "out = `echo hi`"
        val backtickSpans = highlightRuby(backtick)
        assertEquals(1, backtickSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(backtickSpans.any {
            it.kind == PythonSpanKind.String &&
                backtick.substring(it.start, it.end) == "`echo hi`"
        })
    }

    @Test
    fun rubyPercentStrings() {
        // %w does not interpolate; %W does.
        val w = "a = %w[one #{x} two]"
        val wSpans = highlightRuby(w)
        assertEquals(1, wSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(wSpans.any {
            it.kind == PythonSpanKind.String &&
                w.substring(it.start, it.end) == "%w[one #{x} two]"
        })
        assertTrue(wSpans.none { it.kind == PythonSpanKind.Keyword })
        val bigW = "a = %W[one #{x} two]"
        val bigWSpans = highlightRuby(bigW)
        assertEquals(1, bigWSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(bigWSpans.any {
            it.kind == PythonSpanKind.String &&
                bigW.substring(it.start, it.end) == "%W[one #{x} two]"
        })
        // %q and %Q are string literals too.
        val q = "a = %q(literal #{no} interp)"
        assertEquals(1, highlightRuby(q).count { it.kind == PythonSpanKind.String })
        val bigQ = "a = %Q(double #{x} interp)"
        assertEquals(1, highlightRuby(bigQ).count { it.kind == PythonSpanKind.String })
        // A bare '%' with a delimiter is %Q.
        val bare = "a = %(hello)"
        assertEquals(1, highlightRuby(bare).count { it.kind == PythonSpanKind.String })
        // %i and %s are symbols: keyword teal, not green.
        val i = "a = %i[red green]"
        val iSpans = highlightRuby(i)
        assertEquals(1, iSpans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(iSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                i.substring(it.start, it.end) == "%i[red green]"
        })
        val s = "a = %s(symbol)"
        assertEquals(1, highlightRuby(s).count { it.kind == PythonSpanKind.Keyword })
        // Bracket delimiters nest.
        val nested = "a = %w[a [b] c]"
        val nestedSpans = highlightRuby(nested)
        assertEquals(1, nestedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(nestedSpans.any {
            it.kind == PythonSpanKind.String &&
                nested.substring(it.start, it.end) == "%w[a [b] c]"
        })
        // '%' followed by a space or an operator is modulo,
        // not a literal; a '%' glued to an identifier is
        // modulo too.
        val mod = "x = 10 % 3\ny = a % b"
        assertTrue(highlightRuby(mod).none { it.kind == PythonSpanKind.String })
        val glued = "a%w[x]"
        assertTrue(highlightRuby(glued).none { it.kind == PythonSpanKind.String })
        // A regex stays plain this version.
        val regex = "m = /re/; d = 10 / 2"
        assertTrue(highlightRuby(regex).none { it.kind == PythonSpanKind.String })
        assertTrue(highlightRuby(regex).none { it.kind == PythonSpanKind.Keyword })
    }

    @Test
    fun rubySymbols() {
        val text = ":plain :with_q? :with_b! :with_e= :\"quoted\" :'single'"
        val spans = highlightRuby(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        for (word in listOf(
            ":plain", ":with_q?", ":with_b!", ":with_e=",
            ":\"quoted\"", ":'single'"
        )) {
            assertTrue(words.contains(word))
        }
        // '::' is the scope operator, not a symbol.
        val scope = "Foo::Bar"
        assertTrue(highlightRuby(scope).none { it.kind == PythonSpanKind.Keyword })
        // The ternary colon is not a symbol; the symbols
        // around it still dye.
        val ternary = "cond ? :yes : :no"
        val ternarySpans = highlightRuby(ternary)
        assertTrue(ternarySpans.any {
            it.kind == PythonSpanKind.Keyword &&
                ternary.substring(it.start, it.end) == ":yes"
        })
        assertTrue(ternarySpans.any {
            it.kind == PythonSpanKind.Keyword &&
                ternary.substring(it.start, it.end) == ":no"
        })
        assertTrue(ternarySpans.none {
            ternary.substring(it.start, it.end) == ":"
        })
        // ':2' is not a symbol at all — 'cond ? 1 :2' is a
        // ternary with 2 as the else branch.
        val colonDigit = "cond ? 1 :2"
        assertTrue(highlightRuby(colonDigit).none { it.kind == PythonSpanKind.Keyword })
        // A hash label has the colon after the name, not
        // before it.
        val label = "h = { name: \"ruby\", count: 3 }"
        val labelSpans = highlightRuby(label)
        assertTrue(labelSpans.none {
            label.substring(it.start, it.end) == ":"
        })
        assertTrue(labelSpans.none {
            label.substring(it.start, it.end) == "name"
        })
        assertEquals(1, labelSpans.count { it.kind == PythonSpanKind.String })
        // Symbols in brackets and calls dye too.
        val inCall = "arr = h[:name]\nfoo(:bar)"
        val inCallSpans = highlightRuby(inCall)
        assertTrue(inCallSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                inCall.substring(it.start, it.end) == ":name"
        })
        assertTrue(inCallSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                inCall.substring(it.start, it.end) == ":bar"
        })
    }

    @Test
    fun rubyVariables() {
        val text = "@name @@count \$global \$stdout \$1 \$\$ \$! \$@ \$? \$~ \$-w"
        val spans = highlightRuby(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        for (word in listOf(
            "@name", "@@count", "\$global", "\$stdout", "\$1",
            "\$\$", "\$!", "\$@", "\$?", "\$~", "\$-w"
        )) {
            assertTrue(words.contains(word))
        }
        // '@@var' is one span, not '@' plus '@var'.
        val classVar = "@@instances = 1"
        val classVarSpans = highlightRuby(classVar)
        assertEquals(1, classVarSpans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(classVarSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                classVar.substring(it.start, it.end) == "@@instances"
        })
        // A lone '@' or '$' is not a variable.
        assertTrue(highlightRuby("@ ").none { it.kind == PythonSpanKind.Keyword })
        assertTrue(highlightRuby("\$ ").none { it.kind == PythonSpanKind.Keyword })
        assertTrue(highlightRuby("a \$ b").none { it.kind == PythonSpanKind.Keyword })
    }

    @Test
    fun rubyComments() {
        // A line comment dyes whole gray; a keyword or a quote
        // inside it is not real code. ('let' is not a Ruby
        // keyword, so the line after the comment dyes nothing.)
        val text = "# def class \"s\"\nlet a = 1"
        val spans = highlightRuby(text)
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Comment &&
                text.substring(it.start, it.end) == "# def class \"s\""
        })
        assertEquals(0, spans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(spans.none { it.kind == PythonSpanKind.String })
        // A '#' inside a string is not a comment.
        val inString = "s = \"echo #\"; t = 'hash # here'"
        assertTrue(highlightRuby(inString).none { it.kind == PythonSpanKind.Comment })
        // '=begin' / '=end' only count at column zero, through
        // the '=end' line.
        val block = "=begin\nThis is a comment.\n# inside is not code.\n=end\nputs 1"
        val blockSpans = highlightRuby(block)
        assertTrue(blockSpans.any {
            it.kind == PythonSpanKind.Comment &&
                block.substring(it.start, it.end) == "=begin\nThis is a comment.\n# inside is not code.\n=end"
        })
        assertTrue(blockSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                block.substring(it.start, it.end) == "puts"
        })
        // An unclosed '=begin' runs to the end of the file.
        val unclosed = "puts 1\n=begin\nnever closed"
        val unclosedSpans = highlightRuby(unclosed)
        assertTrue(unclosedSpans.any {
            it.kind == PythonSpanKind.Comment &&
                unclosed.substring(it.start, it.end) == "=begin\nnever closed"
        })
    }

    @Test
    fun rubyHeredoc() {
        // A squiggly heredoc: the opener is one string span,
        // the content plus the terminator line is a second one,
        // and code after the terminator dyes again.
        val text = "text = <<~SQL\n  SELECT * FROM users\nSQL\nputs \"done\""
        val spans = highlightRuby(text)
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "<<~SQL"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "  SELECT * FROM users\nSQL"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "puts"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"done\""
        })
        // A dash heredoc allows an indented terminator.
        val dash = "plain = <<-EOS\n  indented terminator ok\n  EOS\nputs 1"
        val dashSpans = highlightRuby(dash)
        assertTrue(dashSpans.any {
            it.kind == PythonSpanKind.String &&
                dash.substring(it.start, it.end) == "<<-EOS"
        })
        assertTrue(dashSpans.any {
            it.kind == PythonSpanKind.String &&
                dash.substring(it.start, it.end) == "  indented terminator ok\n  EOS"
        })
        // A single-quoted heredoc dyes whole too.
        val quoted = "raw = <<'NOINTERP'\n  #{not_interp} stays literal\nNOINTERP\nputs 1"
        val quotedSpans = highlightRuby(quoted)
        assertTrue(quotedSpans.any {
            it.kind == PythonSpanKind.String &&
                quoted.substring(it.start, it.end) == "<<'NOINTERP'"
        })
        assertTrue(quotedSpans.any {
            it.kind == PythonSpanKind.String &&
                quoted.substring(it.start, it.end) == "  #{not_interp} stays literal\nNOINTERP"
        })
        assertTrue(quotedSpans.none {
            quoted.substring(it.start, it.end) == "not_interp"
        })
        // '<<' with a space after it, or glued to an identifier
        // on its left, is the left shift operator, not a heredoc.
        val shift = "arr << 4\nshifted = 1 << 2\narr<<item"
        assertTrue(highlightRuby(shift).none { it.kind == PythonSpanKind.String })
        // Code on the opener line after the heredoc still dyes
        // as code.
        val afterOpener = "puts(<<~EOS, x)\ncontent\nEOS"
        val afterSpans = highlightRuby(afterOpener)
        assertTrue(afterSpans.any {
            it.kind == PythonSpanKind.String &&
                afterOpener.substring(it.start, it.end) == "<<~EOS"
        })
        assertTrue(afterSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                afterOpener.substring(it.start, it.end) == "puts"
        })
        assertTrue(afterSpans.any {
            it.kind == PythonSpanKind.String &&
                afterOpener.substring(it.start, it.end) == "content\nEOS"
        })
    }

    @Test
    fun rubyWholeWordOnly() {
        val text = "define = 1\nendif = 2\nfunctional = 3\nvariable = 4\nclassify = 5\nguardian = 6\ndef foo() end"
        val spans = highlightRuby(text)
        // Only the 'def' and the 'end' on the last line dye:
        // 'define' must not dye 'def', 'endif' must not dye
        // 'end', and neither must 'functional' / 'variable' /
        // 'classify' / 'guardian'.
        assertEquals(2, spans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "def"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "end"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "func"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "var"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "class"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "guard"
        })
        // Keywords are case-sensitive in Ruby: a capital
        // first letter is a constant, not a keyword.
        val upper = "Def = 3\nClass = 4\nDEF = 5"
        assertTrue(highlightRuby(upper).none { it.kind == PythonSpanKind.Keyword })
    }

    @Test
    fun rubyNumbersPlain() {
        val text = "a = 42\nb = 1_000\nc = 0xFF\nd = 1.5\ne = 1e10\nf = 3.14r\ng = 2i"
        val spans = highlightRuby(text)
        assertEquals(0, spans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "42"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "1_000"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "0xFF"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "1.5"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "1e10"
        })
    }

    @Test
    fun rubyEmptyAndTrailingKeyword() {
        assertTrue(highlightRuby("").isEmpty())
        assertTrue(highlightRuby("   ").isEmpty())
        // A keyword at the end of the file, with no trailing
        // space, still dyes.
        val spans = highlightRuby("x = 1\nreturn")
        assertEquals(1, spans.size)
        assertEquals(PythonSpanKind.Keyword, spans[0].kind)
        assertEquals(6, spans[0].start)
        assertEquals(12, spans[0].end)
    }

    @Test
    fun luaResolve() {
        assertEquals(
            SyntaxLanguage.LUA,
            resolveSyntaxLanguage("main.lua", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.LUA,
            resolveSyntaxLanguage("MAIN.LUA", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("main.lua.bak", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.RUBY,
            resolveSyntaxLanguage("main.rb", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PYTHON,
            resolveSyntaxLanguage("main.py", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.LUA,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.LUA)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("main.lua", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            SyntaxLanguage.LUA,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.LUA)
        )
        val text = "local x = 1"
        assertTrue(spansForLanguage(text, SyntaxLanguage.LUA).isNotEmpty())
        assertTrue(spansForLanguage(text, SyntaxLanguage.PLAIN).isEmpty())
    }

    @Test
    fun luaKeywords() {
        val text = "local mod = require \"string\"\n" +
            "local function greet(who)\n" +
            "  if who == nil then\n" +
            "    return \"nobody\"\n" +
            "  elseif who == \"bob\" then\n" +
            "    return \"hi\"\n" +
            "  else\n" +
            "    return \"hi \" .. who\n" +
            "  end\n" +
            "end\n" +
            "for i = 1, 10 do\n" +
            "  if i % 2 == 0 then break end\n" +
            "end\n" +
            "while i < 3 do\n" +
            "  i = i + 1\n" +
            "end\n" +
            "repeat\n" +
            "  i = i - 1\n" +
            "until i <= 0\n" +
            "local x = 10 // 3\n" +
            "local y = not true and false or nil\n" +
            "for k, v in pairs(t) do\n" +
            "  print(k, v)\n" +
            "end\n" +
            "local n = tostring(42)\n" +
            "local t = type(n)\n" +
            "local ok = pcall(f)\n" +
            "goto done\n" +
            "::done::\n" +
            "local a = tonumber(\"7\")\n" +
            "local b = ipairs(t)\n" +
            "error(\"boom\")\n" +
            "assert(x)\n" +
            "select(1, ...)\n" +
            "local c = next(t)"
        val spans = highlightLua(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        for (word in listOf(
            "local", "require", "function", "if", "nil", "then",
            "return", "elseif", "else", "end", "for", "do",
            "break", "while", "repeat", "until", "not", "true",
            "false", "or", "in", "pairs", "print", "tostring",
            "type", "pcall", "goto", "tonumber", "ipairs",
            "error", "assert", "select", "next"
        )) {
            assertTrue(words.contains(word))
        }
        // Library and table names stay plain this version,
        // like Swift types.
        assertTrue(!words.contains("string"))
        assertTrue(!words.contains("mod"))
        assertTrue(!words.contains("who"))
        assertTrue(!words.contains("done"))
    }

    @Test
    fun luaStrings() {
        val text = "s = \"hello\"; t = 'world'; u = \"with -- inside\";"
        val spans = highlightLua(text)
        assertEquals(3, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"hello\""
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "'world'"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"with -- inside\""
        })
        assertTrue(spans.none { it.kind == PythonSpanKind.Comment })
        // An escaped quote does not end the string early.
        val escaped = "s = \"it\\\"s\";"
        val escapedSpans = highlightLua(escaped)
        assertEquals(1, escapedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(escapedSpans.any {
            it.kind == PythonSpanKind.String &&
                escaped.substring(it.start, it.end) == "\"it\\\"s\""
        })
        val escapedSingle = "s = 'it\\'s';"
        val escapedSingleSpans = highlightLua(escapedSingle)
        assertEquals(1, escapedSingleSpans.count { it.kind == PythonSpanKind.String })
        // A keyword inside a string is not code.
        val inside = "s = \"local end\";"
        val insideSpans = highlightLua(inside)
        assertEquals(1, insideSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(insideSpans.none {
            inside.substring(it.start, it.end) == "local"
        })
        // A long-bracket opener inside a short string is
        // just text.
        val bracketInside = "s = \"--[[ not a comment\";"
        val bracketSpans = highlightLua(bracketInside)
        assertEquals(1, bracketSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(bracketSpans.none { it.kind == PythonSpanKind.Comment })
    }

    @Test
    fun luaShortStringStaysOnItsLine() {
        // Unlike Ruby and PHP, a Lua short string cannot span
        // lines: the unclosed string ends at the line end, and
        // the next line dyes as code again.
        val text = "s = \"first\nlocal x = 1"
        val spans = highlightLua(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"first"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "local"
        })
        // The same for a single-quoted string.
        val single = "s = 'first\nlocal y = 2"
        val singleSpans = highlightLua(single)
        assertEquals(1, singleSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(singleSpans.any {
            it.kind == PythonSpanKind.String &&
                single.substring(it.start, it.end) == "'first"
        })
        assertTrue(singleSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                single.substring(it.start, it.end) == "local"
        })
    }

    @Test
    fun luaLongStrings() {
        val text = "s = [[hello\nworld]]\nlocal x = 1"
        val spans = highlightLua(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "[[hello\nworld]]"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "local"
        })
        // A keyword inside a long string is not code.
        val inside = "s = [[local end]]"
        val insideSpans = highlightLua(inside)
        assertEquals(1, insideSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(insideSpans.none {
            inside.substring(it.start, it.end) == "local"
        })
        // A long string never nests: the first closer of the
        // right level ends it, and the rest is code again.
        val nested = "s = [[a [[b]] c]]\nlocal x = 1"
        val nestedSpans = highlightLua(nested)
        assertTrue(nestedSpans.any {
            it.kind == PythonSpanKind.String &&
                nested.substring(it.start, it.end) == "[[a [[b]]"
        })
        assertTrue(nestedSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                nested.substring(it.start, it.end) == "local"
        })
        // An unclosed long string runs to the end of the file.
        val unclosed = "s = [[never closed\nlocal x = 1"
        val unclosedSpans = highlightLua(unclosed)
        assertEquals(1, unclosedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(unclosedSpans.none {
            it.kind == PythonSpanKind.Keyword &&
                unclosed.substring(it.start, it.end) == "local"
        })
    }

    @Test
    fun luaLongStringLevels() {
        // A level-2 long string only closes at a level-2 closer.
        val text = "s = [==[ has [[ inside ]==]\nlocal x = 1"
        val spans = highlightLua(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "[==[ has [[ inside ]==]"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "local"
        })
        // A level-0 closer does not close a level-0 opener's
        // longer cousin: '[[a]==]' never closes at all.
        val mismatch = "s = [[a]==]\nlocal x = 1"
        val mismatchSpans = highlightLua(mismatch)
        assertEquals(1, mismatchSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(mismatchSpans.none {
            it.kind == PythonSpanKind.Keyword &&
                mismatch.substring(it.start, it.end) == "local"
        })
        // A level-1 long string closes at its own level.
        val one = "s = [=[ one level ]=]\nlocal y = 2"
        val oneSpans = highlightLua(one)
        assertTrue(oneSpans.any {
            it.kind == PythonSpanKind.String &&
                one.substring(it.start, it.end) == "[=[ one level ]=]"
        })
        assertTrue(oneSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                one.substring(it.start, it.end) == "local"
        })
        // A '[' that opens no long string is plain punctuation.
        val plain = "local t = { 1, 2 }"
        assertTrue(highlightLua(plain).none {
            it.kind == PythonSpanKind.String
        })
    }

    @Test
    fun luaComments() {
        val text = "-- a line comment\nlocal x = 1 -- trailing"
        val spans = highlightLua(text)
        assertEquals(2, spans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Comment &&
                text.substring(it.start, it.end) == "-- a line comment"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Comment &&
                text.substring(it.start, it.end) == "-- trailing"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "local"
        })
        // A keyword inside a comment is not code.
        val inside = "-- local end\nlocal x = 1"
        val insideSpans = highlightLua(inside)
        assertEquals(1, insideSpans.count { it.kind == PythonSpanKind.Keyword })
        // A block comment spans lines.
        val block = "--[[ a block\nwith local inside ]]\nlocal y = 2"
        val blockSpans = highlightLua(block)
        assertEquals(1, blockSpans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(blockSpans.any {
            it.kind == PythonSpanKind.Comment &&
                block.substring(it.start, it.end) == "--[[ a block\nwith local inside ]]"
        })
        assertTrue(blockSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                block.substring(it.start, it.end) == "local"
        })
        // A '--' inside a string is not a comment.
        val inString = "s = \"not -- a comment\""
        val inStringSpans = highlightLua(inString)
        assertTrue(inStringSpans.none { it.kind == PythonSpanKind.Comment })
    }

    @Test
    fun luaBlockCommentLevels() {
        // A level-1 closer does not close a level-2 block comment.
        val text = "--[==[\n]=]\nlocal x = 1\n]==]\nlocal y = 2"
        val spans = highlightLua(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.Comment })
        assertEquals(
            1,
            spans.count {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "local"
            }
        )
        // '---[[' is a line comment, not a block comment: the
        // next line dyes as code again.
        val triple = "---[[ not a block\nlocal z = 3"
        val tripleSpans = highlightLua(triple)
        assertEquals(1, tripleSpans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(tripleSpans.any {
            it.kind == PythonSpanKind.Comment &&
                triple.substring(it.start, it.end) == "---[[ not a block"
        })
        assertTrue(tripleSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                triple.substring(it.start, it.end) == "local"
        })
        // An unclosed block comment runs to the end of the file.
        val unclosed = "--[[ never closed\nlocal x = 1"
        val unclosedSpans = highlightLua(unclosed)
        assertEquals(1, unclosedSpans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(unclosedSpans.none {
            it.kind == PythonSpanKind.Keyword &&
                unclosed.substring(it.start, it.end) == "local"
        })
    }

    @Test
    fun luaWholeWordOnly() {
        val text = "localize = 1\nendif = 2\nformat = 3\nendless = 4\n" +
            "returnValue = 5\nLocal = 6\nFunction = 7\nTrue = 8\n" +
            "local x = 1"
        val spans = highlightLua(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        assertTrue(!words.contains("localize"))
        assertTrue(!words.contains("endif"))
        assertTrue(!words.contains("format"))
        assertTrue(!words.contains("endless"))
        assertTrue(!words.contains("returnValue"))
        assertTrue(!words.contains("Local"))
        assertTrue(!words.contains("Function"))
        assertTrue(!words.contains("True"))
        assertTrue(words.contains("local"))
    }

    @Test
    fun luaNumbersPlain() {
        val text = "local a = 42\nlocal b = 0xFF\nlocal c = 0x1p-2\n" +
            "local d = 1.5\nlocal e = 1e10\nlocal f = .5\nlocal g = 5."
        val spans = highlightLua(text)
        assertEquals(7, spans.count { it.kind == PythonSpanKind.Keyword })
        for (num in listOf("42", "0xFF", "0x1p-2", "1.5", "1e10", ".5", "5.")) {
            assertTrue(spans.none {
                text.substring(it.start, it.end) == num
            })
        }
    }

    @Test
    fun luaOperatorsPlain() {
        val text = "local a = 1 .. 2\nlocal b = \"x\" .. \"y\"\n" +
            "local function f(...) return ... end"
        val spans = highlightLua(text)
        assertEquals(2, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == ".."
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "..."
        })
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        assertTrue(words.contains("local"))
        assertTrue(words.contains("function"))
        assertTrue(words.contains("return"))
        assertTrue(words.contains("end"))
    }

    @Test
    fun luaEmptyAndTrailingKeyword() {
        assertTrue(highlightLua("").isEmpty())
        assertTrue(highlightLua("   ").isEmpty())
        // A keyword at the end of the file, with no trailing
        // space, still dyes.
        val spans = highlightLua("x = 1\nreturn")
        assertEquals(1, spans.size)
        assertEquals(PythonSpanKind.Keyword, spans[0].kind)
        assertEquals(6, spans[0].start)
        assertEquals(12, spans[0].end)
    }

    @Test
    fun csharpResolve() {
        assertEquals(
            SyntaxLanguage.CSHARP,
            resolveSyntaxLanguage("Program.cs", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.CSHARP,
            resolveSyntaxLanguage("PROGRAM.CS", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("Program.cs.bak", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.LUA,
            resolveSyntaxLanguage("main.lua", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PYTHON,
            resolveSyntaxLanguage("main.py", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.CSHARP,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.CSHARP)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("Program.cs", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            SyntaxLanguage.CSHARP,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.CSHARP)
        )
        val text = "using System;"
        assertTrue(spansForLanguage(text, SyntaxLanguage.CSHARP).isNotEmpty())
        assertTrue(spansForLanguage(text, SyntaxLanguage.PLAIN).isEmpty())
    }

    @Test
    fun csharpKeywords() {
        val text = "using System;\n" +
            "namespace Demo {\n" +
            "  public class Greeter {\n" +
            "    private readonly string name;\n" +
            "    public const int Max = 42;\n" +
            "    public string SayHello() {\n" +
            "      if (name == null) return \"nobody\";\n" +
            "      else done = false;\n" +
            "      bool done = false;\n" +
            "      foreach (var c in name) {\n" +
            "        if (c == 'x') continue;\n" +
            "      }\n" +
            "      for (int i = 0; i < 3; i++) { }\n" +
            "      while (!done) { done = true; }\n" +
            "      do { } while (false);\n" +
            "      var list = new System.Collections.Generic.List<int>();\n" +
            "      return this.name;\n" +
            "    }\n" +
            "    public int Value { get; set; }\n" +
            "    public void Reset() { }\n" +
            "    public async System.Threading.Tasks.Task Run() {\n" +
            "      await System.Threading.Tasks.Task.Delay(1);\n" +
            "    }\n" +
            "  }\n" +
            "}\n"
        val spans = highlightCSharp(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        for (word in listOf(
            "using", "namespace", "class", "public", "private",
            "void", "int", "string", "bool", "var", "if",
            "else", "for", "foreach", "while", "do", "return",
            "new", "this", "null", "true", "false", "async",
            "await", "get", "set", "const", "readonly"
        )) {
            assertTrue(words.contains(word))
        }
        // Type names stay plain this version, like Swift types.
        assertTrue(!words.contains("String"))
        assertTrue(!words.contains("Console"))
        assertTrue(!words.contains("Greeter"))
        assertTrue(!words.contains("name"))
        assertTrue(!words.contains("Task"))
    }

    @Test
    fun csharpStrings() {
        val text = "s = \"hello\"; t = \"with // inside\"; u = \"with using inside\";"
        val spans = highlightCSharp(text)
        assertEquals(3, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"hello\""
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"with // inside\""
        })
        assertTrue(spans.none { it.kind == PythonSpanKind.Comment })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "using"
        })
        // An escaped quote does not end the string early.
        val escaped = "s = \"it\\\"s\";"
        val escapedSpans = highlightCSharp(escaped)
        assertEquals(1, escapedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(escapedSpans.any {
            it.kind == PythonSpanKind.String &&
                escaped.substring(it.start, it.end) == "\"it\\\"s\""
        })
        // Backslash-u and backslash-x escapes are one escape,
        // so the quote they spell never ends the string.
        val unicode = "s = \"A\\u0041B\";"
        val unicodeSpans = highlightCSharp(unicode)
        assertEquals(1, unicodeSpans.count { it.kind == PythonSpanKind.String })
    }

    @Test
    fun csharpShortStringStaysOnItsLine() {
        // Like Swift and Go, a plain C# string cannot span
        // lines: the unclosed string ends at the line end, and
        // the next line dyes as code again.
        val text = "s = \"first\nusing System;"
        val spans = highlightCSharp(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"first"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "using"
        })
    }

    @Test
    fun csharpVerbatimStrings() {
        // A verbatim string may span lines, and a backslash in
        // it is plain text, not an escape.
        val text = "s = @\"C:\\new\\file\";\nt = @\"line1\nline2\";"
        val spans = highlightCSharp(text)
        assertEquals(2, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "@\"C:\\new\\file\""
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "@\"line1\nline2\""
        })
        // A doubled quote inside a verbatim string does not
        // end it early.
        val doubled = "s = @\"say \"\"hi\"\" now\";"
        val doubledSpans = highlightCSharp(doubled)
        assertEquals(1, doubledSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(doubledSpans.any {
            it.kind == PythonSpanKind.String &&
                doubled.substring(it.start, it.end) == "@\"say \"\"hi\"\" now\""
        })
        // A comment opener inside a verbatim string is text.
        val commentInside = "s = @\"not // a comment\";"
        val commentSpans = highlightCSharp(commentInside)
        assertEquals(1, commentSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(commentSpans.none { it.kind == PythonSpanKind.Comment })
    }

    @Test
    fun csharpInterpolatedStrings() {
        // The whole interpolated string is one green span,
        // hole and all.
        val text = "s = \$\"Hello {name}!\";"
        val spans = highlightCSharp(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\$\"Hello {name}!\""
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "name"
        })
        // Doubled braces are literal braces, not a hole.
        val escaped = "s = \$\"{{not interp}} {name}\";"
        val escapedSpans = highlightCSharp(escaped)
        assertEquals(1, escapedSpans.count { it.kind == PythonSpanKind.String })
        // A nested interpolated string stays inside the hole.
        val nested = "s = \$\"outer {\$\"inner {name}\"} end\";"
        val nestedSpans = highlightCSharp(nested)
        assertEquals(1, nestedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(nestedSpans.any {
            it.kind == PythonSpanKind.String &&
                nested.substring(it.start, it.end) ==
                    "\$\"outer {\$\"inner {name}\"} end\""
        })
        // Format and alignment live inside the hole.
        val formatted = "s = \$\"{v:N2}|{v,5}\";"
        val formattedSpans = highlightCSharp(formatted)
        assertEquals(1, formattedSpans.count { it.kind == PythonSpanKind.String })
        // Both orders of verbatim interpolated work.
        val first = "s = \$@\"C:\\{name}\\x.txt\";"
        assertEquals(
            1,
            highlightCSharp(first).count { it.kind == PythonSpanKind.String }
        )
        val second = "s = @\$\"D:\\{name}\\y.txt\";"
        assertEquals(
            1,
            highlightCSharp(second).count { it.kind == PythonSpanKind.String }
        )
        // A verbatim interpolated string may span lines.
        val multi = "s = \$@\"line1 {name}\nline2\";"
        assertEquals(
            1,
            highlightCSharp(multi).count { it.kind == PythonSpanKind.String }
        )
    }

    @Test
    fun csharpRawStrings() {
        // A raw string is one green span, quotes inside and all.
        val text = "s = \"\"\"single \"quotes\" inside\"\"\";"
        val spans = highlightCSharp(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"\"\"single \"quotes\" inside\"\"\""
        })
        // A four-quote raw string can hold a triple quote.
        val four = "s = \"\"\"\"triple \"inside\" quotes\"\"\"\";"
        val fourSpans = highlightCSharp(four)
        assertEquals(1, fourSpans.count { it.kind == PythonSpanKind.String })
        // A keyword inside a raw string is not code.
        assertTrue(fourSpans.none {
            four.substring(it.start, it.end) == "inside"
        })
        // A multi-line raw string is one span.
        val multi = "s = \"\"\"\nhello \"quoted\" world\n\"\"\";"
        assertEquals(
            1,
            highlightCSharp(multi).count { it.kind == PythonSpanKind.String }
        )
        // An interpolated raw string is one span.
        val interp = "s = \$\"\"\"\nHello {name}\n\"\"\";"
        assertEquals(
            1,
            highlightCSharp(interp).count { it.kind == PythonSpanKind.String }
        )
        // With two dollars, doubled braces are the hole and a
        // single brace is literal text.
        val doubleDollar = "s = \$\$\"\"\"Hello {{name}} is {name}\"\"\";"
        val doubleSpans = highlightCSharp(doubleDollar)
        assertEquals(1, doubleSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(doubleSpans.any {
            it.kind == PythonSpanKind.String &&
                doubleDollar.substring(it.start, it.end) ==
                    "\$\$\"\"\"Hello {{name}} is {name}\"\"\""
        })
        // An unclosed raw string runs to the end of the file.
        val unclosed = "s = \"\"\"never closed"
        val unclosedSpans = highlightCSharp(unclosed)
        assertEquals(1, unclosedSpans.count { it.kind == PythonSpanKind.String })
    }

    @Test
    fun csharpChars() {
        val text = "a = 'x'; b = '\\n'; c = '\\u0041'; d = '\\x41';"
        val spans = highlightCSharp(text)
        assertEquals(4, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "'x'"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "'\\u0041'"
        })
        // Two chars in one literal is not a character
        // literal at all.
        val two = "c = 'ab';"
        val twoSpans = highlightCSharp(two)
        assertTrue(twoSpans.none { it.kind == PythonSpanKind.String })
    }

    @Test
    fun csharpComments() {
        val text = "// line with \"quote\" and using inside\n" +
            "int a = 1; // trailing\n" +
            "/* block with \"string\" and using inside */\n" +
            "int b = 2;"
        val spans = highlightCSharp(text)
        assertEquals(3, spans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Comment &&
                text.substring(it.start, it.end) ==
                    "// line with \"quote\" and using inside"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "using"
        })
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }
        assertEquals(2, words.count { it == "int" })
        // Block comments do not nest: the first closer ends
        // it, and the code after it dyes as code again.
        val nested = "/* outer /* inner */ int y = 2"
        val nestedSpans = highlightCSharp(nested)
        assertEquals(1, nestedSpans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(nestedSpans.any {
            it.kind == PythonSpanKind.Comment &&
                nested.substring(it.start, it.end) == "/* outer /* inner */"
        })
        assertTrue(nestedSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                nested.substring(it.start, it.end) == "int"
        })
        // A comment opener inside a string is text.
        val inside = "s = \"http://x\";"
        val insideSpans = highlightCSharp(inside)
        assertEquals(1, insideSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(insideSpans.none { it.kind == PythonSpanKind.Comment })
        // An unclosed block comment runs to the end.
        val unclosed = "int a = 1;\n/* never closed"
        val unclosedSpans = highlightCSharp(unclosed)
        assertEquals(1, unclosedSpans.count { it.kind == PythonSpanKind.Comment })
    }

    @Test
    fun csharpVerbatimIdentifiers() {
        val text = "string @class = \"x\";\nstring @event = \"y\";\n" +
            "string @int = \"z\";\nclass Plain { }"
        val spans = highlightCSharp(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }
        assertEquals(1, words.count { it == "class" })
        assertTrue(!words.contains("event"))
        assertTrue(!words.contains("int"))
        assertEquals(3, spans.count { it.kind == PythonSpanKind.String })
    }

    @Test
    fun csharpWholeWordOnly() {
        val text = "using1 = 1\nformat = 2\nclassName = 3\ngo1 = 4\n" +
            "String s = \"x\"\nusing System;"
        val spans = highlightCSharp(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        assertTrue(!words.contains("using1"))
        assertTrue(!words.contains("format"))
        assertTrue(!words.contains("className"))
        assertTrue(!words.contains("go1"))
        assertTrue(!words.contains("String"))
        assertTrue(words.contains("using"))
    }

    @Test
    fun csharpNumbersPlain() {
        val text = "int a = 42\nint b = 0xFF\nint c = 0b101\n" +
            "long d = 1_000L\ndouble e = 1e10\ndouble f = .5\n" +
            "float g = 1.5f\ndecimal h = 2.5m\nuint i = 7u\nlong j = 1L"
        val spans = highlightCSharp(text)
        assertEquals(10, spans.count { it.kind == PythonSpanKind.Keyword })
        for (num in listOf(
            "42", "0xFF", "0b101", "1_000L", "1e10", ".5",
            "1.5f", "2.5m", "7u", "1L"
        )) {
            assertTrue(spans.none {
                text.substring(it.start, it.end) == num
            })
        }
    }

    @Test
    fun csharpOperatorsPlain() {
        val text = "var f = x => x + 1;\nvar g = a?.b;\nvar h = c ?? d;"
        val spans = highlightCSharp(text)
        assertEquals(3, spans.count { it.kind == PythonSpanKind.Keyword })
        for (op in listOf("=>", "?.", "??")) {
            assertTrue(spans.none {
                text.substring(it.start, it.end) == op
            })
        }
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        assertTrue(words.contains("var"))
    }

    @Test
    fun csharpEmptyAndTrailingKeyword() {
        assertTrue(highlightCSharp("").isEmpty())
        assertTrue(highlightCSharp("   ").isEmpty())
        // A keyword at the end of the file, with no trailing
        // space, still dyes.
        val spans = highlightCSharp("x = 1\nreturn")
        assertEquals(1, spans.size)
        assertEquals(PythonSpanKind.Keyword, spans[0].kind)
        assertEquals(6, spans[0].start)
        assertEquals(12, spans[0].end)
    }

    @Test
    fun dartResolve() {
        assertEquals(
            SyntaxLanguage.DART,
            resolveSyntaxLanguage("main.dart", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.DART,
            resolveSyntaxLanguage("MAIN.DART", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("main.dart.bak", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.CSHARP,
            resolveSyntaxLanguage("Program.cs", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PYTHON,
            resolveSyntaxLanguage("main.py", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.DART,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.DART)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("main.dart", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            SyntaxLanguage.DART,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.DART)
        )
        val text = "class Greeter { }"
        assertTrue(spansForLanguage(text, SyntaxLanguage.DART).isNotEmpty())
        assertTrue(spansForLanguage(text, SyntaxLanguage.PLAIN).isEmpty())
    }

    @Test
    fun dartKeywords() {
        val text = "import 'dart:math' show pi;\n" +
            "class Greeter {\n" +
            "  final String name;\n" +
            "  const Greeter(this.name);\n" +
            "  String greet() {\n" +
            "    if (name.isEmpty) return 'nobody';\n" +
            "    else return 'hi';\n" +
            "    for (var i = 0; i < 3; i++) { }\n" +
            "    while (true) { break; }\n" +
            "    return name;\n" +
            "  }\n" +
            "  static void reset() { }\n" +
            "  late int count;\n" +
            "}\n" +
            "void main() {\n" +
            "  var g = Greeter('World');\n" +
            "  final list = <int>[1, 2];\n" +
            "  print(g.greet());\n" +
            "}\n"
        val spans = highlightDart(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        for (word in listOf(
            "import", "show", "class", "final", "String",
            "const", "this", "if", "return", "else",
            "for", "var", "while", "true", "break",
            "static", "void", "late", "int"
        )) {
            assertTrue(words.contains(word))
        }
        // Type names stay plain this version, like Swift types —
        // except String, which the brief names as a keyword.
        assertTrue(!words.contains("Greeter"))
        assertTrue(!words.contains("Widget"))
        assertTrue(!words.contains("name"))
        assertTrue(!words.contains("print"))
        assertTrue(!words.contains("pi"))
    }

    @Test
    fun dartStrings() {
        val text = "s = \"hello\"; t = \"with // inside\"; u = \"with class inside\";"
        val spans = highlightDart(text)
        assertEquals(3, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"hello\""
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"with // inside\""
        })
        assertTrue(spans.none { it.kind == PythonSpanKind.Comment })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "class"
        })
        // An escaped quote does not end the string early.
        val escaped = "s = 'it\\'s';"
        val escapedSpans = highlightDart(escaped)
        assertEquals(1, escapedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(escapedSpans.any {
            it.kind == PythonSpanKind.String &&
                escaped.substring(it.start, it.end) == "'it\\'s'"
        })
        // Backslash-u and backslash-x escapes are one escape,
        // so the quote they spell never ends the string.
        val unicode = "s = \"A\\u0041B\";"
        val unicodeSpans = highlightDart(unicode)
        assertEquals(1, unicodeSpans.count { it.kind == PythonSpanKind.String })
        // A single-quoted word is a string in Dart, even more
        // than one char long — Dart has no character literals.
        val multi = "s = 'ab';"
        val multiSpans = highlightDart(multi)
        assertEquals(1, multiSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(multiSpans.any {
            it.kind == PythonSpanKind.String &&
                multi.substring(it.start, it.end) == "'ab'"
        })
    }

    @Test
    fun dartShortStringStaysOnItsLine() {
        // Like C#, Swift and Go, a plain Dart string cannot
        // span lines: the unclosed string ends at the line end,
        // and the next line dyes as code again.
        val text = "s = \"first\nimport 'dart:math';"
        val spans = highlightDart(text)
        assertEquals(2, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"first"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "'dart:math'"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "import"
        })
    }

    @Test
    fun dartTripleStrings() {
        // A triple-quoted string is one green span, quotes
        // inside and all.
        val text = "s = '''single 'quotes' inside''';"
        val spans = highlightDart(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) ==
                    "'''single 'quotes' inside'''"
        })
        // A triple-quoted string may span lines.
        val multi = "s = '''line1\nline2''';"
        assertEquals(
            1,
            highlightDart(multi).count { it.kind == PythonSpanKind.String }
        )
        // A keyword inside a triple-quoted string is not code.
        val keywordInside = "s = \"\"\"class for return\"\"\";"
        val keywordSpans = highlightDart(keywordInside)
        assertEquals(1, keywordSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(keywordSpans.none { it.kind == PythonSpanKind.Keyword })
        // An unclosed triple-quoted string runs to the end.
        val unclosed = "s = '''never closed"
        val unclosedSpans = highlightDart(unclosed)
        assertEquals(1, unclosedSpans.count { it.kind == PythonSpanKind.String })
    }

    @Test
    fun dartRawStrings() {
        // A raw string is one green span, and a backslash in
        // it is plain text, not an escape.
        val text = "s = r'C:\\path\\note';"
        val spans = highlightDart(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "r'C:\\path\\note'"
        })
        // A raw string never interpolates: the dollar-brace
        // inside is literal text.
        val interp = "s = r'\${name} stays literal';"
        val interpSpans = highlightDart(interp)
        assertEquals(1, interpSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(interpSpans.any {
            it.kind == PythonSpanKind.String &&
                interp.substring(it.start, it.end) == "r'\${name} stays literal'"
        })
        // A raw triple-quoted string may span lines.
        val multi = "s = r'''line1\nline2''';"
        assertEquals(
            1,
            highlightDart(multi).count { it.kind == PythonSpanKind.String }
        )
    }

    @Test
    fun dartInterpolatedStrings() {
        // The whole interpolated string is one green span,
        // hole and all.
        val text = "s = \"Hello \$name!\";"
        val spans = highlightDart(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"Hello \$name!\""
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "name"
        })
        // A braced hole is one span too.
        val braced = "s = \"You have \${1 + 2} messages\";"
        assertEquals(
            1,
            highlightDart(braced).count { it.kind == PythonSpanKind.String }
        )
        // A nested string stays inside the hole.
        val nested = "s = \"outer \${'inner \$name'} end\";"
        val nestedSpans = highlightDart(nested)
        assertEquals(1, nestedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(nestedSpans.any {
            it.kind == PythonSpanKind.String &&
                nested.substring(it.start, it.end) ==
                    "\"outer \${'inner \$name'} end\""
        })
        // An escaped dollar is literal text inside the string.
        val escaped = "s = \"price \\\$5 and \$count items\";"
        assertEquals(
            1,
            highlightDart(escaped).count { it.kind == PythonSpanKind.String }
        )
        // A map literal inside the hole stays inside.
        val mapHole = "s = \"\${{'a': 1}}\";"
        assertEquals(
            1,
            highlightDart(mapHole).count { it.kind == PythonSpanKind.String }
        )
    }

    @Test
    fun dartComments() {
        val text = "// line with \"quote\" and class inside\n" +
            "int a = 1; // trailing\n" +
            "/* block with \"string\" and class inside */\n" +
            "int b = 2;"
        val spans = highlightDart(text)
        assertEquals(3, spans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Comment &&
                text.substring(it.start, it.end) ==
                    "// line with \"quote\" and class inside"
        })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "class"
        })
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }
        assertEquals(2, words.count { it == "int" })
        // Dart block comments nest, like Rust and Swift: the
        // first closer only ends the inner comment, and the
        // code after the outer closer dyes as code again.
        val nested = "/* outer /* inner */ still comment */ int y = 2"
        val nestedSpans = highlightDart(nested)
        assertEquals(1, nestedSpans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(nestedSpans.any {
            it.kind == PythonSpanKind.Comment &&
                nested.substring(it.start, it.end) ==
                    "/* outer /* inner */ still comment */"
        })
        assertTrue(nestedSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                nested.substring(it.start, it.end) == "int"
        })
        // A comment opener inside a string is text.
        val inside = "s = \"http://x\";"
        val insideSpans = highlightDart(inside)
        assertEquals(1, insideSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(insideSpans.none { it.kind == PythonSpanKind.Comment })
        // An unclosed block comment runs to the end.
        val unclosed = "int a = 1;\n/* never closed"
        val unclosedSpans = highlightDart(unclosed)
        assertEquals(1, unclosedSpans.count { it.kind == PythonSpanKind.Comment })
    }

    @Test
    fun dartAnnotations() {
        val text = "class Foo {\n" +
            "  @override\n" +
            "  String toString() => 'x';\n" +
            "}\n" +
            "@deprecated\n" +
            "class Old { }"
        val spans = highlightDart(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }
        assertEquals(2, words.count { it == "class" })
        assertTrue(words.contains("@override"))
        assertTrue(words.contains("@deprecated"))
        assertTrue(words.contains("String"))
        assertTrue(!words.contains("override"))
        assertTrue(!words.contains("deprecated"))
    }

    @Test
    fun dartWholeWordOnly() {
        val text = "classic = 1\nformat = 2\nvariable = 3\nimported = 4\n" +
            "Class c = 5\nFinal f = 6\ntype = 7\nof = 8\n" +
            "class Plain { }"
        val spans = highlightDart(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        assertTrue(!words.contains("classic"))
        assertTrue(!words.contains("format"))
        assertTrue(!words.contains("variable"))
        assertTrue(!words.contains("imported"))
        assertTrue(!words.contains("Class"))
        assertTrue(!words.contains("Final"))
        assertTrue(!words.contains("type"))
        assertTrue(!words.contains("of"))
        assertEquals(1, words.count { it == "class" })
    }

    @Test
    fun dartDollarIdentifier() {
        // A dollar is part of a Dart identifier, so the
        // keyword after it never dyes on its own.
        val text = "\$class = 1\n\$foo = 2\nclass Plain { }"
        val spans = highlightDart(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }
        assertEquals(1, words.count { it == "class" })
        assertTrue(!words.contains("\$class"))
        assertTrue(!words.contains("\$foo"))
    }

    @Test
    fun dartNumbersPlain() {
        val text = "int a = 42\ndouble b = 0xFF\nint c = 1_000\n" +
            "double d = 1e10\nvar e = 1.5"
        val spans = highlightDart(text)
        assertEquals(5, spans.count { it.kind == PythonSpanKind.Keyword })
        for (num in listOf(
            "42", "0xFF", "1_000", "1e10", "1.5"
        )) {
            assertTrue(spans.none {
                text.substring(it.start, it.end) == num
            })
        }
    }

    @Test
    fun dartOperatorsPlain() {
        val text = "var f = (x) => x + 1;\nvar g = a?.b;\nvar h = c ?? d;\n" +
            "var i = list..add(1);\nvar j = [...list];"
        val spans = highlightDart(text)
        assertEquals(5, spans.count { it.kind == PythonSpanKind.Keyword })
        for (op in listOf("=>", "?.", "??", "..", "...")) {
            assertTrue(spans.none {
                text.substring(it.start, it.end) == op
            })
        }
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        assertTrue(words.contains("var"))
    }

    @Test
    fun dartEmptyAndTrailingKeyword() {
        assertTrue(highlightDart("").isEmpty())
        assertTrue(highlightDart("   ").isEmpty())
        // A keyword at the end of the file, with no trailing
        // space, still dyes.
        val spans = highlightDart("x = 1\nreturn")
        assertEquals(1, spans.size)
        assertEquals(PythonSpanKind.Keyword, spans[0].kind)
        assertEquals(6, spans[0].start)
        assertEquals(12, spans[0].end)
    }

    @Test
    fun groovyResolve() {
        assertEquals(
            SyntaxLanguage.GROOVY,
            resolveSyntaxLanguage("build.gradle", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.GROOVY,
            resolveSyntaxLanguage("BUILD.GRADLE", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("build.gradle.bak", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.DART,
            resolveSyntaxLanguage("main.dart", SyntaxLanguage.AUTO)
        )
        // This version only claims .gradle, not .groovy.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("Main.groovy", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PYTHON,
            resolveSyntaxLanguage("main.py", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.GROOVY,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.GROOVY)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("build.gradle", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            SyntaxLanguage.GROOVY,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.GROOVY)
        )
        val text = "def greet(String name) { }"
        assertTrue(spansForLanguage(text, SyntaxLanguage.GROOVY).isNotEmpty())
        assertTrue(spansForLanguage(text, SyntaxLanguage.PLAIN).isEmpty())
    }

    @Test
    fun groovyKeywords() {
        val text = "import groovy.transform.CompileStatic\n" +
            "class Helper {\n" +
            "  static int count = 0\n" +
            "  void run() {\n" +
            "    def list = [1, 2, 3]\n" +
            "    for (item in list) {\n" +
            "      if (item > 1) println item\n" +
            "      else println 'small'\n" +
            "    }\n" +
            "    while (count < 10) { count++ }\n" +
            "    return count\n" +
            "  }\n" +
            "}\n" +
            "trait Flyable { String fly() { return 'flying' } }\n" +
            "def s = 'a' as String\n" +
            "assert s instanceof String\n"
        val spans = highlightGroovy(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        for (word in listOf(
            "import", "class", "static", "int", "void",
            "def", "for", "in", "if", "else",
            "while", "return", "trait", "String", "as",
            "instanceof"
        )) {
            assertTrue(words.contains(word))
        }
        // Type names stay plain this version, like Swift types —
        // except String, which the brief names as a built-in.
        assertTrue(!words.contains("Helper"))
        assertTrue(!words.contains("Flyable"))
        assertTrue(!words.contains("CompileStatic"))
        assertTrue(!words.contains("println"))
        assertTrue(!words.contains("count"))
    }

    @Test
    fun groovyStrings() {
        val text = "s = \"hello\"; t = \"with // inside\"; u = \"with class inside\";"
        val spans = highlightGroovy(text)
        assertEquals(3, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"hello\""
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"with // inside\""
        })
        assertTrue(spans.none { it.kind == PythonSpanKind.Comment })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "class"
        })
        // An escaped quote does not end the string early.
        val escaped = "s = 'it\\'s';"
        val escapedSpans = highlightGroovy(escaped)
        assertEquals(1, escapedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(escapedSpans.any {
            it.kind == PythonSpanKind.String &&
                escaped.substring(it.start, it.end) == "'it\\'s'"
        })
        // A single-quoted word is a string in Groovy, even more
        // than one char long — Groovy has no character literals.
        val multi = "s = 'ab';"
        val multiSpans = highlightGroovy(multi)
        assertEquals(1, multiSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(multiSpans.any {
            it.kind == PythonSpanKind.String &&
                multi.substring(it.start, it.end) == "'ab'"
        })
        // A single-quoted string never interpolates: the dollar
        // stays literal text inside the one green span.
        val plain = "s = 'Hello \$name';"
        val plainSpans = highlightGroovy(plain)
        assertEquals(1, plainSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(plainSpans.any {
            it.kind == PythonSpanKind.String &&
                plain.substring(it.start, it.end) == "'Hello \$name'"
        })
    }

    @Test
    fun groovyShortStringStaysOnItsLine() {
        // Like Dart, C# and Go, a plain Groovy string cannot
        // span lines: the unclosed string ends at the line end,
        // and the next line dyes as code again.
        val text = "s = \"first\ndef x = 'ok';"
        val spans = highlightGroovy(text)
        assertEquals(2, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"first"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "'ok'"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "def"
        })
    }

    @Test
    fun groovyTripleStrings() {
        // A triple-quoted string is one green span, quotes
        // inside and all.
        val text = "s = '''single 'quotes' inside''';"
        val spans = highlightGroovy(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) ==
                    "'''single 'quotes' inside'''"
        })
        // A triple-quoted string may span lines.
        val multi = "s = '''line1\nline2''';"
        assertEquals(
            1,
            highlightGroovy(multi).count { it.kind == PythonSpanKind.String }
        )
        // A keyword inside a triple-quoted string is not code.
        val keywordInside = "s = \"\"\"class for return\"\"\";"
        val keywordSpans = highlightGroovy(keywordInside)
        assertEquals(1, keywordSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(keywordSpans.none { it.kind == PythonSpanKind.Keyword })
        // A triple-single-quoted string never interpolates:
        // the hole stays literal text inside the one span.
        val noInterp = "s = '''two \${name} here''';"
        val noInterpSpans = highlightGroovy(noInterp)
        assertEquals(1, noInterpSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(noInterpSpans.any {
            it.kind == PythonSpanKind.String &&
                noInterp.substring(it.start, it.end) == "'''two \${name} here'''"
        })
        // An unclosed triple-quoted string runs to the end.
        val unclosed = "s = '''never closed"
        val unclosedSpans = highlightGroovy(unclosed)
        assertEquals(1, unclosedSpans.count { it.kind == PythonSpanKind.String })
    }

    @Test
    fun groovyInterpolatedStrings() {
        // A GString is one green span, hole and all.
        val text = "s = \"Hello \${name}!\";"
        val spans = highlightGroovy(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"Hello \${name}!\""
        })
        // A hole with braces inside (a map literal) stays
        // inside the string, and a nested string inside the
        // hole never ends the outer string early.
        val nested = "s = \"hi \${user.name} \${[a: 1]['a']} \${'x'}\";"
        val nestedSpans = highlightGroovy(nested)
        assertEquals(1, nestedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(nestedSpans.any {
            it.kind == PythonSpanKind.String &&
                nested.substring(it.start, it.end) ==
                    "\"hi \${user.name} \${[a: 1]['a']} \${'x'}\""
        })
        // A variable interpolation needs no braces.
        val varInterp = "s = \"hi \$name\";"
        val varSpans = highlightGroovy(varInterp)
        assertEquals(1, varSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(varSpans.any {
            it.kind == PythonSpanKind.String &&
                varInterp.substring(it.start, it.end) == "\"hi \$name\""
        })
        // An escaped dollar is literal text inside the string.
        val escapedDollar = "s = \"price \\\$5 and \$count items\";"
        val dollarSpans = highlightGroovy(escapedDollar)
        assertEquals(1, dollarSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(dollarSpans.any {
            it.kind == PythonSpanKind.String &&
                escapedDollar.substring(it.start, it.end) ==
                    "\"price \\\$5 and \$count items\""
        })
    }

    @Test
    fun groovyComments() {
        val text = "// a line comment\ndef x = 1 // trailing"
        val spans = highlightGroovy(text)
        assertEquals(2, spans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Comment &&
                text.substring(it.start, it.end) == "// a line comment"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "def"
        })
        // A // inside a string is not a comment.
        val inString = "s = \"http://example.com\";"
        val inStringSpans = highlightGroovy(inString)
        assertTrue(inStringSpans.none { it.kind == PythonSpanKind.Comment })
        // A block comment is one gray span, quotes inside and all.
        val block = "/* block 'quote' and \"quote\" */\ndef y = 2;"
        val blockSpans = highlightGroovy(block)
        assertEquals(1, blockSpans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(blockSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                block.substring(it.start, it.end) == "def"
        })
        // Block comments do NOT nest in Groovy, unlike Dart:
        // the first closer ends the comment, and the code after
        // it dyes as code again.
        val nested = "/* outer /* inner */ def z = 3;"
        val nestedSpans = highlightGroovy(nested)
        assertEquals(1, nestedSpans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(nestedSpans.any {
            it.kind == PythonSpanKind.Comment &&
                nested.substring(it.start, it.end) == "/* outer /* inner */"
        })
        assertTrue(nestedSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                nested.substring(it.start, it.end) == "def"
        })
        // An unclosed block comment runs to the end.
        val unclosed = "def a = 1\n/* never closed"
        val unclosedSpans = highlightGroovy(unclosed)
        assertEquals(1, unclosedSpans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(unclosedSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                unclosed.substring(it.start, it.end) == "def"
        })
    }

    @Test
    fun groovyAnnotations() {
        val text = "@Deprecated\n@CompileStatic\nclass A { }"
        val spans = highlightGroovy(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        assertTrue(words.contains("@Deprecated"))
        assertTrue(words.contains("@CompileStatic"))
        assertTrue(words.contains("class"))
    }

    @Test
    fun groovyWholeWordOnly() {
        val text = "def defaultValue = 1\nformat imported\nClass Def VOID"
        val spans = highlightGroovy(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        assertTrue(words.contains("def"))
        assertTrue(!words.contains("default"))
        assertTrue(!words.contains("format"))
        assertTrue(!words.contains("imported"))
        assertTrue(!words.contains("Class"))
        assertTrue(!words.contains("Def"))
        assertTrue(!words.contains("VOID"))
    }

    @Test
    fun groovyDollarIdentifier() {
        // A dollar is part of the identifier in Groovy, so a
        // keyword after it never dyes on its own.
        val text = "def \$foo = 1\ndef \$class = 2\n"
        val spans = highlightGroovy(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        assertTrue(words.contains("def"))
        assertTrue(!words.contains("class"))
        assertTrue(!words.contains("\$foo"))
        assertTrue(!words.contains("\$class"))
    }

    @Test
    fun groovyNonKeywords() {
        // 'it', 'var' and 'record' are not Groovy keywords:
        // all three are legal variable names, so they stay black.
        val text = "def it = 1\ndef var = 2\ndef record = 3\n"
        val spans = highlightGroovy(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        assertEquals(setOf("def"), words)
        assertTrue(!words.contains("it"))
        assertTrue(!words.contains("var"))
        assertTrue(!words.contains("record"))
    }

    @Test
    fun groovyNumbersPlain() {
        val text = "a = 42\nb = 0xFF\nc = 0b101\nd = 1_000\ne = 1e10\nf = 1.5"
        val spans = highlightGroovy(text)
        assertTrue(spans.isEmpty())
    }

    @Test
    fun groovyOperatorsPlain() {
        val text = "a = x?.y\nb = list*.name\nc = d ?: e\nf = s ==~ /re/\ng = 1..5"
        val spans = highlightGroovy(text)
        for (op in listOf("?.", "*.", "?:", "==~", "..")) {
            assertTrue(spans.none {
                text.substring(it.start, it.end) == op
            })
        }
    }

    @Test
    fun groovyEmptyAndTrailingKeyword() {
        assertTrue(highlightGroovy("").isEmpty())
        assertTrue(highlightGroovy("   ").isEmpty())
        // A keyword at the end of the file, with no trailing
        // space, still dyes.
        val spans = highlightGroovy("x = 1\nreturn")
        assertEquals(1, spans.size)
        assertEquals(PythonSpanKind.Keyword, spans[0].kind)
        assertEquals(6, spans[0].start)
        assertEquals(12, spans[0].end)
    }

    @Test
    fun scalaResolve() {
        assertEquals(
            SyntaxLanguage.SCALA,
            resolveSyntaxLanguage("Main.scala", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.SCALA,
            resolveSyntaxLanguage("MAIN.SCALA", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("Main.scala.bak", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.GROOVY,
            resolveSyntaxLanguage("build.gradle", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.KOTLIN,
            resolveSyntaxLanguage("Main.kt", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.SCALA,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.SCALA)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("Main.scala", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            SyntaxLanguage.SCALA,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.SCALA)
        )
        val text = "def greet(name: String): String = name"
        assertTrue(spansForLanguage(text, SyntaxLanguage.SCALA).isNotEmpty())
        assertTrue(spansForLanguage(text, SyntaxLanguage.PLAIN).isEmpty())
    }

    @Test
    fun scalaKeywords() {
        val text = "import scala.collection.mutable.ListBuffer\n" +
            "sealed trait Shape\n" +
            "final case class Circle(radius: Double) extends Shape\n" +
            "object Main:\n" +
            "  val name = \"x\"\n" +
            "  var count = 0\n" +
            "  lazy val lazyValue = 42\n" +
            "  private val secret = 1\n" +
            "  protected var flag = true\n" +
            "  def greet(who: String): String =\n" +
            "    if who.isEmpty then \"nobody\"\n" +
            "    else s\"Hello \$who\"\n" +
            "  def area(s: Shape): Double = s match\n" +
            "    case Circle(r) => 3.14 * r * r\n" +
            "    case _ => 0.0\n" +
            "  def loop(): Unit =\n" +
            "    var i = 0\n" +
            "    while i < 3 do i += 1\n" +
            "    for n <- 1 to 3 do count += n\n" +
            "    for x <- List(1, 2) yield x\n" +
            "  def demo(): Unit =\n" +
            "    try throw new RuntimeException(\"boom\")\n" +
            "    catch case e: RuntimeException => println(e)\n" +
            "    finally println(\"done\")\n" +
            "  def go(): Unit =\n" +
            "    super.toString\n" +
            "    this.toString\n" +
            "    return\n"
        val spans = highlightScala(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        for (word in listOf(
            "import", "sealed", "trait", "final", "case", "class",
            "extends", "object", "val", "var", "lazy", "private",
            "protected", "def", "if", "then", "else", "match",
            "while", "do", "for", "yield", "try", "throw", "new",
            "catch", "finally", "super", "this", "return",
            "String", "Double", "Unit", "List"
        )) {
            assertTrue(words.contains(word))
        }
        // Type names stay plain this version, like Swift types —
        // except the built-in types in the table.
        assertTrue(!words.contains("Shape"))
        assertTrue(!words.contains("Circle"))
        assertTrue(!words.contains("Main"))
        assertTrue(!words.contains("RuntimeException"))
        assertTrue(!words.contains("println"))
        assertTrue(!words.contains("count"))
    }

    @Test
    fun scalaStrings() {
        val text = "s = \"hello\"; t = \"with // inside\"; u = \"with class inside\";"
        val spans = highlightScala(text)
        assertEquals(3, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"hello\""
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"with // inside\""
        })
        assertTrue(spans.none { it.kind == PythonSpanKind.Comment })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "class"
        })
        // An escaped quote does not end the string early.
        val escaped = "s = \"with \\\" quote\";"
        val escapedSpans = highlightScala(escaped)
        assertEquals(1, escapedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(escapedSpans.any {
            it.kind == PythonSpanKind.String &&
                escaped.substring(it.start, it.end) == "\"with \\\" quote\""
        })
        // A plain double-quoted string never interpolates: the
        // dollar stays literal text inside the one green span.
        val plain = "s = \"Hello \$name\";"
        val plainSpans = highlightScala(plain)
        assertEquals(1, plainSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(plainSpans.any {
            it.kind == PythonSpanKind.String &&
                plain.substring(it.start, it.end) == "\"Hello \$name\""
        })
    }

    @Test
    fun scalaShortStringStaysOnItsLine() {
        // Like Dart, C# and Groovy, a plain Scala string cannot
        // span lines: the unclosed string ends at the line end,
        // and the next line dyes as code again.
        val text = "s = \"first\ndef x = 'ok';"
        val spans = highlightScala(text)
        assertEquals(2, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"first"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "'ok'"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "def"
        })
    }

    @Test
    fun scalaTripleStrings() {
        // A triple-quoted string is one green span, quotes
        // inside and all.
        val text = "s = \"\"\"triple \"quoted\" inside\"\"\";"
        val spans = highlightScala(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) ==
                    "\"\"\"triple \"quoted\" inside\"\"\""
        })
        // A triple-quoted string may span lines.
        val multi = "s = \"\"\"line1\nline2\"\"\";"
        assertEquals(
            1,
            highlightScala(multi).count { it.kind == PythonSpanKind.String }
        )
        // A keyword inside a triple-quoted string is not code.
        val keywordInside = "s = \"\"\"class for return\"\"\";"
        val keywordSpans = highlightScala(keywordInside)
        assertEquals(1, keywordSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(keywordSpans.none { it.kind == PythonSpanKind.Keyword })
        // A plain triple-quoted string never interpolates:
        // the hole stays literal text inside the one span.
        val noInterp = "s = \"\"\"two \${name} here\"\"\";"
        val noInterpSpans = highlightScala(noInterp)
        assertEquals(1, noInterpSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(noInterpSpans.any {
            it.kind == PythonSpanKind.String &&
                noInterp.substring(it.start, it.end) == "\"\"\"two \${name} here\"\"\""
        })
        // An unclosed triple-quoted string runs to the end.
        val unclosed = "s = \"\"\"never closed"
        val unclosedSpans = highlightScala(unclosed)
        assertEquals(1, unclosedSpans.count { it.kind == PythonSpanKind.String })
    }

    @Test
    fun scalaInterpolatedStrings() {
        // An interpolated string is one green span, hole and all.
        val text = "s = s\"Hello \${name}!\";"
        val spans = highlightScala(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "s\"Hello \${name}!\""
        })
        // A hole with braces inside (a map literal) stays
        // inside the string, and a nested string inside the
        // hole never ends the outer string early.
        val nested = "s = s\"hi \${user.name} \${\"x\"} end\";"
        val nestedSpans = highlightScala(nested)
        assertEquals(1, nestedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(nestedSpans.any {
            it.kind == PythonSpanKind.String &&
                nested.substring(it.start, it.end) ==
                    "s\"hi \${user.name} \${\"x\"} end\""
        })
        // A variable interpolation needs no braces.
        val varInterp = "s = s\"hi \$name\";"
        val varSpans = highlightScala(varInterp)
        assertEquals(1, varSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(varSpans.any {
            it.kind == PythonSpanKind.String &&
                varInterp.substring(it.start, it.end) == "s\"hi \$name\""
        })
        // A doubled dollar is a literal dollar inside the string.
        val doubled = "s = s\"price \$\$5\";"
        val doubledSpans = highlightScala(doubled)
        assertEquals(1, doubledSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(doubledSpans.any {
            it.kind == PythonSpanKind.String &&
                doubled.substring(it.start, it.end) == "s\"price \$\$5\""
        })
        // A formatted string is one green span, format and all.
        val formatted = "s = f\"pi is \${math.Pi}%.2f\";"
        val formattedSpans = highlightScala(formatted)
        assertEquals(1, formattedSpans.count { it.kind == PythonSpanKind.String })
        // A triple-quoted interpolated string interpolates too.
        val tripleInterp = "s = s\"\"\"triple \$name and \${1 + 2}\"\"\";"
        val tripleSpans = highlightScala(tripleInterp)
        assertEquals(1, tripleSpans.count { it.kind == PythonSpanKind.String })
        // Any identifier glued to the quote is an interpolator,
        // not just s / f / raw.
        val custom = "s = json\"hi\";"
        val customSpans = highlightScala(custom)
        assertEquals(1, customSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(customSpans.any {
            it.kind == PythonSpanKind.String &&
                custom.substring(it.start, it.end) == "json\"hi\""
        })
    }

    @Test
    fun scalaRawStrings() {
        // A raw string is one green span, and the backslash
        // stays literal text inside it.
        val text = "s = raw\"a\\nb\";"
        val spans = highlightScala(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "raw\"a\\nb\""
        })
        // A raw string still interpolates.
        val interp = "s = raw\"a \$name b\";"
        val interpSpans = highlightScala(interp)
        assertEquals(1, interpSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(interpSpans.any {
            it.kind == PythonSpanKind.String &&
                interp.substring(it.start, it.end) == "raw\"a \$name b\""
        })
        // A backslash-quote does not end a raw string early:
        // the lexer still treats it as an escaped quote.
        val escapedQuote = "s = raw\"a\\\"b\";"
        val escapedSpans = highlightScala(escapedQuote)
        assertEquals(1, escapedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(escapedSpans.any {
            it.kind == PythonSpanKind.String &&
                escapedQuote.substring(it.start, it.end) == "raw\"a\\\"b\""
        })
    }

    @Test
    fun scalaChars() {
        // A character literal is one green span.
        val text = "c = 'x'; d = '\\n'; e = '\\u0041';"
        val spans = highlightScala(text)
        assertEquals(3, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "'x'"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "'\\n'"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "'\\u0041'"
        })
        // An escaped quote does not end the character early.
        val escaped = "c = '\\'';"
        val escapedSpans = highlightScala(escaped)
        assertEquals(1, escapedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(escapedSpans.any {
            it.kind == PythonSpanKind.String &&
                escaped.substring(it.start, it.end) == "'\\''"
        })
        // A multi-char word is not valid Scala, but the
        // highlighter still dyes the run as one string span
        // instead of crashing.
        val multi = "c = 'ab';"
        val multiSpans = highlightScala(multi)
        assertEquals(1, multiSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(multiSpans.any {
            it.kind == PythonSpanKind.String &&
                multi.substring(it.start, it.end) == "'ab'"
        })
    }

    @Test
    fun scalaComments() {
        val text = "// a line comment\ndef x = 1 // trailing"
        val spans = highlightScala(text)
        assertEquals(2, spans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Comment &&
                text.substring(it.start, it.end) == "// a line comment"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "def"
        })
        // A // inside a string is not a comment.
        val inString = "s = \"http://example.com\";"
        val inStringSpans = highlightScala(inString)
        assertTrue(inStringSpans.none { it.kind == PythonSpanKind.Comment })
        // A block comment is one gray span, quotes inside and all.
        val block = "/* block 'quote' and \"quote\" */\ndef y = 2;"
        val blockSpans = highlightScala(block)
        assertEquals(1, blockSpans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(blockSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                block.substring(it.start, it.end) == "def"
        })
        // Block comments DO nest in Scala, unlike Groovy: the
        // first closer does not end the comment, and the code
        // after it stays gray until the matching closer.
        val nested = "/* outer /* inner */ def z = 3; */ val w = 4;"
        val nestedSpans = highlightScala(nested)
        assertEquals(1, nestedSpans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(nestedSpans.any {
            it.kind == PythonSpanKind.Comment &&
                nested.substring(it.start, it.end) == "/* outer /* inner */ def z = 3; */"
        })
        assertTrue(nestedSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                nested.substring(it.start, it.end) == "val"
        })
        // An unclosed block comment runs to the end.
        val unclosed = "def a = 1\n/* never closed"
        val unclosedSpans = highlightScala(unclosed)
        assertEquals(1, unclosedSpans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(unclosedSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                unclosed.substring(it.start, it.end) == "def"
        })
    }

    @Test
    fun scalaAnnotations() {
        val text = "@main\n@deprecated\n@targetName(\"go\")\nclass A { }"
        val spans = highlightScala(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        assertTrue(words.contains("@main"))
        assertTrue(words.contains("@deprecated"))
        assertTrue(words.contains("@targetName"))
        assertTrue(words.contains("class"))
    }

    @Test
    fun scalaBacktickIdentifiers() {
        // A keyword inside backticks is a plain identifier
        // name, so it never dyes.
        val text = "val `class` = 1\nval `type` = 2\nprintln(`class`)"
        val spans = highlightScala(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        assertTrue(words.contains("val"))
        assertTrue(!words.contains("class"))
        assertTrue(!words.contains("type"))
        assertTrue(!words.contains("`class`"))
    }

    @Test
    fun scalaWholeWordOnly() {
        val text = "def defaultValue = 1\nformat imported\nClass Def VOID"
        val spans = highlightScala(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        assertTrue(words.contains("def"))
        assertTrue(!words.contains("default"))
        assertTrue(!words.contains("format"))
        assertTrue(!words.contains("imported"))
        assertTrue(!words.contains("Class"))
        assertTrue(!words.contains("Def"))
        assertTrue(!words.contains("VOID"))
    }

    @Test
    fun scalaDollarIdentifier() {
        // A dollar is part of the identifier in Scala, so a
        // keyword after it never dyes on its own.
        val text = "val \$foo = 1\nval \$class = 2\n"
        val spans = highlightScala(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        assertTrue(words.contains("val"))
        assertTrue(!words.contains("class"))
        assertTrue(!words.contains("\$foo"))
        assertTrue(!words.contains("\$class"))
    }

    @Test
    fun scalaNonKeywords() {
        // The soft words are all legal variable names, so they
        // stay black — only 'val' dyes here.
        val text = "val end = 1\nval using = 2\nval extension = 3\n" +
            "val inline = 4\nval opaque = 5\nval open = 6\n" +
            "val transparent = 7\nval as = 8\nval infix = 9\nval derives = 10\n"
        val spans = highlightScala(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        assertEquals(setOf("val"), words)
        assertTrue(!words.contains("end"))
        assertTrue(!words.contains("using"))
        assertTrue(!words.contains("extension"))
        assertTrue(!words.contains("inline"))
        assertTrue(!words.contains("opaque"))
        assertTrue(!words.contains("open"))
        assertTrue(!words.contains("transparent"))
        assertTrue(!words.contains("as"))
        assertTrue(!words.contains("infix"))
        assertTrue(!words.contains("derives"))
        // But the hard words do dye: given, then, enum and
        // export are real keywords, not variable names.
        val hard = "val given = 1\nval then = 2\nval enum = 3\nval export = 4\n"
        val hardWords = highlightScala(hard)
            .filter { it.kind == PythonSpanKind.Keyword }
            .map { hard.substring(it.start, it.end) }.toSet()
        assertTrue(hardWords.contains("given"))
        assertTrue(hardWords.contains("then"))
        assertTrue(hardWords.contains("enum"))
        assertTrue(hardWords.contains("export"))
    }

    @Test
    fun scalaNumbersPlain() {
        val text = "a = 42\nb = 0xFF\nc = 0b101\nd = 1_000\ne = 1e10\nf = 1.5\ng = .5\nh = 5L\ni = 2.5f"
        val spans = highlightScala(text)
        assertTrue(spans.isEmpty())
    }

    @Test
    fun scalaOperatorsPlain() {
        val text = "f = (x: Int) => x + 1\ng = a :: b\nh = 1 until 5"
        val spans = highlightScala(text)
        for (op in listOf("=>", "::")) {
            assertTrue(spans.none {
                text.substring(it.start, it.end) == op
            })
        }
    }

    @Test
    fun scalaEmptyAndTrailingKeyword() {
        assertTrue(highlightScala("").isEmpty())
        assertTrue(highlightScala("   ").isEmpty())
        // A keyword at the end of the file, with no trailing
        // space, still dyes.
        val spans = highlightScala("x = 1\nreturn")
        assertEquals(1, spans.size)
        assertEquals(PythonSpanKind.Keyword, spans[0].kind)
        assertEquals(6, spans[0].start)
        assertEquals(12, spans[0].end)
    }

    @Test
    fun haskellResolve() {
        assertEquals(
            SyntaxLanguage.HASKELL,
            resolveSyntaxLanguage("Main.hs", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.HASKELL,
            resolveSyntaxLanguage("MAIN.HS", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("Main.hs.bak", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("Main.lhs", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.SCALA,
            resolveSyntaxLanguage("Main.scala", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.HASKELL,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.HASKELL)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("Main.hs", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            SyntaxLanguage.HASKELL,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.HASKELL)
        )
        val text = "module Main where"
        assertTrue(spansForLanguage(text, SyntaxLanguage.HASKELL).isNotEmpty())
        assertTrue(spansForLanguage(text, SyntaxLanguage.PLAIN).isEmpty())
    }

    @Test
    fun haskellKeywords() {
        val text = "module Main where\n" +
            "import Data.List (sort)\n" +
            "import qualified Data.Map as Map\n" +
            "data Color = Red | Green | Blue deriving (Show, Eq)\n" +
            "newtype UserId = UserId Int deriving (Show, Eq)\n" +
            "type Name = String\n" +
            "class Greet a where\n" +
            "  greet :: a -> String\n" +
            "instance Greet Color where\n" +
            "  greet Red = \"red\"\n" +
            "describe c = case c of\n" +
            "  Red -> \"warm\"\n" +
            "addOne x = let y = x + 1 in y * 2\n" +
            "main = do\n" +
            "  let name = \"world\"\n" +
            "  if n > 0\n" +
            "    then putStrLn \"hi\"\n" +
            "    else putStrLn \"no\"\n"
        val spans = highlightHaskell(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        for (word in listOf(
            "module", "where", "import", "data", "deriving",
            "newtype", "type", "class", "instance", "case",
            "of", "let", "in", "do", "if", "then", "else",
            "Int", "String"
        )) {
            assertTrue(words.contains(word))
        }
        // Type names stay plain this version, like Swift types —
        // except the built-in types in the table. 'qualified'
        // and 'as' are not keywords in Haskell at all.
        assertTrue(!words.contains("Color"))
        assertTrue(!words.contains("UserId"))
        assertTrue(!words.contains("Greet"))
        assertTrue(!words.contains("Main"))
        assertTrue(!words.contains("Show"))
        assertTrue(!words.contains("Eq"))
        assertTrue(!words.contains("qualified"))
        assertTrue(!words.contains("as"))
        assertTrue(!words.contains("sort"))
        assertTrue(!words.contains("putStrLn"))
        // foreign / default / infix are reserved words too.
        val extra = "foreign import ccall \"f\" foo :: Int -> IO Int\n" +
            "default (Int, Double)\n" +
            "infixl 6 +\n" +
            "infixr 5 $\n" +
            "infix 4 ==\n"
        val extraWords = highlightHaskell(extra)
            .filter { it.kind == PythonSpanKind.Keyword }
            .map { extra.substring(it.start, it.end) }.toSet()
        for (word in listOf(
            "foreign", "import", "Int", "IO", "default",
            "Double", "infixl", "infixr", "infix"
        )) {
            assertTrue(extraWords.contains(word))
        }
        assertTrue(!extraWords.contains("ccall"))
        assertTrue(!extraWords.contains("foo"))
    }

    @Test
    fun haskellStrings() {
        val text = "s = \"hello\"; t = \"with -- inside\"; u = \"with module inside\";"
        val spans = highlightHaskell(text)
        assertEquals(3, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"hello\""
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"with -- inside\""
        })
        assertTrue(spans.none { it.kind == PythonSpanKind.Comment })
        assertTrue(spans.none {
            text.substring(it.start, it.end) == "module"
        })
        // An escaped quote does not end the string early.
        val escaped = "s = \"with \\\" quote\";"
        val escapedSpans = highlightHaskell(escaped)
        assertEquals(1, escapedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(escapedSpans.any {
            it.kind == PythonSpanKind.String &&
                escaped.substring(it.start, it.end) == "\"with \\\" quote\""
        })
        // Haskell strings never interpolate: the dollar stays
        // literal text inside the one green span.
        val plain = "s = \"Hello \$name\";"
        val plainSpans = highlightHaskell(plain)
        assertEquals(1, plainSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(plainSpans.any {
            it.kind == PythonSpanKind.String &&
                plain.substring(it.start, it.end) == "\"Hello \$name\""
        })
    }

    @Test
    fun haskellShortStringStaysOnItsLine() {
        // Like Dart, C# and Groovy, a plain Haskell string
        // cannot span lines: the unclosed string ends at the
        // line end, and the next line dyes as code again.
        val text = "s = \"first\nwhere x = 'ok';"
        val spans = highlightHaskell(text)
        assertEquals(2, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"first"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "'ok'"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "where"
        })
    }

    @Test
    fun haskellStringGap() {
        // A backslash gap lets a string span lines: the whole
        // thing is one green span, gap and all.
        val text = "s = \"first \\\n      \\second\";"
        val spans = highlightHaskell(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"first \\\n      \\second\""
        })
    }

    @Test
    fun haskellChars() {
        // A character literal is one green span.
        val text = "c = 'x'; d = '\\n'; e = '\\x41'; f = '\\65';"
        val spans = highlightHaskell(text)
        assertEquals(4, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "'x'"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "'\\n'"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "'\\x41'"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "'\\65'"
        })
        // An escaped quote does not end the character early.
        val escaped = "c = '\\'';"
        val escapedSpans = highlightHaskell(escaped)
        assertEquals(1, escapedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(escapedSpans.any {
            it.kind == PythonSpanKind.String &&
                escaped.substring(it.start, it.end) == "'\\''"
        })
        // A multi-char word is not valid Haskell, but the
        // highlighter still dyes the run as one string span
        // instead of crashing.
        val multi = "c = 'ab';"
        val multiSpans = highlightHaskell(multi)
        assertEquals(1, multiSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(multiSpans.any {
            it.kind == PythonSpanKind.String &&
                multi.substring(it.start, it.end) == "'ab'"
        })
    }

    @Test
    fun haskellLineComments() {
        val text = "-- a line comment\nmodule Main where -- trailing"
        val spans = highlightHaskell(text)
        assertEquals(2, spans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Comment &&
                text.substring(it.start, it.end) == "-- a line comment"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "module"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "where"
        })
        // A -- inside a string is not a comment.
        val inString = "s = \"a -- b\";"
        val inStringSpans = highlightHaskell(inString)
        assertTrue(inStringSpans.none { it.kind == PythonSpanKind.Comment })
        assertEquals(1, inStringSpans.count { it.kind == PythonSpanKind.String })
        // A quote inside a comment does not open a string.
        val inComment = "-- a \" quote in a comment\nmodule M where"
        val inCommentSpans = highlightHaskell(inComment)
        assertEquals(1, inCommentSpans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(inCommentSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                inComment.substring(it.start, it.end) == "module"
        })
    }

    @Test
    fun haskellDashOperators() {
        // --> is an operator, not a comment: nothing after it
        // is swallowed, and the next line still dyes.
        val arrow = "x = a --> b\nwhere b = 2"
        val arrowSpans = highlightHaskell(arrow)
        assertTrue(arrowSpans.none { it.kind == PythonSpanKind.Comment })
        assertTrue(arrowSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                arrow.substring(it.start, it.end) == "where"
        })
        // Every other dash run holding a non-dash symbol is an
        // operator too: no comment span anywhere here.
        val ops = "x = 1 --+ 2\ny = 1 --= 2\nz = 1 --\$ 2\nw = 1 --: 2\nv = 1 --. 2\nu = 1 ---> 2"
        assertTrue(highlightHaskell(ops).none { it.kind == PythonSpanKind.Comment })
        // But a run of only dashes IS a comment: --- and ----
        // both dye gray, and the code after the run is inside.
        val dashes = "x = 1 --- 2\ny = 1 ---- 2"
        val dashSpans = highlightHaskell(dashes)
        assertEquals(2, dashSpans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(dashSpans.any {
            it.kind == PythonSpanKind.Comment &&
                dashes.substring(it.start, it.end) == "--- 2"
        })
        assertTrue(dashSpans.any {
            it.kind == PythonSpanKind.Comment &&
                dashes.substring(it.start, it.end) == "---- 2"
        })
        // a---b leaves b inside the comment; the next line
        // still dyes.
        val triple = "x = a---b\nwhere b = 2"
        val tripleSpans = highlightHaskell(triple)
        assertEquals(1, tripleSpans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(tripleSpans.any {
            it.kind == PythonSpanKind.Comment &&
                triple.substring(it.start, it.end) == "---b"
        })
        assertTrue(tripleSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                triple.substring(it.start, it.end) == "where"
        })
    }

    @Test
    fun haskellBlockComments() {
        val text = "{- block 'quote' and \"quote\" -}\nmodule M where"
        val spans = highlightHaskell(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Keyword &&
                text.substring(it.start, it.end) == "module"
        })
        // Block comments DO nest in Haskell, like Scala: the
        // first closer does not end the comment, and the code
        // after it stays gray until the matching closer.
        val nested = "{- outer {- inner -} module X where -} import Y"
        val nestedSpans = highlightHaskell(nested)
        assertEquals(1, nestedSpans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(nestedSpans.any {
            it.kind == PythonSpanKind.Comment &&
                nested.substring(it.start, it.end) == "{- outer {- inner -} module X where -}"
        })
        assertTrue(nestedSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                nested.substring(it.start, it.end) == "import"
        })
        assertTrue(nestedSpans.none {
            nested.substring(it.start, it.end) == "module"
        })
        // An unclosed block comment runs to the end.
        val unclosed = "module M where\n{- never closed"
        val unclosedSpans = highlightHaskell(unclosed)
        assertEquals(1, unclosedSpans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(unclosedSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                unclosed.substring(it.start, it.end) == "module"
        })
        // A language pragma is a block comment too.
        val pragma = "{-# LANGUAGE OverloadedStrings #-}\nmodule M where"
        val pragmaSpans = highlightHaskell(pragma)
        assertEquals(1, pragmaSpans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(pragmaSpans.any {
            it.kind == PythonSpanKind.Comment &&
                pragma.substring(it.start, it.end) == "{-# LANGUAGE OverloadedStrings #-}"
        })
        assertTrue(pragmaSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                pragma.substring(it.start, it.end) == "module"
        })
    }

    @Test
    fun haskellPrimeIdentifiers() {
        // A prime is part of the identifier in Haskell, so a
        // keyword with a prime after it never dyes on its own.
        val text = "foo' = 1\ndon't = 2\nbar = foo' + don't\nx = where'"
        assertTrue(highlightHaskell(text).isEmpty())
    }

    @Test
    fun haskellDollarNotIdentifier() {
        // The opposite of Scala: '$' is an operator in
        // Haskell, so the keyword after it dyes.
        val text = "x = f \$class\n"
        val spans = highlightHaskell(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        assertTrue(words.contains("class"))
        assertTrue(!words.contains("\$class"))
        // And a bare dollar word stays plain.
        assertTrue(highlightHaskell("\$foo = 1").isEmpty())
    }

    @Test
    fun haskellBacktickAndAt() {
        // Backticks quote an infix function and '@' is the
        // as-pattern operator: neither dyes anything, and the
        // words around them dye exactly as they would outside.
        val text = "x = 10 `div` 3\nf xs@(y:_) = y"
        assertTrue(highlightHaskell(text).isEmpty())
    }

    @Test
    fun haskellWholeWordOnly() {
        val text = "module wherever = 1\nimported letter\nModule Where CLASS"
        val spans = highlightHaskell(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        assertTrue(words.contains("module"))
        assertTrue(!words.contains("wherever"))
        assertTrue(!words.contains("imported"))
        assertTrue(!words.contains("letter"))
        assertTrue(!words.contains("Module"))
        assertTrue(!words.contains("Where"))
        assertTrue(!words.contains("CLASS"))
    }

    @Test
    fun haskellNonKeywords() {
        // as, qualified and hiding are not reserved words, and
        // neither are forall, mdo, proc and rec without
        // extensions — all of them are legal variable names,
        // so they stay black.
        val text = "as = 1\nqualified = 2\nhiding = 3\nforall = 4\nmdo = 5\nproc = 6\nrec = 7\n"
        assertTrue(highlightHaskell(text).isEmpty())
    }

    @Test
    fun haskellNumbersPlain() {
        val text = "a = 42\nb = 0xFF\nc = 0o17\nd = 0b101\ne = 1_000\nf = 1e10\ng = 1.5"
        val spans = highlightHaskell(text)
        assertTrue(spans.isEmpty())
    }

    @Test
    fun haskellOperatorsPlain() {
        val text = "f x = x -> y\ng = a => b\nh = x <- y\ni = a :: b\nj = x .. y"
        val spans = highlightHaskell(text)
        assertTrue(spans.isEmpty())
        for (op in listOf("->", "=>", "<-", "::", "..")) {
            assertTrue(spans.none {
                text.substring(it.start, it.end) == op
            })
        }
    }

    @Test
    fun haskellEmptyAndTrailingKeyword() {
        assertTrue(highlightHaskell("").isEmpty())
        assertTrue(highlightHaskell("   ").isEmpty())
        // A keyword at the end of the file, with no trailing
        // space, still dyes.
        val spans = highlightHaskell("x = 1\nwhere")
        assertEquals(1, spans.size)
        assertEquals(PythonSpanKind.Keyword, spans[0].kind)
        assertEquals(6, spans[0].start)
        assertEquals(11, spans[0].end)
    }

    @Test
    fun elixirResolve() {
        assertEquals(
            SyntaxLanguage.ELIXIR,
            resolveSyntaxLanguage("Greeter.ex", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.ELIXIR,
            resolveSyntaxLanguage("script.exs", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.ELIXIR,
            resolveSyntaxLanguage("GREETER.EX", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("Greeter.ex.bak", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("page.eex", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.HASKELL,
            resolveSyntaxLanguage("Main.hs", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.ELIXIR,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.ELIXIR)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("Greeter.ex", SyntaxLanguage.PLAIN)
        )
        assertEquals(
            SyntaxLanguage.ELIXIR,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.ELIXIR)
        )
        val text = "defmodule Greeter do"
        assertTrue(spansForLanguage(text, SyntaxLanguage.ELIXIR).isNotEmpty())
        assertTrue(spansForLanguage(text, SyntaxLanguage.PLAIN).isEmpty())
    }

    @Test
    fun elixirKeywords() {
        val text = "defmodule Greeter do\n" +
            "  @moduledoc \"Greets.\"\n" +
            "  import String, only: [upcase: 1]\n" +
            "  alias Greeter.Helper\n" +
            "  require Logger\n" +
            "  use GenServer\n" +
            "  def hello(name) when is_binary(name) do\n" +
            "    if name == \"\" do\n" +
            "      raise \"empty\"\n" +
            "    else\n" +
            "      \"Hello, #{name}!\"\n" +
            "    end\n" +
            "  end\n" +
            "  defp shout(text), do: text\n" +
            "  def describe(age) do\n" +
            "    case age do\n" +
            "      n when n < 18 -> \"young\"\n" +
            "      _ -> \"old\"\n" +
            "    end\n" +
            "  end\n" +
            "  def check(list) do\n" +
            "    cond do\n" +
            "      list == [] -> :empty\n" +
            "      true -> :many\n" +
            "    end\n" +
            "  end\n" +
            "  def loop do\n" +
            "    for x <- 1..3, do: x\n" +
            "    with {:ok, a} <- {:ok, 1} do\n" +
            "      a\n" +
            "    end\n" +
            "  end\n" +
            "  def listen do\n" +
            "    receive do\n" +
            "      {:hello, n} -> n\n" +
            "    after\n" +
            "      1000 -> :timeout\n" +
            "    end\n" +
            "  end\n" +
            "  def safe(fun) do\n" +
            "    try do\n" +
            "      fun.()\n" +
            "    rescue\n" +
            "      e in RuntimeError -> e\n" +
            "    catch\n" +
            "      :exit, _ -> :caught\n" +
            "    end\n" +
            "  end\n" +
            "  def fun, do: fn x -> x * 2 end\n" +
            "  def q, do: quote(do: 1)\n" +
            "  def u(x), do: unquote(x)\n" +
            "  def s, do: super()\n" +
            "  def t(x), do: throw(x)\n" +
            "  def m, do: __MODULE__\n" +
            "end\n"
        val spans = highlightElixir(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        for (word in listOf(
            "defmodule", "do", "import", "alias", "require",
            "use", "def", "when", "if", "raise", "else", "end",
            "defp", "case", "cond", "true", "for", "with", "receive",
            "after", "try", "rescue", "catch", "fn", "quote",
            "unquote", "super", "throw", "__MODULE__"
        )) {
            assertTrue(words.contains(word))
        }
        // Module names and ordinary identifiers stay plain.
        assertTrue(!words.contains("Greeter"))
        assertTrue(!words.contains("Helper"))
        assertTrue(!words.contains("Logger"))
        assertTrue(!words.contains("GenServer"))
        assertTrue(!words.contains("String"))
        assertTrue(!words.contains("RuntimeError"))
        assertTrue(!words.contains("hello"))
        assertTrue(!words.contains("name"))
    }

    @Test
    fun elixirStringsSpanLines() {
        // Unlike Dart, C#, Groovy and Haskell, an Elixir
        // string CAN span lines: the unclosed string does not
        // end at the line end, the next line is still string.
        val text = "s = \"first\nsecond\""
        val spans = highlightElixir(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"first\nsecond\""
        })
        // A charlist spans lines too.
        val list = "c = 'first\nsecond'"
        val listSpans = highlightElixir(list)
        assertEquals(1, listSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(listSpans.any {
            it.kind == PythonSpanKind.String &&
                list.substring(it.start, it.end) == "'first\nsecond'"
        })
    }

    @Test
    fun elixirStringInterpolation() {
        val text = "s = \"Hello #{name}!\""
        val spans = highlightElixir(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "\"Hello #{name}!\""
        })
        // A nested string inside the hole does not end the
        // outer string early, and neither does a brace inside
        // the nested string.
        val nested = "s = \"outer #{\"inner #{x}\"} end\""
        val nestedSpans = highlightElixir(nested)
        assertEquals(1, nestedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(nestedSpans.any {
            it.kind == PythonSpanKind.String &&
                nested.substring(it.start, it.end) == "\"outer #{\"inner #{x}\"} end\""
        })
        // A comment inside the hole is skipped, the hole still
        // closes on the line after it.
        val commented = "s = \"a #{1 # note\n} b\""
        val commentedSpans = highlightElixir(commented)
        assertEquals(1, commentedSpans.count { it.kind == PythonSpanKind.String })
        // A ? at the end of an identifier inside a hole must
        // not swallow the closing brace.
        val question = "s = \"#{empty?}\""
        val questionSpans = highlightElixir(question)
        assertEquals(1, questionSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(questionSpans.any {
            it.kind == PythonSpanKind.String &&
                question.substring(it.start, it.end) == "\"#{empty?}\""
        })
    }

    @Test
    fun elixirStringDollarAndHashLiteral() {
        // Elixir has no $ interpolation: the dollar stays
        // literal text inside the one green span.
        val plain = "s = \"Hello \$name\";"
        val plainSpans = highlightElixir(plain)
        assertEquals(1, plainSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(plainSpans.any {
            it.kind == PythonSpanKind.String &&
                plain.substring(it.start, it.end) == "\"Hello \$name\""
        })
        val cost = "s = \"cost \$5\";"
        assertEquals(1, highlightElixir(cost).count { it.kind == PythonSpanKind.String })
        // A # that is not followed by a brace is literal text
        // too, not a comment.
        val hash = "s = \"with # inside\";"
        val hashSpans = highlightElixir(hash)
        assertEquals(1, hashSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(hashSpans.none { it.kind == PythonSpanKind.Comment })
        assertTrue(hashSpans.none {
            hash.substring(it.start, it.end) == "defmodule"
        })
        // An escaped quote does not end the string early.
        val escaped = "s = \"with \\\" quote\";"
        val escapedSpans = highlightElixir(escaped)
        assertEquals(1, escapedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(escapedSpans.any {
            it.kind == PythonSpanKind.String &&
                escaped.substring(it.start, it.end) == "\"with \\\" quote\""
        })
    }

    @Test
    fun elixirHeredoc() {
        val text = "s = \"\"\"\nhello #{name}\n\"\"\""
        val spans = highlightElixir(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == text.substring(4)
        })
        val list = "c = '''\nhello #{name}\n'''"
        val listSpans = highlightElixir(list)
        assertEquals(1, listSpans.count { it.kind == PythonSpanKind.String })
        // One or two quotes inside are content, only three
        // close the heredoc.
        val quotes = "s = \"\"\"a \" b \"\" c\"\"\""
        val quoteSpans = highlightElixir(quotes)
        assertEquals(1, quoteSpans.count { it.kind == PythonSpanKind.String })
    }

    @Test
    fun elixirCharlist() {
        // A charlist is a string, not a single character:
        // 'ab' is legal in Elixir, unlike Haskell / C#.
        val text = "c = 'ab';"
        val spans = highlightElixir(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "'ab'"
        })
        val interp = "c = 'x #{1}';"
        assertEquals(1, highlightElixir(interp).count { it.kind == PythonSpanKind.String })
    }

    @Test
    fun elixirSigils() {
        val text = "a = ~s/hello/\n" +
            "b = ~w[foo bar]a\n" +
            "c = ~r/^hello\\s+\\w+\$/i\n" +
            "d = ~c\"abc\"\n" +
            "e = ~s/a #{1}/\n" +
            "f = ~S/a #{1}/\n"
        val spans = highlightElixir(text)
        assertEquals(6, spans.count { it.kind == PythonSpanKind.String })
        for (sigil in listOf(
            "~s/hello/", "~w[foo bar]a", "~r/^hello\\s+\\w+\$/i",
            "~c\"abc\"", "~s/a #{1}/", "~S/a #{1}/"
        )) {
            assertTrue(spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == sigil
            })
        }
        // The uppercase sigil does not interpolate, but the
        // whole thing is still one green span.
        val upper = "f = ~S/a #{1}/"
        val upperSpans = highlightElixir(upper)
        assertEquals(1, upperSpans.count { it.kind == PythonSpanKind.String })
        // A heredoc sigil is one span too.
        val heredoc = "g = ~s\"\"\"\nmulti\nline\n\"\"\""
        assertEquals(1, highlightElixir(heredoc).count { it.kind == PythonSpanKind.String })
    }

    @Test
    fun elixirSigilNoNesting() {
        // Sigil delimiters do NOT nest: ~s(a (b) c) does not
        // compile, the first closer ends the sigil and the
        // code after it dyes as code again.
        val text = "~s(a (b) c)"
        val spans = highlightElixir(text)
        assertEquals(1, spans.count { it.kind == PythonSpanKind.String })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.String &&
                text.substring(it.start, it.end) == "~s(a (b)"
        })
        // An escaped delimiter does not close the sigil.
        val escaped = "~s(a \\(b\\) c)"
        val escapedSpans = highlightElixir(escaped)
        assertEquals(1, escapedSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(escapedSpans.any {
            it.kind == PythonSpanKind.String &&
                escaped.substring(it.start, it.end) == escaped
        })
        // In an uppercase sigil a backslash only escapes the
        // delimiter itself.
        val upper = "~S/a\\/b/"
        val upperSpans = highlightElixir(upper)
        assertEquals(1, upperSpans.count { it.kind == PythonSpanKind.String })
        assertTrue(upperSpans.any {
            it.kind == PythonSpanKind.String &&
                upper.substring(it.start, it.end) == upper
        })
    }

    @Test
    fun elixirChars() {
        for (lit in listOf("?a", "?\\n", "?\\\\", "?\\\"", "? ")) {
            val text = "c = $lit;"
            val spans = highlightElixir(text)
            assertEquals(1, spans.count { it.kind == PythonSpanKind.String })
            assertTrue(spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == lit
            })
        }
        // A lone question mark at the end of the file is not
        // a character literal.
        assertTrue(highlightElixir("?").isEmpty())
    }

    @Test
    fun elixirAtoms() {
        val text = "a = :ok\n" +
            "b = :foo?\n" +
            "c = :foo!\n" +
            "d = :\"foo bar\"\n" +
            "e = :'foo bar'\n"
        val spans = highlightElixir(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        for (atom in listOf(":ok", ":foo?", ":foo!", ":\"foo bar\"", ":'foo bar'")) {
            assertTrue(words.contains(atom))
        }
        // A quoted atom interpolates, like a string.
        val interp = "x = :\"a#{1}b\""
        val interpSpans = highlightElixir(interp)
        assertEquals(1, interpSpans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(interpSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                interp.substring(it.start, it.end) == ":\"a#{1}b\""
        })
    }

    @Test
    fun elixirKeywordAtom() {
        // A word followed by a single colon is an atom: the
        // word dyes whole, colon included.
        val text = "opts = [foo: 1, bar?: 2]"
        val spans = highlightElixir(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        assertTrue(words.contains("foo:"))
        assertTrue(words.contains("bar?:"))
        val map = "m = %{a: 1}"
        val mapSpans = highlightElixir(map)
        assertTrue(mapSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                map.substring(it.start, it.end) == "a:"
        })
        // Two colons are not an atom: <<1::8>> stays plain.
        val bits = "b = <<1::8>>"
        assertTrue(highlightElixir(bits).isEmpty())
    }

    @Test
    fun elixirAttributes() {
        val text = "@moduledoc \"Docs.\"\n" +
            "@doc \"More.\"\n" +
            "@spec foo(integer()) :: integer()\n" +
            "@behaviour GenServer\n" +
            "@impl true\n"
        val spans = highlightElixir(text)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        for (attr in listOf(
            "@moduledoc", "@doc", "@spec", "@behaviour", "@impl"
        )) {
            assertTrue(words.contains(attr))
        }
        // A space between @ and the name still reads the
        // attribute.
        val spaced = "x = @ foo"
        val spacedSpans = highlightElixir(spaced)
        assertEquals(1, spacedSpans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(spacedSpans.any {
            it.kind == PythonSpanKind.Keyword &&
                spaced.substring(it.start, it.end) == "@ foo"
        })
        // A bare @ dyes nothing.
        assertTrue(highlightElixir("x = @").isEmpty())
    }

    @Test
    fun elixirLineComments() {
        val text = "x = 1 # a comment\n" +
            "y = 2 # another\n"
        val spans = highlightElixir(text)
        assertEquals(2, spans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Comment &&
                text.substring(it.start, it.end) == "# a comment"
        })
        assertTrue(spans.any {
            it.kind == PythonSpanKind.Comment &&
                text.substring(it.start, it.end) == "# another"
        })
        // A # inside a string is not a comment.
        val inString = "s = \"a # b\" # real"
        val inStringSpans = highlightElixir(inString)
        assertEquals(1, inStringSpans.count { it.kind == PythonSpanKind.Comment })
        assertTrue(inStringSpans.any {
            it.kind == PythonSpanKind.Comment &&
                inString.substring(it.start, it.end) == "# real"
        })
        // A # inside a sigil is not a comment either.
        val inSigil = "s = ~s/a # b/"
        assertTrue(highlightElixir(inSigil).none { it.kind == PythonSpanKind.Comment })
    }

    @Test
    fun elixirWholeWordOnly() {
        val text = "endless = 1\ninform = 2\nformat = 3\nDef = 4\nModule = 5\nCASE = 6"
        val spans = highlightElixir(text)
        assertTrue(spans.none { it.kind == PythonSpanKind.Keyword })
        for (word in listOf("endless", "inform", "format", "Def", "Module", "CASE")) {
            assertTrue(spans.none {
                text.substring(it.start, it.end) == word
            })
        }
    }

    @Test
    fun elixirNonKeywords() {
        // These are all legal variable names in Elixir, not
        // keywords — the compiler proves it (probe p-notreserved-*).
        val text = "module = 1\ndata = 2\ntype = 3\nclass = 4\nlet = 5\nwhere = 6\nsend = 7\nis_atom = 8"
        val spans = highlightElixir(text)
        assertTrue(spans.none { it.kind == PythonSpanKind.Keyword })
    }

    @Test
    fun elixirNumbersPlain() {
        val text = "a = 42\nb = 0xFF\nc = 0o17\nd = 0b101\ne = 1_000\nf = 1.5\ng = 1.0e10"
        val spans = highlightElixir(text)
        assertTrue(spans.isEmpty())
        // 1e10 does not compile in Elixir (the exponent needs
        // a dot first), but the highlighter just skips it
        // without crashing or dyeing anything.
        assertTrue(highlightElixir("x = 1e10").isEmpty())
    }

    @Test
    fun elixirOperatorsPlain() {
        val text = "a |> b()\nc = [a: 1] ++ [2]\nd = x => y\ne = fn a -> a end\nf = 1..3\ng = a && b\nh = a || b\ni = a <> b\nj = x =~ y"
        val spans = highlightElixir(text)
        for (op in listOf("|>", "++", "=>", "->", "..", "&&", "||", "<>", "=~")) {
            assertTrue(spans.none {
                text.substring(it.start, it.end) == op
            })
        }
        // Only fn and end dye in that sample.
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        assertTrue(words.contains("fn"))
        assertTrue(words.contains("end"))
    }

    @Test
    fun elixirEmptyAndTrailingKeyword() {
        assertTrue(highlightElixir("").isEmpty())
        assertTrue(highlightElixir("   ").isEmpty())
        // A keyword at the end of the file, with no trailing
        // space, still dyes.
        val spans = highlightElixir("x = 1\nend")
        assertEquals(1, spans.size)
        assertEquals(PythonSpanKind.Keyword, spans[0].kind)
        assertEquals(6, spans[0].start)
        assertEquals(9, spans[0].end)
    }

    @Test
    fun autoCExtension() {
        assertEquals(
            SyntaxLanguage.C,
            resolveSyntaxLanguage("main.c", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.C,
            resolveSyntaxLanguage("util.h", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.C,
            resolveSyntaxLanguage("UTIL.H", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.C,
            resolveSyntaxLanguage("MAIN.C", SyntaxLanguage.AUTO)
        )
        // Only the trailing extension counts.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("main.c.bak", SyntaxLanguage.AUTO)
        )
        // C++ keeps its own extensions.
        assertEquals(
            SyntaxLanguage.CPLUSPLUS,
            resolveSyntaxLanguage("main.cpp", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.CPLUSPLUS,
            resolveSyntaxLanguage("main.cc", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.CPLUSPLUS,
            resolveSyntaxLanguage("main.cxx", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.CPLUSPLUS,
            resolveSyntaxLanguage("util.hpp", SyntaxLanguage.AUTO)
        )
        // .cs is C#, not C.
        assertEquals(
            SyntaxLanguage.CSHARP,
            resolveSyntaxLanguage("Program.cs", SyntaxLanguage.AUTO)
        )
    }

    @Test
    fun manualCBeatsExtension() {
        // A .txt read as C, for a look.
        assertEquals(
            SyntaxLanguage.C,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.C)
        )
        // A .c read as plain text, colors off.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("main.c", SyntaxLanguage.PLAIN)
        )
        // C over a .cpp file.
        assertEquals(
            SyntaxLanguage.C,
            resolveSyntaxLanguage("main.cpp", SyntaxLanguage.C)
        )
        // C/C++ over a .c file.
        assertEquals(
            SyntaxLanguage.CPLUSPLUS,
            resolveSyntaxLanguage("main.c", SyntaxLanguage.CPLUSPLUS)
        )
        // A .py read as C.
        assertEquals(
            SyntaxLanguage.C,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.C)
        )
    }

    @Test
    fun cKeywords() {
        // Every C11 keyword dyes, whole words only.
        val text = "auto break case char const continue default do " +
            "double else enum extern float for goto if inline int " +
            "long register restrict return short signed sizeof " +
            "static struct switch typedef union unsigned void " +
            "volatile while _Bool _Complex _Imaginary _Alignas " +
            "_Alignof _Atomic _Generic _Noreturn _Static_assert " +
            "_Thread_local"
        val spans = spansForLanguage(text, SyntaxLanguage.C)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        for (word in text.split(" ")) {
            assertTrue(words.contains(word))
        }
    }

    @Test
    fun cNonKeywords() {
        // These are all legal variable names in C17, not
        // keywords — the compiler proves it (probe-c.py
        // nonkw-*): bool / true / false need <stdbool.h>,
        // and / or / not need <iso646.h>, and the rest are
        // C++ words or plain identifiers.
        val text = "bool = 1\ntrue = 2\nfalse = 3\nclass = 4\n" +
            "template = 5\nnamespace = 6\nnew = 7\ndelete = 8\n" +
            "nullptr = 9\nand = 10\nor = 11\nnot = 12\n" +
            "private = 13\npublic = 14\ntypename = 15\n" +
            "virtual = 16\nInt = 17\nReturn = 18\nVOID = 19"
        val spans = highlightC(text)
        assertTrue(spans.none { it.kind == PythonSpanKind.Keyword })
    }

    @Test
    fun cStrings() {
        // A plain string dyes green, whole span.
        val text = "const char *s = \"hello\" int y"
        val spans = spansForLanguage(text, SyntaxLanguage.C)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hello\""
            }
        )
        // '//' and the block-comment opener inside a string
        // are not comments.
        val slash = "const char *s = \"http://x\" int y"
        val slashSpans = spansForLanguage(slash, SyntaxLanguage.C)
        assertTrue(slashSpans.none { it.kind == PythonSpanKind.Comment })
        val blockOpen = "const char *s = \"/*\" int y"
        val blockSpans = spansForLanguage(blockOpen, SyntaxLanguage.C)
        assertTrue(blockSpans.none { it.kind == PythonSpanKind.Comment })
        // A string cannot span a bare line break: the next
        // line is code again, re-colored as code.
        val bare = "\"abc\ndef\""
        val bareSpans = highlightC(bare)
        assertTrue(
            bareSpans.any {
                it.kind == PythonSpanKind.String &&
                    it.start == 0 && it.end == 4
            }
        )
        assertTrue(
            bareSpans.none {
                bare.substring(it.start, it.end) == "def"
            }
        )
        // A backslash at the end of the line splices the
        // string onto the next line: one whole green span.
        val spliced = "\"abc\\\ndef\""
        val splicedSpans = highlightC(spliced)
        assertEquals(1, splicedSpans.size)
        assertEquals(PythonSpanKind.String, splicedSpans[0].kind)
        assertEquals(0, splicedSpans[0].start)
        assertEquals(spliced.length, splicedSpans[0].end)
        // An escaped quote does not end the string.
        val escaped = "const char *s = \"a\\\"b\" int y"
        val escapedSpans = spansForLanguage(escaped, SyntaxLanguage.C)
        assertTrue(
            escapedSpans.any {
                it.kind == PythonSpanKind.String &&
                    escaped.substring(it.start, it.end) == "\"a\\\"b\""
            }
        )
        // An unclosed string runs to the end of the line.
        val unclosed = "const char *s = \"abc int y"
        val unclosedSpans = spansForLanguage(unclosed, SyntaxLanguage.C)
        assertTrue(
            unclosedSpans.any {
                it.kind == PythonSpanKind.String &&
                    it.start == 16 && it.end == unclosed.length
            }
        )
        // A prefixed string dyes from the quote: the prefix
        // letter itself is a plain identifier.
        val wide = "const wchar_t *s = L\"hi\" int y"
        val wideSpans = spansForLanguage(wide, SyntaxLanguage.C)
        assertTrue(
            wideSpans.any {
                it.kind == PythonSpanKind.String &&
                    wide.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            wideSpans.none {
                it.start <= 19 && it.end > 19
            }
        )
        val utf8 = "const char *s = u8\"hi\" int y"
        val utf8Spans = spansForLanguage(utf8, SyntaxLanguage.C)
        assertTrue(
            utf8Spans.any {
                it.kind == PythonSpanKind.String &&
                    utf8.substring(it.start, it.end) == "\"hi\""
            }
        )
    }

    @Test
    fun cCharLiterals() {
        // A plain char literal is dyed as a string.
        val plainChar = "char c = 'a' int y"
        val charSpans = spansForLanguage(plainChar, SyntaxLanguage.C)
        assertTrue(
            charSpans.any {
                it.kind == PythonSpanKind.String &&
                    plainChar.substring(it.start, it.end) == "'a'"
            }
        )
        // An escaped quote inside a char literal does not end it.
        val escapedChar = "char c = '\\'' int y"
        val escapedSpans = spansForLanguage(escapedChar, SyntaxLanguage.C)
        assertTrue(
            escapedSpans.any {
                it.kind == PythonSpanKind.String &&
                    escapedChar.substring(it.start, it.end) == "'\\''"
            }
        )
        // A newline escape inside a char literal.
        val newlineChar = "char c = '\\n' int y"
        val newlineSpans = spansForLanguage(newlineChar, SyntaxLanguage.C)
        assertTrue(
            newlineSpans.any {
                it.kind == PythonSpanKind.String &&
                    newlineChar.substring(it.start, it.end) == "'\\n'"
            }
        )
        // A multi-character literal is legal in C
        // (implementation-defined), and dyes too.
        val multiChar = "int c = 'ab' int y"
        val multiSpans = spansForLanguage(multiChar, SyntaxLanguage.C)
        assertTrue(
            multiSpans.any {
                it.kind == PythonSpanKind.String &&
                    multiChar.substring(it.start, it.end) == "'ab'"
            }
        )
        // An empty char literal does not compile in C, but the
        // highlighter does not crash on it.
        val emptyChar = "char c = '' int y"
        val emptySpans = spansForLanguage(emptyChar, SyntaxLanguage.C)
        assertTrue(emptySpans.any { it.kind == PythonSpanKind.String })
        assertTrue(
            emptySpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    emptyChar.substring(it.start, it.end) == "int"
            }
        )
        // An unclosed char literal dyes nothing: no string span,
        // and the int after it is still dyed.
        val unclosedChar = "char c = 'ab int y"
        val unclosedSpans = spansForLanguage(unclosedChar, SyntaxLanguage.C)
        assertTrue(unclosedSpans.none { it.kind == PythonSpanKind.String })
        assertTrue(
            unclosedSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    unclosedChar.substring(it.start, it.end) == "int"
            }
        )
    }

    @Test
    fun cLineAndBlockComments() {
        // A line comment runs to the end of the line.
        val line = "int x // hello int y"
        val lineSpans = spansForLanguage(line, SyntaxLanguage.C)
        assertTrue(
            lineSpans.any {
                it.kind == PythonSpanKind.Comment &&
                    it.start == 6 && it.end == line.length
            }
        )
        assertTrue(
            lineSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    line.substring(it.start, it.end) == "int"
            }
        )
        // A block comment dyes gray, whole span.
        val block = "/* hello */ int x"
        val blockSpans = spansForLanguage(block, SyntaxLanguage.C)
        assertEquals(2, blockSpans.size)
        assertEquals(PythonSpanKind.Comment, blockSpans[0].kind)
        assertEquals(0, blockSpans[0].start)
        assertEquals(11, blockSpans[0].end)
        // The int after the comment is still dyed.
        assertEquals(PythonSpanKind.Keyword, blockSpans[1].kind)
        assertEquals(
            "int",
            block.substring(blockSpans[1].start, blockSpans[1].end)
        )
    }

    @Test
    fun cBlockCommentDoesNotNest() {
        // C block comments do not nest: the first closing
        // mark ends it, and the int after it is dyed.
        val text = "/* a /* b */ int x"
        val spans = spansForLanguage(text, SyntaxLanguage.C)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    it.start == 0 && it.end == 12
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "int"
            }
        )
        // An unclosed block comment runs to the end of the file.
        val unclosed = "/* oops int x"
        val unclosedSpans = spansForLanguage(unclosed, SyntaxLanguage.C)
        assertTrue(unclosedSpans.size == 1)
        assertTrue(unclosedSpans[0].kind == PythonSpanKind.Comment)
        assertTrue(unclosedSpans[0].start == 0)
        assertTrue(unclosedSpans[0].end == unclosed.length)
    }

    @Test
    fun cPreprocessorLines() {
        // #include with a system header: the directive is a
        // keyword, the <…> header name is a string.
        val systemHeader = "#include <stdio.h>"
        val systemSpans = spansForLanguage(systemHeader, SyntaxLanguage.C)
        assertTrue(
            systemSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    systemHeader.substring(it.start, it.end) == "#include"
            }
        )
        assertTrue(
            systemSpans.any {
                it.kind == PythonSpanKind.String &&
                    systemHeader.substring(it.start, it.end) == "<stdio.h>"
            }
        )
        // #include with a quoted header: the "…" name is a string.
        val ownHeader = "#include \"util.h\""
        val ownSpans = spansForLanguage(ownHeader, SyntaxLanguage.C)
        assertTrue(
            ownSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    ownHeader.substring(it.start, it.end) == "#include"
            }
        )
        assertTrue(
            ownSpans.any {
                it.kind == PythonSpanKind.String &&
                    ownHeader.substring(it.start, it.end) == "\"util.h\""
            }
        )
        // #define: the directive is dyed, the macro name stays plain.
        val define = "#define MAX 10"
        val defineSpans = spansForLanguage(define, SyntaxLanguage.C)
        assertTrue(
            defineSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    define.substring(it.start, it.end) == "#define"
            }
        )
        assertTrue(
            defineSpans.none {
                it.kind == PythonSpanKind.Keyword &&
                    define.substring(it.start, it.end) == "MAX"
            }
        )
        // A string in a #define value is still dyed as a string.
        val defineString = "#define S \"hi\""
        val defineStringSpans = spansForLanguage(defineString, SyntaxLanguage.C)
        assertTrue(
            defineStringSpans.any {
                it.kind == PythonSpanKind.String &&
                    defineString.substring(it.start, it.end) == "\"hi\""
            }
        )
        // The other directives dye too.
        val guards = "#ifdef DEBUG\n#ifndef X\n#endif\n#if 1\n#else\n#elif 0\n#endif\n#undef X\n#pragma once\n#error boom\n#warning hi\n#line 10"
        val guardSpans = spansForLanguage(guards, SyntaxLanguage.C)
        for (word in listOf(
            "#ifdef", "#ifndef", "#endif", "#if", "#else",
            "#elif", "#undef", "#pragma", "#error", "#warning", "#line"
        )) {
            assertTrue(
                guardSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        guards.substring(it.start, it.end) == word
                }
            )
        }
        // An indented directive still counts: the '#' only has
        // blanks before it on its line.
        val indented = "  #include <stdio.h>"
        val indentedSpans = spansForLanguage(indented, SyntaxLanguage.C)
        assertTrue(
            indentedSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    indented.substring(it.start, it.end) == "#include"
            }
        )
        // An unknown directive is not dyed at all.
        val typo = "#foo <stdio.h>"
        val typoSpans = spansForLanguage(typo, SyntaxLanguage.C)
        assertTrue(typoSpans.none { it.kind == PythonSpanKind.Keyword })
        // A '#' after code on the same line is not a directive:
        // only the int before it dyes.
        val afterCode = "int x = 1; #include <stdio.h>"
        val afterSpans = spansForLanguage(afterCode, SyntaxLanguage.C)
        assertTrue(
            afterSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    afterCode.substring(it.start, it.end) == "int"
            }
        )
        assertTrue(
            afterSpans.none {
                it.kind == PythonSpanKind.Keyword &&
                    afterCode.substring(it.start, it.end) == "#include"
            }
        )
        assertTrue(afterSpans.none { it.kind == PythonSpanKind.String })
    }

    @Test
    fun cWordBoundary() {
        // "int" inside "integer" is not dyed.
        val integer = "integer"
        assertTrue(
            spansForLanguage(integer, SyntaxLanguage.C)
                .none { it.kind == PythonSpanKind.Keyword }
        )
        // "char" inside "character" is not dyed.
        val character = "character"
        assertTrue(
            spansForLanguage(character, SyntaxLanguage.C)
                .none { it.kind == PythonSpanKind.Keyword }
        )
        // A keyword inside a string is not dyed.
        val inString = "\"int\""
        val stringSpans = spansForLanguage(inString, SyntaxLanguage.C)
        assertTrue(stringSpans.size == 1)
        assertTrue(stringSpans[0].kind == PythonSpanKind.String)
        // A keyword inside a comment is not dyed.
        val inComment = "/* int */"
        val commentSpans = spansForLanguage(inComment, SyntaxLanguage.C)
        assertTrue(commentSpans.size == 1)
        assertTrue(commentSpans[0].kind == PythonSpanKind.Comment)
        // A type name is not dyed: this version dyes keywords only.
        val typeName = "size_t n"
        assertTrue(
            spansForLanguage(typeName, SyntaxLanguage.C)
                .none { it.kind == PythonSpanKind.Keyword }
        )
        val structName = "Point p"
        assertTrue(
            spansForLanguage(structName, SyntaxLanguage.C)
                .none { it.kind == PythonSpanKind.Keyword }
        )
    }

    @Test
    fun cNumbersPlain() {
        val text = "a = 42\nb = 0xFF\nc = 010\nd = 1.5\ne = 1e10\n" +
            "f = .5\ng = 5.\nh = 1L\ni = 2u\nj = 0b101"
        val spans = highlightC(text)
        assertTrue(spans.isEmpty())
        // 1_000 does not compile in C (no digit separators),
        // but the highlighter just skips it without crashing
        // or dyeing anything.
        assertTrue(highlightC("x = 1_000").isEmpty())
    }

    @Test
    fun cOperatorsPlain() {
        val text = "p->x = 1\ni++\n--j\nk = a && b\nm = c || d\n" +
            "n = e << 2\no = f >> 3"
        val spans = highlightC(text)
        for (op in listOf("->", "++", "--", "&&", "||", "<<", ">>")) {
            assertTrue(spans.none {
                text.substring(it.start, it.end) == op
            })
        }
    }

    @Test
    fun resolvedLanguageDrivesCSpans() {
        val text = "int x"
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("main.c", SyntaxLanguage.AUTO)
            ).isNotEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("main.c", SyntaxLanguage.PLAIN)
            ).isEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("main.cpp", SyntaxLanguage.C)
            ).isNotEmpty()
        )
    }

    @Test
    fun cEmptyAndTrailingKeyword() {
        assertTrue(highlightC("").isEmpty())
        assertTrue(highlightC("   ").isEmpty())
        // A keyword at the end of the file, with no trailing
        // space, still dyes.
        val spans = highlightC("x = 1\nint")
        assertEquals(1, spans.size)
        assertEquals(PythonSpanKind.Keyword, spans[0].kind)
        assertEquals(6, spans[0].start)
        assertEquals(9, spans[0].end)
    }

    @Test
    fun autoObjectiveCExtension() {
        assertEquals(
            SyntaxLanguage.OBJECTIVE_C,
            resolveSyntaxLanguage("main.m", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.OBJECTIVE_C,
            resolveSyntaxLanguage("View.mm", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.OBJECTIVE_C,
            resolveSyntaxLanguage("MAIN.M", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.OBJECTIVE_C,
            resolveSyntaxLanguage("VIEW.MM", SyntaxLanguage.AUTO)
        )
        // Only the trailing extension counts.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("main.m.bak", SyntaxLanguage.AUTO)
        )
        // C keeps its own extensions.
        assertEquals(
            SyntaxLanguage.C,
            resolveSyntaxLanguage("main.c", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.C,
            resolveSyntaxLanguage("util.h", SyntaxLanguage.AUTO)
        )
        // C++ keeps its own extensions.
        assertEquals(
            SyntaxLanguage.CPLUSPLUS,
            resolveSyntaxLanguage("main.cpp", SyntaxLanguage.AUTO)
        )
    }

    @Test
    fun manualObjectiveCBeatsExtension() {
        // A .txt read as Objective-C, for a look.
        assertEquals(
            SyntaxLanguage.OBJECTIVE_C,
            resolveSyntaxLanguage("notes.txt", SyntaxLanguage.OBJECTIVE_C)
        )
        // A .m read as plain text, colors off.
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("main.m", SyntaxLanguage.PLAIN)
        )
        // Objective-C over a .c file.
        assertEquals(
            SyntaxLanguage.OBJECTIVE_C,
            resolveSyntaxLanguage("main.c", SyntaxLanguage.OBJECTIVE_C)
        )
        // C over a .m file.
        assertEquals(
            SyntaxLanguage.C,
            resolveSyntaxLanguage("main.m", SyntaxLanguage.C)
        )
        // A .py read as Objective-C.
        assertEquals(
            SyntaxLanguage.OBJECTIVE_C,
            resolveSyntaxLanguage("test.py", SyntaxLanguage.OBJECTIVE_C)
        )
    }

    @Test
    fun objectiveCKeywords() {
        // Every C11 keyword dyes, whole words only — the ObjC
        // table starts from the C table.
        val cText = "auto break case char const continue default do " +
            "double else enum extern float for goto if inline int " +
            "long register restrict return short signed sizeof " +
            "static struct switch typedef union unsigned void " +
            "volatile while _Bool _Complex _Imaginary _Alignas " +
            "_Alignof _Atomic _Generic _Noreturn _Static_assert " +
            "_Thread_local"
        val cSpans = spansForLanguage(cText, SyntaxLanguage.OBJECTIVE_C)
        val cWords = cSpans.filter { it.kind == PythonSpanKind.Keyword }
            .map { cText.substring(it.start, it.end) }.toSet()
        for (word in cText.split(" ")) {
            assertTrue(cWords.contains(word))
        }
        // The ObjC-only hard keywords dye too.
        val objcText = "id Class SEL IBOutlet IBAction __strong " +
            "__weak __autoreleasing __unsafe_unretained"
        val objcSpans = spansForLanguage(objcText, SyntaxLanguage.OBJECTIVE_C)
        val objcWords = objcSpans.filter { it.kind == PythonSpanKind.Keyword }
            .map { objcText.substring(it.start, it.end) }.toSet()
        for (word in objcText.split(" ")) {
            assertTrue(objcWords.contains(word))
        }
    }

    @Test
    fun objectiveCContextualKeywords() {
        // Contextual keywords: a file-scope variable named one
        // compiles (probe-objc.py ctxkw-*), but in real code they
        // only show up in their keyword positions, so they dye.
        val text = "self super instancetype in out inout byref " +
            "bycopy oneway"
        val spans = spansForLanguage(text, SyntaxLanguage.OBJECTIVE_C)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        for (word in text.split(" ")) {
            assertTrue(words.contains(word))
        }
        // self / super in a real method body dye too.
        val method = "- (id)init { self = [super init]; return self; }"
        val methodSpans = highlightObjectiveC(method)
        assertTrue(
            methodSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    method.substring(it.start, it.end) == "self"
            }
        )
        assertTrue(
            methodSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    method.substring(it.start, it.end) == "super"
            }
        )
        // for...in dyes the in.
        val fastEnum = "for (id x in arr) { }"
        val enumSpans = highlightObjectiveC(fastEnum)
        assertTrue(
            enumSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    fastEnum.substring(it.start, it.end) == "in"
            }
        )
    }

    @Test
    fun objectiveCFoundationNames() {
        // nil / YES / NO are objc.h macros and NSString is a
        // Foundation class, not compiler keywords (probe-objc.py
        // nonkw-*), but every real .m imports Foundation, so
        // they dye by dispatch — the Python built-ins precedent.
        val text = "nil YES NO NSString"
        val spans = spansForLanguage(text, SyntaxLanguage.OBJECTIVE_C)
        val words = spans.filter { it.kind == PythonSpanKind.Keyword }
            .map { text.substring(it.start, it.end) }.toSet()
        for (word in text.split(" ")) {
            assertTrue(words.contains(word))
        }
        val value = "id x = nil;\nBOOL flag = YES;\nNSString *s = @\"hi\";"
        val valueSpans = highlightObjectiveC(value)
        assertTrue(
            valueSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    value.substring(it.start, it.end) == "nil"
            }
        )
        assertTrue(
            valueSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    value.substring(it.start, it.end) == "YES"
            }
        )
        assertTrue(
            valueSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    value.substring(it.start, it.end) == "NSString"
            }
        )
    }

    @Test
    fun objectiveCNonKeywords() {
        // All legal variable names in ObjC (probe-objc.py
        // nonkw-*): objc.h typedefs / macros, Foundation class
        // names other than NSString, @property attribute names,
        // bare directive words, C++ words, bool / true / false.
        val text = "BOOL = 1\nIMP = 2\nNil = 3\nNSObject = 4\n" +
            "NSCopying = 5\nnonatomic = 6\nstrong = 7\nweak = 8\n" +
            "copy = 9\nreadonly = 10\nassign = 11\nretain = 12\n" +
            "getter = 13\nsetter = 14\natomic = 15\n" +
            "IBOutletCollection = 16\ninterface = 17\n" +
            "implementation = 18\nend = 19\nprotocol = 20\n" +
            "property = 21\nsynthesize = 22\ndynamic = 23\n" +
            "selector = 24\nencode = 25\nsynchronized = 26\n" +
            "autoreleasepool = 27\nclass = 28\npublic = 29\n" +
            "private = 30\nprotected = 31\noptional = 32\n" +
            "required = 33\ntry = 34\ncatch = 35\nthrow = 36\n" +
            "bool = 37\ntrue = 38\nfalse = 39"
        val spans = highlightObjectiveC(text)
        assertTrue(spans.none { it.kind == PythonSpanKind.Keyword })
    }

    @Test
    fun objectiveCDirectives() {
        // Every @ directive word dyes as one span, @ included.
        val text = "@interface Foo\n@implementation Foo\n@end\n" +
            "@protocol P\n@property (nonatomic, strong) id name;\n" +
            "@synthesize name = _name;\n@dynamic count;\n" +
            "@class Bar;\n@public\n@private\n@protected\n" +
            "@optional\n@required\n@selector(greet:)\n" +
            "@encode(int)\n@synchronized (self) { }\n" +
            "@try { } @catch (id e) { } @finally { }\n" +
            "@throw e;\n@autoreleasepool { }\n@import Local;\n" +
            "@available(iOS 13, *)"
        val spans = highlightObjectiveC(text)
        for (word in listOf(
            "@interface", "@implementation", "@end", "@protocol",
            "@property", "@synthesize", "@dynamic", "@class",
            "@public", "@private", "@protected", "@optional",
            "@required", "@selector", "@encode", "@synchronized",
            "@try", "@catch", "@finally", "@throw",
            "@autoreleasepool", "@import", "@available"
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        // A bare directive word with no @ does not dye.
        val bare = "interface implementation end protocol property"
        assertTrue(
            highlightObjectiveC(bare)
                .none { it.kind == PythonSpanKind.Keyword }
        )
        // An unknown @ word does not dye.
        val unknown = "@interfacex @foo @bar"
        assertTrue(
            highlightObjectiveC(unknown)
                .none { it.kind == PythonSpanKind.Keyword }
        )
        // @encode(int): the int inside the parens dyes — the
        // parens hold a type, so every identifier word inside
        // them dyes (v0.1.147).
        val encode = "@encode(int)"
        assertTrue(
            highlightObjectiveC(encode).any {
                it.kind == PythonSpanKind.Keyword &&
                    encode.substring(it.start, it.end) == "int"
            }
        )
    }

    @Test
    fun objectiveCStrings() {
        // A plain @ string dyes green from the quote; the @
        // itself stays plain, like the L in a C wide string.
        val text = "NSString *s = @\"hello\" int y"
        val spans = spansForLanguage(text, SyntaxLanguage.OBJECTIVE_C)
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hello\""
            }
        )
        // A plain C string dyes green too.
        val plain = "const char *s = \"hello\" int y"
        val plainSpans = spansForLanguage(plain, SyntaxLanguage.OBJECTIVE_C)
        assertTrue(
            plainSpans.any {
                it.kind == PythonSpanKind.String &&
                    plain.substring(it.start, it.end) == "\"hello\""
            }
        )
        // '//' and the block-comment opener inside a string
        // are not comments.
        val slash = "id s = @\"http://x\" int y"
        val slashSpans = spansForLanguage(slash, SyntaxLanguage.OBJECTIVE_C)
        assertTrue(slashSpans.none { it.kind == PythonSpanKind.Comment })
        val directiveInString = "id s = @\"@interface\" int y"
        val directiveSpans = spansForLanguage(
            directiveInString, SyntaxLanguage.OBJECTIVE_C
        )
        assertTrue(
            directiveSpans.none {
                it.kind == PythonSpanKind.Keyword &&
                    directiveInString.substring(it.start, it.end) == "@interface"
            }
        )
        // A string cannot span a bare line break: the string
        // ends at the line break and the next line is code.
        val bare = "@\"abc\ndef\""
        val bareSpans = highlightObjectiveC(bare)
        assertTrue(
            bareSpans.any {
                it.kind == PythonSpanKind.String &&
                    it.start == 1 && it.end == 5
            }
        )
        assertTrue(
            bareSpans.none {
                bare.substring(it.start, it.end) == "def"
            }
        )
        // A backslash at the end of the line splices the
        // string onto the next line: one whole green span.
        val spliced = "@\"abc\\\ndef\""
        val splicedSpans = highlightObjectiveC(spliced)
        assertEquals(1, splicedSpans.size)
        assertEquals(PythonSpanKind.String, splicedSpans[0].kind)
        assertEquals(1, splicedSpans[0].start)
        assertEquals(spliced.length, splicedSpans[0].end)
        // An escaped quote does not end the string.
        val escaped = "id s = @\"a\\\"b\" int y"
        val escapedSpans = spansForLanguage(escaped, SyntaxLanguage.OBJECTIVE_C)
        assertTrue(
            escapedSpans.any {
                it.kind == PythonSpanKind.String &&
                    escaped.substring(it.start, it.end) == "\"a\\\"b\""
            }
        )
        // An unclosed string runs to the end of the line.
        val unclosed = "id s = @\"abc int y"
        val unclosedSpans = spansForLanguage(unclosed, SyntaxLanguage.OBJECTIVE_C)
        assertTrue(
            unclosedSpans.any {
                it.kind == PythonSpanKind.String &&
                    it.start == 8 && it.end == unclosed.length
            }
        )
    }

    @Test
    fun objectiveCBoxedLiterals() {
        // A boxed number is not a string: the @ is skipped and
        // the digits stay plain (numbers are not dyed).
        assertTrue(highlightObjectiveC("x = @42;").isEmpty())
        assertTrue(highlightObjectiveC("x = @3.14;").isEmpty())
        // A boxed char literal still dyes the char itself green,
        // like a C char literal.
        val boxedChar = "x = @'c';"
        val charSpans = highlightObjectiveC(boxedChar)
        assertTrue(
            charSpans.any {
                it.kind == PythonSpanKind.String &&
                    boxedChar.substring(it.start, it.end) == "'c'"
            }
        )
        // A boxed collection dyes the strings inside green.
        val boxedArray = "x = @[@\"a\", @\"b\"];"
        val arraySpans = highlightObjectiveC(boxedArray)
        assertTrue(
            arraySpans.any {
                it.kind == PythonSpanKind.String &&
                    boxedArray.substring(it.start, it.end) == "\"a\""
            }
        )
        assertTrue(
            arraySpans.any {
                it.kind == PythonSpanKind.String &&
                    boxedArray.substring(it.start, it.end) == "\"b\""
            }
        )
        val boxedDict = "x = @{@\"k\": @\"v\"};"
        val dictSpans = highlightObjectiveC(boxedDict)
        assertTrue(
            dictSpans.any {
                it.kind == PythonSpanKind.String &&
                    boxedDict.substring(it.start, it.end) == "\"k\""
            }
        )
        // A boxed expression colors its code as usual.
        assertTrue(highlightObjectiveC("x = @(1 + 2);").isEmpty())
        assertTrue(highlightObjectiveC("x = @(intValue);").isEmpty())
    }

    @Test
    fun objectiveCPreprocessor() {
        // #import with a framework header: the directive is a
        // keyword, the <…> header name is a string.
        val framework = "#import <Foundation/Foundation.h>"
        val frameworkSpans = spansForLanguage(framework, SyntaxLanguage.OBJECTIVE_C)
        assertTrue(
            frameworkSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    framework.substring(it.start, it.end) == "#import"
            }
        )
        assertTrue(
            frameworkSpans.any {
                it.kind == PythonSpanKind.String &&
                    framework.substring(it.start, it.end) == "<Foundation/Foundation.h>"
            }
        )
        // #import with a quoted header: the "…" name is a string.
        val ownHeader = "#import \"MyClass.h\""
        val ownSpans = spansForLanguage(ownHeader, SyntaxLanguage.OBJECTIVE_C)
        assertTrue(
            ownSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    ownHeader.substring(it.start, it.end) == "#import"
            }
        )
        assertTrue(
            ownSpans.any {
                it.kind == PythonSpanKind.String &&
                    ownHeader.substring(it.start, it.end) == "\"MyClass.h\""
            }
        )
        // #include still works the same way.
        val include = "#include <stdio.h>"
        val includeSpans = spansForLanguage(include, SyntaxLanguage.OBJECTIVE_C)
        assertTrue(
            includeSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    include.substring(it.start, it.end) == "#include"
            }
        )
        assertTrue(
            includeSpans.any {
                it.kind == PythonSpanKind.String &&
                    include.substring(it.start, it.end) == "<stdio.h>"
            }
        )
        // #define: the directive is dyed, the macro name stays plain.
        val define = "#define MAX 10"
        val defineSpans = spansForLanguage(define, SyntaxLanguage.OBJECTIVE_C)
        assertTrue(
            defineSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    define.substring(it.start, it.end) == "#define"
            }
        )
        assertTrue(
            defineSpans.none {
                it.kind == PythonSpanKind.Keyword &&
                    define.substring(it.start, it.end) == "MAX"
            }
        )
        // An unknown directive is not dyed at all.
        val typo = "#foo <stdio.h>"
        val typoSpans = spansForLanguage(typo, SyntaxLanguage.OBJECTIVE_C)
        assertTrue(typoSpans.none { it.kind == PythonSpanKind.Keyword })
        // A '#' after code on the same line is not a directive:
        // only the int before it dyes.
        val afterCode = "int x = 1; #import <Foundation/Foundation.h>"
        val afterSpans = spansForLanguage(afterCode, SyntaxLanguage.OBJECTIVE_C)
        assertTrue(
            afterSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    afterCode.substring(it.start, it.end) == "int"
            }
        )
        assertTrue(
            afterSpans.none {
                it.kind == PythonSpanKind.Keyword &&
                    afterCode.substring(it.start, it.end) == "#import"
            }
        )
        assertTrue(afterSpans.none { it.kind == PythonSpanKind.String })
    }

    @Test
    fun objectiveCComments() {
        // A // line comment dyes gray to the end of the line.
        val line = "int x = 1; // @interface int"
        val lineSpans = highlightObjectiveC(line)
        assertTrue(
            lineSpans.any {
                it.kind == PythonSpanKind.Comment &&
                    line.substring(it.start, it.end) == "// @interface int"
            }
        )
        assertTrue(
            lineSpans.none {
                it.kind == PythonSpanKind.Keyword &&
                    line.substring(it.start, it.end) == "@interface"
            }
        )
        // A block comment dyes gray and does not nest: the first
        // closing mark ends it, the code after it colors again.
        val block = "/* /* */ int x = 1;"
        val blockSpans = highlightObjectiveC(block)
        assertTrue(
            blockSpans.any {
                it.kind == PythonSpanKind.Comment &&
                    block.substring(it.start, it.end) == "/* /* */"
            }
        )
        assertTrue(
            blockSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    block.substring(it.start, it.end) == "int"
            }
        )
        // A keyword inside a comment is not dyed.
        val inComment = "/* int */"
        val commentSpans = highlightObjectiveC(inComment)
        assertTrue(commentSpans.size == 1)
        assertTrue(commentSpans[0].kind == PythonSpanKind.Comment)
        // An unterminated block comment runs to the end of file.
        val unterminated = "/* hello"
        val unterminatedSpans = highlightObjectiveC(unterminated)
        assertTrue(unterminatedSpans.size == 1)
        assertTrue(unterminatedSpans[0].kind == PythonSpanKind.Comment)
    }

    @Test
    fun objectiveCChars() {
        // Plain, escaped and multi-character char literals dye green.
        val text = "char c = 'a';\nchar d = '\\n';\nchar e = '\\\\';\n" +
            "char f = '\\'';\nint g = 'ab';"
        val spans = highlightObjectiveC(text)
        for (lit in listOf("'a'", "'\\n'", "'\\\\'", "'\\''", "'ab'")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.String &&
                        text.substring(it.start, it.end) == lit
                }
            )
        }
        // An empty char literal does not crash: the scanner
        // closes it at once and dyes it as a string.
        val emptyChar = "char c = '';"
        val emptySpans = highlightObjectiveC(emptyChar)
        assertTrue(
            emptySpans.any {
                it.kind == PythonSpanKind.String &&
                    emptyChar.substring(it.start, it.end) == "''"
            }
        )
        // An unclosed char literal dyes nothing: no string span,
        // and the int after it is still dyed.
        val unclosedChar = "char c = 'ab int y"
        val unclosedSpans = highlightObjectiveC(unclosedChar)
        assertTrue(unclosedSpans.none { it.kind == PythonSpanKind.String })
        assertTrue(
            unclosedSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    unclosedChar.substring(it.start, it.end) == "int"
            }
        )
    }

    @Test
    fun objectiveCWordBoundary() {
        // "int" inside "integer" is not dyed.
        assertTrue(
            spansForLanguage("integer", SyntaxLanguage.OBJECTIVE_C)
                .none { it.kind == PythonSpanKind.Keyword }
        )
        // "id" inside "identity" / "hide" is not dyed.
        assertTrue(
            spansForLanguage("identity", SyntaxLanguage.OBJECTIVE_C)
                .none { it.kind == PythonSpanKind.Keyword }
        )
        assertTrue(
            spansForLanguage("hide", SyntaxLanguage.OBJECTIVE_C)
                .none { it.kind == PythonSpanKind.Keyword }
        )
        // "nil" inside "nils" is not dyed.
        assertTrue(
            spansForLanguage("nils", SyntaxLanguage.OBJECTIVE_C)
                .none { it.kind == PythonSpanKind.Keyword }
        )
        // "interface" inside "interfacex" is not dyed, with or
        // without the @.
        assertTrue(
            spansForLanguage("interfacex", SyntaxLanguage.OBJECTIVE_C)
                .none { it.kind == PythonSpanKind.Keyword }
        )
        assertTrue(
            spansForLanguage("@interfacex", SyntaxLanguage.OBJECTIVE_C)
                .none { it.kind == PythonSpanKind.Keyword }
        )
        // Keywords are case-sensitive.
        assertTrue(
            spansForLanguage("Interface ID NIL", SyntaxLanguage.OBJECTIVE_C)
                .none { it.kind == PythonSpanKind.Keyword }
        )
        // A keyword inside a string is not dyed.
        val inString = "@\"int\""
        val stringSpans = spansForLanguage(inString, SyntaxLanguage.OBJECTIVE_C)
        assertTrue(stringSpans.size == 1)
        assertTrue(stringSpans[0].kind == PythonSpanKind.String)
        // A type name is not dyed: this version dyes keywords only.
        assertTrue(
            spansForLanguage("NSObject o", SyntaxLanguage.OBJECTIVE_C)
                .none { it.kind == PythonSpanKind.Keyword }
        )
        assertTrue(
            spansForLanguage("Point p", SyntaxLanguage.OBJECTIVE_C)
                .none { it.kind == PythonSpanKind.Keyword }
        )
    }

    @Test
    fun objectiveCNumbersPlain() {
        val text = "a = 42\nb = 0xFF\nc = 010\nd = 1.5\ne = 1e10\n" +
            "f = .5\ng = 5.\nh = 1L\ni = 2u\nj = 0b101"
        val spans = highlightObjectiveC(text)
        assertTrue(spans.isEmpty())
        // 1_000 does not compile in ObjC either (no digit
        // separators), but the highlighter just skips it without
        // crashing or dyeing anything.
        assertTrue(highlightObjectiveC("x = 1_000").isEmpty())
    }

    @Test
    fun objectiveCMessageSend() {
        // Message sends are punctuation: the brackets dye nothing
        // and the receiver / selector names stay plain.
        val send = "[o doThing]"
        val sendSpans = highlightObjectiveC(send)
        assertTrue(sendSpans.isEmpty())
        val nested = "[[Foo alloc] init]"
        assertTrue(highlightObjectiveC(nested).isEmpty())
        // A method definition dyes nothing by itself: - / + are
        // punctuation and the names stay plain.
        val method = "- (void)doThing { }"
        val methodSpans = highlightObjectiveC(method)
        assertTrue(
            methodSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    method.substring(it.start, it.end) == "void"
            }
        )
        assertTrue(
            methodSpans.none {
                it.kind == PythonSpanKind.Keyword &&
                    method.substring(it.start, it.end) == "doThing"
            }
        )
        val classMethod = "+ (id)shared { return nil; }"
        val classSpans = highlightObjectiveC(classMethod)
        assertTrue(
            classSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    classMethod.substring(it.start, it.end) == "id"
            }
        )
        assertTrue(
            classSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    classMethod.substring(it.start, it.end) == "nil"
            }
        )
    }

    @Test
    fun resolvedLanguageDrivesObjectiveCSpans() {
        val text = "@interface Foo"
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("main.m", SyntaxLanguage.AUTO)
            ).isNotEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("main.m", SyntaxLanguage.PLAIN)
            ).isEmpty()
        )
        assertTrue(
            spansForLanguage(
                text,
                resolveSyntaxLanguage("main.c", SyntaxLanguage.OBJECTIVE_C)
            ).isNotEmpty()
        )
    }

    @Test
    fun objectiveCEmptyAndTrailingKeyword() {
        assertTrue(highlightObjectiveC("").isEmpty())
        assertTrue(highlightObjectiveC("   ").isEmpty())
        // A keyword at the end of the file, with no trailing
        // space, still dyes.
        val spans = highlightObjectiveC("x = 1\nint")
        assertEquals(1, spans.size)
        assertEquals(PythonSpanKind.Keyword, spans[0].kind)
        assertEquals(6, spans[0].start)
        assertEquals(9, spans[0].end)
    }

    @Test
    fun objectiveCppKeywords() {
        // The 46 C++-only words (probe-objcxx.py cppkw-*-mm):
        // keywords in a .mm file, plain identifiers in a .m file.
        val words = listOf(
            "alignas", "alignof", "and", "and_eq", "bitand",
            "bitor", "bool", "catch", "class", "compl",
            "constexpr", "decltype",
            "delete", "dynamic_cast", "explicit", "export", "false",
            "friend", "mutable", "namespace", "new", "noexcept",
            "not", "not_eq", "nullptr", "operator", "or", "or_eq",
            "private", "protected", "public", "reinterpret_cast",
            "static_assert", "static_cast", "template",
            "this", "thread_local", "throw", "true", "try", "typeid",
            "typename", "using", "virtual", "xor", "xor_eq"
        )
        assertEquals(46, words.size)
        val text = words.joinToString(" ")
        val cppSpans = highlightObjectiveC(text, true)
        for (word in words) {
            assertTrue(
                cppSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        // Same text as plain ObjC (.m): none of them dyes.
        assertTrue(
            highlightObjectiveC(text, false)
                .none { it.kind == PythonSpanKind.Keyword }
        )
        assertTrue(
            highlightObjectiveC(text)
                .none { it.kind == PythonSpanKind.Keyword }
        )
    }

    @Test
    fun objectiveCppNotKeywords() {
        // Probe-objcxx.py not-*: asm is a GNU extension keyword
        // in both modes, not C++-only; concept / consteval /
        // constinit / requires are C++20 keywords that still
        // compile as variable names under the default standard.
        // None of them dyes in either mode.
        val text = "asm concept consteval constinit requires"
        assertTrue(
            highlightObjectiveC(text, false)
                .none { it.kind == PythonSpanKind.Keyword }
        )
        assertTrue(
            highlightObjectiveC(text, true)
                .none { it.kind == PythonSpanKind.Keyword }
        )
    }

    @Test
    fun objectiveCppKeywordsCaseSensitive() {
        // Whole words, case-sensitive: class dyes in .mm mode,
        // Template / NAMESPACE never dye, Class dyes in both
        // modes (it is an ObjC built-in type, not a C++ word).
        val text = "class Template NAMESPACE Class"
        val cppSpans = highlightObjectiveC(text, true)
        assertTrue(
            cppSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "class"
            }
        )
        assertTrue(
            cppSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "Class"
            }
        )
        assertTrue(
            cppSpans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "Template" ||
                        text.substring(it.start, it.end) == "NAMESPACE")
            }
        )
    }

    @Test
    fun objectiveCEncodeTypeNames() {
        // The parens after @encode hold a type: every identifier
        // word inside dyes, not just the keywords.
        val structText = "@encode(struct Point)"
        assertTrue(
            highlightObjectiveC(structText).any {
                it.kind == PythonSpanKind.Keyword &&
                    structText.substring(it.start, it.end) == "Point"
            }
        )
        val constText = "@encode(const char *)"
        val constSpans = highlightObjectiveC(constText)
        for (word in listOf("const", "char")) {
            assertTrue(
                constSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        constText.substring(it.start, it.end) == word
                }
            )
        }
        val arrayText = "@encode(int[3])"
        assertTrue(
            highlightObjectiveC(arrayText).any {
                it.kind == PythonSpanKind.Keyword &&
                    arrayText.substring(it.start, it.end) == "int"
            }
        )
        // Nested parens (a function-pointer type): int and void
        // both dye.
        val fnText = "@encode(int (*)(void))"
        val fnSpans = highlightObjectiveC(fnText)
        for (word in listOf("int", "void")) {
            assertTrue(
                fnSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        fnText.substring(it.start, it.end) == word
                }
            )
        }
        val nsText = "@encode(NSString *)"
        assertTrue(
            highlightObjectiveC(nsText).any {
                it.kind == PythonSpanKind.Keyword &&
                    nsText.substring(it.start, it.end) == "NSString"
            }
        )
        // A space before the paren is legal and still dyes.
        val spaceText = "@encode (MyStruct)"
        assertTrue(
            highlightObjectiveC(spaceText).any {
                it.kind == PythonSpanKind.Keyword &&
                    spaceText.substring(it.start, it.end) == "MyStruct"
            }
        )
        // A plain type name, not a keyword, dyes too.
        val plainText = "@encode(MyStruct)"
        assertTrue(
            highlightObjectiveC(plainText).any {
                it.kind == PythonSpanKind.Keyword &&
                    plainText.substring(it.start, it.end) == "MyStruct"
            }
        )
    }

    @Test
    fun objectiveCProtocolTypeNames() {
        // The parens after @protocol hold a protocol name.
        val text = "@protocol(Greetable)"
        assertTrue(
            highlightObjectiveC(text).any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "Greetable"
            }
        )
        val spaceText = "@protocol (P)"
        assertTrue(
            highlightObjectiveC(spaceText).any {
                it.kind == PythonSpanKind.Keyword &&
                    spaceText.substring(it.start, it.end) == "P"
            }
        )
        // The declaration form has no parens: the name stays
        // plain, like the name after @interface.
        val declText = "@protocol Foo"
        val declSpans = highlightObjectiveC(declText)
        assertTrue(
            declSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    declText.substring(it.start, it.end) == "@protocol"
            }
        )
        assertTrue(
            declSpans.none {
                it.kind == PythonSpanKind.Keyword &&
                    declText.substring(it.start, it.end) == "Foo"
            }
        )
    }

    @Test
    fun objectiveCTypeParenNegatives() {
        // @selector parens hold a method name, not a type.
        val selectorText = "@selector(foo:bar:)"
        val selectorSpans = highlightObjectiveC(selectorText)
        assertTrue(
            selectorSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    selectorText.substring(it.start, it.end) == "@selector"
            }
        )
        assertTrue(
            selectorSpans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (selectorText.substring(it.start, it.end) == "foo" ||
                        selectorText.substring(it.start, it.end) == "bar")
            }
        )
        // @available parens hold a version list, not a type.
        val availableText = "@available(iOS 13, *)"
        val availableSpans = highlightObjectiveC(availableText)
        assertTrue(
            availableSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    availableText.substring(it.start, it.end) == "@available"
            }
        )
        assertTrue(
            availableSpans.none {
                it.kind == PythonSpanKind.Keyword &&
                    availableText.substring(it.start, it.end) == "iOS"
            }
        )
        // An unterminated @encode never swallows the code after
        // it: @encode, int, int dye, x stays plain.
        val openText = "@encode(int\nint x = 1;"
        val openSpans = highlightObjectiveC(openText)
        assertEquals(3, openSpans.count { it.kind == PythonSpanKind.Keyword })
        assertTrue(
            openSpans.none {
                it.start <= 16 && 16 < it.end
            }
        )
        // Same, with a close paren on a later line: the scan
        // never crosses the line break, so foo / bar stay plain.
        val openCrossText = "@encode(int\nfoo(bar)"
        val openCrossSpans = highlightObjectiveC(openCrossText)
        assertTrue(
            openCrossSpans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (openCrossText.substring(it.start, it.end) == "foo" ||
                        openCrossText.substring(it.start, it.end) == "bar")
            }
        )
    }

    @Test
    fun objectiveCppAndEncodeCombined() {
        // One .mm sample: C++ keywords and @ type parens dye
        // together; the same text as .m dyes only the @ type
        // names, never the C++ words.
        val text = "template<class T> class Box { bool flag = true; } " +
            "const char *e = @encode(struct Point); " +
            "id p = @protocol(Greetable);"
        val cppSpans = highlightObjectiveC(text, true)
        for (word in listOf("template", "class", "bool", "true", "Point", "Greetable")) {
            assertTrue(
                cppSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        val plainSpans = highlightObjectiveC(text, false)
        for (word in listOf("Point", "Greetable")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        for (word in listOf("template", "class", "bool", "true")) {
            assertTrue(
                plainSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun spansForLanguageObjectiveCppFlag() {
        // The seam: objectiveCpp=true dyes C++ words under
        // OBJECTIVE_C, the default (false) does not, and the
        // flag is ignored by every other language.
        val text = "class Box { }"
        assertTrue(
            spansForLanguage(text, SyntaxLanguage.OBJECTIVE_C, true).any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "class"
            }
        )
        assertTrue(
            spansForLanguage(text, SyntaxLanguage.OBJECTIVE_C).none {
                it.kind == PythonSpanKind.Keyword
            }
        )
        val protoText = "@protocol(Greetable)"
        assertTrue(
            spansForLanguage(protoText, SyntaxLanguage.OBJECTIVE_C, true).any {
                it.kind == PythonSpanKind.Keyword &&
                    protoText.substring(it.start, it.end) == "Greetable"
            }
        )
        assertTrue(
            spansForLanguage(text, SyntaxLanguage.CPLUSPLUS, true).any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "class"
            }
        )
        assertTrue(
            spansForLanguage(text, SyntaxLanguage.C, true).none {
                it.kind == PythonSpanKind.Keyword
            }
        )
    }
    @Test
    fun assemblyMnemonicsAllDye() {
        // Every word in ASSEMBLY_MNEMONICS (probe-asm.py
        // verified-table.txt, 630 words): each on its own
        // line dyes Keyword. The list is generated from
        // the probe output, never hand-typed, so the
        // count below catches any drift between the
        // table and this test.
        val words = listOf(
            "abs", "adc", "adcs", "add", "addp", "adds", "adr", "adrp",
            "aesd", "aese", "aesimc", "aesmc", "and", "ands", "asr", "asrv",
            "at", "b", "bfi", "bfxil", "bic", "bics", "bl", "blr",
            "br", "brk", "cbnz", "cbz", "cinc", "cinv", "clrex", "clz",
            "cmeq", "cmgt", "cmn", "cmp", "crc32b", "crc32cb", "crc32ch", "crc32cw",
            "crc32cx", "crc32h", "crc32w", "crc32x", "csel", "cset", "csetm", "csinc",
            "csinv", "csneg", "dc", "dmb", "dsb", "dup", "eon", "eor",
            "eors", "ext", "extr", "fabs", "fadd", "fcmp", "fcmpe", "fcsel",
            "fcvt", "fcvtzs", "fcvtzu", "fdiv", "fmax", "fmin", "fmov", "fmul",
            "fneg", "frintn", "frintz", "fsqrt", "fsub", "hlt", "hvc", "ic",
            "ins", "isb", "ldaxp", "ldaxr", "ldp", "ldpsw", "ldr", "ldrb",
            "ldrh", "ldrsb", "ldrsh", "ldrsw", "ldur", "ldurb", "ldurh", "ldursb",
            "ldursh", "ldursw", "ldxp", "ldxr", "lsl", "lslv", "lsr", "lsrv",
            "madd", "mov", "movk", "movn", "movz", "mrs", "msr", "msub",
            "mul", "mvn", "neg", "negs", "ngc", "ngcs", "nop", "orn",
            "orr", "orrs", "pmull", "pmull2", "prfm", "prfum", "rbit", "ret",
            "rev", "rev16", "rev32", "rev64", "ror", "rorv", "sbc", "sbcs",
            "sbfiz", "sbfm", "sbfx", "scvtf", "sdiv", "sev", "sevl", "sha1h",
            "sha1su0", "sha1su1", "sha256h", "sha256h2", "sha256su0", "sha256su1", "shl", "smax",
            "smc", "smin", "smov", "smulh", "smull", "sqadd", "sshr", "stlxp",
            "stlxr", "stp", "str", "strb", "strh", "stur", "sturb", "sturh",
            "stxp", "stxr", "sub", "subs", "svc", "sxtb", "sxth", "sxtw",
            "sys", "tbl", "tbnz", "tbz", "tlbi", "trn1", "trn2", "tst",
            "ubfiz", "ubfm", "ubfx", "ucvtf", "udiv", "umax", "umin", "umov",
            "umulh", "umull", "uqadd", "ushr", "uxtb", "uxth", "uxtw", "uzp1",
            "uzp2", "wfe", "wfi", "yield", "zip1", "zip2", "bal", "bcc",
            "bcs", "beq", "bfc", "bge", "bgt", "bhi", "bhs", "bkpt",
            "blal", "blcc", "blcs", "ble", "bleq", "blge", "blgt", "blhi",
            "blhs", "blle", "bllo", "blls", "bllt", "blmi", "blne", "blo",
            "blpl", "bls", "blt", "blvc", "blvs", "blx", "bmi", "bne",
            "bpl", "bvc", "bvs", "bx", "cpsid", "cpsie", "it", "ldm",
            "ldmda", "ldmdb", "ldmea", "ldmfd", "ldmia", "ldmib", "ldrd", "ldrex",
            "ldrexb", "ldrexd", "ldrexh", "mla", "mlas", "mls", "movs", "movt",
            "movw", "muls", "pkhbt", "pkhtb", "pld", "pli", "pop", "push",
            "qadd", "qsub", "revsh", "rrx", "rsb", "rsbs", "rsc", "rscs",
            "sel", "setend", "smlabb", "smlabt", "smlad", "smlal", "smlals", "smlatb",
            "smlatt", "smlsd", "smmla", "smmls", "smuad", "smulbb", "smulbt", "smulls",
            "smultb", "smultt", "smusd", "ssat", "stm", "stmda", "stmdb", "stmea",
            "stmfd", "stmia", "stmib", "strd", "strex", "strexb", "strexd", "strexh",
            "swi", "sxtab", "sxtah", "sxtb16", "teq", "umlal", "umlals", "umulls",
            "usad8", "usada8", "usat", "uxtab", "uxtah", "uxtb16", "aaa", "aad",
            "aam", "aas", "adcx", "adox", "aesdec", "aesdeclast", "aesenc", "aesenclast",
            "aeskeygenassist", "andn", "arpl", "bextr", "blsi", "blsmsk", "blsr", "bound",
            "bsf", "bsr", "bswap", "bt", "btc", "btr", "bts", "call",
            "cbw", "cdq", "cdqe", "clc", "cld", "clflush", "clflushopt", "cli",
            "clwb", "cmc", "cmova", "cmovae", "cmovb", "cmovbe", "cmove", "cmovg",
            "cmovge", "cmovl", "cmovle", "cmovne", "cmovno", "cmovnp", "cmovns", "cmovo",
            "cmovp", "cmovs", "cmps", "cmpsb", "cmpsd", "cmpsl", "cmpsq", "cmpsw",
            "cmpxchg", "cmpxchg16b", "cmpxchg8b", "cpuid", "cqo", "crc32", "cwd", "cwde",
            "daa", "das", "dec", "div", "enter", "fxrstor", "fxsave", "idiv",
            "imul", "in", "inc", "insb", "insl", "insw", "int", "int3",
            "into", "invlpg", "invpcid", "iret", "iretq", "ja", "jae", "jb",
            "jbe", "jcxz", "je", "jecxz", "jg", "jge", "jl", "jle",
            "jmp", "jne", "jno", "jnp", "jns", "jnz", "jo", "jp",
            "jpe", "jpo", "jrcxz", "js", "jz", "lahf", "lar", "lea",
            "leave", "lfence", "lgdt", "lidt", "lldt", "lmsw", "lods", "lodsb",
            "lodsl", "lodsq", "lodsw", "loop", "loope", "loopne", "loopnz", "loopz",
            "ltr", "lzcnt", "mfence", "monitor", "movapd", "movaps", "movbe", "movd",
            "movdqa", "movdqu", "movmskps", "movq", "movsb", "movsd", "movsl", "movslq",
            "movsq", "movss", "movsw", "movsx", "movupd", "movups", "movzx", "mulx",
            "mwait", "not", "or", "out", "outs", "outsb", "outsl", "outsw",
            "paddd", "pause", "pclmulqdq", "pcmpeqd", "pdep", "pext", "pmovmskb", "popa",
            "popcnt", "popf", "popfd", "popfl", "popfq", "popfw", "prefetch", "prefetchnta",
            "prefetcht0", "prefetcht1", "prefetcht2", "pusha", "pushf", "pushfd", "pushfl", "pushfq",
            "pushfw", "pxor", "rcl", "rcr", "rdfsbase", "rdgsbase", "rdmsr", "rdrand",
            "rdseed", "rdtsc", "rdtscp", "rep", "repe", "repne", "repnz", "repz",
            "retf", "retn", "rol", "rorx", "sahf", "sal", "sar", "sarx",
            "sbb", "scas", "scasb", "scasl", "scasq", "scasw", "seta", "setae",
            "setb", "setbe", "sete", "setg", "setge", "setl", "setle", "setne",
            "setno", "setnp", "setns", "seto", "setp", "sets", "sfence", "sgdt",
            "sha1msg1", "sha1msg2", "sha1nexte", "sha1rnds4", "sha256msg1", "sha256msg2", "sha256rnds2", "shld",
            "shlx", "shr", "shrd", "shrx", "sidt", "sldt", "smsw", "stc",
            "std", "sti", "stos", "stosb", "stosl", "stosq", "stosw", "syscall",
            "sysenter", "sysexit", "sysret", "test", "tzcnt", "ud1", "ud2", "verr",
            "verw", "vfmadd132ps", "vfmadd213ps", "vfmadd231ps", "vfmsub132ps", "vfmsub213ps", "vfmsub231ps", "vfnmadd132ps",
            "vfnmadd213ps", "vfnmadd231ps", "vfnmsub132ps", "vfnmsub213ps", "vfnmsub231ps", "vmovaps", "vmovdqa", "vmovdqu",
            "vmovups", "vpaddd", "vpxor", "vzeroall", "vzeroupper", "wbinvd", "wrfsbase", "wrgsbase",
            "wrmsr", "xadd", "xchg", "xgetbv", "xlat", "xlatb", "xor", "xrstor",
            "xrstors", "xsave", "xsavec", "xsaveopt", "xsaves", "xsetbv",
        )
        assertEquals(630, words.size)
        val text = words.joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }
    @Test
    fun assemblyMnemonicsCaseInsensitive() {
        // GAS is case-insensitive for mnemonics (probe-asm.py
        // case-upper-mnemonic / case-upper-x86): MOV / Mov dye
        // just like mov, and a register in caps dyes too.
        val text = "MOV Mov ADD add MOV X0, X1"
        val spans = highlightAssembly(text)
        for (word in listOf("MOV", "Mov", "ADD", "add", "X0", "X1")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun assemblyRegistersAllDye() {
        // A sample across every register class, plus the range
        // boundaries (probe-asm.py register + range probes):
        // x30 and x31 dye since v0.1.149 (RISC-V t6; the shared
        // scanner cannot tell the arch apart), w30 / w31, r15 /
        // r16, v31 / v32, q31 / q32, xmm15 and xmm31 dye / xmm32
        // does not, zmm31 / zmm32, r8d dyes / r16d does not.
        val dyeWords = listOf(
            "x0", "x30", "x31", "w0", "w30", "r0", "r15", "r8",
            "r8d", "r8w", "r8b", "r15d",
            "v0", "v31", "q0", "q31", "d0", "d31",
            "s0", "s31", "h0", "h31", "b0", "b31",
            "xmm0", "xmm15", "xmm31", "ymm0", "ymm31",
            "zmm0", "zmm31",
            "sp", "lr", "pc", "fp", "ip", "sl", "xzr", "wzr", "rip",
            "eax", "ebx", "ecx", "edx", "esi", "edi", "esp", "ebp",
            "rax", "rbx", "rcx", "rdx", "rsi", "rdi", "rsp", "rbp",
            "ax", "bx", "cx", "dx", "si", "di", "bp",
            "al", "ah", "bl", "bh", "cl", "ch", "dl", "dh",
            "sil", "dil", "spl", "bpl",
            "cs", "ds", "es", "fs", "gs", "ss"
        )
        val text = dyeWords.joinToString(" ")
        val spans = highlightAssembly(text)
        for (word in dyeWords) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        // Out-of-range names stay plain: w31 is an SP alias
        // the assembler accepts but real code never writes,
        // r16 is a clang wrap quirk, and the 32s never
        // assemble at all. (x31 used to be in this list —
        // v0.1.149 dyes it, because RISC-V t6 is a real
        // register and the scanner cannot tell the arch apart.)
        val plainWords = listOf(
            "w31", "r16", "r16d",
            "v32", "q32", "d32", "s32", "h32", "b32",
            "xmm32", "ymm32", "zmm32"
        )
        val plainText = plainWords.joinToString(" ")
        assertTrue(
            highlightAssembly(plainText)
                .none { it.kind == PythonSpanKind.Keyword }
        )
    }

    @Test
    fun assemblyLabels() {
        // A label definition: a word at the start of a line,
        // followed by a colon. The span covers the label
        // without the colon.
        val fooText = "foo:"
        val fooSpans = highlightAssembly(fooText)
        assertEquals(1, fooSpans.size)
        assertEquals(0, fooSpans[0].start)
        assertEquals(3, fooSpans[0].end)
        assertEquals(PythonSpanKind.Keyword, fooSpans[0].kind)
        // A local label with a leading dot dyes the same way.
        val localText = ".L1:"
        val localSpans = highlightAssembly(localText)
        assertEquals(1, localSpans.size)
        assertEquals(0, localSpans[0].start)
        assertEquals(3, localSpans[0].end)
        assertEquals(PythonSpanKind.Keyword, localSpans[0].kind)
        // A label and an instruction on one line: both dye.
        val bothText = "foo: mov x0, x1"
        val bothSpans = highlightAssembly(bothText)
        for (word in listOf("foo", "mov", "x0")) {
            assertTrue(
                bothSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        bothText.substring(it.start, it.end) == word
                }
            )
        }
        // ret: is a label, not a mnemonic — the label check
        // beats the mnemonic table, and it still dyes.
        val retText = "ret:"
        assertTrue(
            highlightAssembly(retText).any {
                it.kind == PythonSpanKind.Keyword &&
                    retText.substring(it.start, it.end) == "ret"
            }
        )
        // A colon inside a relocation (not at line start) is not
        // a label: lower16 and foo stay plain.
        val relocText = "mov x0, #:lower16:foo"
        val relocSpans = highlightAssembly(relocText)
        assertTrue(
            relocSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    relocText.substring(it.start, it.end) == "mov"
            }
        )
        assertTrue(
            relocSpans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (relocText.substring(it.start, it.end) == "lower16" ||
                        relocText.substring(it.start, it.end) == "foo")
            }
        )
        // A label used as an operand stays plain — only the
        // definition dyes.
        val refText = "b .L1"
        val refSpans = highlightAssembly(refText)
        assertEquals(1, refSpans.size)
        assertTrue(
            refSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    refText.substring(it.start, it.end) == "b"
            }
        )
        assertTrue(
            refSpans.none {
                refText.substring(it.start, it.end) == ".L1"
            }
        )
    }

    @Test
    fun assemblyComments() {
        // // to end of line: the mov inside is not an instruction.
        val slashText = "// mov x0, x1"
        val slashSpans = highlightAssembly(slashText)
        assertEquals(1, slashSpans.size)
        assertEquals(PythonSpanKind.Comment, slashSpans[0].kind)
        assertEquals(0, slashSpans[0].start)
        assertEquals(13, slashSpans[0].end)
        // /* */ block comment, one line and across lines.
        val blockText = "/* mov x0, x1 */"
        val blockSpans = highlightAssembly(blockText)
        assertEquals(1, blockSpans.size)
        assertEquals(PythonSpanKind.Comment, blockSpans[0].kind)
        val multiText = "/* mov\nx0 */"
        val multiSpans = highlightAssembly(multiText)
        assertEquals(1, multiSpans.size)
        assertEquals(PythonSpanKind.Comment, multiSpans[0].kind)
        assertTrue(
            multiSpans.none { it.kind == PythonSpanKind.Keyword }
        )
        // ; to end of line (the ARM / NASM / MASM rule).
        val semiText = "; mov x0, x1"
        val semiSpans = highlightAssembly(semiText)
        assertEquals(1, semiSpans.size)
        assertEquals(PythonSpanKind.Comment, semiSpans[0].kind)
        // A // or a ; inside a string is not a comment.
        val strSlashText = "\"// mov\""
        val strSlashSpans = highlightAssembly(strSlashText)
        assertEquals(1, strSlashSpans.size)
        assertEquals(PythonSpanKind.String, strSlashSpans[0].kind)
        assertTrue(
            strSlashSpans.none { it.kind == PythonSpanKind.Comment }
        )
        val strSemiText = "\"; mov\""
        val strSemiSpans = highlightAssembly(strSemiText)
        assertEquals(1, strSemiSpans.size)
        assertEquals(PythonSpanKind.String, strSemiSpans[0].kind)
        assertTrue(
            strSemiSpans.none { it.kind == PythonSpanKind.Comment }
        )
    }

    @Test
    fun assemblyStrings() {
        // A plain string dyes green, start to end.
        val helloText = "\"hello\""
        val helloSpans = highlightAssembly(helloText)
        assertEquals(1, helloSpans.size)
        assertEquals(PythonSpanKind.String, helloSpans[0].kind)
        assertEquals(0, helloSpans[0].start)
        assertEquals(7, helloSpans[0].end)
        // An escaped quote does not end the string early.
        val escText = "\"a\\\"b\""
        val escSpans = highlightAssembly(escText)
        assertEquals(1, escSpans.size)
        assertEquals(PythonSpanKind.String, escSpans[0].kind)
        assertEquals(0, escSpans[0].start)
        assertEquals(6, escSpans[0].end)
        // A char literal dyes green too.
        val charText = "'a'"
        val charSpans = highlightAssembly(charText)
        assertEquals(1, charSpans.size)
        assertEquals(PythonSpanKind.String, charSpans[0].kind)
        // An unclosed quote runs to the end of the line.
        val openText = "\"unclosed"
        val openSpans = highlightAssembly(openText)
        assertEquals(1, openSpans.size)
        assertEquals(PythonSpanKind.String, openSpans[0].kind)
        assertEquals(0, openSpans[0].start)
        assertEquals(9, openSpans[0].end)
    }

    @Test
    fun assemblyImmediatesNotDyed() {
        // The x10 inside 0x10 is not a register: only mov and
        // x0 dye.
        val hexText = "mov x0, #0x10"
        val hexSpans = highlightAssembly(hexText)
        assertTrue(
            hexSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    hexText.substring(it.start, it.end) == "mov"
            }
        )
        assertTrue(
            hexSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    hexText.substring(it.start, it.end) == "x0"
            }
        )
        assertTrue(
            hexSpans.none {
                it.kind == PythonSpanKind.Keyword &&
                    hexText.substring(it.start, it.end) == "x10"
            }
        )
        // A plain decimal immediate: only mov and x0 dye.
        val decText = "mov x0, #42"
        assertEquals(2, highlightAssembly(decText).size)
        // A binary immediate: the b1010 inside 0b1010 is not a word.
        val binText = "mov x0, #0b1010"
        assertTrue(
            highlightAssembly(binText).none {
                it.kind == PythonSpanKind.Keyword &&
                    binText.substring(it.start, it.end) == "b1010"
            }
        )
        // A local-label reference (1f) is not a word either.
        assertTrue(highlightAssembly("1f").isEmpty())
    }

    @Test
    fun assemblyDirectivesNotDyed() {
        // A directive name (the word after a dot) never dyes
        // as a mnemonic or a register.
        assertTrue(highlightAssembly(".text").isEmpty())
        assertTrue(highlightAssembly(".globl foo").isEmpty())
        assertTrue(highlightAssembly(".int 42").isEmpty())
        // The string in .ascii still dyes green — only the
        // directive name itself stays plain.
        val asciiSpans = highlightAssembly(".ascii \"hi\"")
        assertTrue(
            asciiSpans.none { it.kind == PythonSpanKind.Keyword }
        )
        assertTrue(
            asciiSpans.any { it.kind == PythonSpanKind.String }
        )
    }

    @Test
    fun assemblyBranchConditions() {
        // b plus a dot and a condition code dyes as one span.
        val eqText = "b.eq L"
        val eqSpans = highlightAssembly(eqText)
        assertTrue(
            eqSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    eqText.substring(it.start, it.end) == "b.eq"
            }
        )
        val neText = "b.ne L"
        assertTrue(
            highlightAssembly(neText).any {
                it.kind == PythonSpanKind.Keyword &&
                    neText.substring(it.start, it.end) == "b.ne"
            }
        )
        // bl.eq does NOT dye as one span: A64 has no conditional
        // BL (probe-a64condsel.py), only the bare bl dyes.
        // (v0.1.152: this used to assert bl.eq dyes whole.)
        val blEqText = "bl.eq L"
        val blEqSpans = highlightAssembly(blEqText)
        assertTrue(
            blEqSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    blEqText.substring(it.start, it.end) == "bl"
            }
        )
        assertTrue(
            blEqSpans.none {
                blEqText.substring(it.start, it.end) == "bl.eq"
            }
        )
        // The plain beq form (ARM32, and a clang A64 alias) dyes too.
        val beqText = "beq L"
        assertTrue(
            highlightAssembly(beqText).any {
                it.kind == PythonSpanKind.Keyword &&
                    beqText.substring(it.start, it.end) == "beq"
            }
        )
        // A bare b dyes on its own.
        val bText = "b L"
        assertTrue(
            highlightAssembly(bText).any {
                it.kind == PythonSpanKind.Keyword &&
                    bText.substring(it.start, it.end) == "b"
            }
        )
        // A bare condition code is not a mnemonic.
        assertTrue(highlightAssembly("eq").isEmpty())
    }

    @Test
    fun assemblyCondSuffixAllDye() {
        // Every (bare word, condition code) pair the probe verified
        // (probe-a32cond.py, verified-table-a32cond.txt): 137 bare
        // words take all 17 suffixes, 11 words take only al. Each
        // pair on its own line dyes Keyword as one span. The lists
        // are generated from the probe output, never hand-typed, so
        // the counts below catch any drift between the tables and
        // this test.
        val bare = listOf(
            "adc", "adcs", "add", "adds", "adr", "and", "ands", "asr",
            "bfc", "bfi", "bic", "bics", "blx", "bx", "clz", "cmn",
            "cmp", "eor", "eors", "ldm", "ldmda", "ldmdb", "ldmea", "ldmfd",
            "ldmia", "ldmib", "ldr", "ldrb", "ldrd", "ldrex", "ldrexb", "ldrexd",
            "ldrexh", "ldrh", "ldrsb", "ldrsh", "lsl", "lsr", "mla", "mlas",
            "mls", "mov", "movs", "movt", "movw", "mrs", "msr", "mul",
            "muls", "mvn", "nop", "orr", "orrs", "pkhbt", "pkhtb", "pop",
            "push", "qadd", "qsub", "rbit", "rev", "rev16", "revsh", "ror",
            "rrx", "rsb", "rsbs", "rsc", "rscs", "sbc", "sbcs", "sbfx",
            "sdiv", "sel", "sev", "smlabb", "smlabt", "smlad", "smlal", "smlals",
            "smlatb", "smlatt", "smlsd", "smmla", "smmls", "smuad", "smulbb", "smulbt",
            "smull", "smulls", "smultb", "smultt", "smusd", "ssat", "stm", "stmda",
            "stmdb", "stmea", "stmfd", "stmia", "stmib", "str", "strb", "strd",
            "strex", "strexb", "strexd", "strexh", "strh", "sub", "subs", "svc",
            "swi", "sxtab", "sxtah", "sxtb", "sxtb16", "sxth", "teq", "tst",
            "ubfx", "udiv", "umlal", "umlals", "umull", "umulls", "usad8", "usada8",
            "usat", "uxtab", "uxtah", "uxtb", "uxtb16", "uxth", "wfe", "wfi",
            "yield",
        )
        val conds = listOf(
            "eq", "ne", "cs", "hs", "cc", "lo", "mi", "pl",
            "vs", "vc", "hi", "ls", "ge", "lt", "gt", "le",
            "al",
        )
        val alOnly = listOf(
            "bkpt", "clrex", "cpsid", "cpsie", "dmb", "dsb", "isb", "it",
            "pld", "pli", "setend",
        )
        assertEquals(137, bare.size)
        assertEquals(17, conds.size)
        assertEquals(11, alOnly.size)
        val words = ArrayList<String>()
        for (word in bare) {
            for (cond in conds) words.add(word + cond)
        }
        for (word in alOnly) words.add(word + "al")
        assertEquals(137 * 17 + 11, words.size)
        val text = words.joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun assemblyCondSuffixNotDyed() {
        // The probe's no side: a suffix the word cannot take never
        // dyes (probe-a32cond.py boundary + matrix). it / bkpt /
        // dmb / dsb / isb / clrex / cpsid / cpsie / pld / pli /
        // setend take only al; nv fails for every word; sevl takes
        // nothing at all; moveqx is not a condition code; jaleq /
        // fleq peel to a bare word that is not in the A32 set.
        val words = listOf(
            "iteq", "itne", "bkpteq", "dmbeq", "dsbeq", "isbeq",
            "clrexeq", "cpsideq", "cpsieeq", "pldeq", "plieq", "setendeq",
            "movnv", "addnv", "ldmnv", "moveqx", "movxx",
            "sevlal", "sevlne", "jaleq", "fleq",
        )
        val text = words.joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.none {
                    text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun assemblyCondSuffixSample() {
        // One small A32 sample, in the shape of
        // test-highlight-a32cond.s: suffixed instructions, a bare
        // word, a label, registers, a string, a comment and a
        // directive — none of them dyes the wrong thing.
        val text = "a32cond_demo:\n" +
            "    moveq r0, r1\n" +
            "    addne r0, r1, r2\n" +
            "    ldmiale r0, {r1}\n" +
            "    pushne {r0}\n" +
            "    nop\n" +
            "    sevl\n" +
            "    b a32cond_demo\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        for (word in listOf(
            "a32cond_demo", "moveq", "addne", "ldmiale", "pushne",
            "nop", "sevl", "b", "r0", "r1", "r2",
        )) {
            assertTrue(dyed(word))
        }
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
    }

    @Test
    fun assemblyCondSuffixCaseInsensitive() {
        // GAS is case-insensitive for mnemonics (probe-asm.py
        // case-upper-mnemonic): MOVEQ / Moveq dye just like moveq,
        // because the suffix strip runs on the lowercased word.
        val text = "MOVEQ Moveq ADDNE addne"
        val spans = highlightAssembly(text)
        for (word in listOf("MOVEQ", "Moveq", "ADDNE", "addne")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a64CondSelAllDye() {
        // Every conditional-select word the probe verified
        // (probe-a64condsel.py, verified-table-a64condsel.txt):
        // csel / csinc / csinv / csneg / fcsel take all 18
        // condition codes as their last operand, cinc / cinv /
        // cset / csetm take only the 16 from eq to le. The
        // condition operand itself never dyes — only the bare
        // word does, because a bare eq / ne is not a mnemonic.
        // The lists are the probe output, never hand-typed, so
        // the counts below catch any drift between the tables
        // and this test.
        val all18 = listOf("csel", "csinc", "csinv", "csneg", "fcsel")
        val only16 = listOf("cinc", "cinv", "cset", "csetm")
        val conds18 = listOf(
            "eq", "ne", "cs", "hs", "cc", "lo", "mi", "pl",
            "vs", "vc", "hi", "ls", "ge", "lt", "gt", "le",
            "al", "nv",
        )
        val conds16 = conds18.subList(0, 16)
        assertEquals(5, all18.size)
        assertEquals(4, only16.size)
        assertEquals(18, conds18.size)
        assertEquals(16, conds16.size)
        assertEquals(9, all18.size + only16.size)
        val lines = ArrayList<String>()
        for (word in all18) {
            lines.add("$word x0, x1, x2, eq")
        }
        for (word in only16) {
            lines.add("$word x0, eq")
        }
        // fcsel takes float registers, not x registers.
        lines[4] = "fcsel s0, s1, s2, eq"
        val text = lines.joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in all18 + only16) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        // The condition operand is plain text, never a span.
        assertTrue(
            spans.none {
                text.substring(it.start, it.end) == "eq"
            }
        )
    }

    @Test
    fun a64CondBranchDye() {
        // b.cond dyes as one span for all 18 codes
        // (probe-a64condsel.py matrix B); bl.cond dyes nothing
        // beyond the bare bl — A64 has no conditional BL, bl.eq
        // does not assemble; bc.eq assembles (+hbc only,
        // probe-a64gen.py), so bc.eq dyes whole since v0.1.184
        // (the b.cond branch takes bc too) — the .eq half no
        // longer stays plain.
        // (v0.1.152 said bc dyes nothing; v0.1.165 flipped it
        // to stem-only; v0.1.184 flips it to whole-span.)
        val conds = listOf(
            "eq", "ne", "cs", "hs", "cc", "lo", "mi", "pl",
            "vs", "vc", "hi", "ls", "ge", "lt", "gt", "le",
            "al", "nv",
        )
        assertEquals(18, conds.size)
        val text = conds.joinToString("\n") { "b.$it L_verify" }
        val spans = highlightAssembly(text)
        for (cond in conds) {
            val word = "b.$cond"
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        // bl.eq: only "bl" dyes, the ".eq" half stays plain.
        val blText = "bl.eq L_verify\nbl.ne L_verify\nbl.al L_verify"
        val blSpans = highlightAssembly(blText)
        assertTrue(
            blSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    blText.substring(it.start, it.end) == "bl"
            }
        )
        assertTrue(
            blSpans.none {
                blText.substring(it.start, it.end) == "bl.eq" ||
                    blText.substring(it.start, it.end) == "bl.ne" ||
                    blText.substring(it.start, it.end) == "bl.al"
            }
        )
        assertTrue(
            blSpans.none {
                blText.substring(it.start, it.end) == "eq"
            }
        )
        // bc.eq: the whole bc.<cond> dyes as one span since
        // v0.1.184 (the b.cond branch takes bc too — bc is the
        // stem of bc.<cond>, all 18 forms assemble with +hbc,
        // probe-a64gen.py). bl.eq still dyes only its bl half.
        val bcText = "bc.eq L_verify\nbc.ne L_verify\nbc.al L_verify"
        val bcSpans = highlightAssembly(bcText)
        for (word in listOf("bc.eq", "bc.ne", "bc.al")) {
            assertTrue(
                bcSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        bcText.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            bcSpans.none {
                bcText.substring(it.start, it.end) == "eq"
            }
        )
    }

    @Test
    fun a64CondSelSample() {
        // One small A64 sample, in the shape of
        // test-highlight-a64condsel.s: conditional selects, a
        // b.cond, a bl.eq that must NOT dye whole, a label,
        // registers, a string, a comment and a directive —
        // none of them dyes the wrong thing.
        val text = "a64condsel_demo:\n" +
            "    csel x0, x1, x2, eq\n" +
            "    csinc w0, w1, w2, ne\n" +
            "    cset x0, eq\n" +
            "    csetm w0, hi\n" +
            "    fcsel s0, s1, s2, le\n" +
            "    csel x0, x1, x2, al\n" +
            "    cset x0, cs\n" +
            "    b.eq a64condsel_demo\n" +
            "    bl.eq a64condsel_demo\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        for (word in listOf(
            "a64condsel_demo", "csel", "csinc", "cset", "csetm",
            "fcsel", "b.eq", "bl", "x0", "x1", "x2", "w0", "w1",
            "w2", "s0", "s1", "s2",
        )) {
            assertTrue(dyed(word))
        }
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
        assertTrue(!dyed("bl.eq"))
        assertTrue(!dyed("eq"))
        assertTrue(!dyed("ne"))
        assertTrue(!dyed("hi"))
        assertTrue(!dyed("le"))
        // Since v0.1.184 the trailing al / cs on a conditional
        // select line is the condition code, not a register.
        assertTrue(!dyed("al"))
        assertTrue(!dyed("cs"))
    }

    @Test
    fun a64CondSelCaseInsensitive() {
        // GAS is case-insensitive for mnemonics (probe-asm.py
        // case-upper-mnemonic): CSEL / B.EQ dye just like csel /
        // b.eq, because the lookup runs on the lowercased word.
        val text = "CSEL X0, X1, X2, EQ\nB.EQ L_verify"
        val spans = highlightAssembly(text)
        for (word in listOf("CSEL", "B.EQ")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a64CondCmpAllDye() {
        // Every conditional-compare word the probe verified
        // (probe-a64condcmp.py, verified-table-a64condcmp.txt):
        // ccmp / ccmn / fccmp / fccmpe each take all 18
        // condition codes as their last operand, with an nzcv
        // flags immediate #0..#15 as the third operand. The
        // condition operand and the nzcv immediate never dye —
        // only the bare word does, because a bare eq / ne is
        // not a mnemonic. The list is the probe output, never
        // hand-typed, so the counts below catch any drift
        // between the tables and this test.
        val words = listOf("ccmp", "ccmn", "fccmp", "fccmpe")
        val conds18 = listOf(
            "eq", "ne", "cs", "hs", "cc", "lo", "mi", "pl",
            "vs", "vc", "hi", "ls", "ge", "lt", "gt", "le",
            "al", "nv",
        )
        assertEquals(4, words.size)
        assertEquals(18, conds18.size)
        val lines = ArrayList<String>()
        for (word in words) {
            lines.add("$word x0, x1, #0, eq")
        }
        // fccmp / fccmpe take float registers, not x registers.
        lines[2] = "fccmp s0, s1, #0, eq"
        lines[3] = "fccmpe s0, s1, #0, eq"
        val text = lines.joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        // The condition operand and the nzcv immediate are
        // plain text, never a span.
        assertTrue(
            spans.none {
                text.substring(it.start, it.end) == "eq" ||
                    text.substring(it.start, it.end) == "#0"
            }
        )
    }

    @Test
    fun a64CondCmpNotDyed() {
        // ccmpe does not exist — only fccmpe has the raising
        // variant — so it dyes nothing at all. A word followed
        // by a colon at the start of a line is a label, not an
        // instruction, and the span covers the word without
        // the colon. The plain compare words cmp / cmn /
        // fcmp / fcmpe were already in the table and still dye.
        val ccmpeText = "ccmpe x0, x1, #0, eq"
        val ccmpeSpans = highlightAssembly(ccmpeText)
        assertTrue(
            ccmpeSpans.none {
                ccmpeText.substring(it.start, it.end) == "ccmpe"
            }
        )
        val labelText = "ccmp:\n    ret"
        val labelSpans = highlightAssembly(labelText)
        assertTrue(
            labelSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    labelText.substring(it.start, it.end) == "ccmp"
            }
        )
        assertTrue(
            labelSpans.none {
                labelText.substring(it.start, it.end) == "ccmp:"
            }
        )
        val plainText = "cmp x0, x1\ncmn x0, x1\nfcmp s0, s1\nfcmpe s0, s1"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("cmp", "cmn", "fcmp", "fcmpe")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a64CondCmpSample() {
        // One small A64 sample, in the shape of
        // test-highlight-a64condcmp.s: conditional compares, a
        // b.cond, a bl.eq that must NOT dye whole, a label,
        // registers, a string, a comment and a directive —
        // none of them dyes the wrong thing. The ccmp line
        // now uses al and the fccmp line cs: since v0.1.184 a
        // bare al / cs on a conditional-compare line is the
        // condition code and stays plain (isAlCsConditionCode),
        // while eq / ne / ge / le never dyed at all.
        val text = "a64condcmp_demo:\n" +
            "    ccmp x0, x1, #0, eq\n" +
            "    ccmn w0, w1, #0, ne\n" +
            "    fccmp s0, s1, #0, ge\n" +
            "    fccmpe d0, d1, #0, le\n" +
            "    ccmp x0, x1, #0, al\n" +
            "    fccmp s0, s1, #0, cs\n" +
            "    b.eq a64condcmp_demo\n" +
            "    bl.eq a64condcmp_demo\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        for (word in listOf(
            "a64condcmp_demo", "ccmp", "ccmn", "fccmp", "fccmpe",
            "b.eq", "bl", "x0", "x1", "w0", "w1", "s0", "s1",
            "d0", "d1",
        )) {
            assertTrue(dyed(word))
        }
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
        assertTrue(!dyed("bl.eq"))
        assertTrue(!dyed("eq"))
        assertTrue(!dyed("ne"))
        assertTrue(!dyed("ge"))
        assertTrue(!dyed("le"))
        assertTrue(!dyed("hi"))
        assertTrue(!dyed("#0"))
        // Since v0.1.184 the trailing al / cs on a conditional
        // compare line is the condition code, not a register.
        assertTrue(!dyed("al"))
        assertTrue(!dyed("cs"))
    }

    @Test
    fun a64CondCmpCaseInsensitive() {
        // GAS is case-insensitive for mnemonics (probe-asm.py
        // case-upper-mnemonic): CCMP / Fccmp dye just like ccmp /
        // fccmp, because the lookup runs on the lowercased word.
        val text = "CCMP X0, X1, #0, EQ\nFccmp S0, S1, #0, Eq"
        val spans = highlightAssembly(text)
        for (word in listOf("CCMP", "Fccmp")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun alCsCondCodeNotDyed() {
        // Since v0.1.184 a bare al / cs on a line whose mnemonic
        // takes a condition-code operand is the condition, not
        // a register (probe-alcs184.py, verified-table-alcs184.txt):
        // 13 A64 words x al / cs = 26 lines, plus A32 it x al / cs,
        // plus a label-prefixed line and an all-caps line. Each
        // line is asserted word by word — the mnemonic and the
        // registers on the line still dye, only the trailing
        // al / cs stays plain, so a whole-line zero-Keyword
        // assertion would be wrong here. The cinc / cset lines
        // with al are rejected by the assembler (al is invalid
        // for those four words) and still count as a
        // condition-code position — the rule is positional.
        val condLines = listOf(
            "csel x0, x1, x2, al" to "al",
            "csel x0, x1, x2, cs" to "cs",
            "csinc w0, w1, w2, al" to "al",
            "csinv x0, x1, x2, cs" to "cs",
            "csneg x0, x1, x2, al" to "al",
            "fcsel s0, s1, s2, cs" to "cs",
            "cinc x0, x1, cs" to "cs",
            "cinc x0, x1, al" to "al",
            "cinv x0, x1, cs" to "cs",
            "cset x0, cs" to "cs",
            "csetm x0, cs" to "cs",
            "ccmp x0, x1, #0, al" to "al",
            "ccmp x0, x1, #0, cs" to "cs",
            "ccmn w0, w1, #0, al" to "al",
            "fccmp s0, s1, #0, al" to "al",
            "fccmp s0, s1, #0, cs" to "cs",
            "fccmpe d0, d1, #0, cs" to "cs",
            "it al" to "al",
            "it cs" to "cs",
            "foo: csel x0, x1, x2, al" to "al",
            "CSEL X0, X1, X2, AL" to "AL",
        )
        assertEquals(21, condLines.size)
        for ((line, cond) in condLines) {
            val spans = highlightAssembly(line)
            assertTrue(
                spans.none {
                    line.substring(it.start, it.end) == cond
                }
            )
        }
        // The mnemonics on those lines still dye.
        for ((line, mnemonic) in listOf(
            "csel x0, x1, x2, al" to "csel",
            "ccmp x0, x1, #0, cs" to "ccmp",
            "it al" to "it",
        )) {
            val spans = highlightAssembly(line)
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        line.substring(it.start, it.end) == mnemonic
                }
            )
        }
    }

    @Test
    fun alCsX86StillDye() {
        // The x86 side is untouched by v0.1.184
        // (probe-alcs184.py): Intel forms, AT&T forms, the
        // segment override and the 32-bit segment-register forms
        // all still dye al / cs as registers — the mnemonic on
        // the line takes no condition code, so
        // isAlCsConditionCode stays false.
        val lines = listOf(
            "mov al, 1" to "al",
            "movb \$1, %al" to "al",
            "movzbq %al, %rax" to "al",
            "cmpb \$1, %al" to "al",
            "setc %al" to "al",
            "push cs" to "cs",
            "mov eax, cs" to "cs",
            "mov eax, cs:[ebx]" to "cs",
            "mov %cs:0x10(%rax), %eax" to "cs",
            "MOV AL, 1" to "AL",
        )
        assertEquals(10, lines.size)
        for ((line, word) in lines) {
            val spans = highlightAssembly(line)
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        line.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun alCsCommentStringNotDyed() {
        // al / cs inside comments and strings never dye — the
        // scanner consumes comments and strings before any word
        // is read, so this was already true before v0.1.184;
        // these rows nail it down. The b.cond / bc.cond rows
        // below are the v0.1.184 bc fix: bc.<cond> now dyes
        // whole, bl.<cond> still dyes only its bl half.
        for (text in listOf(
            "// mov al, 1",
            "/* mov al, cs */",
            "; mov al, 1",
            ".asciz \"mov al, cs\"",
        )) {
            assertTrue(
                highlightAssembly(text).none {
                    it.kind == PythonSpanKind.Keyword
                }
            )
        }
        // A string al stays a string; the mov al after it dyes.
        val mixedText = "\"al\" mov al, 1"
        val mixedSpans = highlightAssembly(mixedText)
        assertEquals(
            1,
            mixedSpans.count {
                it.kind == PythonSpanKind.Keyword &&
                    mixedText.substring(it.start, it.end) == "al"
            }
        )
        for ((line, whole) in listOf(
            "b.al L_verify" to "b.al",
            "b.cs L_verify" to "b.cs",
            "bc.al L_verify" to "bc.al",
            "bc.eq L_verify" to "bc.eq",
            "bc.ne L_verify" to "bc.ne",
            "bc.nv L_verify" to "bc.nv",
        )) {
            val spans = highlightAssembly(line)
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        line.substring(it.start, it.end) == whole
                }
            )
        }
        // bl.al still dyes only its bl half, and a bc followed
        // by a non-condition suffix still dyes only its bc half.
        val blText = "bl.al L_verify"
        val blSpans = highlightAssembly(blText)
        assertTrue(
            blSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    blText.substring(it.start, it.end) == "bl"
            }
        )
        assertTrue(
            blSpans.none {
                blText.substring(it.start, it.end) == "bl.al"
            }
        )
        val bcFooText = "bc.foo L_verify"
        val bcFooSpans = highlightAssembly(bcFooText)
        assertTrue(
            bcFooSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    bcFooText.substring(it.start, it.end) == "bc"
            }
        )
        assertTrue(
            bcFooSpans.none {
                bcFooText.substring(it.start, it.end) == "bc.foo"
            }
        )
    }

    @Test
    fun alCsSample() {
        // One small mixed sample, in the shape of the v0.1.184
        // regression matrix: conditional-code lines, x86 lines,
        // a label, b.cond / bc.cond branches, a string, a comment
        // and a directive — none of them dyes the wrong thing.
        // The al / cs on the conditional lines stay plain while
        // the very same words on the x86 lines dye, so those two
        // are asserted by offset, not by word — dyed("al") would
        // be true either way. The register list in this sample
        // is the words that actually appear in it, not copied
        // from an older sample (v0.1.160).
        val text = "alcs_demo:\n" +
            "    csel x0, x1, x2, al\n" +
            "    ccmp x0, x1, #0, cs\n" +
            "    it al\n" +
            "    mov al, 1\n" +
            "    setc %al\n" +
            "    push cs\n" +
            "    b.al alcs_demo\n" +
            "    bc.eq alcs_demo\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        fun dyedAt(start: Int, end: Int): Boolean =
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    it.start == start && it.end == end
            }
        for (word in listOf(
            "alcs_demo", "csel", "ccmp", "it", "mov", "setc",
            "push", "b.al", "bc.eq", "x0", "x1", "x2",
        )) {
            assertTrue(dyed(word))
        }
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
        // The condition-code al / cs stay plain, by offset.
        val cselAl = text.indexOf("al", text.indexOf("csel"))
        assertTrue(!dyedAt(cselAl, cselAl + 2))
        val ccmpCs = text.indexOf("cs", text.indexOf("ccmp"))
        assertTrue(!dyedAt(ccmpCs, ccmpCs + 2))
        val itAl = text.indexOf("it al") + 3
        assertTrue(!dyedAt(itAl, itAl + 2))
        // The same words on the x86 lines dye, by offset.
        val movAl = text.indexOf("mov al") + 4
        assertTrue(dyedAt(movAl, movAl + 2))
        val pushCs = text.indexOf("push cs") + 5
        assertTrue(dyedAt(pushCs, pushCs + 2))
    }

    @Test
    fun stragglers185NotDyed() {
        // The 4 stragglers, re-probed in v0.1.185
        // (probe-stragglers185.py, verified-table-
        // stragglers185.txt): every operand form the probe
        // tried, in every target it tried, still fails to
        // assemble — vcvt.f16.f32 / vcvt.f32.f16 in s and
        // d forms, vsel.f32 in s and d forms, vdup.64 in
        // scalar, two-register and three lane forms — so
        // none of the four dyes at all. Their stems are
        // not in the plain table either (bare vcvt /
        // vsel / vdup never made it in), so there is no
        // stem-only span the way vmrs.32 dyes its vmrs
        // stem (v0.1.182). Asserted per word, not per
        // line — the s / d / r / q registers on these
        // lines still dye. The near-miss forms
        // (vcvx.f16.f32 / vcvx.f32.f16 / vsex.f32 /
        // vdux.64 — stem last letter changed to x, the
        // same rule as v0.1.178) also dye nothing, and
        // neither do the four words in upper case.
        // Controls that still dye: vadd.f16 / vcmp.f16
        // (revived in v0.1.179), vcvtb.f16.f32 (the b
        // spelling, in the table since v0.1.178),
        // vselge.f32 (condition code on the stem) and
        // vdup.8 in scalar and lane forms.
        val text = "vcvt.f16.f32 s0, s1\nvcvt.f16.f32 d0, d1\n" +
            "vcvt.f32.f16 s0, s1\nvcvt.f32.f16 d0, d1\n" +
            "vsel.f32 s0, s1, s2\nvsel.f32 d0, d1, d2\n" +
            "vdup.64 d0, r0\nvdup.64 d0, r0, r1\n" +
            "vdup.64 d0, d1[0]\nvdup.64 q0, d1[0]\nvdup.64 q0, d0[0]"
        val spans = highlightAssembly(text)
        for (word in listOf(
            "vcvt.f16.f32", "vcvt.f32.f16", "vsel.f32", "vdup.64",
        )) {
            assertTrue(
                spans.none { text.substring(it.start, it.end) == word }
            )
        }
        for (word in listOf("s0", "s1", "s2", "d0", "d1", "d2", "r0", "r1", "q0")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        val nearText = "vcvx.f16.f32 s0, s1\nvcvx.f32.f16 s0, s1\n" +
            "vsex.f32 s0, s1, s2\nvdux.64 d0, r0"
        val nearSpans = highlightAssembly(nearText)
        for (word in listOf(
            "vcvx.f16.f32", "vcvx.f32.f16", "vsex.f32", "vdux.64",
        )) {
            assertTrue(
                nearSpans.none { nearText.substring(it.start, it.end) == word }
            )
        }
        val upperText = "VCVT.F16.F32 S0, S1\nVCVT.F32.F16 S0, S1\n" +
            "VSEL.F32 S0, S1, S2\nVDUP.64 D0, R0"
        val upperSpans = highlightAssembly(upperText)
        for (word in listOf(
            "VCVT.F16.F32", "VCVT.F32.F16", "VSEL.F32", "VDUP.64",
        )) {
            assertTrue(
                upperSpans.none { upperText.substring(it.start, it.end) == word }
            )
        }
        val plainText = "vadd.f16 s0, s1, s2\nvcmp.f16 s0, s1\n" +
            "vcvtb.f16.f32 s0, s1\nvselge.f32 s0, s1, s2\n" +
            "vdup.8 d0, r0\nvdup.8 d0, d1[0]"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf(
            "vadd.f16", "vcmp.f16", "vcvtb.f16.f32", "vselge.f32", "vdup.8",
        )) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun stragglers185Sample() {
        // One small mixed sample: the 4 stragglers stay
        // plain in their real operand forms, the revived
        // and neighbouring words still dye, one v0.1.184
        // condition-code line (csel ... al) stays plain
        // on its al, plus a label, a string, a comment
        // and a directive — none of them dyes the wrong
        // thing. The register list in this sample is the
        // words that actually appear in it, not copied
        // from an older sample (v0.1.160).
        // s0 / s1 / s2 / d0 / d1 / q0 / x0 / x1 / x2 /
        // r0 / lr are the only registers in this text,
        // so only they are asserted.
        val text = "stragglers_demo:\n" +
            "    vadd.f16 s0, s1, s2\n" +
            "    vcmp.f16 s0, s1\n" +
            "    vcvtb.f16.f32 s0, s1\n" +
            "    vselge.f32 s0, s1, s2\n" +
            "    vdup.8 d0, d1[0]\n" +
            "    vcvt.f16.f32 s0, s1\n" +
            "    vcvt.f32.f16 s0, s1\n" +
            "    vsel.f32 s0, s1, s2\n" +
            "    vdup.64 d0, d1[0]\n" +
            "    vdup.64 q0, d1[0]\n" +
            "    csel x0, x1, x2, al\n" +
            "    mov r0, r1\n" +
            "    bx lr\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        fun dyedAt(start: Int, end: Int): Boolean =
            spans.any {
                it.kind == PythonSpanKind.Keyword &&
                    it.start == start && it.end == end
            }
        for (word in listOf(
            "stragglers_demo", "vadd.f16", "vcmp.f16", "vcvtb.f16.f32",
            "vselge.f32", "vdup.8", "csel", "mov", "bx",
            "s0", "s1", "s2", "d0", "d1", "q0", "x0", "x1", "x2", "r0", "lr",
        )) {
            assertTrue(dyed(word))
        }
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
        for (word in listOf(
            "vcvt.f16.f32", "vcvt.f32.f16", "vsel.f32", "vdup.64",
        )) {
            assertTrue(
                spans.none { text.substring(it.start, it.end) == word }
            )
        }
        // The condition-code al on the csel line stays plain.
        val cselAl = text.indexOf("al", text.indexOf("csel"))
        assertTrue(!dyedAt(cselAl, cselAl + 2))
    }

    @Test
    fun x86CondAllDye() {
        // Every alias spelling the probe verified
        // (probe-x86cond.py, verified-table-x86cond.txt):
        // cmovcc / setcc / jcc each take all 30 suffix
        // spellings for the 16 conditions — the 38 words
        // below were missing from the table and now dye.
        // The list is the probe output, never hand-typed,
        // so the counts below catch any drift between the
        // tables and this test.
        val words = listOf(
            "cmovc", "cmovna", "cmovnae", "cmovnb", "cmovnbe", "cmovnc",
            "cmovng", "cmovnge", "cmovnl", "cmovnle", "cmovnz", "cmovpe",
            "cmovpo", "cmovz",
            "setc", "setna", "setnae", "setnb", "setnbe", "setnc",
            "setng", "setnge", "setnl", "setnle", "setnz", "setpe",
            "setpo", "setz",
            "jc", "jna", "jnae", "jnb", "jnbe", "jnc",
            "jng", "jnge", "jnl", "jnle",
        )
        assertEquals(38, words.size)
        assertEquals(14, words.count { it.startsWith("cmov") })
        assertEquals(14, words.count { it.startsWith("set") })
        assertEquals(10, words.count { it.startsWith("j") })
        val lines = words.map { word ->
            when {
                word.startsWith("cmov") -> "$word %eax, %ebx"
                word.startsWith("set") -> "$word %al"
                else -> "$word L_verify"
            }
        }
        val text = lines.joinToString("\n") + "\nL_verify:\n    ret"
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun x86CondNotDyed() {
        // The bare family names cmov / set / cmovcc do not
        // assemble (probe-x86cond.py boundary) and are not in
        // the table, so they dye nothing at all. A word followed
        // by a colon at the start of a line is a label, not an
        // instruction, and the span covers the word without
        // the colon. The plain spellings cmove / sete / je were
        // already in the table and still dye.
        val bareText = "cmov %eax, %ebx\nset %al\ncmovcc %eax, %ebx"
        val bareSpans = highlightAssembly(bareText)
        for (word in listOf("cmov", "set", "cmovcc")) {
            assertTrue(
                bareSpans.none {
                    bareText.substring(it.start, it.end) == word
                }
            )
        }
        val labelText = "cmovc:\n    ret"
        val labelSpans = highlightAssembly(labelText)
        assertTrue(
            labelSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    labelText.substring(it.start, it.end) == "cmovc"
            }
        )
        assertTrue(
            labelSpans.none {
                labelText.substring(it.start, it.end) == "cmovc:"
            }
        )
        val plainText = "cmove %eax, %ebx\nsete %al\nje L_done\nL_done:\n    ret"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("cmove", "sete", "je")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun x86CondSample() {
        // One small x86 sample, in the shape of
        // test-highlight-x86cond.s: conditional moves / sets /
        // jumps, a label, registers, a string, a comment and a
        // directive — none of them dyes the wrong thing.
        val text = "x86cond_demo:\n" +
            "    cmovc %eax, %ebx\n" +
            "    cmovnbe %rax, %rbx\n" +
            "    setc %al\n" +
            "    setz %bl\n" +
            "    jc L_done\n" +
            "    jnle L_done\n" +
            "    je L_done\n" +
            "L_done:\n" +
            "    ret\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        for (word in listOf(
            "x86cond_demo", "cmovc", "cmovnbe", "setc", "setz",
            "jc", "jnle", "je", "L_done", "ret",
            "eax", "ebx", "rax", "rbx", "al", "bl",
        )) {
            assertTrue(dyed(word))
        }
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
        assertTrue(!dyed("hi"))
    }

    @Test
    fun x86CondCaseInsensitive() {
        // GAS is case-insensitive for mnemonics (probe-asm.py
        // case-upper-mnemonic): CMOVC / Setc / JC dye just like
        // cmovc / setc / jc, because the lookup runs on the
        // lowercased word.
        val text = "CMOVC %EAX, %EBX\nSetc %AL\nJC L_done\nL_done:\n    ret"
        val spans = highlightAssembly(text)
        for (word in listOf("CMOVC", "Setc", "JC")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun x87AllDye() {
        // Every x87 word the probe verified
        // (probe-x87.py, verified-table-x87.txt): load / store
        // 6, compare 10, arithmetic 15, conditional move 13 —
        // the 37 words below were missing from the table and
        // now dye. The list is the probe output, never
        // hand-typed, so the counts below catch any drift
        // between the tables and this test.
        // Note: fcmov has 13 spellings, not 8 — the 5 aliases
        // (fcmovnae / fcmovae / fcmovz / fcmovna / fcmova)
        // assemble just like their plain spellings, while
        // fcmovc / fcmovnc / fcmovnz do not assemble at all.
        val loadStore = listOf("fst", "fstp", "fild", "fist", "fistp")
        val compare = listOf(
            "fcom", "fcomp", "fcompp", "fcomi", "fcomip",
            "fucom", "fucomp", "fucompp", "fucomi", "fucomip",
        )
        val arith = listOf(
            "faddp", "fsubp", "fsubr", "fsubrp", "fmulp",
            "fdivp", "fdivr", "fdivrp", "fchs",
        )
        val fcmov = listOf(
            "fcmovb", "fcmove", "fcmovbe", "fcmovu",
            "fcmovnb", "fcmovne", "fcmovnbe", "fcmovnu",
            "fcmovnae", "fcmovae", "fcmovz", "fcmovna", "fcmova",
        )
        val words = loadStore + compare + arith + fcmov
        assertEquals(37, words.size)
        assertEquals(5, loadStore.size)
        assertEquals(10, compare.size)
        assertEquals(9, arith.size)
        assertEquals(13, fcmov.size)
        val lines = words.map { word ->
            when (word) {
                "fild", "fist", "fistp" -> "$word dword ptr [rax]"
                "fcompp", "fucompp", "fchs" -> word
                "fcomi", "fcomip", "fucomi", "fucomip" ->
                    "$word %st(1), %st"
                "faddp", "fsubp", "fsubrp", "fmulp", "fdivp", "fdivrp" ->
                    "$word %st(1), %st"
                in fcmov -> "$word %st(1), %st"
                else -> "$word %st(1)"
            }
        }
        val text = lines.joinToString("\n") +
            "\n    .intel_syntax noprefix\n    ret\n    .att_syntax"
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun x87NotDyed() {
        // The bare fcmov, the look-alike aliases fcmovc /
        // fcmovnc / fcmovnz and the 287-era words fcom2 /
        // fcom3 / feni / fdisi / fsetpm do not assemble
        // (probe-x87.py boundary) and are not in the table,
        // so they dye nothing at all. The AT&T suffixed
        // memory forms fildl / fistpl assemble and entered
        // the table in v0.1.156, so they dye now (the
        // not-dyed assertion for them lived here until then).
        // A word followed by a colon at the start of a line
        // is a label, not an instruction, and the span covers
        // the word without the colon. The plain spellings fld
        // / fadd / fsqrt were already in the table and still
        // dye.
        val bareText = "fcmov %st(1), %st\nfcmovc %st(1), %st\n" +
            "fcmovnc %st(1), %st\nfcmovnz %st(1), %st\n" +
            "fcom2\nfcom3\nfeni\nfdisi\nfsetpm"
        val bareSpans = highlightAssembly(bareText)
        for (word in listOf(
            "fcmov", "fcmovc", "fcmovnc", "fcmovnz",
            "fcom2", "fcom3", "feni", "fdisi", "fsetpm",
        )) {
            assertTrue(
                bareSpans.none {
                    bareText.substring(it.start, it.end) == word
                }
            )
        }
        val suffixText = "fildl (%rax)\nfistpl (%rax)"
        val suffixSpans = highlightAssembly(suffixText)
        for (word in listOf("fildl", "fistpl")) {
            assertTrue(
                suffixSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        suffixText.substring(it.start, it.end) == word
                }
            )
        }
        val labelText = "fcmovb:\n    ret"
        val labelSpans = highlightAssembly(labelText)
        assertTrue(
            labelSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    labelText.substring(it.start, it.end) == "fcmovb"
            }
        )
        assertTrue(
            labelSpans.none {
                labelText.substring(it.start, it.end) == "fcmovb:"
            }
        )
        val plainText = "fld %st(1)\nfadd %st(1)\nfsqrt"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("fld", "fadd", "fsqrt")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun x87Sample() {
        // One small x87 sample, in the shape of
        // test-highlight-x87.s: load / compare / arithmetic /
        // conditional move, a label, registers, a string, a
        // comment and a directive — none of them dyes the
        // wrong thing. The st in %st(1) is not a register in
        // the shared table, so it stays black on purpose.
        val text = "x87_demo:\n" +
            "    fld %st(1)\n" +
            "    faddp %st(1), %st\n" +
            "    fcomi %st(1), %st\n" +
            "    fcmovbe %st(1), %st\n" +
            "    fild dword ptr [rax]\n" +
            "    fistp dword ptr [rax]\n" +
            "    fsqrt\n" +
            "    fchs\n" +
            "    ret\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        for (word in listOf(
            "x87_demo", "fld", "faddp", "fcomi", "fcmovbe",
            "fild", "fistp", "fsqrt", "fchs", "ret", "rax",
        )) {
            assertTrue(dyed(word))
        }
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
        assertTrue(!dyed("hi"))
        assertTrue(!dyed("st"))
    }

    @Test
    fun x87CaseInsensitive() {
        // GAS is case-insensitive for mnemonics (probe-asm.py
        // case-upper-mnemonic): FLD / FstP / FCMOVB dye just
        // like fld / fstp / fcmovb, because the lookup runs on
        // the lowercased word.
        val text = "FLD %ST(1)\nFstP %ST(1)\nFCMOVB %ST(1), %ST"
        val spans = highlightAssembly(text)
        for (word in listOf("FLD", "FstP", "FCMOVB")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun x87RestAllDye() {
        // Every remaining x87 word the probe verified
        // (probe-x87rest.py, verified-table-x87rest.txt):
        // control / environment 21, transcendental 7, AT&T
        // memory-suffixed 16 — the 44 words below were
        // missing from the table and now dye. The list is
        // the probe output, never hand-typed, so the counts
        // below catch any drift between the tables and this
        // test. Note: the probe added 7 words the dispatch
        // did not list — fninit / wait (the no-wait / bare
        // spellings of finit / fwait, same encoding) and
        // the fst / fstp suffixed forms fsts / fstl /
        // fstps / fstpl / fstpt (GCC emits them just like
        // the fld / fild / fist ones).
        val controlEnv = listOf(
            "finit", "fninit",
            "fldcw", "fstcw", "fnstcw", "fstsw", "fnstsw",
            "fclex", "fnclex",
            "ffree", "fxch", "fdecstp", "fincstp",
            "fldenv", "fstenv", "fnstenv",
            "fsave", "fnsave", "frstor",
            "fwait", "wait",
        )
        val transcendental = listOf(
            "fprem", "fprem1", "fscale", "fxtract",
            "frndint", "ftst", "fxam",
        )
        val suffixed = listOf(
            "flds", "fldl", "fldt",
            "filds", "fildl", "fildq",
            "fists", "fistl",
            "fistps", "fistpl", "fistpq",
            "fsts", "fstl", "fstps", "fstpl", "fstpt",
        )
        val words = controlEnv + transcendental + suffixed
        assertEquals(44, words.size)
        assertEquals(21, controlEnv.size)
        assertEquals(7, transcendental.size)
        assertEquals(16, suffixed.size)
        val lines = words.map { word ->
            when (word) {
                "fldcw", "fstcw", "fnstcw", "fldenv", "fstenv",
                "fnstenv", "fsave", "fnsave", "frstor" ->
                    "$word (%rax)"
                "fstsw", "fnstsw" -> "$word %ax"
                "ffree", "fxch" -> "$word %st(1)"
                in suffixed -> "$word (%rax)"
                else -> word
            }
        }
        val text = lines.joinToString("\n") + "\n    ret"
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun x87RestNotDyed() {
        // The 14 suffixed spellings that do not assemble
        // (probe-x87rest.py matrix C dropouts) and the
        // 287-era words fcom2 / feni / fdisi / fsetpm are
        // not in the table, so they dye nothing at all. A
        // word followed by a colon at the start of a line
        // is a label, not an instruction, and the span covers
        // the word without the colon. The plain spellings fld
        // / fadd / fsqrt were already in the table and still
        // dye.
        val droppedText = "fldq (%rax)\nfldw (%rax)\nfstt (%rax)\n" +
            "fstq (%rax)\nfstw (%rax)\nfstpq (%rax)\n" +
            "fstpw (%rax)\nfildt (%rax)\nfildw (%rax)\n" +
            "fistpt (%rax)\nfistpw (%rax)\nfistq (%rax)\n" +
            "fistt (%rax)\nfistw (%rax)\n" +
            "fcom2\nfeni\nfdisi\nfsetpm"
        val droppedSpans = highlightAssembly(droppedText)
        for (word in listOf(
            "fldq", "fldw", "fstt", "fstq", "fstw", "fstpq",
            "fstpw", "fildt", "fildw", "fistpt", "fistpw",
            "fistq", "fistt", "fistw",
            "fcom2", "feni", "fdisi", "fsetpm",
        )) {
            assertTrue(
                droppedSpans.none {
                    droppedText.substring(it.start, it.end) == word
                }
            )
        }
        val labelText = "finit:\n    ret"
        val labelSpans = highlightAssembly(labelText)
        assertTrue(
            labelSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    labelText.substring(it.start, it.end) == "finit"
            }
        )
        assertTrue(
            labelSpans.none {
                labelText.substring(it.start, it.end) == "finit:"
            }
        )
        val plainText = "fld %st(1)\nfadd %st(1)\nfsqrt"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("fld", "fadd", "fsqrt")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun x87RestSample() {
        // One small x87 sample, in the shape of
        // test-highlight-x87rest.s: control / environment,
        // transcendental, suffixed memory forms, a label,
        // registers, a string, a comment and a directive —
        // none of them dyes the wrong thing. The st in
        // %st(1) is not a register in the shared table, so
        // it stays black on purpose.
        val text = "x87rest_demo:\n" +
            "    finit\n" +
            "    fldcw (%rax)\n" +
            "    fstsw %ax\n" +
            "    ffree %st(1)\n" +
            "    fxch %st(1)\n" +
            "    fprem\n" +
            "    fscale\n" +
            "    flds (%rax)\n" +
            "    fildq (%rax)\n" +
            "    fistpl (%rax)\n" +
            "    fstpt (%rax)\n" +
            "    fwait\n" +
            "    ret\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        for (word in listOf(
            "x87rest_demo", "finit", "fldcw", "fstsw", "ffree",
            "fxch", "fprem", "fscale", "flds", "fildq",
            "fistpl", "fstpt", "fwait", "ret", "rax", "ax",
        )) {
            assertTrue(dyed(word))
        }
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
        assertTrue(!dyed("hi"))
        assertTrue(!dyed("st"))
    }

    @Test
    fun x87RestCaseInsensitive() {
        // GAS is case-insensitive for mnemonics (probe-asm.py
        // case-upper-mnemonic): FINIT / FldCw / FXCH / FPREM /
        // FLDL dye just like finit / fldcw / fxch / fprem /
        // fldl, because the lookup runs on the lowercased word.
        val text = "FINIT\nFldCw (%rax)\nFXCH %ST(1)\nFPREM\nFLDL (%rax)"
        val spans = highlightAssembly(text)
        for (word in listOf("FINIT", "FldCw", "FXCH", "FPREM", "FLDL")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun simdAllDye() {
        // Every SIMD word the probe verified
        // (probe-simd.py, verified-table-simd.txt):
        // SSE 44, SSE2 101 (pd 36 + int 65), SSE3 14,
        // SSSE3 16, SSE4 50 (4.1 45 + 4.2 5), AVX 81
        // (float 56 + mov 25), AVX2 114 (int 95 + mov 19)
        // — the 420 words below were missing from the
        // table and now dye. The list is the probe
        // output, never hand-typed, so the counts below
        // catch any drift between the tables and this
        // test. Note: the probe added vmovd / vmovq
        // (real AVX words — vmovd was first written
        // down as a near-miss that does not assemble,
        // until the probe proved it does), and emms is
        // an MMX word, not SSE — it is in here because
        // the same files use it, and the design card
        // says so plainly.
        val sse = listOf(
            "addps", "addss", "andnps", "andps", "comiss",
            "cvtpi2ps", "cvtps2pd", "cvtps2pi", "cvtsd2ss", "cvtsi2ss",
            "cvtss2sd", "cvtss2si", "cvttps2pi", "divps", "divss",
            "emms", "ldmxcsr", "maxps", "maxss", "minps",
            "minss", "movhlps", "movhps", "movlhps", "movlps",
            "movntps", "movntq", "mulps", "mulss", "orps",
            "rcpps", "rcpss", "rsqrtps", "rsqrtss", "shufps",
            "sqrtps", "sqrtss", "stmxcsr", "subps", "subss",
            "ucomiss", "unpckhps", "unpcklps", "xorps",
        )
        val sse2Pd = listOf(
            "addpd", "addsd", "andnpd", "andpd", "comisd",
            "cvtdq2pd", "cvtdq2ps", "cvtpd2dq", "cvtpd2pi", "cvtpd2ps",
            "cvtpi2pd", "cvtps2dq", "cvtsd2si", "cvtsi2sd", "cvttpd2dq",
            "cvttpd2pi", "cvttps2dq", "divpd", "divsd", "maxpd",
            "maxsd", "minpd", "minsd", "movhpd", "movlpd",
            "movmskpd", "movntpd", "mulpd", "mulsd", "orpd",
            "sqrtpd", "sqrtsd", "subpd", "subsd", "ucomisd",
            "xorpd",
        )
        val sse2Int = listOf(
            "maskmovdqu", "movntdq", "movnti", "packssdw", "packsswb",
            "packuswb", "paddb", "paddq", "paddsb", "paddsw",
            "paddusb", "paddusw", "paddw", "pand", "pandn",
            "pavgb", "pavgw", "pcmpeqb", "pcmpeqw", "pcmpgtb",
            "pcmpgtd", "pcmpgtw", "pextrw", "pinsrw", "pmaddwd",
            "pmaxsw", "pmaxub", "pminsw", "pminub", "pmulhuw",
            "pmulhw", "pmullw", "pmuludq", "por", "psadbw",
            "pshufd", "pshufhw", "pshuflw", "pshufw", "pslld",
            "pslldq", "psllq", "psllw", "psrad", "psraw",
            "psrld", "psrldq", "psrlq", "psrlw", "psubb",
            "psubd", "psubq", "psubsb", "psubsw", "psubusb",
            "psubusw", "psubw", "punpckhbw", "punpckhdq", "punpckhqdq",
            "punpckhwd", "punpcklbw", "punpckldq", "punpcklqdq", "punpcklwd",
        )
        val sse3 = listOf(
            "addsubpd", "addsubps", "fisttp", "fisttpl", "fisttpq",
            "fisttps", "haddpd", "haddps", "hsubpd", "hsubps",
            "lddqu", "movddup", "movshdup", "movsldup",
        )
        val ssse3 = listOf(
            "pabsb", "pabsd", "pabsw", "palignr", "phaddd",
            "phaddsw", "phaddw", "phsubd", "phsubsw", "phsubw",
            "pmaddubsw", "pmulhrsw", "pshufb", "psignb", "psignd",
            "psignw",
        )
        val sse41 = listOf(
            "blendpd", "blendps", "blendvpd", "blendvps", "dppd",
            "dpps", "extractps", "insertps", "movntdqa", "mpsadbw",
            "packusdw", "pblendvb", "pblendw", "pcmpeqq", "pextrb",
            "pextrd", "pextrq", "pinsrb", "pinsrd", "pinsrq",
            "pmaxsb", "pmaxsd", "pmaxud", "pmaxuw", "pminsb",
            "pminsd", "pminud", "pminuw", "pmovsxbd", "pmovsxbw",
            "pmovsxdq", "pmovsxwd", "pmovsxwq", "pmovzxbd", "pmovzxbw",
            "pmovzxdq", "pmovzxwd", "pmovzxwq", "pmuldq", "pmulld",
            "ptest", "roundpd", "roundps", "roundsd", "roundss",
        )
        val sse42 = listOf(
            "pcmpestri", "pcmpestrm", "pcmpgtq", "pcmpistri", "pcmpistrm",
        )
        val avxFloat = listOf(
            "vaddpd", "vaddps", "vaddsd", "vaddss", "vandnpd",
            "vandnps", "vandpd", "vandps", "vcomisd", "vcomiss",
            "vcvtpd2ps", "vcvtps2pd", "vcvtsd2si", "vcvtsd2ss", "vcvtsi2sd",
            "vcvtsi2ss", "vcvttsd2si", "vcvttss2si", "vdivpd", "vdivps",
            "vdivsd", "vdivss", "vmaxpd", "vmaxps", "vmaxsd",
            "vmaxss", "vminpd", "vminps", "vminsd", "vminss",
            "vmulpd", "vmulps", "vmulsd", "vmulss", "vorpd",
            "vorps", "vshufpd", "vshufps", "vsqrtpd", "vsqrtps",
            "vsqrtsd", "vsqrtss", "vsubpd", "vsubps", "vsubsd",
            "vsubss", "vtestpd", "vtestps", "vucomisd", "vucomiss",
            "vunpckhpd", "vunpckhps", "vunpcklpd", "vunpcklps", "vxorpd",
            "vxorps",
        )
        val avxMov = listOf(
            "vbroadcastf128", "vbroadcastsd", "vbroadcastss", "vextractf128", "vinsertf128",
            "vlddqu", "vldmxcsr", "vmaskmovpd", "vmaskmovps", "vmovapd",
            "vmovd", "vmovmskpd", "vmovmskps", "vmovntdq", "vmovntdqa",
            "vmovntpd", "vmovntps", "vmovq", "vmovsd", "vmovss",
            "vmovupd", "vperm2f128", "vpermilpd", "vpermilps", "vstmxcsr",
        )
        val avx2Int = listOf(
            "vpabsb", "vpabsd", "vpabsw", "vpackssdw", "vpacksswb",
            "vpackusdw", "vpackuswb", "vpaddb", "vpaddq", "vpaddw",
            "vpalignr", "vpand", "vpandn", "vpblendd", "vpblendvb",
            "vpblendw", "vpcmpeqb", "vpcmpeqd", "vpcmpeqw", "vpcmpgtb",
            "vpcmpgtd", "vpcmpgtq", "vpcmpgtw", "vpermd", "vpermpd",
            "vpermps", "vpermq", "vpextrb", "vpextrd", "vpextrq",
            "vpextrw", "vphaddd", "vphaddsw", "vphaddw", "vphsubd",
            "vphsubsw", "vphsubw", "vpinsrb", "vpinsrd", "vpinsrq",
            "vpinsrw", "vpmaddubsw", "vpmaddwd", "vpmovsxbd", "vpmovsxbw",
            "vpmovsxdq", "vpmovsxwd", "vpmovsxwq", "vpmovzxbd", "vpmovzxbw",
            "vpmovzxdq", "vpmovzxwd", "vpmovzxwq", "vpmuldq", "vpmulhrsw",
            "vpmulhuw", "vpmulhw", "vpmulld", "vpmullw", "vpmuludq",
            "vpor", "vpsadbw", "vpshufb", "vpshufd", "vpshufhw",
            "vpshuflw", "vpsignb", "vpsignd", "vpsignw", "vpslld",
            "vpslldq", "vpsllq", "vpsllvd", "vpsllw", "vpsrad",
            "vpsravd", "vpsraw", "vpsrld", "vpsrldq", "vpsrlq",
            "vpsrlvd", "vpsrlw", "vpsubb", "vpsubd", "vpsubq",
            "vpsubw", "vptest", "vpunpckhbw", "vpunpckhdq", "vpunpckhqdq",
            "vpunpckhwd", "vpunpcklbw", "vpunpckldq", "vpunpcklqdq", "vpunpcklwd",
        )
        val avx2Mov = listOf(
            "vbroadcasti128", "vextracti128", "vgatherdpd", "vgatherdps", "vgatherqpd",
            "vgatherqps", "vinserti128", "vpbroadcastb", "vpbroadcastd", "vpbroadcastq",
            "vpbroadcastw", "vperm2i128", "vpgatherdd", "vpgatherdq", "vpgatherqd",
            "vpgatherqq", "vpmaskmovd", "vpmaskmovq", "vpmovmskb",
        )
        val words = sse + sse2Pd + sse2Int + sse3 + ssse3 + sse41 + sse42 + avxFloat + avxMov + avx2Int + avx2Mov
        assertEquals(420, words.size)
        assertEquals(44, sse.size)
        assertEquals(36, sse2Pd.size)
        assertEquals(65, sse2Int.size)
        assertEquals(14, sse3.size)
        assertEquals(16, ssse3.size)
        assertEquals(45, sse41.size)
        assertEquals(5, sse42.size)
        assertEquals(56, avxFloat.size)
        assertEquals(25, avxMov.size)
        assertEquals(95, avx2Int.size)
        assertEquals(19, avx2Mov.size)
        val text = words.joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun simdNotDyed() {
        // The 13 near-miss spellings that do not assemble
        // (probe-simd.py boundary) are not in the table,
        // so they dye nothing at all. A word followed by
        // a colon at the start of a line is a label, not
        // an instruction, and the span covers the word
        // without the colon. The plain spellings movaps /
        // pxor / vmovdqa were already in the table and
        // still dye.
        val droppedText = "addpp %xmm0, %xmm1\npshuf $0, %xmm0, %xmm1\n" +
            "vadd %xmm0, %xmm1\nmovnt %xmm0, (%rax)\n" +
            "padd %xmm0, %xmm1\nblend $0, %xmm0, %xmm1\n" +
            "round $0, %xmm0, %xmm1\nvperm %ymm0, %ymm1, %ymm2\n" +
            "vbroadcast %xmm0, %ymm0\nextract $0, %xmm0, %eax\n" +
            "insert $0, %xmm0, %xmm1\nvzero\nemms2"
        val droppedSpans = highlightAssembly(droppedText)
        for (word in listOf(
            "addpp", "pshuf", "vadd", "movnt", "padd",
            "blend", "round", "vperm", "vbroadcast",
            "extract", "insert", "vzero", "emms2",
        )) {
            assertTrue(
                droppedSpans.none {
                    droppedText.substring(it.start, it.end) == word
                }
            )
        }
        val labelText = "fisttp:\n    ret"
        val labelSpans = highlightAssembly(labelText)
        assertTrue(
            labelSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    labelText.substring(it.start, it.end) == "fisttp"
            }
        )
        assertTrue(
            labelSpans.none {
                labelText.substring(it.start, it.end) == "fisttp:"
            }
        )
        val plainText = "movaps %xmm0, %xmm1\npxor %xmm0, %xmm1\nvmovdqa %ymm0, %ymm1"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("movaps", "pxor", "vmovdqa")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun simdSample() {
        // One small SIMD sample, in the shape of
        // test-highlight-simd.s: single / double /
        // integer packed, converts, compares, imm8,
        // VEX three- and four-operand forms, a gather,
        // a label, registers, a string, a comment and
        // a directive — none of them dyes the wrong
        // thing. xmm0 / ymm0 are registers in the
        // shared table, so they dye too.
        val text = "simd_demo:\n" +
            "    addps %xmm0, %xmm1\n" +
            "    addss %xmm0, %xmm1\n" +
            "    cvtsi2ss %eax, %xmm0\n" +
            "    comiss %xmm0, %xmm1\n" +
            "    pshufd $0, %xmm0, %xmm1\n" +
            "    pinsrw $0, %eax, %xmm0\n" +
            "    pextrw $0, %xmm0, %eax\n" +
            "    movntps %xmm0, (%rax)\n" +
            "    paddb %xmm0, %xmm1\n" +
            "    pmuludq %xmm0, %xmm1\n" +
            "    haddps %xmm0, %xmm1\n" +
            "    pabsb %xmm0, %xmm1\n" +
            "    blendps $0, %xmm0, %xmm1\n" +
            "    roundps $0, %xmm0, %xmm1\n" +
            "    pcmpgtq %xmm0, %xmm1\n" +
            "    vaddps %ymm0, %ymm1, %ymm2\n" +
            "    vmulps %ymm0, %ymm1, %ymm2\n" +
            "    vshufps $0, %ymm0, %ymm1, %ymm2\n" +
            "    vbroadcastss %xmm0, %ymm0\n" +
            "    vpermq $0, %ymm0, %ymm1\n" +
            "    vpgatherdd %ymm0, (%rax, %ymm1, 4), %ymm2\n" +
            "    vpmaskmovd (%rax), %ymm0, %ymm1\n" +
            "    ret\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        for (word in listOf(
            "simd_demo", "addps", "addss", "cvtsi2ss", "comiss",
            "pshufd", "pinsrw", "pextrw", "movntps", "paddb",
            "pmuludq", "haddps", "pabsb", "blendps", "roundps",
            "pcmpgtq", "vaddps", "vmulps", "vshufps",
            "vbroadcastss", "vpermq", "vpgatherdd", "vpmaskmovd",
            "ret", "rax", "eax", "xmm0", "xmm1", "ymm0", "ymm1",
        )) {
            assertTrue(dyed(word))
        }
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
        assertTrue(!dyed("hi"))
    }

    @Test
    fun simdCaseInsensitive() {
        // GAS is case-insensitive for mnemonics (probe-asm.py
        // case-upper-mnemonic): ADDPS / AddSs / CVTSI2SS /
        // PSHUFD / VADDPS dye just like addps / addss /
        // cvtsi2ss / pshufd / vaddps, because the lookup
        // runs on the lowercased word.
        val text = "ADDPS %xmm0, %xmm1\nAddSs %xmm0, %xmm1\nCVTSI2SS %eax, %xmm0\nPSHUFD $0, %xmm0, %xmm1\nVADDPS %ymm0, %ymm1, %ymm2"
        val spans = highlightAssembly(text)
        for (word in listOf("ADDPS", "AddSs", "CVTSI2SS", "PSHUFD", "VADDPS")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }
    @Test
    fun neonAllDye() {
        // Every NEON word the probe verified
        // (probe-neon.py, verified-table-neon.txt):
        // NEON integer 78, NEON shift 41, NEON compare
        // 13, NEON float 35, NEON load/store 12,
        // NEON move 3 — the 182 words below were
        // missing from the table and now dye. The list
        // is the probe output, never hand-typed, so the
        // counts below catch any drift between the tables
        // and this test. The probe verified 187 words;
        // the other 5 (faddp / mla / mls / smlal /
        // umlal — smlal / umlal were already in the
        // table through the A32 group) are not in this
        // list, they dye through the old entries.
        val neonInt = listOf(
            "addhn", "addhn2", "addv", "bif", "bit",
            "bsl", "cls", "cnt", "raddhn", "raddhn2",
            "rsubhn", "rsubhn2", "sabal", "sabal2", "sabd",
            "sabdl", "sabdl2", "sadalp", "saddl", "saddl2",
            "saddlp", "saddlv", "saddw", "saddw2", "smaxp",
            "smaxv", "sminp", "sminv", "smlal2", "smlsl",
            "smlsl2", "smull2", "sqabs", "sqdmlal", "sqdmlal2",
            "sqdmlsl", "sqdmlsl2", "sqdmulh", "sqdmull", "sqdmull2",
            "sqneg", "sqrdmlah", "sqrdmlsh", "sqrdmulh", "sqsub",
            "ssubl", "ssubl2", "ssubw", "ssubw2", "subhn",
            "subhn2", "suqadd", "uabal", "uabal2", "uabd",
            "uabdl", "uabdl2", "uadalp", "uaddl", "uaddl2",
            "uaddlp", "uaddlv", "uaddw", "uaddw2", "umaxp",
            "umaxv", "uminp", "uminv", "umlal2", "umlsl",
            "umlsl2", "umull2", "uqsub", "usqadd", "usubl",
            "usubl2", "usubw", "usubw2",
        )
        val neonShift = listOf(
            "sli", "sqrshl", "sqrshrn", "sqrshrn2", "sqrshrun",
            "sqrshrun2", "sqshl", "sqshlu", "sqshrn", "sqshrn2",
            "sqshrun", "sqshrun2", "sqxtn", "sqxtn2", "sqxtun",
            "sqxtun2", "sri", "srshl", "srshr", "sshl",
            "sshll", "sshll2", "sxtl", "sxtl2", "uqrshl",
            "uqrshrn", "uqrshrn2", "uqshl", "uqshrn", "uqshrn2",
            "uqxtn", "uqxtn2", "urshl", "urshr", "ushl",
            "ushll", "ushll2", "uxtl", "uxtl2", "xtn",
            "xtn2",
        )
        val neonCmp = listOf(
            "cmge", "cmhi", "cmhs", "cmle", "cmlt",
            "cmtst", "facge", "facgt", "fcmeq", "fcmge",
            "fcmgt", "fcmle", "fcmlt",
        )
        val neonFloat = listOf(
            "fabd", "fcvtas", "fcvtau", "fcvtl", "fcvtms",
            "fcvtmu", "fcvtn", "fcvtns", "fcvtnu", "fcvtps",
            "fcvtpu", "fcvtxn", "fmaxnm", "fmaxnmp", "fmaxnmv",
            "fmaxp", "fmaxv", "fminnm", "fminnmp", "fminnmv",
            "fminp", "fminv", "fmla", "fmls", "fmulx",
            "frecpe", "frecps", "frecpx", "frinta", "frinti",
            "frintm", "frintp", "frintx", "frsqrte", "frsqrts",
        )
        val neonLdst = listOf(
            "ld1", "ld1r", "ld2", "ld2r", "ld3",
            "ld3r", "ld4", "ld4r", "st1", "st2",
            "st3", "st4",
        )
        val neonMov = listOf(
            "movi", "mvni", "tbx",
        )
        val words = neonInt + neonShift + neonCmp + neonFloat + neonLdst + neonMov
        assertEquals(182, words.size)
        assertEquals(78, neonInt.size)
        assertEquals(41, neonShift.size)
        assertEquals(13, neonCmp.size)
        assertEquals(35, neonFloat.size)
        assertEquals(12, neonLdst.size)
        assertEquals(3, neonMov.size)
        val text = words.joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun neonNotDyed() {
        // The 12 near-miss spellings that do not assemble
        // (probe-neon.py boundary) are not in the table,
        // so they dye nothing at all. sqrshr / uqrshr
        // are not NEON words — the shift-by-immediate
        // opcode table has no slot for them (only the
        // narrowing sqrshrn / uqrshrn and the register
        // sqrshl / uqrshl are real) — but v0.1.166
        // verified them as SME2 multi-vector words
        // (sqrshr z0.h, { z0.s, z1.s }, #16), so the
        // bare word dyes now; the NEON form
        // v0.8b still does not assemble. (v0.1.158
        // said 14; v0.1.166 flips it.)
        // A word followed by a colon at the start of a
        // line is a label, not an instruction, and the
        // span covers the word without the colon. The
        // plain spellings add / dup / tbl / zip1 were
        // already in the table and still dye.
        val droppedText = "addvv b0, v0.8b\nfmlaa v0.4s, v1.4s, v2.4s\n" +
            "ld11 {v0.8b}, [x0]\nst11 {v0.8b}, [x0]\n" +
            "zip3 v0.8b, v1.8b, v2.8b\ntblx v0.8b, {v1.16b}, v2.8b\n" +
            "ushl2 v0.8b, v1.8b, v2.8b\nsqaddd v0.8b, v1.8b, v2.8b\n" +
            "movvi v0.8b, #0\nld0 {v0.8b}, [x0]\nst0 {v0.8b}, [x0]\n" +
            "neonadd v0.8b, v1.8b, v2.8b"
        val droppedSpans = highlightAssembly(droppedText)
        for (word in listOf(
            "addvv", "fmlaa", "ld11", "st11", "zip3",
            "tblx", "ushl2", "sqaddd", "movvi", "ld0",
            "st0", "neonadd",
        )) {
            assertTrue(
                droppedSpans.none {
                    droppedText.substring(it.start, it.end) == word
                }
            )
        }
        // sqrshr / sqrshru / uqrshr dye now (v0.1.166:
        // SME2 multi-vector words — the NEON form
        // v0.8b still does not assemble, but the bare
        // word is in the table).
        val sme2Text = "sqrshr z0.h, { z0.s, z1.s }, #16\nsqrshru z0.h, { z0.s, z1.s }, #16\nuqrshr z0.h, { z0.s, z1.s }, #16"
        val sme2Spans = highlightAssembly(sme2Text)
        for (word in listOf("sqrshr", "sqrshru", "uqrshr")) {
            assertTrue(
                sme2Spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        sme2Text.substring(it.start, it.end) == word
                }
            )
        }
        val labelText = "addv:\n    ret"
        val labelSpans = highlightAssembly(labelText)
        assertTrue(
            labelSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    labelText.substring(it.start, it.end) == "addv"
            }
        )
        assertTrue(
            labelSpans.none {
                labelText.substring(it.start, it.end) == "addv:"
            }
        )
        val plainText = "add v0.8b, v1.8b, v2.8b\ndup v0.8b, w0\ntbl v0.8b, {v1.16b}, v2.8b\nzip1 v0.8b, v1.8b, v2.8b"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("add", "dup", "tbl", "zip1")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun neonSample() {
        // One small NEON sample, in the shape of
        // test-highlight-neon.s: integer / shift /
        // compare / float / load-store / move /
        // horizontal, a label, registers, a string,
        // a comment and a directive — none of them
        // dyes the wrong thing. v0 / s0 / x0 / w0
        // are registers in the shared table, so they
        // dye too (the .8b / .4s arrangement suffix
        // after the dot stays plain).
        val text = "neon_demo:\n" +
            "    addv b0, v0.8b\n" +
            "    fmla v0.4s, v1.4s, v2.4s\n" +
            "    ld1 {v0.8b}, [x0]\n" +
            "    st1 {v0.8b}, [x0]\n" +
            "    ushl v0.8b, v1.8b, v2.8b\n" +
            "    sqshl v0.8b, v1.8b, v2.8b\n" +
            "    sqrshl v0.8b, v1.8b, v2.8b\n" +
            "    cmge v0.8b, v1.8b, v2.8b\n" +
            "    cmtst v0.8b, v1.8b, v2.8b\n" +
            "    fmaxv s0, v0.4s\n" +
            "    fminv s0, v0.4s\n" +
            "    movi v0.8b, #0\n" +
            "    mvni v0.8h, #0\n" +
            "    tbx v0.8b, {v1.16b}, v2.8b\n" +
            "    dup v0.8b, w0\n" +
            "    zip1 v0.8b, v1.8b, v2.8b\n" +
            "    tbl v0.8b, {v1.16b}, v2.8b\n" +
            "    sabd v0.8b, v1.8b, v2.8b\n" +
            "    smlal v0.8h, v1.8b, v2.8b\n" +
            "    sqdmulh v0.8h, v1.8h, v2.8h\n" +
            "    ld1r {v0.8b}, [x0]\n" +
            "    st4 {v0.8b, v1.8b, v2.8b, v3.8b}, [x0]\n" +
            "    ret\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        for (word in listOf(
            "neon_demo", "addv", "fmla", "ld1", "st1", "ushl",
            "sqshl", "sqrshl", "cmge", "cmtst", "fmaxv", "fminv",
            "movi", "mvni", "tbx", "dup", "zip1", "tbl",
            "sabd", "smlal", "sqdmulh", "ld1r", "st4",
            "ret", "x0", "w0", "v0", "v1", "v2", "s0", "b0",
        )) {
            assertTrue(dyed(word))
        }
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
        assertTrue(!dyed("hi"))
    }

    @Test
    fun neonCaseInsensitive() {
        // GAS is case-insensitive for mnemonics (probe-asm.py
        // case-upper-mnemonic): ADDV / Fmla / LD1 / USHl
        // dye just like addv / fmla / ld1 / ushl,
        // because the lookup runs on the lowercased word.
        val text = "ADDV B0, V0.8B\nFmla V0.4S, V1.4S, V2.4S\nLD1 {V0.8B}, [X0]\nUSHl V0.8B, V1.8B, V2.8B"
        val spans = highlightAssembly(text)
        for (word in listOf("ADDV", "Fmla", "LD1", "USHl")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }
    @Test
    fun bmiAllDye() {
        // Every BMI / AES / SHA word the probe verified
        // (probe-bmi.py, verified-table-bmi.txt):
        // BMI1 0, BMI2 1, AES 0, PCLMULQDQ 4, SHA 0 —
        // the 5 words below were missing from the table
        // and now dye. The list is the probe output,
        // never hand-typed, so the counts below catch
        // any drift between the tables and this test.
        // The probe verified 32 words; the other 27
        // (andn / bextr / blsi / blsmsk / blsr / tzcnt /
        // mulx / pdep / pext / rorx / sarx / shlx / shrx /
        // aesenc / aesenclast / aesdec / aesdeclast /
        // aeskeygenassist / aesimc / pclmulqdq /
        // sha1msg1 / sha1msg2 / sha1nexte / sha1rnds4 /
        // sha256msg1 / sha256msg2 / sha256rnds2) are not
        // in this list, they dye through the old entries.
        val bmi1Words = emptyList<String>()
        val bmi2Words = listOf(
            "bzhi",
        )
        val aesWords = emptyList<String>()
        val pclmulWords = listOf(
            "pclmulhqhqdq", "pclmulhqlqdq", "pclmullqhqdq", "pclmullqlqdq",
        )
        val shaWords = emptyList<String>()
        val words = bmi1Words + bmi2Words + aesWords + pclmulWords + shaWords
        assertEquals(5, words.size)
        assertEquals(0, bmi1Words.size)
        assertEquals(1, bmi2Words.size)
        assertEquals(0, aesWords.size)
        assertEquals(4, pclmulWords.size)
        assertEquals(0, shaWords.size)
        val text = words.joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun bmiNotDyed() {
        // The 11 near-miss spellings that do not assemble
        // (probe-bmi.py boundary) are not in the table,
        // so they dye nothing at all. The PCLMULQDQ
        // aliases are real words, but only their exact
        // spellings dye — pclmulqdqx does not.
        // A word followed by a colon at the start of a
        // line is a label, not an instruction, and the
        // span covers the word without the colon. The
        // plain spellings andn / aesenc / pclmulqdq /
        // sha1msg1 were already in the table and still dye.
        val droppedText = "bzhix %eax, %ebx, %ecx\nandnn %eax, %ebx, %ecx\n" +
            "bextrr %eax, %ebx, %ecx\npdepx %eax, %ebx, %ecx\n" +
            "pextx %eax, %ebx, %ecx\naesencx %xmm0, %xmm1\n" +
            "pclmulqdqx $0, %xmm0, %xmm1\nsha1msg3 %xmm0, %xmm1\n" +
            "sha256msg3 %xmm0, %xmm1\nsha256rnds4 $0, %xmm0, %xmm1\n" +
            "sha1rnds2 $0, %xmm0, %xmm1"
        val droppedSpans = highlightAssembly(droppedText)
        for (word in listOf(
            "bzhix", "andnn", "bextrr", "pdepx", "pextx",
            "aesencx", "pclmulqdqx", "sha1msg3", "sha256msg3",
            "sha256rnds4", "sha1rnds2",
        )) {
            assertTrue(
                droppedSpans.none {
                    droppedText.substring(it.start, it.end) == word
                }
            )
        }
        val labelText = "bzhi:\n    ret"
        val labelSpans = highlightAssembly(labelText)
        assertTrue(
            labelSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    labelText.substring(it.start, it.end) == "bzhi"
            }
        )
        assertTrue(
            labelSpans.none {
                labelText.substring(it.start, it.end) == "bzhi:"
            }
        )
        val plainText = "andn %eax, %ebx, %ecx\naesenc %xmm0, %xmm1\npclmulqdq $0, %xmm0, %xmm1\nsha1msg1 %xmm0, %xmm1"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("andn", "aesenc", "pclmulqdq", "sha1msg1")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun bmiSample() {
        // One small BMI sample, in the shape of
        // test-highlight-bmi.s: BMI1 / BMI2 / AES /
        // PCLMULQDQ / SHA, a label, registers, a string,
        // a comment and a directive — none of them
        // dyes the wrong thing. %eax / %xmm0 are
        // registers in the shared table, so they dye too.
        val text = "bmi_demo:\n" +
            "    bzhi %eax, %ebx, %ecx\n" +
            "    pclmulhqhqdq %xmm0, %xmm1\n" +
            "    pclmulhqlqdq %xmm0, %xmm1\n" +
            "    pclmullqhqdq %xmm0, %xmm1\n" +
            "    pclmullqlqdq %xmm0, %xmm1\n" +
            "    andn %eax, %ebx, %ecx\n" +
            "    aesenc %xmm0, %xmm1\n" +
            "    pclmulqdq $0, %xmm0, %xmm1\n" +
            "    ret\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        for (word in listOf(
            "bmi_demo", "bzhi", "pclmulhqhqdq", "pclmulhqlqdq",
            "pclmullqhqdq", "pclmullqlqdq", "andn", "aesenc",
            "pclmulqdq", "ret", "eax", "ebx", "ecx", "xmm0", "xmm1",
        )) {
            assertTrue(dyed(word))
        }
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
        assertTrue(!dyed("hi"))
    }

    @Test
    fun bmiCaseInsensitive() {
        // GAS is case-insensitive for mnemonics (probe-asm.py
        // case-upper-mnemonic): BZHI / Bzhi / AESENC /
        // PCLMULQDQ / SHA1MSG1 dye just like bzhi /
        // aesenc / pclmulqdq / sha1msg1, because the
        // lookup runs on the lowercased word.
        val text = "BZHI %EAX, %EBX, %ECX\nBzhi %eax, %ebx, %ecx\nAESENC %XMM0, %XMM1\nPCLMULQDQ $0, %XMM0, %XMM1\nSHA1MSG1 %XMM0, %XMM1"
        val spans = highlightAssembly(text)
        for (word in listOf("BZHI", "Bzhi", "AESENC", "PCLMULQDQ", "SHA1MSG1")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }
    @Test
    fun fmaCetAllDye() {
        // Every FMA / CET word the probe verified
        // (probe-fma.py, verified-table-fma.txt):
        // FMA3 48, FMA4 20, CET 15 —
        // the 83 words below were missing from the table
        // and now dye. The list is the probe output,
        // never hand-typed, so the counts below catch
        // any drift between the tables and this test.
        // The probe verified 95 words; the other 12
        // (vfmadd132ps / vfmadd213ps / vfmadd231ps /
        // vfmsub132ps / vfmsub213ps / vfmsub231ps /
        // vfnmadd132ps / vfnmadd213ps / vfnmadd231ps /
        // vfnmsub132ps / vfnmsub213ps / vfnmsub231ps)
        // are not in this list, they dye through the
        // old entries.
        val fma3Words = listOf(
            "vfmadd132pd", "vfmadd132sd", "vfmadd132ss", "vfmadd213pd", "vfmadd213sd",
            "vfmadd213ss", "vfmadd231pd", "vfmadd231sd", "vfmadd231ss", "vfmaddsub132pd",
            "vfmaddsub132ps", "vfmaddsub213pd", "vfmaddsub213ps", "vfmaddsub231pd", "vfmaddsub231ps",
            "vfmsub132pd", "vfmsub132sd", "vfmsub132ss", "vfmsub213pd", "vfmsub213sd",
            "vfmsub213ss", "vfmsub231pd", "vfmsub231sd", "vfmsub231ss", "vfmsubadd132pd",
            "vfmsubadd132ps", "vfmsubadd213pd", "vfmsubadd213ps", "vfmsubadd231pd", "vfmsubadd231ps",
            "vfnmadd132pd", "vfnmadd132sd", "vfnmadd132ss", "vfnmadd213pd", "vfnmadd213sd",
            "vfnmadd213ss", "vfnmadd231pd", "vfnmadd231sd", "vfnmadd231ss", "vfnmsub132pd",
            "vfnmsub132sd", "vfnmsub132ss", "vfnmsub213pd", "vfnmsub213sd", "vfnmsub213ss",
            "vfnmsub231pd", "vfnmsub231sd", "vfnmsub231ss",
        )
        val fma4Words = listOf(
            "vfmaddpd", "vfmaddps", "vfmaddsd", "vfmaddss", "vfmaddsubpd",
            "vfmaddsubps", "vfmsubaddpd", "vfmsubaddps", "vfmsubpd", "vfmsubps",
            "vfmsubsd", "vfmsubss", "vfnmaddpd", "vfnmaddps", "vfnmaddsd",
            "vfnmaddss", "vfnmsubpd", "vfnmsubps", "vfnmsubsd", "vfnmsubss",
        )
        val cetWords = listOf(
            "clrssbsy", "endbr32", "endbr64", "incsspd", "incsspq",
            "rdsspd", "rdsspq", "rstorssp", "saveprevssp", "setssbsy",
            "testui", "wrssd", "wrssq", "wrussd", "wrussq",
        )
        val words = fma3Words + fma4Words + cetWords
        assertEquals(83, words.size)
        assertEquals(48, fma3Words.size)
        assertEquals(20, fma4Words.size)
        assertEquals(15, cetWords.size)
        val text = words.joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun fmaCetNotDyed() {
        // The 19 near-miss spellings that do not assemble
        // (probe-fma.py boundary) are not in the table,
        // so they dye nothing at all. The FMA4 scalar
        // addsub spellings (vfmaddsubss / vfmaddsubsd /
        // vfmsubaddss / vfmsubaddsd) are not real
        // mnemonics either — AMD FMA4 only defines the
        // packed addsub / subadd forms (ps / pd).
        // A word followed by a colon at the start of a
        // line is a label, not an instruction, and the
        // span covers the word without the colon. The
        // plain spellings vfmadd132ps / vfmsub132ps /
        // vfnmadd132ps were already in the table and
        // still dye.
        val droppedText = "vfmadd133ps %xmm0, %xmm1, %xmm2\nvfmadd132pp %xmm0, %xmm1, %xmm2\n" +
            "vfmadd132px %xmm0, %xmm1, %xmm2\nvfmsub132pp %xmm0, %xmm1, %xmm2\n" +
            "vfmaddpsx %xmm0, %xmm1, %xmm2, %xmm3\nvfnmadd132pp %xmm0, %xmm1, %xmm2\n" +
            "vfmadd4ps %xmm0, %xmm1, %xmm2, %xmm3\nvfmadd132 %xmm0, %xmm1, %xmm2\n" +
            "endbr128\nendbr\nrdsspx %rax\nwrssx %rax, (%rbx)\n" +
            "incsspx %rax\nsetssbsyx\ntestuix\nsaveprevsspx\n" +
            "clrssbsyx (%rax)\nrstorsspx (%rax)\nvfmaddsub132pp %xmm0, %xmm1, %xmm2\n" +
            "vfmaddsubss %xmm0, %xmm1, %xmm2, %xmm3\nvfmaddsubsd %xmm0, %xmm1, %xmm2, %xmm3\n" +
            "vfmsubaddss %xmm0, %xmm1, %xmm2, %xmm3\nvfmsubaddsd %xmm0, %xmm1, %xmm2, %xmm3"
        val droppedSpans = highlightAssembly(droppedText)
        for (word in listOf(
            "vfmadd133ps", "vfmadd132pp", "vfmadd132px", "vfmsub132pp",
            "vfmaddpsx", "vfnmadd132pp", "vfmadd4ps", "vfmadd132",
            "endbr128", "endbr", "rdsspx", "wrssx", "incsspx",
            "setssbsyx", "testuix", "saveprevsspx", "clrssbsyx",
            "rstorsspx", "vfmaddsub132pp", "vfmaddsubss", "vfmaddsubsd",
            "vfmsubaddss", "vfmsubaddsd",
        )) {
            assertTrue(
                droppedSpans.none {
                    droppedText.substring(it.start, it.end) == word
                }
            )
        }
        val labelText = "vfmadd132pd:\n    ret"
        val labelSpans = highlightAssembly(labelText)
        assertTrue(
            labelSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    labelText.substring(it.start, it.end) == "vfmadd132pd"
            }
        )
        assertTrue(
            labelSpans.none {
                labelText.substring(it.start, it.end) == "vfmadd132pd:"
            }
        )
        val plainText = "vfmadd132ps %xmm0, %xmm1, %xmm2\nvfmsub132ps %xmm0, %xmm1, %xmm2\nvfnmadd132ps %xmm0, %xmm1, %xmm2"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("vfmadd132ps", "vfmsub132ps", "vfnmadd132ps")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun fmaCetSample() {
        // One small FMA / CET sample, in the shape of
        // test-highlight-fma.s: FMA3 (3 operands) /
        // FMA4 (4 operands) / CET, a label, registers,
        // a string, a comment and a directive — none of
        // them dyes the wrong thing. %rax / %xmm0 are
        // registers in the shared table, so they dye too.
        val text = "fma_demo:\n" +
            "    vfmadd132pd %xmm0, %xmm1, %xmm2\n" +
            "    vfmadd213ss %xmm0, %xmm1, %xmm2\n" +
            "    vfmsub132sd %xmm0, %xmm1, %xmm2\n" +
            "    vfnmadd231ps %xmm0, %xmm1, %xmm2\n" +
            "    vfmaddsub132ps %xmm0, %xmm1, %xmm2\n" +
            "    vfmsubadd231pd %xmm0, %xmm1, %xmm2\n" +
            "    vfmaddps %xmm0, %xmm1, %xmm2, %xmm3\n" +
            "    vfmaddss %xmm0, %xmm1, %xmm2, %xmm3\n" +
            "    vfmaddsubps %xmm0, %xmm1, %xmm2, %xmm3\n" +
            "    vfmsubaddpd %xmm0, %xmm1, %xmm2, %xmm3\n" +
            "    endbr64\n" +
            "    rdsspq %rax\n" +
            "    wrssq %rax, (%rbx)\n" +
            "    incsspq %rax\n" +
            "    clrssbsy (%rax)\n" +
            "    setssbsy\n" +
            "    saveprevssp\n" +
            "    rstorssp (%rax)\n" +
            "    testui\n" +
            "    ret\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        for (word in listOf(
            "fma_demo", "vfmadd132pd", "vfmadd213ss", "vfmsub132sd",
            "vfnmadd231ps", "vfmaddsub132ps", "vfmsubadd231pd",
            "vfmaddps", "vfmaddss", "vfmaddsubps", "vfmsubaddpd",
            "endbr64", "rdsspq", "wrssq", "incsspq", "clrssbsy",
            "setssbsy", "saveprevssp", "rstorssp", "testui",
            "ret", "rax", "rbx", "xmm0", "xmm1", "xmm2", "xmm3",
        )) {
            assertTrue(dyed(word))
        }
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
        assertTrue(!dyed("hi"))
    }

    @Test
    fun fmaCetCaseInsensitive() {
        // GAS is case-insensitive for mnemonics (probe-asm.py
        // case-upper-mnemonic): VFMADD132PD / Vfmadd132Ps /
        // VFMADDPS / Endbr64 / RDSSPQ / WRSSQ / TESTUI /
        // CLRSSBSY dye just like vfmadd132pd / vfmaddps /
        // endbr64 / rdsspq / wrssq / testui / clrssbsy,
        // because the lookup runs on the lowercased word.
        val text = "VFMADD132PD %XMM0, %XMM1, %XMM2\nVfmadd132Ps %xmm0, %xmm1, %xmm2\nVFMADDPS %XMM0, %XMM1, %XMM2, %XMM3\nEndbr64\nRDSSPQ %RAX\nWRSSQ %RAX, (%RBX)\nTESTUI\nCLRSSBSY (%RAX)"
        val spans = highlightAssembly(text)
        for (word in listOf("VFMADD132PD", "Vfmadd132Ps", "VFMADDPS", "Endbr64", "RDSSPQ", "WRSSQ", "TESTUI", "CLRSSBSY")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }
    @Test
    fun sysxAllDye() {
        // Every system-level / extension word the probe
        // verified (probe-sysx.py,
        // verified-table-sysx.txt): SGX 3, TSX 4,
        // AMX 10, KL 11, VNNI 4, GFNI 3, XSAVE64 4,
        // SMAP 2, WAITPKG 3, MOVDIR 2, ENQCMD 2,
        // SERIALIZE 1, CLDEMOTE 1, WBNOINVD 1,
        // PCONFIG 1, MONITORX 2 — the 54 words below
        // were missing from the table and now dye.
        // The list is the probe output, never
        // hand-typed, so the counts below catch any
        // drift between the tables and this test.
        // The probe had 62 candidates; the other 8
        // (the whole MPX group: bndmk / bndmov /
        // bndcl / bndcu / bndcn / bndldx / bndstx /
        // bnd) are in the table since v0.1.183
        // (GAS track, probe-mpx183.py) and are
        // asserted in mpxAllDye, not here.
        val sgxWords = listOf(
            "encls", "enclu", "enclv",
        )
        val tsxWords = listOf(
            "xabort", "xbegin", "xend", "xtest",
        )
        val amxWords = listOf(
            "tdpbf16ps", "tdpbssd", "tdpbsud", "tdpbusd", "tdpbuud",
            "tdpfp16ps", "tileloadd", "tileloaddt1", "tilestored", "tilezero",
        )
        val klWords = listOf(
            "aesdec128kl", "aesdec256kl", "aesdecwide128kl", "aesdecwide256kl", "aesenc128kl",
            "aesenc256kl", "aesencwide128kl", "aesencwide256kl", "encodekey128", "encodekey256",
            "loadiwkey",
        )
        val vnniGfniWords = listOf(
            "gf2p8affineinvqb", "gf2p8affineqb", "gf2p8mulb", "vpdpbusd", "vpdpbusds",
            "vpdpwssd", "vpdpwssds",
        )
        val xsave64Words = listOf(
            "xrstor64", "xrstors64", "xsave64", "xsaves64",
        )
        val smapWords = listOf(
            "clac", "stac",
        )
        val waitpkgWords = listOf(
            "tpause", "umonitor", "umwait",
        )
        val movdirWords = listOf(
            "movdir64b", "movdiri",
        )
        val enqcmdWords = listOf(
            "enqcmd", "enqcmds",
        )
        val serializeWords = listOf(
            "serialize",
        )
        val cldemoteWords = listOf(
            "cldemote",
        )
        val wbnoinvdWords = listOf(
            "wbnoinvd",
        )
        val pconfigWords = listOf(
            "pconfig",
        )
        val monitorxWords = listOf(
            "monitorx", "mwaitx",
        )
        val words = sgxWords + tsxWords + amxWords + klWords + vnniGfniWords + xsave64Words + smapWords + waitpkgWords + movdirWords + enqcmdWords + serializeWords + cldemoteWords + wbnoinvdWords + pconfigWords + monitorxWords
        assertEquals(54, words.size)
        assertEquals(3, sgxWords.size)
        assertEquals(4, tsxWords.size)
        assertEquals(10, amxWords.size)
        assertEquals(11, klWords.size)
        assertEquals(7, vnniGfniWords.size)
        assertEquals(4, xsave64Words.size)
        assertEquals(2, smapWords.size)
        assertEquals(3, waitpkgWords.size)
        assertEquals(2, movdirWords.size)
        assertEquals(2, enqcmdWords.size)
        assertEquals(1, serializeWords.size)
        assertEquals(1, cldemoteWords.size)
        assertEquals(1, wbnoinvdWords.size)
        assertEquals(1, pconfigWords.size)
        assertEquals(2, monitorxWords.size)
        val text = words.joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun sysxNotDyed() {
        // The 26 near-miss spellings that do not
        // assemble (probe-sysx.py boundary) are not
        // in the table, so they dye nothing at all.
        // The SGX leaf names (ecreate / eenter /
        // eexit / egetkey / eadd / einit / eremove)
        // are not mnemonics either — they are leaf
        // functions of ENCLS / ENCLU / ENCLV, and
        // the real mnemonics are encls / enclu /
        // enclv. The MPX words (bndmk / bndmov /
        // bndcl / bndcu / bndcn / bndldx / bndstx /
        // bnd) are real mnemonics in GNU as and
        // have been in the table since v0.1.183
        // (GAS track, probe-mpx183.py) — they dye
        // now, see mpxAllDye. A word followed by a colon at the
        // start of a line is a label, not an
        // instruction, and the span covers the word
        // without the colon. The plain spellings
        // rdrand / rdseed / adcx / adox were already
        // in the table and still dye.
        val droppedText = "ecreatex (%rax)\nenclss\nenclux\nbndmkk (%rax), %bnd0\n" +
            "xbeginn 1f\n1:\ntilezer %tmm0\ntdpbssdx %tmm0, %tmm1, %tmm2\n" +
            "aesenc128klx (%rax), %xmm0\nvpdpbusdx %xmm0, %xmm1, %xmm2\n" +
            "gf2p8affineqbx $0, %xmm1, %xmm0\nxsave65 (%rax)\nclacc\n" +
            "tpausee %eax\nmovdir64bx (%rax), %rbx\nenqcmdd (%rax), %rbx\n" +
            "serializee\ncldemotee (%rax)\nwbnoinvdd\npconfigg\n" +
            "monitorxx\nmwaitxx\nsgx\nmpx\ntsx\namx\n" +
            "ecreate (%rax)\neenter (%rax)\neexit\negetkey (%rax), (%rbx)\n" +
            "eadd (%rax), (%rbx)\neinit (%rax), (%rbx), (%rcx)\neremove (%rax)"
        val droppedSpans = highlightAssembly(droppedText)
        for (word in listOf(
            "ecreatex", "enclss", "enclux", "bndmkk", "xbeginn",
            "tilezer", "tdpbssdx", "aesenc128klx", "vpdpbusdx",
            "gf2p8affineqbx", "xsave65", "clacc", "tpausee",
            "movdir64bx", "enqcmdd", "serializee", "cldemotee",
            "wbnoinvdd", "pconfigg", "monitorxx", "mwaitxx",
            "sgx", "mpx", "tsx", "amx",
            "ecreate", "eenter", "eexit", "egetkey", "eadd",
            "einit", "eremove",
        )) {
            assertTrue(
                droppedSpans.none {
                    droppedText.substring(it.start, it.end) == word
                }
            )
        }
        val labelText = "encls:\n    ret"
        val labelSpans = highlightAssembly(labelText)
        assertTrue(
            labelSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    labelText.substring(it.start, it.end) == "encls"
            }
        )
        assertTrue(
            labelSpans.none {
                labelText.substring(it.start, it.end) == "encls:"
            }
        )
        val plainText = "rdrand %rax\nrdseed %rax\nadcx %rax, %rbx\nadox %rax, %rbx"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("rdrand", "rdseed", "adcx", "adox")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun sysxSample() {
        // One small system-level / extension sample,
        // in the shape of test-highlight-sysx.s: SGX /
        // TSX / AMX / KL / VNNI / GFNI / XSAVE64 /
        // SMAP / WAITPKG / MOVDIR / ENQCMD / the
        // single system instructions, a label,
        // registers, a string, a comment and a
        // directive — none of them dyes the wrong
        // thing. %rax / %rbx / %eax / %xmm0 / %xmm1 /
        // %xmm2 are registers in the shared table, so
        // they dye too. %tmm0 / %tmm1 / %tmm2 dye
        // since v0.1.169 — isAssemblyRegister has a
        // tmm prefix now (probe-tmm.py) — so they are
        // asserted with the other registers.
        val text = "sysx_demo:\n" +
            "    encls\n" +
            "    enclu\n" +
            "    enclv\n" +
            "    xbegin 1f\n" +
            "1:\n" +
            "    xend\n" +
            "    xabort $0\n" +
            "    xtest\n" +
            "    tileloadd (%rax), %tmm0\n" +
            "    tileloaddt1 (%rax), %tmm0\n" +
            "    tilestored %tmm0, (%rax)\n" +
            "    tilezero %tmm0\n" +
            "    tdpbssd %tmm0, %tmm1, %tmm2\n" +
            "    tdpbf16ps %tmm0, %tmm1, %tmm2\n" +
            "    aesenc128kl (%rax), %xmm0\n" +
            "    aesdec256kl (%rax), %xmm0\n" +
            "    aesencwide128kl (%rax)\n" +
            "    encodekey128 %eax, %eax\n" +
            "    loadiwkey %xmm0, %xmm1\n" +
            "    vpdpbusd %xmm0, %xmm1, %xmm2\n" +
            "    vpdpwssd %xmm0, %xmm1, %xmm2\n" +
            "    gf2p8affineqb $0, %xmm1, %xmm0\n" +
            "    gf2p8mulb %xmm0, %xmm1\n" +
            "    xsave64 (%rax)\n" +
            "    xrstor64 (%rax)\n" +
            "    clac\n" +
            "    stac\n" +
            "    tpause %eax\n" +
            "    umonitor %rax\n" +
            "    umwait %eax\n" +
            "    movdir64b (%rax), %rbx\n" +
            "    movdiri %eax, (%rax)\n" +
            "    enqcmd (%rax), %rbx\n" +
            "    enqcmds (%rax), %rbx\n" +
            "    serialize\n" +
            "    cldemote (%rax)\n" +
            "    wbnoinvd\n" +
            "    pconfig\n" +
            "    monitorx\n" +
            "    mwaitx\n" +
            "    ret\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        for (word in listOf(
            "sysx_demo", "encls", "enclu", "enclv", "xbegin",
            "xend", "xabort", "xtest", "tileloadd", "tileloaddt1",
            "tilestored", "tilezero", "tdpbssd", "tdpbf16ps",
            "aesenc128kl", "aesdec256kl", "aesencwide128kl",
            "encodekey128", "loadiwkey", "vpdpbusd", "vpdpwssd",
            "gf2p8affineqb", "gf2p8mulb", "xsave64", "xrstor64",
            "clac", "stac", "tpause", "umonitor", "umwait",
            "movdir64b", "movdiri", "enqcmd", "enqcmds",
            "serialize", "cldemote", "wbnoinvd", "pconfig",
            "monitorx", "mwaitx",
            "ret", "rax", "rbx", "eax", "xmm0", "xmm1", "xmm2",
            "tmm0", "tmm1", "tmm2",
        )) {
            assertTrue(dyed(word))
        }
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
        assertTrue(!dyed("hi"))
    }

    @Test
    fun sysxCaseInsensitive() {
        // GAS is case-insensitive for mnemonics (probe-asm.py
        // case-upper-mnemonic): ENCLS / TILEZERO /
        // AESENC128KL / VPDPBUSD / CLAC / SERIALIZE /
        // MONITORX / XEND / Encls / TileZero dye just
        // like encls / tilezero / aesenc128kl /
        // vpdpbusd / clac / serialize / monitorx /
        // xend, because the lookup runs on the
        // lowercased word.
        val text = "ENCLS\nTILEZERO %TMM0\nAESENC128KL (%RAX), %XMM0\nVPDPBUSD %XMM0, %XMM1, %XMM2\nCLAC\nSERIALIZE\nMONITORX\nXEND\nEncls\nTileZero %tmm0"
        val spans = highlightAssembly(text)
        for (word in listOf("ENCLS", "TILEZERO", "AESENC128KL", "VPDPBUSD", "CLAC", "SERIALIZE", "MONITORX", "XEND", "Encls", "TileZero")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }
    @Test
    fun sveAllDye() {
        // Every SVE / SVE2 word the probe
        // verified (probe-sve.py,
        // verified-table-sve.txt): predicate 6,
        // count 15, inc/dec 20, while 8, brk 10,
        // vector-length 3, misc 2, integer 27,
        // float 10, load/store 61, dot 3, i8mm 3,
        // complex 4, abs-diff 10, widening 30,
        // shift 14, bit 8, AES 0, SHA2 0, SHA512 4,
        // SM4 2, SHA3 1, bitperm 2, misc 9, LD1RO 4,
        // LD1RQ 4, BF16 4, BF16p1 2 — the 266 words
        // below were missing from the table and now
        // dye. The list is the probe output, never
        // hand-typed, so the counts below catch any
        // drift between the tables and this test.
        // The probe had 377 candidates; the other
        // 111 were already in the table (AES and
        // SHA2 add nothing — aese / sha256h and
        // friends were already there).
        val svePredWords = listOf(
            "pfalse", "pfirst", "pnext", "ptrue", "punpkhi",
            "punpklo",
        )
        val sveCountWords = listOf(
            "cntb", "cntd", "cnth", "cntp", "cntw",
            "decb", "decd", "dech", "decp", "decw",
            "incb", "incd", "inch", "incp", "incw",
        )
        val sveIncdecWords = listOf(
            "sqdecb", "sqdecd", "sqdech", "sqdecp", "sqdecw",
            "sqincb", "sqincd", "sqinch", "sqincp", "sqincw",
            "uqdecb", "uqdecd", "uqdech", "uqdecp", "uqdecw",
            "uqincb", "uqincd", "uqinch", "uqincp", "uqincw",
        )
        val sveWhileWords = listOf(
            "whilege", "whilegt", "whilehi", "whilehs", "whilele",
            "whilelo", "whilels", "whilelt",
        )
        val sveBrkWords = listOf(
            "brka", "brkas", "brkb", "brkbs", "brkn",
            "brkns", "brkpa", "brkpas", "brkpb", "brkpbs",
        )
        val sveVlWords = listOf(
            "addpl", "addvl", "rdvl",
        )
        val sveMiscWords = listOf(
            "index", "movprfx",
        )
        val sveIntWords = listOf(
            "andv", "clasta", "clastb", "cmpeq", "cmpge",
            "cmpgt", "cmphi", "cmphs", "cmple", "cmplo",
            "cmpls", "cmplt", "cmpne", "cnot", "compact",
            "dupm", "eorv", "insr", "lasta", "lastb",
            "orv", "revb", "revh", "revw", "saddv",
            "splice", "uaddv",
        )
        val sveFpWords = listOf(
            "fadda", "faddv", "fcmne", "fexpa", "fmad",
            "fmsb", "fnmad", "fnmla", "fnmls", "fnmsb",
        )
        val sveLdstWords = listOf(
            "ld1b", "ld1d", "ld1h", "ld1rb", "ld1rd",
            "ld1rh", "ld1rsb", "ld1rsh", "ld1rsw", "ld1rw",
            "ld1sb", "ld1sh", "ld1sw", "ld1w", "ld2b",
            "ld2d", "ld2h", "ld2w", "ld3b", "ld3d",
            "ld3h", "ld3w", "ld4b", "ld4d", "ld4h",
            "ld4w", "ldff1b", "ldff1d", "ldff1h", "ldff1sb",
            "ldff1sh", "ldff1sw", "ldff1w", "ldnt1b", "ldnt1d",
            "ldnt1h", "ldnt1w", "prfb", "prfd", "prfh",
            "prfw", "st1b", "st1d", "st1h", "st1w",
            "st2b", "st2d", "st2h", "st2w", "st3b",
            "st3d", "st3h", "st3w", "st4b", "st4d",
            "st4h", "st4w", "stnt1b", "stnt1d", "stnt1h",
            "stnt1w",
        )
        val sve2DotWords = listOf(
            "cdot", "sdot", "udot",
        )
        val sve2I8mmWords = listOf(
            "ummla", "usdot", "usmmla",
        )
        val sve2ComplexWords = listOf(
            "cadd", "cmla", "fcmla", "sqrdcmlah",
        )
        val sve2AbsdiffWords = listOf(
            "saba", "sabalb", "sabalt", "sabdlb", "sabdlt",
            "uaba", "uabalb", "uabalt", "uabdlb", "uabdlt",
        )
        val sve2WideWords = listOf(
            "adclb", "adclt", "saddlb", "saddlbt", "saddlt",
            "sbclb", "sbclt", "smlalb", "smlalt", "smlslb",
            "smlslt", "sqdmlalb", "sqdmlalt", "sqdmlslb", "sqdmlslt",
            "sshllb", "sshllt", "ssublb", "ssublbt", "ssublt",
            "uaddlb", "uaddlt", "umlalb", "umlalt", "umlslb",
            "umlslt", "ushllb", "ushllt", "usublb", "usublt",
        )
        val sve2ShiftWords = listOf(
            "rshrnb", "rshrnt", "shrnb", "shrnt", "sqrshrnb",
            "sqrshrnt", "sqrshrunb", "sqrshrunt", "sqshrnb", "sqshrnt",
            "uqrshrnb", "uqrshrnt", "uqshrnb", "uqshrnt",
        )
        val sve2BitWords = listOf(
            "bcax", "bsl1n", "bsl2n", "eor3", "nbsl",
            "pmullb", "pmullt", "xar",
        )
        val sve2AesWords = emptyList<String>()
        val sve2Sha2Words = emptyList<String>()
        val sve2Sha512Words = listOf(
            "sha512h", "sha512h2", "sha512su0", "sha512su1",
        )
        val sve2Sm4Words = listOf(
            "sm4e", "sm4ekey",
        )
        val sve2Sha3Words = listOf(
            "rax1",
        )
        val sve2BitpermWords = listOf(
            "bdep", "bgrp",
        )
        val sve2MiscWords = listOf(
            "fmlalb", "fmlalt", "fmlslb", "fmlslt", "ftmad",
            "histcnt", "histseg", "match", "nmatch",
        )
        val sve2Ld1roWords = listOf(
            "ld1rob", "ld1rod", "ld1roh", "ld1row",
        )
        val sve2Ld1rqWords = listOf(
            "ld1rqb", "ld1rqd", "ld1rqh", "ld1rqw",
        )
        val sve2Bf16Words = listOf(
            "bfdot", "bfmlalb", "bfmlalt", "bfmmla",
        )
        val sve2Bf16p1Words = listOf(
            "bfmlslb", "bfmlslt",
        )
        val words = svePredWords + sveCountWords + sveIncdecWords + sveWhileWords + sveBrkWords + sveVlWords + sveMiscWords + sveIntWords + sveFpWords + sveLdstWords + sve2DotWords + sve2I8mmWords + sve2ComplexWords + sve2AbsdiffWords + sve2WideWords + sve2ShiftWords + sve2BitWords + sve2AesWords + sve2Sha2Words + sve2Sha512Words + sve2Sm4Words + sve2Sha3Words + sve2BitpermWords + sve2MiscWords + sve2Ld1roWords + sve2Ld1rqWords + sve2Bf16Words + sve2Bf16p1Words
        assertEquals(266, words.size)
        assertEquals(6, svePredWords.size)
        assertEquals(15, sveCountWords.size)
        assertEquals(20, sveIncdecWords.size)
        assertEquals(8, sveWhileWords.size)
        assertEquals(10, sveBrkWords.size)
        assertEquals(3, sveVlWords.size)
        assertEquals(2, sveMiscWords.size)
        assertEquals(27, sveIntWords.size)
        assertEquals(10, sveFpWords.size)
        assertEquals(61, sveLdstWords.size)
        assertEquals(3, sve2DotWords.size)
        assertEquals(3, sve2I8mmWords.size)
        assertEquals(4, sve2ComplexWords.size)
        assertEquals(10, sve2AbsdiffWords.size)
        assertEquals(30, sve2WideWords.size)
        assertEquals(14, sve2ShiftWords.size)
        assertEquals(8, sve2BitWords.size)
        assertEquals(0, sve2AesWords.size)
        assertEquals(0, sve2Sha2Words.size)
        assertEquals(4, sve2Sha512Words.size)
        assertEquals(2, sve2Sm4Words.size)
        assertEquals(1, sve2Sha3Words.size)
        assertEquals(2, sve2BitpermWords.size)
        assertEquals(9, sve2MiscWords.size)
        assertEquals(4, sve2Ld1roWords.size)
        assertEquals(4, sve2Ld1rqWords.size)
        assertEquals(4, sve2Bf16Words.size)
        assertEquals(2, sve2Bf16p1Words.size)
        val text = words.joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun sveNotDyed() {
        // The 38 near-miss spellings that do not
        // assemble (probe-sve.py boundary) are not
        // in the table, so they dye nothing at all.
        // uaddlbt / usublbt / uqshrunb / uqshrunt
        // are not real words at all (unrecognized
        // instruction mnemonic — only saddlbt /
        // ssublbt / sqrshrunb / sqrshrunt exist),
        // so they do not dye either. A word
        // followed by a colon at the start of a
        // line is a label, not an instruction, and
        // the span covers the word without the
        // colon. The plain spellings add / mov /
        // dup / sel / neg / rev / smaxv / fcvtzs /
        // scvtf / fcmeq / srshl / urshl / tbl /
        // zip1 / fmla / fmov / fabd / sha256h /
        // aese / addv / sqrshrn were already in
        // the table and still dye.
        val droppedText = "addvx z0.b, p0/m, z0.b, z1.b\nld1bx z0.b, p0/z, [x0]\n" +
            "ptruex p0.b\nsdotx z0.s, z1.b, z2.b\nsmmlax z0.s, z1.b, z2.b\n" +
            "whilelox p0.b, x0, x1\nbrkax p0.b, p1/z, p2.b\nmovprfxx z0, z1\n" +
            "add z0.b, p0/m, z0.b, z2.b\nsve\nsve2\nbf16x z0.s, z1.h, z2.h\n" +
            "st1rob z0.b, p0, [x0]\nfmovx z0.s, #1.0\ndupmx z0.b, #1\n" +
            "indexx z0.b, #0, #1\npfalsee p0.b\ncntpp x0, p0, p1.b\n" +
            "rdvlx x0, #1\naddvlx x0, x1, #1\ncaddx z0.h, z0.h, z1.h, #90\n" +
            "histcntx z0.s, p0/z, z1.s, z2.s\nmatchx p0.b, p1/z, z0.b, z1.b\n" +
            "tbxx z0.b, z0.b, z1.b\nxarx z0.b, z0.b, z2.b, #1\n" +
            "bdepx z0.d, z0.d, z1.d\nsm4ex z0.s, z0.s, z2.s\n" +
            "sha256hx q0, q1, v2.4s\nftmadx z0.s, z0.s, z2.s, #0\n" +
            "bfdotx z0.s, z1.h, z2.h\npunpklox p0.h, p1.b\n" +
            "pnextx p0.b, p1, p0.b\nsqincbx x0, w0\n" +
            "fcmeqx p0.s, p1/z, z0.s, z1.s\ncmlax z0.s, z0.s, z2.s, #0\n" +
            "ld1rowx z0.s, p0/z, [x0]\neor3x z0.b, z0.b, z1.b, z2.b\n" +
            "rax1x z0.d, z0.d, z1.d\nbfmmlax z0.s, z1.h, z2.h\n" +
            "uaddlbt z0.h, z1.b, z2.b\nusublbt z0.h, z1.b, z2.b\n" +
            "uqshrunb z0.b, z1.h, #1\nuqshrunt z0.b, z1.h, #1"
        val droppedSpans = highlightAssembly(droppedText)
        for (word in listOf(
            "addvx", "ld1bx", "ptruex", "sdotx", "smmlax",
            "whilelox", "brkax", "movprfxx", "sve", "sve2",
            "bf16x", "st1rob", "fmovx", "dupmx", "indexx",
            "pfalsee", "cntpp", "rdvlx", "addvlx", "caddx",
            "histcntx", "matchx", "tbxx", "xarx", "bdepx",
            "sm4ex", "sha256hx", "ftmadx", "bfdotx",
            "punpklox", "pnextx", "sqincbx", "fcmeqx",
            "cmlax", "ld1rowx", "eor3x", "rax1x", "bfmmlax",
            "uaddlbt", "usublbt", "uqshrunb", "uqshrunt",
        )) {
            assertTrue(
                droppedSpans.none {
                    droppedText.substring(it.start, it.end) == word
                }
            )
        }
        val labelText = "ptrue:\n    ret"
        val labelSpans = highlightAssembly(labelText)
        assertTrue(
            labelSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    labelText.substring(it.start, it.end) == "ptrue"
            }
        )
        assertTrue(
            labelSpans.none {
                labelText.substring(it.start, it.end) == "ptrue:"
            }
        )
        val plainText = "add z0.b, p0/m, z0.b, z1.b\nmov z0.b, z1.b\ndup z0.b, w0\n" +
            "sel z0.b, p0, z1.b, z2.b\nneg z0.b, p0/m, z1.b\nrev z0.b, p0/m, z1.b\n" +
            "smaxv b0, p0, z0.b\nfcvtzs z0.s, p0/m, z1.s\nscvtf z0.s, p0/m, z1.s\n" +
            "fcmeq p0.s, p1/z, z0.s, z1.s\nsrshl z0.b, p0/m, z0.b, z1.b\n" +
            "urshl z0.b, p0/m, z0.b, z1.b\ntbl z0.b, z0.b, z1.b\n" +
            "zip1 z0.b, z0.b, z1.b\nfmla z0.s, p0/m, z1.s, z2.s\n" +
            "fmov z0.s, #1.0\nfabd z0.s, p0/m, z1.s, z2.s\n" +
            "sha256h q0, q1, v2.4s\naese z0.b, z0.b, z2.b\n" +
            "addv b0, v0.16b\nsqrshrn v0.8b, v1.8h, #1"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("add", "mov", "dup", "sel", "neg", "rev",
            "smaxv", "fcvtzs", "scvtf", "fcmeq", "srshl", "urshl",
            "tbl", "zip1", "fmla", "fmov", "fabd", "sha256h",
            "aese", "addv", "sqrshrn")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun sveSample() {
        // One small SVE / SVE2 sample, in the shape
        // of test-highlight-sve.s: predicate / count /
        // while / brk / vector-length / integer /
        // float / load-store / dot / i8mm / complex /
        // abs-diff / widening / shift / bit / AES /
        // SHA2 / SHA512 / SM4 / SHA3 / bitperm /
        // hist / LD1RO / LD1RQ / BF16, a label,
        // registers, a string, a comment and a
        // directive — none of them dyes the wrong
        // thing. z0 / z1 / z2 / p0 / p1 / p2 / x0 /
        // x1 / w0 / d0 / q0 / q1 / v2 are registers
        // in the shared table, so they dye too.
        val text = "sve_demo:\n" +
            "    ptrue p0.b\n" +
            "    pfalse p0.b\n" +
            "    ptest p0, p1.b\n" +
            "    punpklo p0.h, p1.b\n" +
            "    pnext p0.b, p1, p0.b\n" +
            "    pfirst p0.b, p1, p0.b\n" +
            "    cntp x0, p0, p1.b\n" +
            "    cntb x0\n" +
            "    incp z0.d, p0\n" +
            "    decp z0.d, p0\n" +
            "    sqincb x0, w0\n" +
            "    uqincb x0, #1\n" +
            "    sqincp z0.d, p0\n" +
            "    whilelo p0.b, x0, x1\n" +
            "    brka p0.b, p1/z, p2.b\n" +
            "    brkn p0.b, p1/z, p2.b, p0.b\n" +
            "    rdvl x0, #1\n" +
            "    addvl x0, x1, #1\n" +
            "    addpl x0, x1, #1\n" +
            "    movprfx z0, z1\n" +
            "    add z0.b, p0/m, z0.b, z2.b\n" +
            "    index z0.b, #0, #1\n" +
            "    sdiv z0.s, p0/m, z0.s, z1.s\n" +
            "    saddv d0, p0, z0.s\n" +
            "    cmpeq p0.b, p1/z, z0.b, z1.b\n" +
            "    sel z0.b, p0, z1.b, z2.b\n" +
            "    dup z0.b, w0\n" +
            "    dupm z0.b, #1\n" +
            "    zip1 z0.b, z0.b, z1.b\n" +
            "    tbl z0.b, z0.b, z1.b\n" +
            "    fadd z0.s, p0/m, z0.s, z1.s\n" +
            "    frecpe z0.s, z1.s\n" +
            "    fscale z0.s, p0/m, z0.s, z2.s\n" +
            "    fmla z0.s, p0/m, z1.s, z2.s\n" +
            "    fcvtzs z0.s, p0/m, z1.s\n" +
            "    fcmeq p0.s, p1/z, z0.s, z1.s\n" +
            "    fmov z0.s, #1.0\n" +
            "    ld1b z0.b, p0/z, [x0]\n" +
            "    ld1sb z0.s, p0/z, [x0]\n" +
            "    ld1w z0.s, p0/z, [x0, z1.s, uxtw]\n" +
            "    st1w z0.s, p0, [x0, z1.s, uxtw]\n" +
            "    prfb pldl1keep, p0, [x0]\n" +
            "    sdot z0.s, z1.b, z2.b\n" +
            "    usdot z0.s, z1.b, z2.b\n" +
            "    smmla z0.s, z1.b, z2.b\n" +
            "    cadd z0.h, z0.h, z1.h, #90\n" +
            "    cmla z0.s, z0.s, z2.s, #0\n" +
            "    fcmla z0.s, p0/m, z1.s, z2.s, #0\n" +
            "    saba z0.b, z0.b, z1.b\n" +
            "    sabdlb z0.h, z1.b, z2.b\n" +
            "    saddlb z0.h, z1.b, z2.b\n" +
            "    sqdmulh z0.h, z0.h, z1.h\n" +
            "    sqrshrnb z0.b, z1.h, #1\n" +
            "    addp z0.b, p0/m, z0.b, z1.b\n" +
            "    eor3 z0.b, z0.b, z1.b, z2.b\n" +
            "    xar z0.b, z0.b, z2.b, #1\n" +
            "    pmullb z0.h, z1.b, z2.b\n" +
            "    aese z0.b, z0.b, z2.b\n" +
            "    sha256h q0, q1, v2.4s\n" +
            "    sha512h q0, q1, v2.2d\n" +
            "    sm4e z0.s, z0.s, z2.s\n" +
            "    rax1 z0.d, z0.d, z1.d\n" +
            "    bdep z0.d, z0.d, z1.d\n" +
            "    histcnt z0.s, p0/z, z1.s, z2.s\n" +
            "    match p0.b, p1/z, z0.b, z1.b\n" +
            "    ftmad z0.s, z0.s, z2.s, #0\n" +
            "    ld1rob z0.b, p0/z, [x0]\n" +
            "    ld1rqb z0.b, p0/z, [x0]\n" +
            "    bfdot z0.s, z1.h, z2.h\n" +
            "    bfmlslb z0.s, z1.h, z2.h\n" +
            "    ret\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        for (word in listOf(
            "sve_demo", "ptrue", "pfalse", "ptest", "punpklo",
            "pnext", "pfirst", "cntp", "cntb", "incp", "decp",
            "sqincb", "uqincb", "sqincp", "whilelo", "brka",
            "brkn", "rdvl", "addvl", "addpl", "movprfx",
            "add", "index", "sdiv", "saddv", "cmpeq", "sel",
            "dup", "dupm", "zip1", "tbl", "fadd", "frecpe",
            "fscale", "fmla", "fcvtzs", "fcmeq", "fmov",
            "ld1b", "ld1sb", "ld1w", "st1w", "prfb", "sdot",
            "usdot", "smmla", "cadd", "cmla", "fcmla", "saba",
            "sabdlb", "saddlb", "sqdmulh", "sqrshrnb", "addp",
            "eor3", "xar", "pmullb", "aese", "sha256h",
            "sha512h", "sm4e", "rax1", "bdep", "histcnt",
            "match", "ftmad", "ld1rob", "ld1rqb", "bfdot",
            "bfmlslb",
            "ret", "z0", "z1", "z2", "p0", "p1", "p2", "x0",
            "x1", "w0", "d0", "q0", "q1", "v2",
        )) {
            assertTrue(dyed(word))
        }
        assertTrue(!dyed("pldl1keep"))
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
        assertTrue(!dyed("hi"))
    }

    @Test
    fun sveCaseInsensitive() {
        // GAS is case-insensitive for mnemonics (probe-asm.py
        // case-upper-mnemonic): PTRUE / LD1B / SDOT /
        // SMMLA / PUNPKLO / BRKA / WHILELO / Ptrue /
        // Ld1b dye just like ptrue / ld1b / sdot /
        // smmla / punpklo / brka / whilelo, because
        // the lookup runs on the lowercased word.
        val text = "PTRUE p0.b\nLD1B z0.b, p0/z, [x0]\nSDOT z0.s, z1.b, z2.b\nSMMLA z0.s, z1.b, z2.b\nPUNPKLO p0.h, p1.b\nBRKA p0.b, p1/z, p2.b\nWHILELO p0.b, x0, x1\nPtrue p0.b\nLd1b z0.b, p0/z, [x0]"
        val spans = highlightAssembly(text)
        for (word in listOf("PTRUE", "LD1B", "SDOT", "SMMLA", "PUNPKLO", "BRKA", "WHILELO", "Ptrue", "Ld1b")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }
    @Test
    fun smeAllDye() {
        // Every SME / SME2 word the probe
        // verified (probe-sme.py,
        // verified-table-sme.txt): state 2,
        // ZA 2, outer-product 4, SME2
        // outer-product 2, lookup 2 — the 12 words
        // below were missing from the table and now
        // dye. The list is the probe output, never
        // hand-typed, so the counts below catch any
        // drift between the tables and this test.
        // The probe had 14 candidates; mova /
        // movaz dropped out (not mnemonics at
        // all — clang emits mov for the MOVA
        // operation), and zero was already a
        // RISC-V register name but not in the
        // mnemonic table, so it counts as a
        // missing word here.
        val smeStateWords = listOf(
            "smstart", "smstop",
        )
        val smeZaWords = listOf(
            "addva", "zero",
        )
        val smeMopaWords = listOf(
            "bfmopa", "fmopa", "smopa", "umopa",
        )
        val sme2MopaWords = listOf(
            "sumopa", "usmopa",
        )
        val sme2LutiWords = listOf(
            "luti2", "luti4",
        )
        val words = smeStateWords + smeZaWords + smeMopaWords + sme2MopaWords + sme2LutiWords
        assertEquals(12, words.size)
        assertEquals(2, smeStateWords.size)
        assertEquals(2, smeZaWords.size)
        assertEquals(4, smeMopaWords.size)
        assertEquals(2, sme2MopaWords.size)
        assertEquals(2, sme2LutiWords.size)
        val text = words.joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun smeNotDyed() {
        // The 20 near-miss spellings that do not
        // assemble (probe-sme.py boundary) are not
        // in the table, so they dye nothing at all.
        // The bare za used to be in this list;
        // since v0.1.164 it dyes as the whole
        // ZA array (zero {za}), so it is gone.
        // mova / movaz are not real words either
        // (unrecognized instruction mnemonic — the
        // MOVA operation assembles as mov, which
        // was already in the table and still dyes).
        // A word followed by a colon at the start
        // of a line is a label, not an instruction,
        // and the span covers the word without the
        // colon. The plain spellings add / mov /
        // ld1w / st1w / fmla / sdot / smmla /
        // bfdot / ldr / str were already in the
        // table and still dye.
        val droppedText = "smstartx\nsmstopx\nzerox {za0.s}\n" +
            "movax za0h.q, p0/m, z0.q\nmovazx z0.q, p0/m, za0h.q\n" +
            "addvax za0.s, p0/m, p0/m, z0.s\n" +
            "smopax za0.s, p0/m, p1/m, z0.b, z1.b\n" +
            "umopax za0.s, p0/m, p1/m, z0.b, z1.b\n" +
            "fmopax za0.s, p0/m, p1/m, z0.s, z1.s\n" +
            "bfmopax za0.s, p0/m, p1/m, z0.h, z1.h\n" +
            "usmopax za0.s, p0/m, p1/m, z0.b, z1.b\n" +
            "sumopax za0.s, p0/m, p1/m, z0.b, z1.b\n" +
            "fmlalbx z0.s, z1.h, z2.h\nfmlaltx z0.s, z1.h, z2.h\n" +
            "bfmlalbx z0.s, z1.h, z2.h\nbfmlaltx z0.s, z1.h, z2.h\n" +
            "luti2x z0.b, zt0, z1[0]\nluti4x z0.h, zt0, z1[0]\n" +
            "sme\nsme2\n" +
            "mova za0h.q, p0/m, z0.q\nmovaz z0.q, p0/m, za0h.q"
        val droppedSpans = highlightAssembly(droppedText)
        for (word in listOf(
            "smstartx", "smstopx", "zerox", "movax", "movazx",
            "addvax", "smopax", "umopax", "fmopax", "bfmopax",
            "usmopax", "sumopax", "fmlalbx", "fmlaltx",
            "bfmlalbx", "bfmlaltx", "luti2x", "luti4x",
            "sme", "sme2", "mova", "movaz",
        )) {
            assertTrue(
                droppedSpans.none {
                    droppedText.substring(it.start, it.end) == word
                }
            )
        }
        val labelText = "smstart:\n    ret"
        val labelSpans = highlightAssembly(labelText)
        assertTrue(
            labelSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    labelText.substring(it.start, it.end) == "smstart"
            }
        )
        assertTrue(
            labelSpans.none {
                labelText.substring(it.start, it.end) == "smstart:"
            }
        )
        val plainText = "add z0.b, p0/m, z0.b, z1.b\nmov z0.b, p0/m, z1.b\n" +
            "ld1w z0.s, p0/z, [x0]\nst1w z0.s, p0, [x0]\n" +
            "fmla z0.s, p0/m, z1.s, z2.s\nsdot z0.s, z1.b, z2.b\n" +
            "smmla z0.s, z1.b, z2.b\nbfdot z0.s, z1.h, z2.h\n" +
            "ldr x0, [x1]\nstr x0, [x1]"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("add", "mov", "ld1w", "st1w", "fmla",
            "sdot", "smmla", "bfdot", "ldr", "str")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun smeSample() {
        // One small SME / SME2 sample, in the shape
        // of test-highlight-sme.s: state / ZA /
        // outer-product / lookup, a label,
        // registers, a string, a comment and a
        // directive — none of them dyes the wrong
        // thing. z0 / z1 / p0 / p1 / x0 are
        // registers in the shared table, so they
        // dye too. za0 / zt0 dye since v0.1.164
        // (the v0.1.163 limitation this version
        // fixes — design card item 11 is closed).
        val text = "sme_demo:\n" +
            "    smstart\n" +
            "    smstop\n" +
            "    zero {za0.s}\n" +
            "    addva za0.s, p0/m, p0/m, z0.s\n" +
            "    smopa za0.s, p0/m, p1/m, z0.b, z1.b\n" +
            "    umopa za0.s, p0/m, p1/m, z0.b, z1.b\n" +
            "    fmopa za0.s, p0/m, p1/m, z0.s, z1.s\n" +
            "    bfmopa za0.s, p0/m, p1/m, z0.h, z1.h\n" +
            "    usmopa za0.s, p0/m, p1/m, z0.b, z1.b\n" +
            "    sumopa za0.s, p0/m, p1/m, z0.b, z1.b\n" +
            "    luti2 z0.b, zt0, z1[0]\n" +
            "    luti4 z0.h, zt0, z1[0]\n" +
            "    add z0.b, p0/m, z0.b, z1.b\n" +
            "    mov z0.b, p0/m, z1.b\n" +
            "    ld1w z0.s, p0/z, [x0]\n" +
            "    ret\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        for (word in listOf(
            "sme_demo", "smstart", "smstop", "zero", "addva",
            "smopa", "umopa", "fmopa", "bfmopa", "usmopa",
            "sumopa", "luti2", "luti4", "add", "mov", "ld1w",
            "ret", "z0", "z1", "p0", "p1", "x0", "za0", "zt0",
        )) {
            assertTrue(dyed(word))
        }
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
        assertTrue(!dyed("hi"))
    }

    @Test
    fun smeCaseInsensitive() {
        // GAS is case-insensitive for mnemonics (probe-asm.py
        // case-upper-mnemonic): SMSTART / SMOPA / ZERO /
        // ADDVA / FMOPA / LUTI2 / Smstart / Smopa dye
        // just like smstart / smopa / zero / addva /
        // fmopa / luti2, because the lookup runs on
        // the lowercased word.
        val text = "SMSTART\nSMOPA za0.s, p0/m, p1/m, z0.b, z1.b\nZERO {za0.s}\nADDVA za0.s, p0/m, p0/m, z0.s\nFMOPA za0.s, p0/m, p1/m, z0.s, z1.s\nLUTI2 z0.b, zt0, z1[0]\nSmstart\nSmopa za0.s, p0/m, p1/m, z0.b, z1.b"
        val spans = highlightAssembly(text)
        for (word in listOf("SMSTART", "SMOPA", "ZERO", "ADDVA", "FMOPA", "LUTI2", "Smstart", "Smopa")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }
    @Test
    fun zaRegAllDye() {
        // Every ZA / ZT register form the probe
        // verified (probe-za.py,
        // verified-table-za.txt): 23 forms —
        // tiles za0.s / za0.h / za0.b / za0.d /
        // za1.s / za2.s / za3.s, the bare za
        // (zero {za}, the whole array), slices
        // za0h / za0v in .s / .d / .q / .b / .h
        // and za1h / za3h / za1v / za3v in .s,
        // and zt0 bare. Each line is the first
        // form the probe verified for that shape,
        // never hand-typed, so the count below
        // catches any drift between the probe
        // and this test.
        val cases = listOf(
            "    ld1b {za0h.b[w12, 0]}, p0/z, [x0]" to "za0h",
            "    ld1b {za0v.b[w12, 0]}, p0/z, [x0]" to "za0v",
            "    ld1d {za0h.d[w12, 0]}, p0/z, [x0]" to "za0h",
            "    ld1d {za0v.d[w12, 0]}, p0/z, [x0]" to "za0v",
            "    ld1h {za0h.h[w12, 0]}, p0/z, [x0]" to "za0h",
            "    ld1h {za0v.h[w12, 0]}, p0/z, [x0]" to "za0v",
            "    ld1w {za0h.s[w12, 0]}, p0/z, [x0]" to "za0h",
            "    ld1w {za0v.s[w12, 0]}, p0/z, [x0]" to "za0v",
            "    ld1w {za1h.s[w12, 0]}, p0/z, [x0]" to "za1h",
            "    ld1w {za1v.s[w12, 0]}, p0/z, [x0]" to "za1v",
            "    ld1w {za3h.s[w12, 0]}, p0/z, [x0]" to "za3h",
            "    ld1w {za3v.s[w12, 0]}, p0/z, [x0]" to "za3v",
            "    luti2 z0.b, zt0, z1[0]" to "zt0",
            "    mov za0h.q[w12, 0], p0/m, z0.q" to "za0h",
            "    mov za0v.q[w12, 0], p0/m, z0.q" to "za0v",
            "    zero {za0.b}" to "za0",
            "    zero {za0.d}" to "za0",
            "    zero {za0.h}" to "za0",
            "    zero {za0.s}" to "za0",
            "    zero {za1.s}" to "za1",
            "    zero {za2.s}" to "za2",
            "    zero {za3.s}" to "za3",
            "    zero {za}" to "za",
        )
        assertEquals(23, cases.size)
        for ((line, word) in cases) {
            val spans = highlightAssembly(line)
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        line.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun zaRegNotDyed() {
        // The 7 whole-word register spellings
        // that do not assemble (probe-za.py
        // boundary): za4 / za4h (only tiles
        // 0–3 exist), zt1 (there is only zt0),
        // za0d / za0s / za0b / za0q (the
        // dot-less tile spellings do not exist
        // at all). The plain spellings za0 /
        // za0h / za0v / zt0 / za were verified
        // by the probe and still dye.
        // v0.1.171 fixed the limitation below:
        // za0.q / zt0.s / zt0.b do not assemble,
        // and since v0.1.171 the za0 / zt0 half
        // does not dye either — the register
        // branch asks hasInvalidTileSuffix
        // first (probe-zazt-suffix.py). The
        // full sweep lives in zaZtSuffixNotDyed;
        // the two lines here are the original
        // pinned case.
        val droppedText = "zero {za4.s}\n" +
            "ld1w {za4h.s[w12, 0]}, p0/z, [x0]\n" +
            "luti2 z0.b, zt1, z1[0]\n" +
            "zero {za0d}\nzero {za0s}\nzero {za0b}\nzero {za0q}"
        val droppedSpans = highlightAssembly(droppedText)
        for (word in listOf(
            "za4", "za4h", "zt1", "za0d", "za0s", "za0b", "za0q",
        )) {
            assertTrue(
                droppedSpans.none {
                    droppedText.substring(it.start, it.end) == word
                }
            )
        }
        val plainText = "zero {za0.s}\n" +
            "ld1w {za0h.s[w12, 0]}, p0/z, [x0]\n" +
            "ld1w {za0v.s[w12, 0]}, p0/z, [x0]\n" +
            "luti2 z0.b, zt0, z1[0]\nzero {za}"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("za0", "za0h", "za0v", "zt0", "za")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
        val badSuffixText = "zero {za0.q}\nluti2 z0.b, zt0.s, z1[0]"
        val badSuffixSpans = highlightAssembly(badSuffixText)
        assertTrue(
            badSuffixSpans.none {
                it.kind == PythonSpanKind.Keyword &&
                    badSuffixText.substring(it.start, it.end) == "za0"
            }
        )
        assertTrue(
            badSuffixSpans.none {
                it.kind == PythonSpanKind.Keyword &&
                    badSuffixText.substring(it.start, it.end) == "zt0"
            }
        )
    }

    @Test
    fun zaRegSample() {
        // One small SME sample, in the shape
        // of test-highlight-za.s: state / zero /
        // accumulate / outer-product / lookup /
        // tile load/store / tile move, a label,
        // registers, a string, a comment and a
        // directive — none of them dyes the wrong
        // thing. za0 / za / z0 / z1 / p0 / p1 /
        // za0h / za0v / x0 / w12 are the only
        // registers in this text, so only they
        // are asserted.
        val text = "za_demo:\n" +
            "    smstart\n" +
            "    zero {za0.s}\n" +
            "    zero {za}\n" +
            "    addva za0.s, p0/m, p0/m, z0.s\n" +
            "    addha za0.s, p0/m, p0/m, z0.s\n" +
            "    smopa za0.s, p0/m, p1/m, z0.b, z1.b\n" +
            "    luti2 z0.b, zt0, z1[0]\n" +
            "    ld1w {za0h.s[w12, 0]}, p0/z, [x0]\n" +
            "    st1w {za0v.s[w12, 0]}, p0, [x0]\n" +
            "    mov za0h.q[w12, 0], p0/m, z0.q\n" +
            "    mov z0.q, p0/m, za0v.q[w12, 0]\n" +
            "    add z0.b, p0/m, z0.b, z1.b\n" +
            "    ret\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        for (word in listOf(
            "za_demo", "smstart", "zero", "addva", "addha",
            "smopa", "luti2", "ld1w", "st1w", "mov", "add",
            "ret", "za0", "za", "z0", "z1", "p0", "p1",
            "za0h", "za0v", "x0", "w12",
        )) {
            assertTrue(dyed(word))
        }
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
        assertTrue(!dyed("hi"))
    }

    @Test
    fun zaRegCaseInsensitive() {
        // The register lookup runs on the
        // lowercased word (probe-za.py
        // boundary): ZA0H / ZA0V / ZT0 / ZA0 /
        // Za0h / Zt0 dye just like za0h /
        // za0v / zt0 / za0.
        val text = "LD1W {ZA0H.S[W12, 0]}, P0/Z, [X0]\nLD1W {ZA0V.S[W12, 0]}, P0/Z, [X0]\nLUTI2 Z0.B, ZT0, Z1[0]\nZERO {ZA0.S}\nLd1w {Za0h.s[w12, 0]}, p0/z, [x0]\nLuti2 z0.b, Zt0, z1[0]"
        val spans = highlightAssembly(text)
        for (word in listOf("ZA0H", "ZA0V", "ZT0", "ZA0", "Za0h", "Zt0")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun addhaDye() {
        // The one SME2 word v0.1.163 missed
        // (probe-za.py, verified-table-za.txt):
        // addha dyes. addhax / mopa / luti do
        // not assemble, so they dye nothing.
        // addva / smopa / smstart were already
        // in the table and still dye.
        val text = "addha za0.s, p0/m, p0/m, z0.s\naddhax za0.s, p0/m, p0/m, z0.s\nmopa za0.s, p0/m, p1/m, z0.b, z1.b\nluti z0.b, zt0, z1[0]\naddva za0.s, p0/m, p0/m, z0.s\nsmopa za0.s, p0/m, p1/m, z0.b, z1.b\nsmstart"
        val spans = highlightAssembly(text)
        for (word in listOf("addha", "addva", "smopa", "smstart")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        for (word in listOf("addhax", "mopa", "luti")) {
            assertTrue(
                spans.none {
                    text.substring(it.start, it.end) == word
                }
            )
        }
    }
    @Test
    fun a64GenAllDye() {
        // Every A64 general-group word the probe
        // verified (probe-a64gen.py,
        // verified-table-a64gen.txt): 640 words —
        // atomic / load-store / system / MOPS /
        // GCS / LS64 / MTE, NEON, SVE and SME
        // words the earlier probes missed. Each
        // word on its own line; the count below
        // catches any drift between the probe
        // and this test.
        val words = listOf(
        "addg", "addhnb", "addhnt", "addpt", "addspl", "addsvl", "asrd", "asrr",
        "autda", "autdb", "autdza", "autdzb", "autia", "autia1716", "autia171615", "autiasp",
        "autiasppc", "autiaz", "autib", "autib1716", "autib171615", "autibsp", "autibsppc", "autibz",
        "autiza", "autizb", "axflag", "bc", "bext", "bfclamp", "bfcvt", "bfcvtn",
        "bfcvtn2", "bfcvtnt", "bfm", "bfmax", "bfmaxnm", "bfmin", "bfminnm", "bfmla",
        "bfmul", "blraa", "blraaz", "blrab", "blrabz", "braa", "braaz", "brab",
        "brabz", "bti", "cas", "casa", "casab", "casah", "casal", "casalb",
        "casalh", "casb", "cash", "casl", "caslb", "caslh", "casp", "caspa",
        "caspal", "caspl", "cfinv", "clrbhb", "cmpp", "cneg", "cpy", "cpye",
        "cpyen", "cpyern", "cpyert", "cpyertn", "cpyertrn", "cpyertwn", "cpyet", "cpyetn",
        "cpyetrn", "cpyetwn", "cpyewn", "cpyewt", "cpyewtn", "cpyewtrn", "cpyewtwn", "cpyfe",
        "cpyfen", "cpyfern", "cpyfert", "cpyfertn", "cpyfertrn", "cpyfertwn", "cpyfet", "cpyfetn",
        "cpyfetrn", "cpyfetwn", "cpyfewn", "cpyfewt", "cpyfewtn", "cpyfewtrn", "cpyfewtwn", "cpyfm",
        "cpyfmn", "cpyfmrn", "cpyfmrt", "cpyfmrtn", "cpyfmrtrn", "cpyfmrtwn", "cpyfmt", "cpyfmtn",
        "cpyfmtrn", "cpyfmtwn", "cpyfmwn", "cpyfmwt", "cpyfmwtn", "cpyfmwtrn", "cpyfmwtwn", "cpyfp",
        "cpyfpn", "cpyfprn", "cpyfprt", "cpyfprtn", "cpyfprtrn", "cpyfprtwn", "cpyfpt", "cpyfptn",
        "cpyfptrn", "cpyfptwn", "cpyfpwn", "cpyfpwt", "cpyfpwtn", "cpyfpwtrn", "cpyfpwtwn", "cpym",
        "cpymn", "cpymrn", "cpymrt", "cpymrtn", "cpymrtrn", "cpymrtwn", "cpymt", "cpymtn",
        "cpymtrn", "cpymtwn", "cpymwn", "cpymwt", "cpymwtn", "cpymwtrn", "cpymwtwn", "cpyp",
        "cpypn", "cpyprn", "cpyprt", "cpyprtn", "cpyprtrn", "cpyprtwn", "cpypt", "cpyptn",
        "cpyptrn", "cpyptwn", "cpypwn", "cpypwt", "cpypwtn", "cpypwtrn", "cpypwtwn", "csdb",
        "ctermeq", "ctermne", "ctz", "dcps1", "dcps2", "dcps3", "dgh", "drps",
        "eorbt", "eortb", "eret", "eretaa", "eretab", "esb", "extq", "f1cvtlt",
        "f2cvtlt", "facle", "faclt", "famax", "famin", "fcadd", "fclamp", "fcmuo",
        "fcpy", "fcvtl2", "fcvtlt", "fcvtn2", "fcvtnt", "fcvtx", "fcvtxnt", "fdot",
        "fdup", "fjcvtzs", "flogb", "fmadd", "fmlal", "fmlal2", "fmlallbb", "fmlallbt",
        "fmlalltb", "fmlalltt", "fmlsl", "fmlsl2", "fmsub", "fnmadd", "fnmsub", "fnmul",
        "frint32x", "frint32z", "frint64x", "frint64z", "ftsmul", "ftssel", "gcspopcx", "gcspopm",
        "gcspopx", "gcspushm", "gcspushx", "gcsss1", "gcsss2", "gcsstr", "gcssttr", "gmi",
        "hint", "hinte", "irg", "ld1q", "ld3q", "ld64b", "ldadd", "ldadda",
        "ldaddab", "ldaddah", "ldaddal", "ldaddalb", "ldaddalh", "ldaddb", "ldaddh", "ldaddl",
        "ldaddlb", "ldaddlh", "ldapr", "ldaprb", "ldaprh", "ldapur", "ldapurb", "ldapurh",
        "ldapursb", "ldapursh", "ldapursw", "ldar", "ldarb", "ldarh", "ldaxrb", "ldaxrh",
        "ldclr", "ldclra", "ldclrab", "ldclrah", "ldclral", "ldclralb", "ldclralh", "ldclrb",
        "ldclrh", "ldclrl", "ldclrlb", "ldclrlh", "ldeor", "ldeora", "ldeorab", "ldeorah",
        "ldeoral", "ldeoralb", "ldeoralh", "ldeorb", "ldeorh", "ldeorl", "ldeorlb", "ldeorlh",
        "ldg", "ldgm", "ldiapp", "ldlar", "ldlarb", "ldlarh", "ldnf1b", "ldnf1d",
        "ldnf1h", "ldnf1sb", "ldnf1sh", "ldnf1sw", "ldnf1w", "ldnp", "ldraa", "ldrab",
        "ldset", "ldseta", "ldsetab", "ldsetah", "ldsetal", "ldsetalb", "ldsetalh", "ldsetb",
        "ldseth", "ldsetl", "ldsetlb", "ldsetlh", "ldsmax", "ldsmaxa", "ldsmaxab", "ldsmaxah",
        "ldsmaxal", "ldsmaxalb", "ldsmaxalh", "ldsmaxb", "ldsmaxh", "ldsmaxl", "ldsmaxlb", "ldsmaxlh",
        "ldsmin", "ldsmina", "ldsminab", "ldsminah", "ldsminal", "ldsminalb", "ldsminalh", "ldsminb",
        "ldsminh", "ldsminl", "ldsminlb", "ldsminlh", "ldtr", "ldtrb", "ldtrh", "ldtrsb",
        "ldtrsh", "ldtrsw", "ldumax", "ldumaxa", "ldumaxab", "ldumaxah", "ldumaxal", "ldumaxalb",
        "ldumaxalh", "ldumaxb", "ldumaxh", "ldumaxl", "ldumaxlb", "ldumaxlh", "ldumin", "ldumina",
        "lduminab", "lduminah", "lduminal", "lduminalb", "lduminalh", "lduminb", "lduminh", "lduminl",
        "lduminlb", "lduminlh", "ldxrb", "ldxrh", "lslr", "lsrr", "mad", "maddpt",
        "mneg", "mrrs", "msb", "msrr", "msubpt", "nand", "nands", "nor",
        "nors", "nots", "orns", "pacda", "pacdb", "pacdza", "pacdzb", "pacga",
        "pacia", "pacia1716", "pacia171615", "paciasp", "paciasppc", "paciaz", "pacib", "pacib1716",
        "pacib171615", "pacibsp", "pacibsppc", "pacibz", "paciza", "pacizb", "pacm", "pacnbiasppc",
        "pacnbibsppc", "pmul", "pssbb", "ptrues", "raddhnb", "raddhnt", "rdffr", "rdffrs",
        "rdsvl", "retaa", "retaasppc", "retab", "retabsppc", "rmif", "rshrn", "rshrn2",
        "rsubhnb", "rsubhnt", "sclamp", "sdivr", "seten", "setet", "setetn", "setf16",
        "setf8", "setffr", "setgen", "setget", "setgetn", "setgm", "setgmn", "setgmt",
        "setgmtn", "setgp", "setgpn", "setgpt", "setgptn", "setm", "setmn", "setmt",
        "setmtn", "setpn", "setpt", "setptn", "sha1c", "sha1m", "sha1p", "shadd",
        "shll", "shrn", "shrn2", "shsub", "shsubr", "sm3partw1", "sm3partw2", "sm3ss1",
        "sm3tt1a", "sm3tt1b", "sm3tt2a", "sm3tt2b", "smaddl", "smnegl", "smsubl", "smullb",
        "smullt", "sqcadd", "sqdmlalbt", "sqdmlslbt", "sqdmullb", "sqdmullt", "sqrshlr", "sqshlr",
        "sqshrunb", "sqshrunt", "sqsubr", "sqxtnb", "sqxtnt", "sqxtunb", "sqxtunt", "srhadd",
        "srshlr", "srsra", "ssbb", "ssra", "ssubltb", "st1q", "st2g", "st3q",
        "st4q", "st64b", "st64bv", "st64bv0", "stadd", "staddb", "staddh", "staddl",
        "staddlb", "staddlh", "stclr", "stclrb", "stclrh", "stclrl", "stclrlb", "stclrlh",
        "steor", "steorb", "steorh", "steorl", "steorlb", "steorlh", "stg", "stgm",
        "stgp", "stilp", "stllr", "stllrb", "stllrh", "stlr", "stlrb", "stlrh",
        "stlur", "stlurb", "stlurh", "stlxrb", "stlxrh", "stnp", "stset", "stsetb",
        "stseth", "stsetl", "stsetlb", "stsetlh", "stsmax", "stsmaxb", "stsmaxh", "stsmaxl",
        "stsmaxlb", "stsmaxlh", "stsmin", "stsminb", "stsminh", "stsminl", "stsminlb", "stsminlh",
        "sttr", "sttrb", "sttrh", "stumax", "stumaxb", "stumaxh", "stumaxl", "stumaxlb",
        "stumaxlh", "stumin", "stuminb", "stuminh", "stuminl", "stuminlb", "stuminlh", "stxrb",
        "stxrh", "stz2g", "stzg", "stzgm", "subg", "subhnb", "subhnt", "subp",
        "subpt", "subr", "sunpkhi", "sunpklo", "swp", "swpa", "swpab", "swpah",
        "swpal", "swpalb", "swpalh", "swpb", "swph", "swpl", "swplb", "swplh",
        "sysl", "sysp", "tblq", "tbxq", "tcancel", "tcommit", "tlbip", "trcit",
        "tsb", "tstart", "ttest", "uclamp", "udf", "udivr", "uhadd", "uhsub",
        "uhsubr", "umaddl", "umnegl", "umsubl", "umullb", "umullt", "uqrshlr", "uqshlr",
        "uqsubr", "uqxtnb", "uqxtnt", "urecpe", "urhadd", "urshlr", "ursqrte", "ursra",
        "usra", "uunpkhi", "uunpklo", "uzpq1", "uzpq2", "wfet", "wfit", "whilerw",
        "whilewr", "wrffr", "xaflag", "xpacd", "xpaci", "xpaclri", "zipq1", "zipq2",
        )
        assertEquals(640, words.size)
        val text = words.joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a64GenNotDyed() {
        // The 4 words even clang 23.0.1 cannot
        // assemble (probe-r31.py,
        // probes/manifest.txt): autibza /
        // pacibza, cmlo / cmls — none of them
        // is in the table, so they dye nothing
        // at all.
        // (v0.1.165 said 115; v0.1.166 flips it:
        // the 4 lower-half FP8 long converts
        // f1cvtl / f2cvtl / bf1cvtl / bf2cvtl
        // went into the table; v0.1.167 flips it
        // again: the 43 words left over from
        // v0.1.165 — QV reductions, wide add-sub,
        // indexed dot and friends
        // (probe-leftovers.py) — went into the
        // table, so they dye now; v0.1.168 flips
        // it again: 53 more — CBB / CBH
        // branches, LDT / STT atomics, fmmla,
        // bfscale, expand, firstp / lastp, AES
        // multi-vector and pointer auth
        // (probe-newclang.py) — went into the
        // table, so they dye now; v0.1.172 flips
        // it again: 11 more — ldap / ldapp /
        // stlp (LSCP), gic / gicr / gsb (GCIE),
        // psb (+profile) and gcsb / shuh /
        // stcph / stshh (HINT aliases)
        // (probe-r31.py) — went into the table,
        // so they dye now — see the still-dye
        // list below.)
        // The 30 near-miss spellings (probe
        // boundary) are not in the table either.
        // Words already in the table (add / mov /
        // ldr / dmb / smopa / zero / addha, plus
        // the 4 lower-half FP8 long converts
        // from v0.1.166) still dye.
        val droppedText = listOf(

        "autibza", "cmlo", "cmls", "pacibza",

        ).joinToString("\n")
        val droppedSpans = highlightAssembly(droppedText)
        for (word in listOf(

                "autibza", "cmlo", "cmls", "pacibza",

        )) {
            assertTrue(
                droppedSpans.none {
                    droppedText.substring(it.start, it.end) == word
                }
            )
        }
        val nearText = listOf(
        "addhnbx", "autiax", "bcx", "bfcvtx", "braax", "casx", "cbblex", "cpyex",
        "ctermeqx", "fmaddx", "gcs", "gcspushmx", "irgx", "ld1qx", "ld64bx", "ldaddx",
        "lse", "mops", "paciax", "sclampx", "setex", "setf8x", "sha1cx", "shaddx",
        "sm3ss1x", "st64bx", "staddx", "swpx", "tstartx", "wfetx",
        ).joinToString("\n")
        val nearSpans = highlightAssembly(nearText)
        for (word in listOf(
            "addhnbx", "autiax", "bcx", "bfcvtx", "braax", "casx", "cbblex", "cpyex",
            "ctermeqx", "fmaddx", "gcs", "gcspushmx", "irgx", "ld1qx", "ld64bx", "ldaddx",
            "lse", "mops", "paciax", "sclampx", "setex", "setf8x", "sha1cx", "shaddx",
            "sm3ss1x", "st64bx", "staddx", "swpx", "tstartx", "wfetx",
        )) {
            assertTrue(
                nearSpans.none {
                    nearText.substring(it.start, it.end) == word
                }
            )
        }
        val nowDyeText = listOf(
        "aesdimc", "aesemc", "apas", "autiasppcr", "autibsppcr", "bfscale", "cbble", "cbblo",
        "cbbls", "cbblt", "cbge", "cbhle", "cbhlo", "cbhls", "cbhlt", "cbhs",
        "cble", "cblo", "cbls", "cblt", "expand", "firstp", "fmmla", "gcsb",
        "gic", "gicr", "gsb", "lastp", "ldap", "ldapp", "ldatxr", "ldtadd",
        "ldtadda", "ldtaddal", "ldtaddl", "ldtclr", "ldtclra", "ldtclral", "ldtclrl", "ldtnp",
        "ldtp", "ldtset", "ldtseta", "ldtsetal", "ldtsetl", "ldtxr", "pmlal", "psb",
        "retaasppcr", "retabsppcr", "shuh", "stcph", "stlp", "stltxr", "stshh", "sttadd",
        "sttaddl", "sttclr", "sttclrl", "sttnp", "sttp", "sttset", "sttsetl", "sttxr",
        ).joinToString("\n")
        val nowDyeSpans = highlightAssembly(nowDyeText)
        for (word in listOf(
                "aesdimc", "aesemc", "apas", "autiasppcr", "autibsppcr", "bfscale", "cbble", "cbblo",
            "cbbls", "cbblt", "cbge", "cbhle", "cbhlo", "cbhls", "cbhlt", "cbhs",
            "cble", "cblo", "cbls", "cblt", "expand", "firstp", "fmmla", "gcsb",
            "gic", "gicr", "gsb", "lastp", "ldap", "ldapp", "ldatxr", "ldtadd",
            "ldtadda", "ldtaddal", "ldtaddl", "ldtclr", "ldtclra", "ldtclral", "ldtclrl", "ldtnp",
            "ldtp", "ldtset", "ldtseta", "ldtsetal", "ldtsetl", "ldtxr", "pmlal", "psb",
            "retaasppcr", "retabsppcr", "shuh", "stcph", "stlp", "stltxr", "stshh", "sttadd",
            "sttaddl", "sttclr", "sttclrl", "sttnp", "sttp", "sttset", "sttsetl", "sttxr",
        )) {
            assertTrue(
                nowDyeSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        nowDyeText.substring(it.start, it.end) == word
                }
            )
        }
        val plainText = "add x0, x1, x2\nmov x0, x1\nldr x0, [x1]\ndmb sy\nsmopa za0.s, p0/m, p1/m, z0.b, z1.b\nzero {za0.s}\naddha za0.s, p0/m, p0/m, z0.s\nf1cvtl { z0.h, z1.h }, z0.b\nf2cvtl { z0.h, z1.h }, z0.b\nbf1cvtl { z0.h, z1.h }, z0.b\nbf2cvtl { z0.h, z1.h }, z0.b\naddqv v0.16b, p0, z1.b\nandqv v0.16b, p0, z1.b\nbrb iall\ncfp rctx, x0\nchkfeat x16\ncosp rctx, x0\ncpp rctx, x0\ndfb\ndupq z0.b, z1.b[0]\ndvp rctx, x0\neorqv v0.16b, p0, z1.b\nfaddqv v0.8h, p0, z1.h\nfcvtnb z0.b, { z2.s, z3.s }\nfcvtxn2 v0.4s, v1.2d\nfmaxnmqv v0.8h, p0, z1.h\nfmaxqv v0.8h, p0, z1.h\nfminnmqv v0.8h, p0, z1.h\nfminqv v0.8h, p0, z1.h\nldap1 {v0.d}[0], [x0]\nldnt1sb { z0.s }, p0/z, [z1.s, x0]\nldnt1sh { z0.s }, p0/z, [z1.s, x0]\nldnt1sw { z0.d }, p0/z, [z1.d, x0]\nmadpt z0.d, z1.d, z2.d\nmlapt z0.d, z1.d, z2.d\norqv v0.16b, p0, z1.b\npsel p0, p1, p2.b[w12, 0]\nrevd z0.q, p0/m, z1.q\nrprfm pldkeep, x0, [x1]\nsaddwb z0.h, z1.h, z2.b\nsaddwt z0.h, z1.h, z2.b\nshll2 v0.8h, v1.16b, #8\nsmaxqv v0.16b, p0, z1.b\nsminqv v0.16b, p0, z1.b\nssubwb z0.h, z1.h, z2.b\nssubwt z0.h, z1.h, z2.b\nstl1 {v0.d}[0], [x0]\nsudot z0.s, z1.b, z2.b[0]\nuaddwb z0.h, z1.h, z2.b\nuaddwt z0.h, z1.h, z2.b\numaxqv v0.16b, p0, z1.b\numinqv v0.16b, p0, z1.b\nusubwb z0.h, z1.h, z2.b\nusubwt z0.h, z1.h, z2.b"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf(
            "add", "mov", "ldr", "dmb", "smopa", "zero", "addha", "f1cvtl",
            "f2cvtl", "bf1cvtl", "bf2cvtl", "addqv", "andqv", "brb", "cfp", "chkfeat",
            "cosp", "cpp", "dfb", "dupq", "dvp", "eorqv", "faddqv", "fcvtnb",
            "fcvtxn2", "fmaxnmqv", "fmaxqv", "fminnmqv", "fminqv", "ldap1", "ldnt1sb", "ldnt1sh",
            "ldnt1sw", "madpt", "mlapt", "orqv", "psel", "revd", "rprfm", "saddwb",
            "saddwt", "shll2", "smaxqv", "sminqv", "ssubwb", "ssubwt", "stl1", "sudot",
            "uaddwb", "uaddwt", "umaxqv", "uminqv", "usubwb", "usubwt",
        )) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a64GenSample() {
        // One small A64 sample, in the shape
        // of test-highlight-a64gen.s: atomic /
        // load-store / system / MOPS / GCS /
        // pointer-auth / TME / NEON / SVE, a
        // label, registers, a string, a comment
        // and a directive — none of them dyes
        // the wrong thing. x0 / x1 / x2 / x3 /
        // za0h / w12 / p0 / z0 / z1 / v0 /
        // v1 / v2 / v3 / d0 are the only
        // registers in this text, so only they
        // are asserted. addqv went into the table
        // with v0.1.167 (probe-leftovers.py) and
        // dyes now.
        val text = "a64gen_demo:\n" +
            "    cas x0, x1, [x2]\n" +
            "    ldadd x0, x1, [x2]\n" +
            "    stadd x0, [x1]\n" +
            "    swp x0, x1, [x2]\n" +
            "    ldar x0, [x1]\n" +
            "    ld64b x0, [x1]\n" +
            "    st64bv x0, x2, [x3]\n" +
            "    ld1q {za0h.q[w12, 0]}, p0/z, [x0]\n" +
            "    cpye [x0]!, [x1]!, x2!\n" +
            "    seten [x0]!, x1!, x2\n" +
            "    gcspushm x0\n" +
            "    braa x0, x1\n" +
            "    autia x0, x1\n" +
            "    tstart x0\n" +
            "    hint #0\n" +
            "    wfet x0\n" +
            "    setf8\n" +
            "    irg x0, x1\n" +
            "    sm3ss1 v0.4s, v1.4s, v2.4s, v3.4s\n" +
            "    fdot v0.4s, v1.16b, v2.16b\n" +
            "    fmlal v0.4s, v1.4h, v2.4h\n" +
            "    shll v0.8h, v1.8b, #8\n" +
            "    bfmax z0.h, p0/m, z0.h, z1.h\n" +
            "    addqv d0, p0, z0.s\n" +
            "    ret\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        for (word in listOf(
            "a64gen_demo", "cas", "ldadd", "stadd", "swp",
            "ldar", "ld64b", "st64bv", "ld1q", "cpye",
            "seten", "gcspushm", "braa", "autia", "tstart",
            "hint", "wfet", "setf8", "irg", "sm3ss1",
            "fdot", "fmlal", "shll", "bfmax", "addqv", "ret",
            "x0", "x1", "x2", "x3", "za0h", "w12",
            "p0", "z0", "z1", "v0", "v1", "v2",
            "v3", "d0",
        )) {
            assertTrue(dyed(word))
        }
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
        assertTrue(!dyed("hi"))
    }

    @Test
    fun a64GenCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-a64gen.py
        // boundary): CAS / LDADD / CPYE /
        // SM3SS1 / BRAA / LD64B / IRG / WFET /
        // SETF8 / TSTART / BFCVTN / FMLAL /
        // SHLL / BFMAX / FAMAX / AUTIA /
        // GCSPUSHM / ST64BV dye just like
        // their lowercase spellings.
        val text = "CAS x0, x1, [x2]\nLDADD x0, x1, [x2]\nCPYE [x0]!, [x1]!, x2!\nSM3SS1 v0.4s, v1.4s, v2.4s, v3.4s\nBRAA x0, x1\nLD64B x0, [x1]\nIRG x0, x1\nWFET x0\nSETF8\nTSTART x0\nBFCVTN v0.4h, v1.4s\nFMLAL v0.4s, v1.4h, v2.4h\nSHLL v0.8h, v1.8b, #8\nBFMAX z0.h, p0/m, z0.h, z1.h\nFAMAX z0.s, p0/m, z0.s, z1.s\nAUTIA x0, x1\nGCSPUSHM x0\nST64BV x0, x2, [x3]"
        val spans = highlightAssembly(text)
        for (word in listOf(
            "CAS", "LDADD", "CPYE", "SM3SS1", "BRAA", "LD64B",
            "IRG", "WFET", "SETF8", "TSTART", "BFCVTN", "FMLAL",
            "SHLL", "BFMAX", "FAMAX", "AUTIA", "GCSPUSHM", "ST64BV",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }
    @Test
    fun sme2MultiVecAllDye() {
        // Every SME2 multi-vector word the probe
        // verified (probe-sme2.py,
        // verified-table-sme2.txt): 38 words —
        // predicated outer-product, ZA-group
        // vertical dot, FP8 converts (upper
        // and lower half), saturating narrow,
        // unpack, widening multiply-accumulate
        // and BF16 add / sub. Each word on its
        // own line; the count below catches any
        // drift between the probe and this test.
        val words = listOf(
        "bf1cvt", "bf1cvtl", "bf2cvt", "bf2cvtl", "bfadd", "bfmops", "bfsub", "bfvdot",
        "bmopa", "bmops", "f1cvt", "f1cvtl", "f2cvt", "f2cvtl", "fmops", "fvdot",
        "fvdotb", "fvdott", "smops", "sqcvt", "sqcvtn", "sqcvtu", "sqcvtun", "sqrshr",
        "sqrshru", "sumops", "sunpk", "suvdot", "svdot", "umops", "uqcvt", "uqcvtn",
        "uqrshr", "usmlall", "usmops", "usvdot", "uunpk", "uvdot",
        )
        assertEquals(38, words.size)
        val text = words.joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun sme2MultiVecMop4TmopaDye() {
        // The 18 MOP4 / TMOPA words went into
        // the table in v0.1.168 (probe-newclang.py,
        // clang 21, NDK r30): the 12 MOP4 words
        // (smop4a and friends — +sme2+sme-mop4)
        // and the 6 TMOPA words (ftmopa and
        // friends — +sme2+sme-tmop) — all of
        // them dye now. The 16 near-miss
        // spellings (probe boundary) are not in
        // the table either. Words already in the
        // table (add / mov / ldr / dmb / smopa /
        // zero / addha and the upper-half FP8
        // converts f1cvtlt / f2cvtlt) still dye.
        val nowDyeText = listOf(
        "bfmop4a", "bfmop4s", "bftmopa", "fmop4a", "fmop4s", "ftmopa", "smop4a", "smop4s",
        "stmopa", "sumop4a", "sumop4s", "sutmopa", "umop4a", "umop4s", "usmop4a", "usmop4s",
        "ustmopa", "utmopa",
        ).joinToString("\n")
        val nowDyeSpans = highlightAssembly(nowDyeText)
        for (word in listOf(
            "bfmop4a", "bfmop4s", "bftmopa", "fmop4a", "fmop4s", "ftmopa", "smop4a", "smop4s",
            "stmopa", "sumop4a", "sumop4s", "sutmopa", "umop4a", "umop4s", "usmop4a", "usmop4s",
            "ustmopa", "utmopa",
        )) {
            assertTrue(
                nowDyeSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        nowDyeText.substring(it.start, it.end) == word
                }
            )
        }
        val nearText = listOf(
        "bfaddx", "bfmop4ax", "bmopax", "f1cvtx", "ftmopax", "fvdotx", "smop4ax", "smopsx",
        "sqcvtx", "sqrshrx", "sunpkx", "suvdotx", "svdotx", "uqrshrx", "usmlallx", "uunpkx",
        ).joinToString("\n")
        val nearSpans = highlightAssembly(nearText)
        for (word in listOf(
            "bfaddx", "bfmop4ax", "bmopax", "f1cvtx", "ftmopax", "fvdotx", "smop4ax", "smopsx",
            "sqcvtx", "sqrshrx", "sunpkx", "suvdotx", "svdotx", "uqrshrx", "usmlallx", "uunpkx",
        )) {
            assertTrue(
                nearSpans.none {
                    nearText.substring(it.start, it.end) == word
                }
            )
        }
        val plainText = "add x0, x1, x2\nmov x0, x1\nldr x0, [x1]\ndmb sy\nsmopa za0.s, p0/m, p1/m, z0.b, z1.b\nzero {za0.s}\naddha za0.s, p0/m, p0/m, z0.s\nf1cvtlt { z0.h, z1.h }, z0.b\nf2cvtlt { z0.h, z1.h }, z0.b"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf(
            "add", "mov", "ldr", "dmb", "smopa", "zero", "addha",
            "f1cvtlt", "f2cvtlt",
        )) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun sme2MultiVecSample() {
        // One small SME2 sample, in the shape
        // of test-highlight-sme2.s: predicated
        // outer-product, ZA-group vertical dot,
        // FP8 converts, saturating narrow,
        // unpack, widening multiply-accumulate
        // and BF16 add — a label, registers, a
        // string, a comment and a directive —
        // none of them dyes the wrong thing.
        // za0 / za / p0 / p1 / w8 / z0 / z1 /
        // z3 / z16 / z20 are the only registers
        // in this text, so only they are
        // asserted. smop4a and ftmopa went into
        // the table in v0.1.168 (probe-newclang.py)
        // and dye now; vgx2 / vgx4 are not registers.
        val text = "sme2_demo:\n" +
            "    smops za0.s, p0/m, p1/m, z0.b, z1.b\n" +
            "    bmopa za0.s, p0/m, p1/m, z0.s, z1.s\n" +
            "    fmops za0.h, p0/m, p1/m, z0.h, z1.h\n" +
            "    bfmops za0.h, p0/m, p1/m, z0.h, z1.h\n" +
            "    fvdot za.s[w8, 0, vgx2], { z0.h, z1.h }, z0.h[0]\n" +
            "    svdot za.s[w8, 0, vgx2], { z0.h, z1.h }, z0.h[0]\n" +
            "    suvdot za.s[w8, 0, vgx4], { z0.b - z3.b }, z0.b[0]\n" +
            "    fvdotb za.s[w8, 0, vgx4], { z0.b, z1.b }, z0.b[0]\n" +
            "    f1cvt { z0.h, z1.h }, z0.b\n" +
            "    f1cvtl { z0.h, z1.h }, z0.b\n" +
            "    sqcvt z0.h, { z0.s, z1.s }\n" +
            "    sqcvtn z0.b, { z0.s - z3.s }\n" +
            "    sqrshr z0.h, { z0.s, z1.s }, #16\n" +
            "    sunpk { z0.h, z1.h }, z0.b\n" +
            "    usmlall za.s[w8, 0x0:0x3, vgx2], { z0.b, z1.b }, z0.b\n" +
            "    bfadd za.h[w8, 0, vgx2], { z0.h, z1.h }\n" +
            "    smop4a za0.s, z0.s, z16.s\n" +
            "    ftmopa za0.s, { z0.s, z1.s }, z0.s, z20[0]\n" +
            "    ret\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        for (word in listOf(
            "sme2_demo", "smops", "bmopa", "fmops", "bfmops",
            "fvdot", "svdot", "suvdot", "fvdotb", "f1cvt",
            "f1cvtl", "sqcvt", "sqcvtn", "sqrshr", "sunpk",
            "usmlall", "bfadd", "smop4a", "ftmopa", "ret",
            "za0", "za", "p0", "p1", "w8", "z0", "z1",
            "z3", "z16", "z20",
        )) {
            assertTrue(dyed(word))
        }
        assertTrue(!dyed("vgx2"))
        assertTrue(!dyed("vgx4"))
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
        assertTrue(!dyed("hi"))
    }

    @Test
    fun sme2MultiVecCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-sme2.py
        // boundary): SMOPS / BMOPA / FMOPS /
        // BFMOPS / FVDOT / SVDOT / SUVDOT /
        // FVDOTB / F1CVT / F1CVTL / SQCVT /
        // SQCVTN / UQCVT / SUNPK / USMLALL /
        // BFADD / BFVDOT / UUNPK dye just like
        // their lowercase spellings.
        val text = "SMOPS za0.s, p0/m, p1/m, z0.b, z1.b\nBMOPA za0.s, p0/m, p1/m, z0.s, z1.s\nFMOPS za0.h, p0/m, p1/m, z0.h, z1.h\nBFMOPS za0.h, p0/m, p1/m, z0.h, z1.h\nFVDOT za.s[w8, 0, vgx2], { z0.h, z1.h }, z0.h[0]\nSVDOT za.s[w8, 0, vgx2], { z0.h, z1.h }, z0.h[0]\nSUVDOT za.s[w8, 0, vgx4], { z0.b - z3.b }, z0.b[0]\nFVDOTB za.s[w8, 0, vgx4], { z0.b, z1.b }, z0.b[0]\nF1CVT { z0.h, z1.h }, z0.b\nF1CVTL { z0.h, z1.h }, z0.b\nSQCVT z0.h, { z0.s, z1.s }\nSQCVTN z0.b, { z0.s - z3.s }\nUQCVT z0.h, { z0.s, z1.s }\nSUNPK { z0.h, z1.h }, z0.b\nUSMLALL za.s[w8, 0x0:0x3, vgx2], { z0.b, z1.b }, z0.b\nBFADD za.h[w8, 0, vgx2], { z0.h, z1.h }\nBFVDOT za.s[w8, 0, vgx2], { z0.h, z1.h }, z0.h[0]\nUUNPK { z0.h, z1.h }, z0.b"
        val spans = highlightAssembly(text)
        for (word in listOf(
            "SMOPS", "BMOPA", "FMOPS", "BFMOPS", "FVDOT", "SVDOT",
            "SUVDOT", "FVDOTB", "F1CVT", "F1CVTL", "SQCVT", "SQCVTN",
            "UQCVT", "SUNPK", "USMLALL", "BFADD", "BFVDOT", "UUNPK",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }
    @Test
    fun a64LeftoversAllDye() {
        // Every word left over from v0.1.165
        // that the probe verified this round
        // (probe-leftovers.py,
        // verified-table-leftovers.txt): 43 words —
        // QV reductions, wide add-sub, indexed
        // dot, pointer arithmetic, non-temporal
        // gathers, FP8 narrow, indexed dup,
        // reverse, predicate select, range
        // prefetch, branch record, feature
        // check, RCPC3 element forms, shift
        // and the bare barrier. Each word on its
        // own line; the count below catches any
        // drift between the probe and this test.
        val words = listOf(
        "addqv", "andqv", "brb", "cfp", "chkfeat", "cosp", "cpp", "dfb",
        "dupq", "dvp", "eorqv", "faddqv", "fcvtnb", "fcvtxn2", "fmaxnmqv", "fmaxqv",
        "fminnmqv", "fminqv", "ldap1", "ldnt1sb", "ldnt1sh", "ldnt1sw", "madpt", "mlapt",
        "orqv", "psel", "revd", "rprfm", "saddwb", "saddwt", "shll2", "smaxqv",
        "sminqv", "ssubwb", "ssubwt", "stl1", "sudot", "uaddwb", "uaddwt", "umaxqv",
        "uminqv", "usubwb", "usubwt",
        )
        assertEquals(43, words.size)
        val text = words.joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a64LeftoversNotDyed() {
        // The 4 words even clang 23.0.1 cannot
        // assemble (probe-r31.py,
        // probes/manifest.txt): autibza /
        // pacibza (unrecognized) and cmlo /
        // cmls (the real spellings are cmplo /
        // cmpls, already in the table) — none
        // of them is in the table, so they dye
        // nothing at all. (v0.1.167 said 68;
        // v0.1.168 flips it: 53 went into the
        // table with the new toolchain; v0.1.172
        // flips it again: 11 more went into
        // the table with the new toolchain, so
        // they dye now — see the still-dye
        // list below.)
        // The 16 near-miss spellings (probe
        // boundary) are not in the table either.
        // Words already in the table (add / mov /
        // ldr / dmb / smopa / zero / addha, the
        // upper-half FP8 converts f1cvtlt /
        // f2cvtlt, and cmplo / cmpls — the real
        // spellings behind cmlo / cmls) still dye.
        val droppedText = listOf(
        "autibza", "cmlo", "cmls", "pacibza",
        ).joinToString("\n")
        val droppedSpans = highlightAssembly(droppedText)
        for (word in listOf(
                "autibza", "cmlo", "cmls", "pacibza",
        )) {
            assertTrue(
                droppedSpans.none {
                    droppedText.substring(it.start, it.end) == word
                }
            )
        }
        val nearText = listOf(
        "addqvx", "brbx", "chkfeatx", "cmlox", "dupqx", "fcvtnbx", "fcvtxn2x", "fmmlax",
        "ldnt1sbx", "madptx", "pmlalx", "pselx", "revdx", "rprfmx", "saddwbx", "sudotx",
        ).joinToString("\n")
        val nearSpans = highlightAssembly(nearText)
        for (word in listOf(
            "addqvx", "brbx", "chkfeatx", "cmlox", "dupqx", "fcvtnbx", "fcvtxn2x", "fmmlax",
            "ldnt1sbx", "madptx", "pmlalx", "pselx", "revdx", "rprfmx", "saddwbx", "sudotx",
        )) {
            assertTrue(
                nearSpans.none {
                    nearText.substring(it.start, it.end) == word
                }
            )
        }
        val nowDyeText = listOf(
        "aesdimc", "aesemc", "apas", "autiasppcr", "autibsppcr", "bfscale", "cbble", "cbblo",
        "cbbls", "cbblt", "cbge", "cbhle", "cbhlo", "cbhls", "cbhlt", "cbhs",
        "cble", "cblo", "cbls", "cblt", "expand", "firstp", "fmmla", "gcsb",
        "gic", "gicr", "gsb", "lastp", "ldap", "ldapp", "ldatxr", "ldtadd",
        "ldtadda", "ldtaddal", "ldtaddl", "ldtclr", "ldtclra", "ldtclral", "ldtclrl", "ldtnp",
        "ldtp", "ldtset", "ldtseta", "ldtsetal", "ldtsetl", "ldtxr", "pmlal", "psb",
        "retaasppcr", "retabsppcr", "shuh", "stcph", "stlp", "stltxr", "stshh", "sttadd",
        "sttaddl", "sttclr", "sttclrl", "sttnp", "sttp", "sttset", "sttsetl", "sttxr",
        ).joinToString("\n")
        val nowDyeSpans = highlightAssembly(nowDyeText)
        for (word in listOf(
                "aesdimc", "aesemc", "apas", "autiasppcr", "autibsppcr", "bfscale", "cbble", "cbblo",
            "cbbls", "cbblt", "cbge", "cbhle", "cbhlo", "cbhls", "cbhlt", "cbhs",
            "cble", "cblo", "cbls", "cblt", "expand", "firstp", "fmmla", "gcsb",
            "gic", "gicr", "gsb", "lastp", "ldap", "ldapp", "ldatxr", "ldtadd",
            "ldtadda", "ldtaddal", "ldtaddl", "ldtclr", "ldtclra", "ldtclral", "ldtclrl", "ldtnp",
            "ldtp", "ldtset", "ldtseta", "ldtsetal", "ldtsetl", "ldtxr", "pmlal", "psb",
            "retaasppcr", "retabsppcr", "shuh", "stcph", "stlp", "stltxr", "stshh", "sttadd",
            "sttaddl", "sttclr", "sttclrl", "sttnp", "sttp", "sttset", "sttsetl", "sttxr",
        )) {
            assertTrue(
                nowDyeSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        nowDyeText.substring(it.start, it.end) == word
                }
            )
        }
        val plainText = "add x0, x1, x2\nmov x0, x1\nldr x0, [x1]\ndmb sy\nsmopa za0.s, p0/m, p1/m, z0.b, z1.b\nzero {za0.s}\naddha za0.s, p0/m, p0/m, z0.s\nf1cvtlt { z0.h, z1.h }, z0.b\nf2cvtlt { z0.h, z1.h }, z0.b\ncmplo p0.b, p0/z, z0.b, z1.d\ncmpls p0.b, p0/z, z0.b, z1.d"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf(
            "add", "mov", "ldr", "dmb", "smopa", "zero", "addha",
            "f1cvtlt", "f2cvtlt", "cmplo", "cmpls",
        )) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a64LeftoversSample() {
        // One small sample of the words left
        // over from v0.1.165, in the shape of
        // test-highlight-leftovers.s: prediction
        // restriction, QV reduction, wide add,
        // indexed dot, pointer arithmetic,
        // non-temporal gather, FP8 narrow,
        // indexed dup, reverse, predicate
        // select, narrow convert, range
        // prefetch, branch record, feature
        // check, RCPC3 element form, shift and
        // the bare barrier — a label, registers,
        // a string, a comment and a directive —
        // none of them dyes the wrong thing.
        // x0 / x1 / x16 / v0 / v1 / z0 / z1 /
        // z2 / z3 / p0 / p1 / p2 / w12 are the
        // only registers in this text, so only
        // they are asserted. gcsb went into the
        // table in v0.1.172 (probe-r31.py) and
        // dyes now; fmmla went into the table
        // in v0.1.168 (probe-newclang.py) and
        // dyes now; rctx / pldkeep / iall are
        // not registers and are not asserted.
        val text = "leftovers_demo:\n" +
            "    cfp rctx, x0\n" +
            "    cosp rctx, x0\n" +
            "    addqv v0.16b, p0, z1.b\n" +
            "    faddqv v0.8h, p0, z1.h\n" +
            "    saddwb z0.h, z1.h, z2.b\n" +
            "    sudot z0.s, z1.b, z2.b[0]\n" +
            "    madpt z0.d, z1.d, z2.d\n" +
            "    ldnt1sb { z0.s }, p0/z, [z1.s, x0]\n" +
            "    ldnt1sw { z0.d }, p0/z, [z1.d, x0]\n" +
            "    fcvtnb z0.b, { z2.s, z3.s }\n" +
            "    dupq z0.b, z1.b[0]\n" +
            "    revd z0.q, p0/m, z1.q\n" +
            "    psel p0, p1, p2.b[w12, 0]\n" +
            "    fcvtxn2 v0.4s, v1.2d\n" +
            "    rprfm pldkeep, x0, [x1]\n" +
            "    brb iall\n" +
            "    chkfeat x16\n" +
            "    ldap1 {v0.d}[0], [x0]\n" +
            "    shll2 v0.8h, v1.16b, #8\n" +
            "    dfb\n" +
            "    fmmla z0.s, z1.b, z2.b\n" +
            "    gcsb dsync\n" +
            "    ret\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        for (word in listOf(
            "leftovers_demo", "cfp", "cosp", "addqv", "faddqv",
            "saddwb", "sudot", "madpt", "ldnt1sb", "ldnt1sw",
            "fcvtnb", "dupq", "revd", "psel", "fcvtxn2",
            "rprfm", "brb", "chkfeat", "ldap1", "shll2",
            "dfb", "fmmla", "gcsb", "ret",
            "x0", "x1", "x16", "v0", "v1", "z0", "z1",
            "z2", "z3", "p0", "p1", "p2", "w12",
        )) {
            assertTrue(dyed(word))
        }
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
        assertTrue(!dyed("hi"))
    }

    @Test
    fun a64LeftoversCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-leftovers.py
        // boundary): ADDQV / SADDWB / SUDOT /
        // MADPT / LDNT1SB / FCVTNB / DUPQ /
        // REVD / PSEL / FCVTXN2 / RPRFM / BRB /
        // CHKFEAT / CFP / SHLL2 / LDAP1 /
        // FADDQV / UMAXQV dye just like their
        // lowercase spellings.
        val text = "ADDQV v0.16b, p0, z1.b\nSADDWB z0.h, z1.h, z2.b\nSUDOT z0.s, z1.b, z2.b[0]\nMADPT z0.d, z1.d, z2.d\nLDNT1SB { z0.s }, p0/z, [z1.s, x0]\nFCVTNB z0.b, { z2.s, z3.s }\nDUPQ z0.b, z1.b[0]\nREVD z0.q, p0/m, z1.q\nPSEL p0, p1, p2.b[w12, 0]\nFCVTXN2 v0.4s, v1.2d\nRPRFM pldkeep, x0, [x1]\nBRB iall\nCHKFEAT x16\nCFP rctx, x0\nSHLL2 v0.8h, v1.16b, #8\nLDAP1 {v0.d}[0], [x0]\nFADDQV v0.8h, p0, z1.h\nUMAXQV v0.16b, p0, z1.b"
        val spans = highlightAssembly(text)
        for (word in listOf(
            "ADDQV", "SADDWB", "SUDOT", "MADPT", "LDNT1SB",
            "FCVTNB", "DUPQ", "REVD", "PSEL", "FCVTXN2",
            "RPRFM", "BRB", "CHKFEAT", "CFP", "SHLL2",
            "LDAP1", "FADDQV", "UMAXQV",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }
    @Test
    fun a64NewClangAllDye() {
        // Every word the new toolchain (clang
        // 21, NDK r30) could assemble this round
        // (probe-newclang.py,
        // verified-table-newclang.txt): 71 words —
        // CBB / CBH branches, LDT* / STT* atomics,
        // the ldap family, bfscale, expand,
        // firstp / lastp, fmmla, MOP4, TMOPA,
        // AES multi-vector and pointer auth.
        // Each word on its own line; the count
        // below catches any drift between the
        // probe and this test.
        val words = listOf(
        "aesdimc", "aesemc", "apas", "autiasppcr", "autibsppcr", "bfmop4a", "bfmop4s", "bfscale",
        "bftmopa", "cbble", "cbblo", "cbbls", "cbblt", "cbge", "cbhle", "cbhlo",
        "cbhls", "cbhlt", "cbhs", "cble", "cblo", "cbls", "cblt", "expand",
        "firstp", "fmmla", "fmop4a", "fmop4s", "ftmopa", "lastp", "ldatxr", "ldtadd",
        "ldtadda", "ldtaddal", "ldtaddl", "ldtclr", "ldtclra", "ldtclral", "ldtclrl", "ldtnp",
        "ldtp", "ldtset", "ldtseta", "ldtsetal", "ldtsetl", "ldtxr", "pmlal", "retaasppcr",
        "retabsppcr", "smop4a", "smop4s", "stltxr", "stmopa", "sttadd", "sttaddl", "sttclr",
        "sttclrl", "sttnp", "sttp", "sttset", "sttsetl", "sttxr", "sumop4a", "sumop4s",
        "sutmopa", "umop4a", "umop4s", "usmop4a", "usmop4s", "ustmopa", "utmopa",
        )
        assertEquals(71, words.size)
        val text = words.joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a64NewClangNotDyed() {
        // The 4 words even clang 23.0.1 cannot
        // assemble (probe-r31.py,
        // probes/manifest.txt): autibza /
        // pacibza (unrecognized) and cmlo / cmls
        // (the real spellings are cmplo / cmpls,
        // already in the table) — none of them
        // is in the table, so they dye nothing
        // at all. (v0.1.168 said 15; v0.1.172
        // flips it: 11 went into the table with
        // the new toolchain — ldap / ldapp /
        // stlp (LSCP), gic / gicr / gsb (GCIE),
        // psb (+profile) and gcsb / shuh /
        // stcph / stshh (HINT aliases) — so they
        // dye now; see the still-dye list below.)
        // The 86 near-miss
        // spellings (each candidate word + x,
        // probe boundary) are not in the table
        // either. Words already in the table
        // (add / mov / ldr / dmb / smopa / zero /
        // addha, the v0.1.167 words addqv / cfp,
        // the 11 v0.1.172 words and cmplo /
        // cmpls — the real spellings behind cmlo
        // / cmls) still dye.
        val droppedText = listOf(
        "autibza", "cmlo", "cmls", "pacibza",
        ).joinToString("\n")
        val droppedSpans = highlightAssembly(droppedText)
        for (word in listOf(
            "autibza", "cmlo", "cmls", "pacibza",
        )) {
            assertTrue(
                droppedSpans.none {
                    droppedText.substring(it.start, it.end) == word
                }
            )
        }
        val nearText = listOf(
        "aesdimcx", "aesemcx", "apasx", "autiasppcrx", "autibsppcrx", "autibzax", "bfmop4ax", "bfmop4sx",
        "bfscalex", "bftmopax", "cbblex", "cbblox", "cbblsx", "cbbltx", "cbgex", "cbhlex",
        "cbhlox", "cbhlsx", "cbhltx", "cbhsx", "cblex", "cblox", "cblsx", "cbltx",
        "cmlox", "cmlsx", "expandx", "firstpx", "fmmlax", "fmop4ax", "fmop4sx", "ftmopax",
        "gcsbx", "gicrx", "gicx", "gsbx", "lastpx", "ldappx", "ldapx", "ldatxrx",
        "ldtaddalx", "ldtaddax", "ldtaddlx", "ldtaddx", "ldtclralx", "ldtclrax", "ldtclrlx", "ldtclrx",
        "ldtnpx", "ldtpx", "ldtsetalx", "ldtsetax", "ldtsetlx", "ldtsetx", "ldtxrx", "pacibzax",
        "pmlalx", "psbx", "retaasppcrx", "retabsppcrx", "shuhx", "smop4ax", "smop4sx", "stcphx",
        "stlpx", "stltxrx", "stmopax", "stshhx", "sttaddlx", "sttaddx", "sttclrlx", "sttclrx",
        "sttnpx", "sttpx", "sttsetlx", "sttsetx", "sttxrx", "sumop4ax", "sumop4sx", "sutmopax",
        "umop4ax", "umop4sx", "usmop4ax", "usmop4sx", "ustmopax", "utmopax",
        ).joinToString("\n")
        val nearSpans = highlightAssembly(nearText)
        for (word in listOf(
            "aesdimcx", "aesemcx", "apasx", "autiasppcrx", "autibsppcrx", "autibzax", "bfmop4ax", "bfmop4sx",
            "bfscalex", "bftmopax", "cbblex", "cbblox", "cbblsx", "cbbltx", "cbgex", "cbhlex",
            "cbhlox", "cbhlsx", "cbhltx", "cbhsx", "cblex", "cblox", "cblsx", "cbltx",
            "cmlox", "cmlsx", "expandx", "firstpx", "fmmlax", "fmop4ax", "fmop4sx", "ftmopax",
            "gcsbx", "gicrx", "gicx", "gsbx", "lastpx", "ldappx", "ldapx", "ldatxrx",
            "ldtaddalx", "ldtaddax", "ldtaddlx", "ldtaddx", "ldtclralx", "ldtclrax", "ldtclrlx", "ldtclrx",
            "ldtnpx", "ldtpx", "ldtsetalx", "ldtsetax", "ldtsetlx", "ldtsetx", "ldtxrx", "pacibzax",
            "pmlalx", "psbx", "retaasppcrx", "retabsppcrx", "shuhx", "smop4ax", "smop4sx", "stcphx",
            "stlpx", "stltxrx", "stmopax", "stshhx", "sttaddlx", "sttaddx", "sttclrlx", "sttclrx",
            "sttnpx", "sttpx", "sttsetlx", "sttsetx", "sttxrx", "sumop4ax", "sumop4sx", "sutmopax",
            "umop4ax", "umop4sx", "usmop4ax", "usmop4sx", "ustmopax", "utmopax",
        )) {
            assertTrue(
                nearSpans.none {
                    nearText.substring(it.start, it.end) == word
                }
            )
        }
        val plainText = "add x0, x1, x2\nmov x0, x1\nldr x0, [x1]\ndmb sy\nsmopa za0.s, p0/m, p1/m, z0.b, z1.b\nzero {za0.s}\naddha za0.s, p0/m, p0/m, z0.s\naddqv v0.16b, p0, z1.b\ncfp rctx, x0\ncmplo p0.b, p0/z, z0.b, z1.d\ncmpls p0.b, p0/z, z0.b, z1.d\ngcsb dsync\ngic cden, x0\ngicr x0, cdia\ngsb sys\nldap x0, x1, [x2]\nldapp x0, x1, [x2]\npsb csync\nshuh\nstcph\nstlp x0, x1, [x2]\nstshh keep"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf(
            "add", "mov", "ldr", "dmb", "smopa", "zero", "addha",
            "addqv", "cfp", "cmplo", "cmpls", "gcsb", "gic",
            "gicr", "gsb", "ldap", "ldapp", "psb", "shuh",
            "stcph", "stlp", "stshh",
        )) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a64NewClangSample() {
        // One small sample of the words the new
        // toolchain could assemble, in the shape
        // of test-highlight-newclang.s: a CBB
        // branch, LDT* / STT* atomics, the ldap
        // family, bfscale, expand, firstp,
        // fmmla, a MOP4 outer product, a TMOPA
        // sparse outer product, an AES
        // multi-vector form, a PMLAL form and
        // three pointer-auth words — a label,
        // registers, a string, a comment and a
        // directive — none of them dyes the
        // wrong thing. w0 / w1 / x0 / x1 / x2 /
        // z0 / z1 / z2 / z3 / z16 / z20 / p0 / p1 /
        // za0 are the only registers in this
        // text, so only they are asserted. cmlo
        // is a dropped word (probe-newclang.py)
        // and stays plain; gcsb went into the
        // table in v0.1.172 (probe-r31.py) and
        // dyes now.
        val text = "newclang_demo:\n" +
            "    cbble w0, w1, 1f\n" +
            "1:\n" +
            "    ldtadd x0, x1, [x2]\n" +
            "    sttadd x0, [x1]\n" +
            "    ldatxr x0, [x1]\n" +
            "    ldtnp x0, x1, [x2]\n" +
            "    bfscale z0.h, p0/m, z0.h, z1.h\n" +
            "    expand z0.b, p0, z1.b\n" +
            "    firstp x0, p0, p1.b\n" +
            "    fmmla z0.s, z1.b, z2.b\n" +
            "    smop4a za0.s, z0.b, z16.b\n" +
            "    ftmopa za0.s, { z0.s, z1.s }, z0.s, z20[0]\n" +
            "    aesemc { z0.b, z1.b }, { z0.b, z1.b }, z2.q[0]\n" +
            "    pmlal { z0.q, z1.q }, z2.d, z3.d\n" +
            "    apas x0\n" +
            "    autiasppcr x0\n" +
            "    retaasppcr x0\n" +
            "    cmlo p0.b, p0/z, z0.b, z1.d\n" +
            "    gcsb dsync\n" +
            "    ret\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        for (word in listOf(
            "newclang_demo", "cbble", "ldtadd", "sttadd",
            "ldatxr", "ldtnp", "bfscale", "expand",
            "firstp", "fmmla", "smop4a", "ftmopa",
            "aesemc", "pmlal", "apas", "autiasppcr",
            "retaasppcr", "gcsb", "ret",
            "w0", "w1", "x0", "x1", "x2", "z0", "z1",
            "z2", "z3", "z16", "z20", "p0", "p1", "za0",
        )) {
            assertTrue(dyed(word))
        }
        assertTrue(!dyed("cmlo"))
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
        assertTrue(!dyed("hi"))
    }

    @Test
    fun a64NewClangCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-newclang.py
        // boundary): CBBLE / LDTADD / STTADD /
        // LDATXR / LDTNP / BFSCALE / EXPAND /
        // FIRSTP / FMMLA / SMOP4A / FTMOPA /
        // AESEMC / PMLAL / APAS / AUTIASPPCR /
        // RETAASPPCR / BFMOP4A / UTMOPA dye just
        // like their lowercase spellings.
        val text = "CBBLE w0, w1, 1f\nLDTADD x0, x1, [x2]\nSTTADD x0, [x1]\nLDATXR x0, [x1]\nLDTNP x0, x1, [x2]\nBFSCALE z0.h, p0/m, z0.h, z1.h\nEXPAND z0.b, p0, z1.b\nFIRSTP x0, p0, p1.b\nFMMLA z0.s, z1.b, z2.b\nSMOP4A za0.s, z0.b, z16.b\nFTMOPA za0.s, { z0.s, z1.s }, z0.s, z20[0]\nAESEMC { z0.b, z1.b }, { z0.b, z1.b }, z2.q[0]\nPMLAL { z0.q, z1.q }, z2.d, z3.d\nAPAS x0\nAUTIASPPCR x0\nRETAASPPCR x0\nBFMOP4A za0.s, z0.h, z16.h\nUTMOPA za0.s, { z0.b, z1.b }, z0.b, z20[0]"
        val spans = highlightAssembly(text)
        for (word in listOf(
            "CBBLE", "LDTADD", "STTADD", "LDATXR", "LDTNP",
            "BFSCALE", "EXPAND", "FIRSTP", "FMMLA", "SMOP4A",
            "FTMOPA", "AESEMC", "PMLAL", "APAS", "AUTIASPPCR",
            "RETAASPPCR", "BFMOP4A", "UTMOPA",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }
    @Test
    fun a64R31AllDye() {
        // Every word the new toolchain (clang
        // 23.0.1, NDK r31 Beta 1) could assemble
        // this round (probe-r31.py,
        // verified-table-r31.txt): 11 words —
        // LSCP load-acquire pairs (ldap / ldapp
        // / stlp), the GCIE GICv5 CPU interface
        // (gic / gicr / gsb), the SPE barrier
        // (psb csync) and the HINT aliases
        // (gcsb / shuh / stcph / stshh).
        // Each word on its own line; the count
        // below catches any drift between the
        // probe and this test.
        val words = listOf(
        "gcsb", "gic", "gicr", "gsb", "ldap", "ldapp", "psb", "shuh",
        "stcph", "stlp", "stshh",
        )
        assertEquals(11, words.size)
        val text = words.joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a64R31NotDyed() {
        // The 4 words even clang 23.0.1 cannot
        // assemble (probe-r31.py,
        // probes/manifest.txt): autibza /
        // pacibza (unrecognized instruction
        // mnemonic) and cmlo / cmls (the real
        // spellings are cmplo / cmpls, already
        // in the table) — none of them is in
        // the table, so they dye nothing at
        // all. The 15 near-miss spellings
        // (each candidate word + x, probe
        // boundary) are not in the table
        // either. Words already in the table
        // (add / mov / ldr / dmb / smopa / zero /
        // addha, and cmplo / cmpls — the real
        // spellings behind cmlo / cmls) still dye.
        val droppedText = listOf(
        "autibza", "cmlo", "cmls", "pacibza",
        ).joinToString("\n")
        val droppedSpans = highlightAssembly(droppedText)
        for (word in listOf(
            "autibza", "cmlo", "cmls", "pacibza",
        )) {
            assertTrue(
                droppedSpans.none {
                    droppedText.substring(it.start, it.end) == word
                }
            )
        }
        val nearText = listOf(
        "autibzax", "cmlox", "cmlsx", "gcsbx", "gicrx", "gicx", "gsbx", "ldappx",
        "ldapx", "pacibzax", "psbx", "shuhx", "stcphx", "stlpx", "stshhx",
        ).joinToString("\n")
        val nearSpans = highlightAssembly(nearText)
        for (word in listOf(
            "autibzax", "cmlox", "cmlsx", "gcsbx", "gicrx", "gicx", "gsbx", "ldappx",
            "ldapx", "pacibzax", "psbx", "shuhx", "stcphx", "stlpx", "stshhx",
        )) {
            assertTrue(
                nearSpans.none {
                    nearText.substring(it.start, it.end) == word
                }
            )
        }
        val plainText = "add x0, x1, x2\nmov x0, x1\nldr x0, [x1]\ndmb sy\nsmopa za0.s, p0/m, p1/m, z0.b, z1.b\nzero {za0.s}\naddha za0.s, p0/m, p0/m, z0.s\ncmplo p0.b, p0/z, z0.b, z1.d\ncmpls p0.b, p0/z, z0.b, z1.d"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf(
            "add", "mov", "ldr", "dmb", "smopa", "zero", "addha",
            "cmplo", "cmpls",
        )) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a64R31Sample() {
        // One small sample of the words the new
        // toolchain could assemble, in the shape
        // of test-highlight-r31.s: an LSCP
        // load-acquire pair, a GCIE GICv5 CPU
        // interface form, a GSB form, a PSB
        // barrier, two HINT aliases and the
        // bare HINT forms — a label, registers,
        // a string, a comment and a directive —
        // none of them dyes the wrong thing.
        // x0 / x1 / x2 / p0 / z0 / z1 are the
        // only registers in this text, so only
        // they are asserted. autibza / pacibza /
        // cmlo / cmls are dropped words
        // (probe-r31.py) and stay plain.
        val text = "r31_demo:\n" +
            "    gcsb dsync\n" +
            "    gic cden, x0\n" +
            "    gicr x0, cdia\n" +
            "    gsb sys\n" +
            "    ldap x0, x1, [x2]\n" +
            "    ldapp x0, x1, [x2]\n" +
            "    psb csync\n" +
            "    shuh\n" +
            "    stcph\n" +
            "    stlp x0, x1, [x2]\n" +
            "    stshh keep\n" +
            "    autibza x0, x1\n" +
            "    pacibza x0, x1\n" +
            "    cmlo p0.b, p0/z, z0.b, z1.d\n" +
            "    cmls p0.b, p0/z, z0.b, z1.d\n" +
            "    ret\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        for (word in listOf(
            "r31_demo", "gcsb", "gic", "gicr", "gsb",
            "ldap", "ldapp", "psb", "shuh", "stcph",
            "stlp", "stshh", "ret",
            "x0", "x1", "x2", "p0", "z0", "z1",
        )) {
            assertTrue(dyed(word))
        }
        assertTrue(!dyed("autibza"))
        assertTrue(!dyed("pacibza"))
        assertTrue(!dyed("cmlo"))
        assertTrue(!dyed("cmls"))
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
        assertTrue(!dyed("hi"))
    }

    @Test
    fun a64R31CaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-r31.py
        // boundary): GCSB / GIC / GICR / GSB /
        // LDAP / LDAPP / PSB / SHUH / STCPH /
        // STLP / STSHH dye just like their
        // lowercase spellings, while AUTIBZA /
        // PACIBZA / CMLO / CMLS stay plain.
        val text = "GCSB DSYNC\nGIC CDEN, X0\nGICR X0, CDIA\nGSB SYS\nLDAP X0, X1, [X2]\nLDAPP X0, X1, [X2]\nPSB CSYNC\nSHUH\nSTCPH\nSTLP X0, X1, [X2]\nSTSHH KEEP\nAUTIBZA X0, X1\nPACIBZA X0, X1\nCMLO P0.B, P0/Z, Z0.B, Z1.D\nCMLS P0.B, P0/Z, Z0.B, Z1.D"
        val spans = highlightAssembly(text)
        for (word in listOf(
            "GCSB", "GIC", "GICR", "GSB", "LDAP",
            "LDAPP", "PSB", "SHUH", "STCPH", "STLP",
            "STSHH",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        for (word in listOf("AUTIBZA", "PACIBZA", "CMLO", "CMLS")) {
            assertTrue(
                spans.none {
                    text.substring(it.start, it.end) == word
                }
            )
        }
    }
    @Test
    fun tmmAllDye() {
        // Every AMX tile register the probe
        // verified (probe-tmm.py,
        // verified-table-tmm.txt): tmm0–tmm7,
        // each in six forms — tilezero,
        // tileloadd, tilestored and tdpbssd
        // in all three operand positions
        // (tdpbssd takes three distinct tmm
        // registers, so the other two slots
        // are filled with (n+1)%8 and
        // (n+3)%8). The list is the probe
        // output, never hand-typed, so the
        // count below catches any drift
        // between the probe and this test.
        val regs = listOf(
            "tmm0", "tmm1", "tmm2", "tmm3",
            "tmm4", "tmm5", "tmm6", "tmm7",
        )
        assertEquals(8, regs.size)
        val text =
            "    tilezero %tmm0\n" +
            "    tileloadd (%rax), %tmm0\n" +
            "    tilestored %tmm0, (%rax)\n" +
            "    tdpbssd %tmm0, %tmm1, %tmm3\n" +
            "    tdpbssd %tmm1, %tmm0, %tmm3\n" +
            "    tdpbssd %tmm1, %tmm3, %tmm0\n" +
            "    tilezero %tmm1\n" +
            "    tileloadd (%rax), %tmm1\n" +
            "    tilestored %tmm1, (%rax)\n" +
            "    tdpbssd %tmm1, %tmm2, %tmm4\n" +
            "    tdpbssd %tmm2, %tmm1, %tmm4\n" +
            "    tdpbssd %tmm2, %tmm4, %tmm1\n" +
            "    tilezero %tmm2\n" +
            "    tileloadd (%rax), %tmm2\n" +
            "    tilestored %tmm2, (%rax)\n" +
            "    tdpbssd %tmm2, %tmm3, %tmm5\n" +
            "    tdpbssd %tmm3, %tmm2, %tmm5\n" +
            "    tdpbssd %tmm3, %tmm5, %tmm2\n" +
            "    tilezero %tmm3\n" +
            "    tileloadd (%rax), %tmm3\n" +
            "    tilestored %tmm3, (%rax)\n" +
            "    tdpbssd %tmm3, %tmm4, %tmm6\n" +
            "    tdpbssd %tmm4, %tmm3, %tmm6\n" +
            "    tdpbssd %tmm4, %tmm6, %tmm3\n" +
            "    tilezero %tmm4\n" +
            "    tileloadd (%rax), %tmm4\n" +
            "    tilestored %tmm4, (%rax)\n" +
            "    tdpbssd %tmm4, %tmm5, %tmm7\n" +
            "    tdpbssd %tmm5, %tmm4, %tmm7\n" +
            "    tdpbssd %tmm5, %tmm7, %tmm4\n" +
            "    tilezero %tmm5\n" +
            "    tileloadd (%rax), %tmm5\n" +
            "    tilestored %tmm5, (%rax)\n" +
            "    tdpbssd %tmm5, %tmm6, %tmm0\n" +
            "    tdpbssd %tmm6, %tmm5, %tmm0\n" +
            "    tdpbssd %tmm6, %tmm0, %tmm5\n" +
            "    tilezero %tmm6\n" +
            "    tileloadd (%rax), %tmm6\n" +
            "    tilestored %tmm6, (%rax)\n" +
            "    tdpbssd %tmm6, %tmm7, %tmm1\n" +
            "    tdpbssd %tmm7, %tmm6, %tmm1\n" +
            "    tdpbssd %tmm7, %tmm1, %tmm6\n" +
            "    tilezero %tmm7\n" +
            "    tileloadd (%rax), %tmm7\n" +
            "    tilestored %tmm7, (%rax)\n" +
            "    tdpbssd %tmm7, %tmm0, %tmm2\n" +
            "    tdpbssd %tmm0, %tmm7, %tmm2\n" +
            "    tdpbssd %tmm0, %tmm2, %tmm7\n"
        val spans = highlightAssembly(text)
        for (word in regs) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun tmmNotDyed() {
        // tmm8 / tmm9 do not exist
        // (probe-tmm.py boundary: invalid
        // register name), the bare tmm is
        // not a register, and tmm00 / tmm01
        // carry a leading zero (the tmm
        // branch rejects those) and tmmx is
        // not a register either — none of
        // them dyes. The AMX mnemonics
        // (tilezero / tileloadd / tilestored /
        // tdpbssd) are already in the table
        // and still dye, and %xmm0 / %rax /
        // %eax still dye.
        val droppedText = "    tilezero %tmm8\n" +
            "    tilezero %tmm9\n" +
            "    tilezero %tmm\n" +
            "    tilezero %tmm00\n" +
            "    tilezero %tmm01\n" +
            "    tilezero %tmmx\n" +
            "    tdpbssd %tmm8, %tmm1, %tmm2\n"
        val droppedSpans = highlightAssembly(droppedText)
        for (word in listOf(
            "tmm8", "tmm9", "tmm", "tmm00", "tmm01", "tmmx",
        )) {
            assertTrue(
                droppedSpans.none {
                    droppedText.substring(it.start, it.end) == word
                }
            )
        }
        val plainText = "tilezero %tmm0\ntileloadd (%rax), %tmm0\ntilestored %tmm0, (%rax)\ntdpbssd %tmm0, %tmm1, %tmm2\nvpdpbusd %xmm0, %xmm1, %xmm2\nrdrand %rax\nclac"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf(
            "tilezero", "tileloadd", "tilestored", "tdpbssd",
            "vpdpbusd", "rdrand", "clac",
            "tmm0", "tmm1", "tmm2", "xmm0", "xmm1", "xmm2",
            "rax",
        )) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun tmmSample() {
        // One small AMX sample, in the shape of
        // test-highlight-tmm.s: tileloadd /
        // tileloaddt1 / tilestored / tilezero /
        // tdpbssd / tdpbf16ps, a label,
        // registers, a string, a comment and a
        // directive — none of them dyes the
        // wrong thing. tmm0 / tmm1 / tmm2 /
        // tmm3 / rax are the only registers in
        // this text, so only they are asserted.
        // tmm8 is not a register
        // (probe-tmm.py) and stays plain.
        val text = "tmm_demo:\n" +
            "    tileloadd (%rax), %tmm0\n" +
            "    tileloaddt1 (%rax), %tmm0\n" +
            "    tilestored %tmm0, (%rax)\n" +
            "    tilezero %tmm0\n" +
            "    tdpbssd %tmm0, %tmm1, %tmm2\n" +
            "    tdpbf16ps %tmm0, %tmm1, %tmm3\n" +
            "    tilezero %tmm8\n" +
            "    ret\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        for (word in listOf(
            "tmm_demo", "tileloadd", "tileloaddt1",
            "tilestored", "tilezero", "tdpbssd",
            "tdpbf16ps", "ret",
            "tmm0", "tmm1", "tmm2", "tmm3", "rax",
        )) {
            assertTrue(dyed(word))
        }
        assertTrue(!dyed("tmm8"))
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
        assertTrue(!dyed("hi"))
    }

    @Test
    fun tmmCaseInsensitive() {
        // The register check runs on the
        // lowercased word (probe-tmm.py
        // boundary): TMM0–TMM7 and Tmm3 dye
        // just like their lowercase
        // spellings, and the AMX mnemonics
        // dye uppercase too.
        val text = "TILEZERO %TMM0\nTILELOADD (%RAX), %TMM1\nTILESTORED %TMM2, (%RAX)\nTDPBSSD %TMM3, %TMM4, %TMM5\nTDPBF16PS %TMM6, %TMM7, %TMM0\nTileZero %Tmm3"
        val spans = highlightAssembly(text)
        for (word in listOf(
            "TILEZERO", "TILELOADD", "TILESTORED", "TDPBSSD",
            "TDPBF16PS", "TileZero",
            "TMM0", "TMM1", "TMM2", "TMM3", "TMM4", "TMM5",
            "TMM6", "TMM7", "Tmm3",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }
    @Test
    fun leadZeroNotDyed() {
        // Every leading-zero spelling the probe
        // verified (probe-leadzero.py,
        // verified-table-leadzero.txt): none of
        // them assembles, so none of them dyes.
        // The list is the probe output, never
        // hand-typed — 30 of these dyed before
        // v0.1.170 (r00d and tmm00 were already
        // plain: r00d because toIntOrNull
        // rejects "00d", tmm00 because v0.1.169
        // guarded the tmm branch; both now go
        // through the one shared guard).
        // The mnemonics on these lines (mov /
        // add / ptrue / tilezero / ldr / str /
        // fadd / vmovaps / luti2 / zero) are
        // already in the table and still dye.
        val droppedText = "    mov x00, x0\n" +
            "    mov x01, x0\n" +
            "    mov x000, x0\n" +
            "    mov X00, X0\n" +
            "    mov w00, w0\n" +
            "    mov w01, w0\n" +
            "    mov v00.16b, v0.16b\n" +
            "    ldr q00, [x0]\n" +
            "    ldr d00, [x0]\n" +
            "    ldr s00, [x0]\n" +
            "    ldr h00, [x0]\n" +
            "    str b00, [x0]\n" +
            "    add z00.b, p0/m, z0.b, z1.b\n" +
            "    add z01.b, p0/m, z0.b, z1.b\n" +
            "    ptrue p00.b\n" +
            "    ptrue p01.b\n" +
            "    movaps %xmm00, %xmm0\n" +
            "    vmovaps %ymm00, %ymm0\n" +
            "    vmovaps %zmm00, %zmm0\n" +
            "    mov r00, r0\n" +
            "    mov %r00d, %eax\n" +
            "    mov %r01, %rax\n" +
            "    zero {za00.s}\n" +
            "    mov za00h.q[w12, 0], p0/m, z0.q\n" +
            "    luti2 z0.b, zt00, z1[0]\n" +
            "    tilezero %tmm00\n" +
            "    fadd.d f00, f0, f1\n" +
            "    add a00, a0, a1\n" +
            "    add t00, t0, t1\n" +
            "    fadd.d ft00, ft0, ft1\n" +
            "    fadd.d fa00, fa0, fa1\n" +
            "    fadd.d fs00, fs0, fs1\n"
        val droppedSpans = highlightAssembly(droppedText)
        for (word in listOf(
            "x00", "x01", "x000", "X00", "w00", "w01", "v00", "q00",
            "d00", "s00", "h00", "b00", "z00", "z01", "p00", "p01",
            "xmm00", "ymm00", "zmm00", "r00", "r00d", "r01", "za00", "za00h",
            "zt00", "tmm00", "f00", "a00", "t00", "ft00", "fa00", "fs00",
        )) {
            assertTrue(
                droppedSpans.none {
                    droppedText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun leadZeroLegalDye() {
        // The bare 0 spellings the probe verified
        // (probe-leadzero.py): every one of them
        // assembles, so every one still dyes after
        // the guard — the guard only rejects a
        // digit tail longer than one that starts
        // with 0. r8d / za0h / za0v are the
        // suffixed forms (r8d from this probe,
        // za0h from this probe, za0v from
        // probe-za.py v0.1.164): the guard strips
        // the suffix first, so they still dye.
        val words = listOf(
            "X0", "a0", "b0", "d0", "f0", "fa0", "fs0", "ft0",
            "h0", "p0", "q0", "r0", "r8", "r8d", "s0", "t0",
            "tmm0", "v0", "w0", "x0", "xmm0", "ymm0", "z0", "za0",
            "za0h", "zmm0", "zt0", "za0v",
        )
        assertEquals(28, words.size)
        val text = words.joinToString("\n") { "    mov $it, x0" }
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun leadZeroSample() {
        // One small mixed sample: leading-zero
        // lines stay plain, legal lines dye, and
        // a label, registers, a string, a comment
        // and a directive do not dye the wrong
        // thing. x0 / x1 / z0 / z1 / p0 / tmm0 /
        // r8d / q0 / eax are the only registers
        // that dye in this text, so only they
        // are asserted as dyed; x00 / z00 /
        // p00 / tmm00 / r00d / q00 are the only
        // leading-zero spellings in this text,
        // so only they are asserted as plain.
        val text = "leadzero_demo:\n" +
            "    mov x00, x0\n" +
            "    mov x0, x1\n" +
            "    add z00.b, p0/m, z0.b, z1.b\n" +
            "    add z0.b, p0/m, z0.b, z1.b\n" +
            "    ptrue p00.b\n" +
            "    ptrue p0.b\n" +
            "    tilezero %tmm00\n" +
            "    tilezero %tmm0\n" +
            "    mov %r00d, %eax\n" +
            "    mov %r8d, %eax\n" +
            "    ldr q00, [x0]\n" +
            "    ldr q0, [x0]\n" +
            "    ret\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        for (word in listOf(
            "leadzero_demo", "mov", "add", "ptrue",
            "tilezero", "ldr", "ret",
            "x0", "x1", "z0", "z1", "p0", "tmm0",
            "r8d", "q0", "eax",
        )) {
            assertTrue(dyed(word))
        }
        for (word in listOf(
            "x00", "z00", "p00", "tmm00", "r00d", "q00",
        )) {
            assertTrue(!dyed(word))
        }
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
        assertTrue(!dyed("hi"))
    }

    @Test
    fun leadZeroCaseInsensitive() {
        // The register check runs on the
        // lowercased word (probe-leadzero.py
        // boundary): X00 / W00 / Z00 / P00 /
        // TMM00 do not dye, just like their
        // lowercase spellings, while X0 / W0 /
        // Z0 / P0 / TMM0 still dye and the
        // mnemonics dye uppercase too.
        val text = "MOV X00, X0\nMOV W00, W0\nADD Z00.B, P0/M, Z0.B, Z1.B\nPTRUE P00.B\nPTRUE P0.B\nTILEZERO %TMM00\nTILEZERO %TMM0"
        val spans = highlightAssembly(text)
        for (word in listOf(
            "MOV", "ADD", "PTRUE", "TILEZERO",
            "X0", "W0", "Z0", "Z1", "P0", "TMM0",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        for (word in listOf("X00", "W00", "Z00", "P00", "TMM00")) {
            assertTrue(
                spans.none {
                    text.substring(it.start, it.end) == word
                }
            )
        }
    }
    @Test
    fun zaZtSuffixNotDyed() {
        // Every invalid dot suffix the probe
        // verified (probe-zazt-suffix.py,
        // verified-table-zazt-suffix.txt): 148
        // spellings that do not assemble, so
        // none of them dyes since v0.1.171 —
        // before that the base half dyed (the
        // v0.1.164 known limitation). The list
        // is the probe output, never hand-typed.
        // The 14 bases below are the only bases
        // in this text, so asserting each of
        // them plain covers every line; the
        // mnemonics (zero / ld1w / luti2) and
        // the other registers (p0 / x0 / w12 /
        // z0 / z1) on these lines still dye.
        val droppedText = "    zero {za0.a}\n" +
            "    zero {za0.c}\n" +
            "    zero {za0.e}\n" +
            "    zero {za0.f}\n" +
            "    zero {za0.g}\n" +
            "    zero {za0.i}\n" +
            "    zero {za0.j}\n" +
            "    zero {za0.k}\n" +
            "    zero {za0.l}\n" +
            "    zero {za0.m}\n" +
            "    zero {za0.n}\n" +
            "    zero {za0.o}\n" +
            "    zero {za0.p}\n" +
            "    zero {za0.q}\n" +
            "    zero {za0.r}\n" +
            "    zero {za0.t}\n" +
            "    zero {za0.u}\n" +
            "    zero {za0.v}\n" +
            "    zero {za0.w}\n" +
            "    zero {za0.x}\n" +
            "    zero {za0.y}\n" +
            "    zero {za0.z}\n" +
            "    zero {za0.2}\n" +
            "    zero {za0.16b}\n" +
            "    zero {za0.s2}\n" +
            "    zero {za0.ss}\n" +
            "    ld1w {za0h.a[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.c[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.e[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.f[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.g[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.i[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.j[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.k[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.l[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.m[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.n[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.o[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.p[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.r[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.t[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.u[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.v[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.w[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.x[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.y[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.z[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.2[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.16b[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.s2[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0h.ss[w12, 0]}, p0/z, [x0]\n" +
            "    luti2 z0.b, zt0.a, z1[0]\n" +
            "    luti2 z0.b, zt0.b, z1[0]\n" +
            "    luti2 z0.b, zt0.c, z1[0]\n" +
            "    luti2 z0.b, zt0.d, z1[0]\n" +
            "    luti2 z0.b, zt0.e, z1[0]\n" +
            "    luti2 z0.b, zt0.f, z1[0]\n" +
            "    luti2 z0.b, zt0.g, z1[0]\n" +
            "    luti2 z0.b, zt0.h, z1[0]\n" +
            "    luti2 z0.b, zt0.i, z1[0]\n" +
            "    luti2 z0.b, zt0.j, z1[0]\n" +
            "    luti2 z0.b, zt0.k, z1[0]\n" +
            "    luti2 z0.b, zt0.l, z1[0]\n" +
            "    luti2 z0.b, zt0.m, z1[0]\n" +
            "    luti2 z0.b, zt0.n, z1[0]\n" +
            "    luti2 z0.b, zt0.o, z1[0]\n" +
            "    luti2 z0.b, zt0.p, z1[0]\n" +
            "    luti2 z0.b, zt0.q, z1[0]\n" +
            "    luti2 z0.b, zt0.r, z1[0]\n" +
            "    luti2 z0.b, zt0.s, z1[0]\n" +
            "    luti2 z0.b, zt0.t, z1[0]\n" +
            "    luti2 z0.b, zt0.u, z1[0]\n" +
            "    luti2 z0.b, zt0.v, z1[0]\n" +
            "    luti2 z0.b, zt0.w, z1[0]\n" +
            "    luti2 z0.b, zt0.x, z1[0]\n" +
            "    luti2 z0.b, zt0.y, z1[0]\n" +
            "    luti2 z0.b, zt0.z, z1[0]\n" +
            "    luti2 z0.b, zt0.2, z1[0]\n" +
            "    luti2 z0.b, zt0.16b, z1[0]\n" +
            "    luti2 z0.b, zt0.s2, z1[0]\n" +
            "    luti2 z0.b, zt0.ss, z1[0]\n" +
            "    zero {za.a}\n" +
            "    zero {za.b}\n" +
            "    zero {za.c}\n" +
            "    zero {za.e}\n" +
            "    zero {za.f}\n" +
            "    zero {za.g}\n" +
            "    zero {za.i}\n" +
            "    zero {za.j}\n" +
            "    zero {za.k}\n" +
            "    zero {za.l}\n" +
            "    zero {za.m}\n" +
            "    zero {za.n}\n" +
            "    zero {za.o}\n" +
            "    zero {za.p}\n" +
            "    zero {za.q}\n" +
            "    zero {za.r}\n" +
            "    zero {za.t}\n" +
            "    zero {za.u}\n" +
            "    zero {za.v}\n" +
            "    zero {za.w}\n" +
            "    zero {za.x}\n" +
            "    zero {za.y}\n" +
            "    zero {za.z}\n" +
            "    zero {za.2}\n" +
            "    zero {za.16b}\n" +
            "    zero {za.s2}\n" +
            "    zero {za.ss}\n" +
            "    zero {za1.b}\n" +
            "    zero {za1.q}\n" +
            "    zero {za1.w}\n" +
            "    zero {za1.x}\n" +
            "    zero {za2.b}\n" +
            "    zero {za2.h}\n" +
            "    zero {za2.q}\n" +
            "    zero {za2.w}\n" +
            "    zero {za2.x}\n" +
            "    zero {za3.b}\n" +
            "    zero {za3.h}\n" +
            "    zero {za3.q}\n" +
            "    zero {za3.w}\n" +
            "    zero {za3.x}\n" +
            "    ld1w {za0v.w[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za0v.x[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za1h.b[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za1h.w[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za1h.x[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za1v.b[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za1v.w[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za1v.x[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za2h.b[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za2h.h[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za2h.w[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za2h.x[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za2v.b[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za2v.h[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za2v.w[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za2v.x[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za3h.b[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za3h.h[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za3h.w[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za3h.x[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za3v.b[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za3v.h[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za3v.w[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za3v.x[w12, 0]}, p0/z, [x0]\n" +
            "    zero {za0.Q}\n" +
            "    luti2 z0.b, zt0.S, z1[0]\n"
        assertEquals(148, droppedText.count { it == '\n' })
        val droppedSpans = highlightAssembly(droppedText)
        for (word in listOf(
            "za", "za0", "za0h", "za0v", "za1", "za1h", "za1v",
            "za2", "za2h", "za2v", "za3", "za3h", "za3v", "zt0",
        )) {
            assertTrue(
                droppedSpans.none {
                    droppedText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun zaZtSuffixLegalDye() {
        // The 44 lowercase dot suffixes the
        // probe verified as real element
        // shapes (probe-zazt-suffix.py): every
        // one of them assembles, so every base
        // still dyes after the v0.1.171 gate —
        // the gate only rejects suffixes that
        // are not in the per-base legal set.
        // The pairs are the probe output, never
        // hand-typed. The 6 controls are the
        // no-suffix forms (za0 / za0h / za0v /
        // zt0 / za bare) plus the real
        // multi-vector line fvdot za.s, which
        // is how the bare za suffix is used.
        val cases = listOf(
            "    zero {za0.b}" to "za0",
            "    zero {za0.d}" to "za0",
            "    zero {za0.h}" to "za0",
            "    zero {za0.s}" to "za0",
            "    ld1w {za0h.b[w12, 0]}, p0/z, [x0]" to "za0h",
            "    ld1w {za0h.d[w12, 0]}, p0/z, [x0]" to "za0h",
            "    ld1w {za0h.h[w12, 0]}, p0/z, [x0]" to "za0h",
            "    ld1w {za0h.q[w12, 0]}, p0/z, [x0]" to "za0h",
            "    ld1w {za0h.s[w12, 0]}, p0/z, [x0]" to "za0h",
            "    zero {za.d}" to "za",
            "    zero {za.h}" to "za",
            "    zero {za.s}" to "za",
            "    zero {za1.d}" to "za1",
            "    zero {za1.h}" to "za1",
            "    zero {za1.s}" to "za1",
            "    zero {za2.d}" to "za2",
            "    zero {za2.s}" to "za2",
            "    zero {za3.d}" to "za3",
            "    zero {za3.s}" to "za3",
            "    ld1w {za0v.b[w12, 0]}, p0/z, [x0]" to "za0v",
            "    ld1w {za0v.d[w12, 0]}, p0/z, [x0]" to "za0v",
            "    ld1w {za0v.h[w12, 0]}, p0/z, [x0]" to "za0v",
            "    ld1w {za0v.q[w12, 0]}, p0/z, [x0]" to "za0v",
            "    ld1w {za0v.s[w12, 0]}, p0/z, [x0]" to "za0v",
            "    ld1w {za1h.d[w12, 0]}, p0/z, [x0]" to "za1h",
            "    ld1w {za1h.h[w12, 0]}, p0/z, [x0]" to "za1h",
            "    ld1w {za1h.q[w12, 0]}, p0/z, [x0]" to "za1h",
            "    ld1w {za1h.s[w12, 0]}, p0/z, [x0]" to "za1h",
            "    ld1w {za1v.d[w12, 0]}, p0/z, [x0]" to "za1v",
            "    ld1w {za1v.h[w12, 0]}, p0/z, [x0]" to "za1v",
            "    ld1w {za1v.q[w12, 0]}, p0/z, [x0]" to "za1v",
            "    ld1w {za1v.s[w12, 0]}, p0/z, [x0]" to "za1v",
            "    ld1w {za2h.d[w12, 0]}, p0/z, [x0]" to "za2h",
            "    ld1w {za2h.q[w12, 0]}, p0/z, [x0]" to "za2h",
            "    ld1w {za2h.s[w12, 0]}, p0/z, [x0]" to "za2h",
            "    ld1w {za2v.d[w12, 0]}, p0/z, [x0]" to "za2v",
            "    ld1w {za2v.q[w12, 0]}, p0/z, [x0]" to "za2v",
            "    ld1w {za2v.s[w12, 0]}, p0/z, [x0]" to "za2v",
            "    ld1w {za3h.d[w12, 0]}, p0/z, [x0]" to "za3h",
            "    ld1w {za3h.q[w12, 0]}, p0/z, [x0]" to "za3h",
            "    ld1w {za3h.s[w12, 0]}, p0/z, [x0]" to "za3h",
            "    ld1w {za3v.d[w12, 0]}, p0/z, [x0]" to "za3v",
            "    ld1w {za3v.q[w12, 0]}, p0/z, [x0]" to "za3v",
            "    ld1w {za3v.s[w12, 0]}, p0/z, [x0]" to "za3v",
        )
        assertEquals(44, cases.size)
        val controls = listOf(
            "    zero {za0}" to "za0",
            "    zero {za0h}" to "za0h",
            "    zero {za0v}" to "za0v",
            "    luti2 z0.b, zt0, z1[0]" to "zt0",
            "    zero {za}" to "za",
            "    fvdot za.s[w8, 0, vgx2], { z0.h, z1.h }, z0.h[0]" to "za",
        )
        assertEquals(6, controls.size)
        for ((line, word) in cases + controls) {
            val spans = highlightAssembly(line)
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        line.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun zaZtSuffixSample() {
        // One small mixed sample: invalid-suffix
        // lines stay plain, legal lines dye, and
        // a label, registers, a string, a comment
        // and a directive do not dye the wrong
        // thing. Invalid and legal spellings
        // share the same bases (za0.q is plain,
        // za0.s dyes), so the invalid half is
        // asserted line by line, not with a
        // global word list — a global "za0 does
        // not dye" would be wrong, it dyes on
        // the za0.s line. za0 / za1 / za2h /
        // za0h / za / zt0 / z0 / z1 / p0 / w8 /
        // w12 / x0 are the only registers that
        // dye in this text, so only they are
        // asserted as dyed. vgx2 is not a
        // register and never dyes.
        val text = "zazt_demo:\n" +
            "    zero {za0.q}\n" +
            "    zero {za0.s}\n" +
            "    luti2 z0.b, zt0.s, z1[0]\n" +
            "    luti2 z0.b, zt0, z1[0]\n" +
            "    zero {za1.b}\n" +
            "    zero {za1.s}\n" +
            "    ld1h {za2h.h[w12, 0]}, p0/z, [x0]\n" +
            "    ld1w {za2h.s[w12, 0]}, p0/z, [x0]\n" +
            "    fvdot za.s[w8, 0, vgx2], { z0.h, z1.h }, z0.h[0]\n" +
            "    fvdot za.q[w8, 0, vgx2], { z0.h, z1.h }, z0.h[0]\n" +
            "    mov za0h.q[w12, 0], p0/m, z0.q\n" +
            "    zero {za}\n" +
            "    ret\n" +
            "    .asciz \"hi\" // done\n"
        val spans = highlightAssembly(text)
        fun dyed(word: String, kind: PythonSpanKind = PythonSpanKind.Keyword): Boolean =
            spans.any {
                it.kind == kind && text.substring(it.start, it.end) == word
            }
        for (word in listOf(
            "zazt_demo", "zero", "luti2", "ld1h", "ld1w",
            "fvdot", "mov", "ret",
            "za0", "za1", "za2h", "za0h", "za", "zt0",
            "z0", "z1", "p0", "w8", "w12", "x0",
        )) {
            assertTrue(dyed(word))
        }
        fun linePlain(line: String, word: String) {
            assertTrue(
                highlightAssembly(line).none {
                    line.substring(it.start, it.end) == word
                }
            )
        }
        linePlain("    zero {za0.q}", "za0")
        linePlain("    luti2 z0.b, zt0.s, z1[0]", "zt0")
        linePlain("    zero {za1.b}", "za1")
        linePlain("    ld1h {za2h.h[w12, 0]}, p0/z, [x0]", "za2h")
        linePlain("    fvdot za.q[w8, 0, vgx2], { z0.h, z1.h }, z0.h[0]", "za")
        // za0.q: at the start of a line is not
        // a label (the colon follows the suffix,
        // not the word), and the whole string
        // stays plain. A dot with nothing after
        // it (za0.) is not a suffix, so the base
        // still dyes.
        linePlain("za0.q:", "za0")
        assertTrue(
            highlightAssembly("    zero {za0.}").any {
                it.kind == PythonSpanKind.Keyword &&
                    "    zero {za0.}".substring(it.start, it.end) == "za0"
            }
        )
        assertTrue(!dyed("vgx2"))
        assertTrue(dyed("\"hi\"", PythonSpanKind.String))
        assertTrue(dyed("// done", PythonSpanKind.Comment))
        assertTrue(!dyed(".asciz"))
        assertTrue(!dyed("hi"))
    }

    @Test
    fun zaZtSuffixCaseInsensitive() {
        // The suffix check runs on the
        // lowercased word and suffix
        // (probe-zazt-suffix.py boundary):
        // ZA0.Q / ZT0.S / ZA1.B / ZA.Q stay
        // plain, just like their lowercase
        // spellings, while ZA0.S / ZA0H.Q /
        // ZA.S still dye and the mnemonics dye
        // uppercase too. The invalid half is
        // asserted line by line, for the same
        // shared-base reason as
        // zaZtSuffixSample.
        val text = "ZERO {ZA0.Q}\nZERO {ZA0.S}\nLUTI2 Z0.B, ZT0.S, Z1[0]\nLUTI2 Z0.B, ZT0, Z1[0]\nZERO {ZA1.B}\nZERO {ZA1.S}\nFVDOT ZA.Q[W8, 0, VGX2], { Z0.H, Z1.H }, Z0.H[0]\nFVDOT ZA.S[W8, 0, VGX2], { Z0.H, Z1.H }, Z0.H[0]\nMOV ZA0H.Q[W12, 0], P0/M, Z0.Q"
        val spans = highlightAssembly(text)
        for (word in listOf(
            "ZERO", "LUTI2", "FVDOT", "MOV",
            "ZA0", "ZT0", "ZA1", "ZA", "ZA0H",
            "Z0", "Z1", "P0", "W8", "W12",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        fun linePlain(line: String, word: String) {
            assertTrue(
                highlightAssembly(line).none {
                    line.substring(it.start, it.end) == word
                }
            )
        }
        linePlain("ZERO {ZA0.Q}", "ZA0")
        linePlain("LUTI2 Z0.B, ZT0.S, Z1[0]", "ZT0")
        linePlain("ZERO {ZA1.B}", "ZA1")
        linePlain("FVDOT ZA.Q[W8, 0, VGX2], { Z0.H, Z1.H }, Z0.H[0]", "ZA")
        assertTrue(
            spans.none {
                text.substring(it.start, it.end) == "VGX2"
            }
        )
    }
    @Test
    fun assemblyResolve() {
        // .s / .asm auto-detect (case-insensitive), .txt stays plain.
        assertEquals(
            SyntaxLanguage.ASSEMBLY,
            resolveSyntaxLanguage("foo.s", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.ASSEMBLY,
            resolveSyntaxLanguage("foo.asm", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.ASSEMBLY,
            resolveSyntaxLanguage("foo.S", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.ASSEMBLY,
            resolveSyntaxLanguage("foo.ASM", SyntaxLanguage.AUTO)
        )
        assertEquals(
            SyntaxLanguage.PLAIN,
            resolveSyntaxLanguage("foo.txt", SyntaxLanguage.AUTO)
        )
        // A manual choice wins over the extension.
        assertEquals(
            SyntaxLanguage.ASSEMBLY,
            resolveSyntaxLanguage("foo.txt", SyntaxLanguage.ASSEMBLY)
        )
        // The seam: ASSEMBLY colors, PLAIN does not.
        val text = "mov x0, x1"
        assertTrue(
            spansForLanguage(text, SyntaxLanguage.ASSEMBLY).any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "mov"
            }
        )
        assertTrue(
            spansForLanguage(text, SyntaxLanguage.ASSEMBLY).any {
                it.kind == PythonSpanKind.Keyword &&
                    text.substring(it.start, it.end) == "x0"
            }
        )
        assertTrue(
            spansForLanguage(text, SyntaxLanguage.PLAIN).isEmpty()
        )
    }

    @Test
    fun riscvMnemonicsAllDye() {
        // Every RISC-V word in the probe output
        // (probe-riscv.py verified-table.txt, 336 words:
        // 114 plain + 222 dotted): each on its own line
        // dyes Keyword. The list is generated from the
        // probe output, never hand-typed, so the count
        // below catches any drift between the table and
        // this test. The 19 words that overlap the
        // v0.1.148 table (add, beq, ret and friends) are
        // in here too — they must keep dyeing.
        val words = listOf(
            "add", "addi", "addiw", "addw", "amoadd.d", "amoadd.w", "amoand.d", "amoand.w",
            "amomax.d", "amomax.w", "amomaxu.d", "amomaxu.w", "amomin.d", "amomin.w", "amominu.d", "amominu.w",
            "amoor.d", "amoor.w", "amoswap.d", "amoswap.w", "amoxor.d", "amoxor.w", "and", "andi",
            "auipc", "beq", "beqz", "bge", "bgeu", "bgez", "bgt", "bgtu",
            "bgtz", "ble", "bleu", "blez", "blt", "bltu", "bltz", "bne",
            "bnez", "c.add", "c.addi", "c.addi16sp", "c.addi4spn", "c.addiw", "c.addw", "c.and",
            "c.andi", "c.beqz", "c.bnez", "c.ebreak", "c.fld", "c.fldsp", "c.fsd", "c.fsdsp",
            "c.j", "c.jalr", "c.jr", "c.ld", "c.ldsp", "c.li", "c.lui", "c.lw",
            "c.lwsp", "c.mv", "c.nop", "c.or", "c.sd", "c.sdsp", "c.slli", "c.srai",
            "c.srli", "c.sub", "c.subw", "c.sw", "c.swsp", "c.xor", "call", "csrc",
            "csrci", "csrr", "csrrc", "csrrci", "csrrs", "csrrsi", "csrrw", "csrrwi",
            "csrs", "csrsi", "csrw", "csrwi", "div", "divu", "divuw", "divw",
            "ebreak", "ecall", "fadd.d", "fadd.s", "fclass.d", "fclass.s", "fcvt.d.l", "fcvt.d.lu",
            "fcvt.d.s", "fcvt.d.w", "fcvt.d.wu", "fcvt.l.d", "fcvt.l.s", "fcvt.lu.d", "fcvt.lu.s", "fcvt.s.d",
            "fcvt.s.l", "fcvt.s.lu", "fcvt.s.w", "fcvt.s.wu", "fcvt.w.d", "fcvt.w.s", "fcvt.wu.d", "fcvt.wu.s",
            "fdiv.d", "fdiv.s", "fence", "fence.i", "fence.tso", "feq.d", "feq.s", "fld",
            "fle.d", "fle.s", "flt.d", "flt.s", "flw", "fmadd.d", "fmadd.s", "fmax.d",
            "fmax.s", "fmin.d", "fmin.s", "fmsub.d", "fmsub.s", "fmul.d", "fmul.s", "fmv.d.x",
            "fmv.w.x", "fmv.x.d", "fmv.x.w", "fnmadd.d", "fnmadd.s", "fnmsub.d", "fnmsub.s", "fsd",
            "fsgnj.d", "fsgnj.s", "fsgnjn.d", "fsgnjn.s", "fsgnjx.d", "fsgnjx.s", "fsqrt.d", "fsqrt.s",
            "fsub.d", "fsub.s", "fsw", "j", "jal", "jalr", "jr", "la",
            "lb", "lbu", "ld", "lh", "lhu", "li", "lr.d", "lr.w",
            "lui", "lw", "lwu", "mul", "mulh", "mulhsu", "mulhu", "mulw",
            "mv", "neg", "nop", "not", "or", "ori", "rdcycle", "rdinstret",
            "rdtime", "rem", "remu", "remuw", "remw", "ret", "sb", "sc.d",
            "sc.w", "sd", "seqz", "sext.w", "sfence.vma", "sgtz", "sh", "sll",
            "slli", "slliw", "sllw", "slt", "slti", "sltiu", "sltu", "sltz",
            "snez", "sra", "srai", "sraiw", "sraw", "srl", "srli", "srliw",
            "srlw", "sub", "subw", "sw", "tail", "vadd.vi", "vadd.vv", "vadd.vx",
            "vand.vi", "vand.vv", "vand.vx", "vcompress.vm", "vdiv.vv", "vdiv.vx", "vfadd.vf", "vfadd.vv",
            "vfdiv.vf", "vfdiv.vv", "vfirst.m", "vfmax.vv", "vfmin.vv", "vfmul.vf", "vfmul.vv", "vfmv.f.s",
            "vfmv.s.f", "vfmv.v.f", "vfsqrt.v", "vfsub.vf", "vfsub.vv", "vid.v", "viota.m", "vle16.v",
            "vle32.v", "vle64.v", "vle8.v", "vlm.v", "vmand.mm", "vmax.vv", "vmax.vx", "vmerge.vim",
            "vmerge.vvm", "vmerge.vxm", "vmin.vv", "vmin.vx", "vmor.mm", "vmsbf.m", "vmseq.vi", "vmseq.vv",
            "vmseq.vx", "vmsgt.vx", "vmsif.m", "vmsle.vv", "vmsle.vx", "vmslt.vv", "vmslt.vx", "vmsne.vi",
            "vmsne.vv", "vmsne.vx", "vmsof.m", "vmul.vv", "vmul.vx", "vmulh.vv", "vmulhu.vv", "vmv.s.x",
            "vmv.v.i", "vmv.v.v", "vmv.v.x", "vmv.x.s", "vmxor.mm", "vor.vi", "vor.vv", "vor.vx",
            "vpopc.m", "vredand.vs", "vredmax.vs", "vredmin.vs", "vredsum.vs", "vrem.vv", "vrem.vx", "vrgather.vi",
            "vrgather.vv", "vrgather.vx", "vse16.v", "vse32.v", "vse64.v", "vse8.v", "vsetivli", "vsetvl",
            "vsetvli", "vsext.vf2", "vsext.vf4", "vslide1down.vx", "vslide1up.vx", "vslidedown.vx", "vslideup.vx", "vsm.v",
            "vsub.vv", "vsub.vx", "vwadd.vv", "vwaddu.vv", "vwmul.vv", "vwsub.vv", "vwsubu.vv", "vxor.vi",
            "vxor.vv", "vxor.vx", "vzext.vf2", "vzext.vf4", "wfi", "xor", "xori", "zext.w",
        )
        assertEquals(336, words.size)
        val text = words.joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvMnemonicsNotDyed() {
        // The six probe dropouts stay plain: the five
        // RV32C-only compressed words (RV64C does not
        // have c.flw / c.fsw / c.jal) and pause, a
        // Zihintpause word that is not in G. (pause is
        // NOT in this list — the x86 pause in the
        // v0.1.148 table already dyes it.)
        val plainWords = listOf(
            "c.flw", "c.flwsp", "c.fsw", "c.fswsp", "c.jal"
        )
        val text = plainWords.joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in plainWords) {
            assertTrue(
                spans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvRegistersAllDye() {
        // RISC-V registers (probe-riscv.py register
        // probes): the integer / float / ABI names and
        // the named registers. x31 dyes since v0.1.149
        // (RISC-V t6); s0–s11 and v0–v31 were already
        // covered by the AArch64 s / v ranges.
        val dyeWords = listOf(
            "x0", "x31", "f0", "f31",
            "a0", "a7", "t0", "t6", "s0", "s11",
            "ft0", "ft11", "fa0", "fa7", "fs0", "fs11",
            "sp", "gp", "tp", "ra", "fp", "zero",
            "v0", "v31"
        )
        val text = dyeWords.joinToString(" ")
        val spans = highlightAssembly(text)
        for (word in dyeWords) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvRegistersBoundaries() {
        // Out-of-range RISC-V names stay plain
        // (probe-riscv.py range probes: they do not
        // assemble at all). s12 is NOT in this list:
        // it dyes anyway, because the AArch64 s range
        // is s0–s31 and the shared scanner cannot tell
        // the arch apart — the same known limitation
        // as x31, which dyes since v0.1.149.
        val plainWords = listOf(
            "x32", "f32", "a8", "t7",
            "ft12", "fa8", "fs12", "v32"
        )
        val text = plainWords.joinToString(" ")
        assertTrue(
            highlightAssembly(text)
                .none { it.kind == PythonSpanKind.Keyword }
        )
    }

    @Test
    fun riscvDottedMnemonics() {
        // A dotted RISC-V mnemonic dyes as one span,
        // dot included — fence.i is not just fence,
        // c.addi is not just c. Without the dotted
        // check c.addi would dye nothing at all (c is
        // not a mnemonic and .addi looks like a
        // directive). One example per dotted group.
        val dottedWords = listOf(
            "fence.i", "fence.tso", "sext.w", "sfence.vma", "zext.w",
            "lr.w", "sc.w", "amoadd.w", "amomaxu.d",
            "fadd.s", "fclass.s", "fcvt.w.s", "fmv.x.w",
            "fadd.d", "fcvt.d.s", "fmv.d.x",
            "c.addi", "c.mv", "c.add", "c.lw", "c.beqz", "c.j", "c.fld",
            "vadd.vv", "vadd.vx", "vadd.vi", "vle32.v", "vse8.v",
            "vlm.v", "vmerge.vvm", "vcompress.vm", "vmv.v.v"
        )
        for (word in dottedWords) {
            val text = "$word a0, a1"
            assertTrue(
                highlightAssembly(text).any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        // A dotted form that is not in the table does not
        // dye as a whole: c.addix is nothing, and
        // fence.i2 dyes only the fence half (fence is a
        // plain mnemonic on its own).
        assertTrue(highlightAssembly("c.addix a0, a1").none {
            it.kind == PythonSpanKind.Keyword &&
                "c.addix a0, a1".substring(it.start, it.end) == "c.addix"
        })
        val fenceText = "fence.i2"
        val fenceSpans = highlightAssembly(fenceText)
        assertTrue(
            fenceSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    fenceText.substring(it.start, it.end) == "fence"
            }
        )
        assertTrue(
            fenceSpans.none {
                it.kind == PythonSpanKind.Keyword &&
                    fenceText.substring(it.start, it.end) == "fence.i2"
            }
        )
    }

    @Test
    fun riscvSample() {
        // One small RISC-V routine, end to end: labels,
        // mnemonics, registers, a string and a comment
        // all land where they should, and the directives
        // and the immediate stay plain.
        val text = """
            .text
            .globl sum
        sum:
            add a0, a1, a2
            c.addi a0, 1
            vadd.vv v0, v1, v2
            fence.i
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf("sum", "add", "a0", "a1", "a2",
            "c.addi", "vadd.vv", "v0", "v1", "v2", "fence.i", "ret")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun riscvPlainMnemonicsStillDye() {
        // The 19 words that overlap the v0.1.148 table
        // (add, beq, ret and friends) keep dyeing — the
        // RISC-V round adds words, it does not move them.
        val text = "add and beq bge bgt ble blt bne call div mul " +
            "neg nop not or ret sub wfi xor"
        val spans = highlightAssembly(text)
        for (word in text.split(" ")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvVGapMnemonicsAllDye() {
        // Every V-gap word in the probe output
        // (probe-riscv150.py verified-table.txt, 125
        // words, all dotted): each on its own line
        // dyes Keyword. The list is generated from the
        // probe output, never hand-typed, so the count
        // below catches any drift between the table and
        // this test.
        val words = listOf(
            "vfmacc.vf", "vfmacc.vv", "vfmadd.vf", "vfmadd.vv", "vfmsac.vf", "vfmsac.vv", "vfmsub.vf", "vfmsub.vv",
            "vfncvt.f.f.w", "vfncvt.f.x.w", "vfncvt.f.xu.w", "vfncvt.rod.f.f.w", "vfncvt.rtz.x.f.w", "vfncvt.rtz.xu.f.w", "vfncvt.x.f.w", "vfncvt.xu.f.w",
            "vfnmacc.vf", "vfnmacc.vv", "vfnmadd.vf", "vfnmadd.vv", "vfnmsac.vf", "vfnmsac.vv", "vfnmsub.vf", "vfnmsub.vv",
            "vfredmax.vs", "vfredmin.vs", "vfredosum.vs", "vfredsum.vs", "vfredusum.vs",
            "vfwcvt.f.f.v", "vfwcvt.f.x.v", "vfwcvt.f.xu.v", "vfwcvt.rtz.x.f.v", "vfwcvt.rtz.xu.f.v", "vfwcvt.x.f.v", "vfwcvt.xu.f.v",
            "vl1re16.v", "vl1re32.v", "vl1re64.v", "vl1re8.v", "vle16ff.v", "vle32ff.v", "vle64ff.v", "vle8ff.v",
            "vloxei16.v", "vloxei32.v", "vloxei64.v", "vloxei8.v", "vluxei16.v", "vluxei32.v", "vluxei64.v", "vluxei8.v",
            "vlse16.v", "vlse32.v", "vlse64.v", "vlse8.v",
            "vlseg2e16.v", "vlseg2e32.v", "vlseg2e64.v", "vlseg2e8.v", "vlseg3e16.v", "vlseg3e32.v", "vlseg3e64.v", "vlseg3e8.v",
            "vlseg4e16.v", "vlseg4e32.v", "vlseg4e64.v", "vlseg4e8.v", "vlseg5e16.v", "vlseg5e32.v", "vlseg5e64.v", "vlseg5e8.v",
            "vlseg6e16.v", "vlseg6e32.v", "vlseg6e64.v", "vlseg6e8.v", "vlseg7e16.v", "vlseg7e32.v", "vlseg7e64.v", "vlseg7e8.v",
            "vlseg8e16.v", "vlseg8e32.v", "vlseg8e64.v", "vlseg8e8.v",
            "vs1r.v", "vsoxei16.v", "vsoxei32.v", "vsoxei64.v", "vsoxei8.v",
            "vsse16.v", "vsse32.v", "vsse64.v", "vsse8.v",
            "vsseg2e16.v", "vsseg2e32.v", "vsseg2e64.v", "vsseg2e8.v", "vsseg3e16.v", "vsseg3e32.v", "vsseg3e64.v", "vsseg3e8.v",
            "vsseg4e16.v", "vsseg4e32.v", "vsseg4e64.v", "vsseg4e8.v", "vsseg5e16.v", "vsseg5e32.v", "vsseg5e64.v", "vsseg5e8.v",
            "vsseg6e16.v", "vsseg6e32.v", "vsseg6e64.v", "vsseg6e8.v", "vsseg7e16.v", "vsseg7e32.v", "vsseg7e64.v", "vsseg7e8.v",
            "vsseg8e16.v", "vsseg8e32.v", "vsseg8e64.v", "vsseg8e8.v", "vsuxei16.v", "vsuxei32.v", "vsuxei64.v", "vsuxei8.v",
        )
        assertEquals(125, words.size)
        val text = words.joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvVGapNotDyed() {
        // Names that look like V-gap words but do not
        // assemble (probe-riscv150.py boundary probes):
        // vs1re* does not exist (the whole-register
        // store is vs1r.v), segment nf is 2..8 only,
        // there is no fault-only-first store, and the
        // widening converts only take .v while the
        // narrowing converts only take .w. None of
        // these dye — not even the half before the dot,
        // because vlseg1e32 / vse32ff / vs1re32 /
        // vfwcvt.xu.f are not plain mnemonics either
        // (unlike fence in fence.i2, which does dye).
        val plainWords = listOf(
            "vs1re8.v", "vs1re32.v", "vlseg1e32.v", "vlseg9e32.v",
            "vse32ff.v", "vfwcvt.xu.f.w", "vfncvt.xu.f.v"
        )
        val text = plainWords.joinToString("\n")
        val spans = highlightAssembly(text)
        assertTrue(
            spans.none { it.kind == PythonSpanKind.Keyword }
        )
    }

    @Test
    fun riscvVGapSegmented() {
        // Segmented loads and stores: nf 2..8, e8 / e16 /
        // e32 / e64, read and write both dye. One
        // example per nf and per width.
        val words = listOf(
            "vlseg2e8.v", "vlseg3e16.v", "vlseg4e32.v", "vlseg5e64.v",
            "vlseg6e8.v", "vlseg7e16.v", "vlseg8e32.v", "vlseg8e64.v",
            "vsseg2e8.v", "vsseg3e16.v", "vsseg4e32.v", "vsseg5e64.v",
            "vsseg6e8.v", "vsseg7e16.v", "vsseg8e32.v", "vsseg8e64.v"
        )
        for (word in words) {
            val text = "$word v0, (a0)"
            assertTrue(
                highlightAssembly(text).any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvVGapStridedIndexed() {
        // Strided loads / stores (stride in a scalar
        // register) and indexed loads / stores (index
        // in a vector register) all dye.
        val words = listOf(
            "vlse8.v", "vlse16.v", "vlse32.v", "vlse64.v",
            "vsse8.v", "vsse16.v", "vsse32.v", "vsse64.v",
            "vluxei8.v", "vluxei32.v", "vloxei16.v", "vloxei64.v",
            "vsuxei8.v", "vsuxei32.v", "vsoxei16.v", "vsoxei64.v"
        )
        for (word in words) {
            val text = "$word v0, (a0), a1"
            assertTrue(
                highlightAssembly(text).any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvVGapWholeAndFault() {
        // Fault-only-first loads (read only) and whole
        // register loads / store all dye.
        val words = listOf(
            "vle8ff.v", "vle16ff.v", "vle32ff.v", "vle64ff.v",
            "vl1re8.v", "vl1re16.v", "vl1re32.v", "vl1re64.v", "vs1r.v"
        )
        for (word in words) {
            val text = "$word v0, (a0)"
            assertTrue(
                highlightAssembly(text).any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvVGapFloat() {
        // Float multiply-add (.vv / .vf), widening and
        // narrowing converts, and float reductions all
        // dye — including the multi-dot ones
        // (vfwcvt.rtz.x.f.v, vfncvt.rod.f.f.w).
        val words = listOf(
            "vfmacc.vv", "vfmacc.vf", "vfnmacc.vv", "vfmsac.vf",
            "vfnmsac.vv", "vfmadd.vv", "vfnmadd.vf", "vfmsub.vv", "vfnmsub.vf",
            "vfwcvt.xu.f.v", "vfwcvt.x.f.v", "vfwcvt.f.xu.v", "vfwcvt.f.x.v",
            "vfwcvt.f.f.v", "vfwcvt.rtz.xu.f.v", "vfwcvt.rtz.x.f.v",
            "vfncvt.xu.f.w", "vfncvt.x.f.w", "vfncvt.f.xu.w", "vfncvt.f.x.w",
            "vfncvt.f.f.w", "vfncvt.rod.f.f.w", "vfncvt.rtz.xu.f.w", "vfncvt.rtz.x.f.w",
            "vfredsum.vs", "vfredosum.vs", "vfredmin.vs", "vfredmax.vs", "vfredusum.vs"
        )
        for (word in words) {
            val text = "$word v0, v1, v2"
            assertTrue(
                highlightAssembly(text).any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvVGapSample() {
        // One small V-gap routine, end to end: segmented /
        // strided / indexed / fault-first / whole-register
        // loads and stores, a float multiply-add, a
        // widening convert and a float reduction, plus a
        // label, registers, a string and a comment — and
        // the directives stay plain.
        val text = """
            .text
            .globl vgap_demo
        vgap_demo:
            vsetvli t0, a0, e32, m1, ta, ma
            vlseg2e32.v v0, (a0)
            vlse32.v v0, (a0), a1
            vluxei32.v v0, (a0), v1
            vle32ff.v v0, (a0)
            vl1re32.v v0, (a0)
            vs1r.v v0, (a0)
            vfmacc.vf v0, fa0, v1
            vfwcvt.xu.f.v v0, v1
            vfredsum.vs v0, v1, v2
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf("vgap_demo", "vsetvli", "t0", "a0",
            "vlseg2e32.v", "vlse32.v", "vluxei32.v", "vle32ff.v",
            "vl1re32.v", "vs1r.v", "vfmacc.vf", "fa0", "v0", "v1", "v2",
            "vfwcvt.xu.f.v", "vfredsum.vs", "ret")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun riscvZbaZbbAllDye() {
        // Every new Zba / Zbb word the probe
        // verified this round (probe-riscv173.py,
        // verified-table-zbazbb.txt): 26 words —
        // Zba shifts-and-adds (sh1add / sh2add /
        // sh3add, the .uw forms, add.uw, slli.uw)
        // and Zbb bit manipulation (clzw / cpop /
        // cpopw / ctzw / maxu / minu / rev8 /
        // rolw / rori / roriw / rorw / xnor /
        // orc.b / sext.b / sext.h / zext.h).
        // Each word on its own line, in its real
        // operand form; the count below catches
        // any drift between the probe and this test.
        val words = listOf(
        "add.uw", "clzw", "cpop", "cpopw", "ctzw", "max", "maxu", "min",
        "minu", "orc.b", "rev8", "rolw", "rori", "roriw", "rorw", "sext.b",
        "sext.h", "sh1add", "sh1add.uw", "sh2add", "sh2add.uw", "sh3add", "sh3add.uw", "slli.uw",
        "xnor", "zext.h",
        )
        assertEquals(26, words.size)
        val text = listOf(
            "add.uw a0, a1, a2",
            "clzw a0, a1",
            "cpop a0, a1",
            "cpopw a0, a1",
            "ctzw a0, a1",
            "max a0, a1, a2",
            "maxu a0, a1, a2",
            "min a0, a1, a2",
            "minu a0, a1, a2",
            "orc.b a0, a1",
            "rev8 a0, a1",
            "rolw a0, a1, a2",
            "rori a0, a1, 7",
            "roriw a0, a1, 7",
            "rorw a0, a1, a2",
            "sext.b a0, a1",
            "sext.h a0, a1",
            "sh1add a0, a1, a2",
            "sh1add.uw a0, a1, a2",
            "sh2add a0, a1, a2",
            "sh2add.uw a0, a1, a2",
            "sh3add a0, a1, a2",
            "sh3add.uw a0, a1, a2",
            "slli.uw a0, a1, 5",
            "xnor a0, a1, a2",
            "zext.h a0, a1",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZbaZbbNotDyed() {
        // Near-miss spellings that do not assemble
        // (probe-riscv173.py boundary): each plain
        // new word + x, and the dotted new words
        // with one letter changed in the stem
        // (addu.w / sh1addu.w / sh2addu.w /
        // sh3addu.w / slliu.w / sext.q / sext.i /
        // zext.q / orc.c) — the stem itself is
        // not a mnemonic either, so the whole
        // line stays plain. (A +x / extra-dot
        // form would still dye its in-table
        // prefix — add.uwx dyes add.uw, sext.b.z
        // dyes sext.b — so those forms are not
        // asserted here.) Words already in the
        // table (andn / orn / clz / ctz / rol /
        // ror, sext.w / zext.w)
        // still dye.
        val nearText = listOf(
        "clzwx", "cpopwx", "cpopx", "ctzwx", "maxux", "maxx", "minux", "minx",
        "rev8x", "rolwx", "roriwx", "rorix", "rorwx", "sh1addx", "sh2addx", "sh3addx",
        "xnorx",
        ).joinToString("\n")
        val nearSpans = highlightAssembly(nearText)
        for (word in listOf(
            "clzwx", "cpopwx", "cpopx", "ctzwx", "maxux", "maxx", "minux", "minx",
            "rev8x", "rolwx", "roriwx", "rorix", "rorwx", "sh1addx", "sh2addx", "sh3addx",
            "xnorx",
        )) {
            assertTrue(
                nearSpans.none {
                    nearText.substring(it.start, it.end) == word
                }
            )
        }
        val dottedNearText = listOf(
        "addu.w", "orc.c", "sext.i", "sext.q", "sh1addu.w", "sh2addu.w", "sh3addu.w", "slliu.w",
        "zext.q",
        ).joinToString("\n")
        val dottedNearSpans = highlightAssembly(dottedNearText)
        assertTrue(
            dottedNearSpans.none { it.kind == PythonSpanKind.Keyword }
        )
        val plainText = "andn a0, a1, a2\norn a0, a1, a2\nclz a0, a1\nctz a0, a1\nrol a0, a1, a2\nror a0, a1, a2\nsext.w a0, a1\nzext.w a0, a1"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf(
            "andn", "orn", "clz", "ctz", "rol",
            "ror", "sext.w", "zext.w",
        )) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZbaZbbSample() {
        // One small Zba / Zbb routine, end to end,
        // in the shape of test-highlight-zbazbb.s:
        // the 26 new words in their real operand
        // forms, the 6 words already in the table,
        // plus a label, registers, a string and a
        // comment — and the directives stay plain.
        // a0 / a1 / a2 are the only registers in
        // this text, so only they are asserted.
        val text = """
            .text
            .globl zbazbb_demo
        zbazbb_demo:
            add.uw a0, a1, a2
            clzw a0, a1
            cpop a0, a1
            cpopw a0, a1
            ctzw a0, a1
            max a0, a1, a2
            maxu a0, a1, a2
            min a0, a1, a2
            minu a0, a1, a2
            orc.b a0, a1
            rev8 a0, a1
            rolw a0, a1, a2
            rori a0, a1, 7
            roriw a0, a1, 7
            rorw a0, a1, a2
            sext.b a0, a1
            sext.h a0, a1
            sh1add a0, a1, a2
            sh1add.uw a0, a1, a2
            sh2add a0, a1, a2
            sh2add.uw a0, a1, a2
            sh3add a0, a1, a2
            sh3add.uw a0, a1, a2
            slli.uw a0, a1, 5
            xnor a0, a1, a2
            zext.h a0, a1
            andn a0, a1, a2
            orn a0, a1, a2
            clz a0, a1
            ctz a0, a1
            rol a0, a1, a2
            ror a0, a1, a2
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf(
            "zbazbb_demo", "add.uw", "clzw", "cpop", "cpopw", "ctzw", "max", "maxu",
            "min", "minu", "orc.b", "rev8", "rolw", "rori", "roriw", "rorw",
            "sext.b", "sext.h", "sh1add", "sh1add.uw", "sh2add", "sh2add.uw", "sh3add", "sh3add.uw",
            "slli.uw", "xnor", "zext.h", "andn", "orn", "clz", "ctz", "rol",
            "ror", "ret", "a0", "a1", "a2",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun riscvZbaZbbCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-riscv173.py
        // boundary, 32/32 uppercase assemble):
        // SH1ADD / ADD.UW / CPOP / SEXT.B /
        // ZEXT.H and the other 21 new words dye
        // just like their lowercase spellings.
        val text = listOf(
            "ADD.UW A0, A1, A2",
            "CLZW A0, A1",
            "CPOP A0, A1",
            "CPOPW A0, A1",
            "CTZW A0, A1",
            "MAX A0, A1, A2",
            "MAXU A0, A1, A2",
            "MIN A0, A1, A2",
            "MINU A0, A1, A2",
            "ORC.B A0, A1",
            "REV8 A0, A1",
            "ROLW A0, A1, A2",
            "RORI A0, A1, 7",
            "RORIW A0, A1, 7",
            "RORW A0, A1, A2",
            "SEXT.B A0, A1",
            "SEXT.H A0, A1",
            "SH1ADD A0, A1, A2",
            "SH1ADD.UW A0, A1, A2",
            "SH2ADD A0, A1, A2",
            "SH2ADD.UW A0, A1, A2",
            "SH3ADD A0, A1, A2",
            "SH3ADD.UW A0, A1, A2",
            "SLLI.UW A0, A1, 5",
            "XNOR A0, A1, A2",
            "ZEXT.H A0, A1",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
            "ADD.UW", "CLZW", "CPOP", "CPOPW", "CTZW", "MAX", "MAXU", "MIN",
            "MINU", "ORC.B", "REV8", "ROLW", "RORI", "RORIW", "RORW", "SEXT.B",
            "SEXT.H", "SH1ADD", "SH1ADD.UW", "SH2ADD", "SH2ADD.UW", "SH3ADD", "SH3ADD.UW", "SLLI.UW",
            "XNOR", "ZEXT.H",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZbcZbsAllDye() {
        // Every new Zbc / Zbs word the probe
        // verified this round (probe-riscv174.py,
        // verified-table-zbczbs.txt): 10 words —
        // Zbc carry-less multiplies (clmul /
        // clmulh / clmulr) and Zbs single-bit
        // ops (bclr / bclri / bexti / binv /
        // binvi / bset / bseti).
        // Each word on its own line, in its real
        // operand form; the count below catches
        // any drift between the probe and this test.
        val words = listOf(
        "bclr", "bclri", "bexti", "binv", "binvi", "bset", "bseti", "clmul",
        "clmulh", "clmulr",
        )
        assertEquals(10, words.size)
        val text = listOf(
            "bclr a0, a1, a2",
            "bclri a0, a1, 5",
            "bexti a0, a1, 5",
            "binv a0, a1, a2",
            "binvi a0, a1, 5",
            "bset a0, a1, a2",
            "bseti a0, a1, 5",
            "clmul a0, a1, a2",
            "clmulh a0, a1, a2",
            "clmulr a0, a1, a2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZbcZbsNotDyed() {
        // Near-miss spellings that do not assemble
        // (probe-riscv174.py boundary): each new
        // word + x, and the old draft spellings
        // sbset / sbclr / sbinv / sbext / sbseti /
        // sbclri / sbinvi / sbexti (Bitmanip 0.92
        // draft names, renamed to b* before
        // ratification — clang rejects them, so
        // the whole line stays plain). The word
        // already in the table (bext) still dyes.
        val nearText = listOf(
        "bclrix", "bclrx", "bextix", "binvix", "binvx", "bsetix", "bsetx", "clmulhx",
        "clmulrx", "clmulx",
        ).joinToString("\n")
        val nearSpans = highlightAssembly(nearText)
        for (word in listOf(
            "bclrix", "bclrx", "bextix", "binvix", "binvx", "bsetix", "bsetx", "clmulhx",
            "clmulrx", "clmulx",
        )) {
            assertTrue(
                nearSpans.none {
                    nearText.substring(it.start, it.end) == word
                }
            )
        }
        val sbText = listOf(
            "sbclr a0, a1, a2",
            "sbclri a0, a1, 5",
            "sbext a0, a1, a2",
            "sbexti a0, a1, 5",
            "sbinv a0, a1, a2",
            "sbinvi a0, a1, 5",
            "sbset a0, a1, a2",
            "sbseti a0, a1, 5",
        ).joinToString("\n")
        val sbSpans = highlightAssembly(sbText)
        // Registers (a0 / a1 / a2) dye Keyword in assembly
        // highlighting, so only the sb* words themselves
        // are asserted plain — not the whole line.
        for (word in listOf(
            "sbclr", "sbclri", "sbext", "sbexti",
            "sbinv", "sbinvi", "sbset", "sbseti",
        )) {
            assertTrue(
                sbSpans.none {
                    sbText.substring(it.start, it.end) == word
                }
            )
        }
        val plainText = "bext a0, a1, a2"
        val plainSpans = highlightAssembly(plainText)
        assertTrue(
            plainSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    plainText.substring(it.start, it.end) == "bext"
            }
        )
    }

    @Test
    fun riscvZbcZbsSample() {
        // One small Zbc / Zbs routine, end to end,
        // in the shape of test-highlight-zbczbs.s:
        // the 10 new words in their real operand
        // forms, bext already in the table,
        // plus a label, registers, a string and a
        // comment — and the directives stay plain.
        // a0 / a1 / a2 are the only registers in
        // this text, so only they are asserted.
        val text = """
            .text
            .globl zbczbs_demo
        zbczbs_demo:
            bclr a0, a1, a2
            bclri a0, a1, 5
            bexti a0, a1, 5
            binv a0, a1, a2
            binvi a0, a1, 5
            bset a0, a1, a2
            bseti a0, a1, 5
            clmul a0, a1, a2
            clmulh a0, a1, a2
            clmulr a0, a1, a2
            bext a0, a1, a2
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf(
            "zbczbs_demo", "bclr", "bclri", "bexti", "binv", "binvi", "bset", "bseti",
            "clmul", "clmulh", "clmulr", "bext", "ret", "a0", "a1", "a2",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun riscvZbcZbsCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-riscv174.py
        // boundary, 11/11 uppercase assemble):
        // CLMUL / BSET / BCLRI and the other
        // 7 new words dye just like their
        // lowercase spellings, while the old
        // draft spellings SBSET / SBCLR stay
        // plain even in uppercase.
        val text = listOf(
            "BCLR A0, A1, A2",
            "BCLRI A0, A1, 5",
            "BEXTI A0, A1, 5",
            "BINV A0, A1, A2",
            "BINVI A0, A1, 5",
            "BSET A0, A1, A2",
            "BSETI A0, A1, 5",
            "CLMUL A0, A1, A2",
            "CLMULH A0, A1, A2",
            "CLMULR A0, A1, A2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
            "BCLR", "BCLRI", "BEXTI", "BINV", "BINVI", "BSET", "BSETI", "CLMUL",
            "CLMULH", "CLMULR",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        val sbText = "SBSET a0, a1, a2\nSBCLR a0, a1, a2\nSBINVI a0, a1, 5"
        val sbSpans = highlightAssembly(sbText)
        // Registers dye Keyword, so only the SB* words
        // themselves are asserted plain.
        for (word in listOf("SBSET", "SBCLR", "SBINVI")) {
            assertTrue(
                sbSpans.none {
                    sbText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZbkAllDye() {
        // Every new Zbk* word the probe
        // verified this round (probe-riscv175.py,
        // verified-table-zbk.txt): 8 words —
        // Zbkb pack / packh / packw / brev8 /
        // zip / unzip and Zbkx xperm4 / xperm8.
        // zip / unzip are RV32-only (they do
        // not assemble under rv64), but the
        // highlighter does not split RV32 from
        // RV64 — a word in the table dyes.
        // Each word on its own line, in its real
        // operand form; the count below catches
        // any drift between the probe and this test.
        val words = listOf(
        "brev8", "pack", "packh", "packw", "unzip", "xperm4", "xperm8", "zip",
        )
        assertEquals(8, words.size)
        val text = listOf(
            "brev8 a0, a1",
            "pack a0, a1, a2",
            "packh a0, a1, a2",
            "packw a0, a1, a2",
            "unzip a0, a1",
            "xperm4 a0, a1, a2",
            "xperm8 a0, a1, a2",
            "zip a0, a1",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZbkNotDyed() {
        // Near-miss spellings that do not assemble
        // (probe-riscv175.py boundary): each new
        // word + x (zipx / unzipx were checked
        // against the rv32 target, the rest
        // against rv64). The words already in
        // the table (clmul / clmulh / rev8)
        // still dye.
        val nearText = listOf(
        "brev8x", "packhx", "packwx", "packx", "unzipx", "xperm4x", "xperm8x", "zipx",
        ).joinToString("\n")
        val nearSpans = highlightAssembly(nearText)
        for (word in listOf(
            "brev8x", "packhx", "packwx", "packx", "unzipx", "xperm4x", "xperm8x", "zipx",
        )) {
            assertTrue(
                nearSpans.none {
                    nearText.substring(it.start, it.end) == word
                }
            )
        }
        val plainText = "clmul a0, a1, a2\nclmulh a0, a1, a2\nrev8 a0, a1"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("clmul", "clmulh", "rev8")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZbkSample() {
        // One small Zbk* routine, end to end,
        // in the shape of test-highlight-zbk.s:
        // the 8 new words in their real operand
        // forms, clmul / clmulh / rev8 already
        // in the table, plus a label, registers,
        // a string and a comment — and the
        // directives stay plain.
        // a0 / a1 / a2 are the only registers in
        // this text, so only they are asserted.
        val text = """
            .text
            .globl zbk_demo
        zbk_demo:
            brev8 a0, a1
            pack a0, a1, a2
            packh a0, a1, a2
            packw a0, a1, a2
            unzip a0, a1
            xperm4 a0, a1, a2
            xperm8 a0, a1, a2
            zip a0, a1
            clmul a0, a1, a2
            clmulh a0, a1, a2
            rev8 a0, a1
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf(
            "zbk_demo", "brev8", "pack", "packh", "packw", "unzip", "xperm4", "xperm8",
            "zip", "clmul", "clmulh", "rev8", "ret", "a0", "a1", "a2",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun riscvZbkCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-riscv175.py
        // boundary, 11/11 uppercase assemble):
        // BREV8 / PACK / XPERM8 / ZIP and the
        // other 4 new words dye just like their
        // lowercase spellings. ZIP / UNZIP in
        // uppercase were checked against the
        // rv32 target, the rest against rv64.
        val text = listOf(
            "BREV8 A0, A1",
            "PACK A0, A1, A2",
            "PACKH A0, A1, A2",
            "PACKW A0, A1, A2",
            "UNZIP A0, A1",
            "XPERM4 A0, A1, A2",
            "XPERM8 A0, A1, A2",
            "ZIP A0, A1",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
            "BREV8", "PACK", "PACKH", "PACKW", "UNZIP", "XPERM4", "XPERM8", "ZIP",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZkAllDye() {
        // Every new Zk* word the probe
        // verified this round (probe-riscv176.py,
        // verified-table-zk.txt): 29 words —
        // Zkn aes32* / aes64* (11), Zknh
        // sha256* / sha512* (14) and Zks
        // sm3* / sm4* (4). aes32* and the
        // sha512 h/l/r forms are RV32-only,
        // aes64* and the sha512 two-operand
        // forms are RV64-only, but the
        // highlighter does not split RV32 from
        // RV64 — a word in the table dyes.
        // Zkr adds no mnemonic (the entropy
        // source is just the seed CSR).
        // Each word on its own line, in its real
        // operand form; the count below catches
        // any drift between the probe and this test.
        val words = listOf(
        "aes32dsi", "aes32dsmi", "aes32esi", "aes32esmi", "aes64ds", "aes64dsm", "aes64es", "aes64esm",
        "aes64im", "aes64ks1i", "aes64ks2", "sha256sig0", "sha256sig1", "sha256sum0", "sha256sum1", "sha512sig0",
        "sha512sig0h", "sha512sig0l", "sha512sig1", "sha512sig1h", "sha512sig1l", "sha512sum0", "sha512sum0r", "sha512sum1",
        "sha512sum1r", "sm3p0", "sm3p1", "sm4ed", "sm4ks",
        )
        assertEquals(29, words.size)
        val text = listOf(
            "aes32dsi a0, a1, a2, 0",
            "aes32dsmi a0, a1, a2, 0",
            "aes32esi a0, a1, a2, 0",
            "aes32esmi a0, a1, a2, 0",
            "aes64ds a0, a1, a2",
            "aes64dsm a0, a1, a2",
            "aes64es a0, a1, a2",
            "aes64esm a0, a1, a2",
            "aes64im a0, a1",
            "aes64ks1i a0, a1, 1",
            "aes64ks2 a0, a1, a2",
            "sha256sig0 a0, a1",
            "sha256sig1 a0, a1",
            "sha256sum0 a0, a1",
            "sha256sum1 a0, a1",
            "sha512sig0 a0, a1",
            "sha512sig0h a0, a1, a2",
            "sha512sig0l a0, a1, a2",
            "sha512sig1 a0, a1",
            "sha512sig1h a0, a1, a2",
            "sha512sig1l a0, a1, a2",
            "sha512sum0 a0, a1",
            "sha512sum0r a0, a1, a2",
            "sha512sum1 a0, a1",
            "sha512sum1r a0, a1, a2",
            "sm3p0 a0, a1",
            "sm3p1 a0, a1",
            "sm4ed a0, a1, a2, 0",
            "sm4ks a0, a1, a2, 0",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZkNotDyed() {
        // Near-miss spellings that do not assemble
        // (probe-riscv176.py boundary): each new
        // word + x (aes32*x / sha512*h/l/r + x
        // were checked against the rv32 target,
        // the rest against rv64). The words
        // already in the table (clmul / bset /
        // max) still dye.
        val nearText = listOf(
        "aes32dsix", "aes32dsmix", "aes32esix", "aes32esmix", "aes64dsmx", "aes64dsx", "aes64esmx", "aes64esx",
        "aes64imx", "aes64ks1ix", "aes64ks2x", "sha256sig0x", "sha256sig1x", "sha256sum0x", "sha256sum1x", "sha512sig0hx",
        "sha512sig0lx", "sha512sig0x", "sha512sig1hx", "sha512sig1lx", "sha512sig1x", "sha512sum0rx", "sha512sum0x", "sha512sum1rx",
        "sha512sum1x", "sm3p0x", "sm3p1x", "sm4edx", "sm4ksx",
        ).joinToString("\n")
        val nearSpans = highlightAssembly(nearText)
        for (word in listOf(
            "aes32dsix", "aes32dsmix", "aes32esix", "aes32esmix", "aes64dsmx", "aes64dsx", "aes64esmx", "aes64esx",
            "aes64imx", "aes64ks1ix", "aes64ks2x", "sha256sig0x", "sha256sig1x", "sha256sum0x", "sha256sum1x", "sha512sig0hx",
            "sha512sig0lx", "sha512sig0x", "sha512sig1hx", "sha512sig1lx", "sha512sig1x", "sha512sum0rx", "sha512sum0x", "sha512sum1rx",
            "sha512sum1x", "sm3p0x", "sm3p1x", "sm4edx", "sm4ksx",
        )) {
            assertTrue(
                nearSpans.none {
                    nearText.substring(it.start, it.end) == word
                }
            )
        }
        val plainText = "clmul a0, a1, a2\nbset a0, a1, a2\nmax a0, a1, a2"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("clmul", "bset", "max")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZkSample() {
        // One small Zk* routine, end to end,
        // in the shape of test-highlight-zk.s:
        // the 29 new words in their real operand
        // forms, clmul / bset / max already
        // in the table, plus a label, registers,
        // a string and a comment — and the
        // directives stay plain.
        // a0 / a1 / a2 are the only registers in
        // this text, so only they are asserted.
        val text = """
            .text
            .globl zk_demo
        zk_demo:
            aes32dsi a0, a1, a2, 0
            aes32dsmi a0, a1, a2, 0
            aes32esi a0, a1, a2, 0
            aes32esmi a0, a1, a2, 0
            aes64ds a0, a1, a2
            aes64dsm a0, a1, a2
            aes64es a0, a1, a2
            aes64esm a0, a1, a2
            aes64im a0, a1
            aes64ks1i a0, a1, 1
            aes64ks2 a0, a1, a2
            sha256sig0 a0, a1
            sha256sig1 a0, a1
            sha256sum0 a0, a1
            sha256sum1 a0, a1
            sha512sig0 a0, a1
            sha512sig0h a0, a1, a2
            sha512sig0l a0, a1, a2
            sha512sig1 a0, a1
            sha512sig1h a0, a1, a2
            sha512sig1l a0, a1, a2
            sha512sum0 a0, a1
            sha512sum0r a0, a1, a2
            sha512sum1 a0, a1
            sha512sum1r a0, a1, a2
            sm3p0 a0, a1
            sm3p1 a0, a1
            sm4ed a0, a1, a2, 0
            sm4ks a0, a1, a2, 0
            clmul a0, a1, a2
            bset a0, a1, a2
            max a0, a1, a2
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf(
            "zk_demo", "aes32dsi", "aes32dsmi", "aes32esi", "aes32esmi", "aes64ds", "aes64dsm", "aes64es",
            "aes64esm", "aes64im", "aes64ks1i", "aes64ks2", "sha256sig0", "sha256sig1", "sha256sum0", "sha256sum1",
            "sha512sig0", "sha512sig0h", "sha512sig0l", "sha512sig1", "sha512sig1h", "sha512sig1l", "sha512sum0", "sha512sum0r",
            "sha512sum1", "sha512sum1r", "sm3p0", "sm3p1", "sm4ed", "sm4ks", "clmul", "bset",
            "max", "ret", "a0", "a1", "a2",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun riscvZkCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-riscv176.py
        // boundary, 29/29 uppercase assemble):
        // AES64ES / SHA256SUM0 / SM4ED and the
        // other 26 new words dye just like their
        // lowercase spellings. aes32* / sha512
        // h/l/r in uppercase were checked
        // against the rv32 target, the rest
        // against rv64.
        val text = listOf(
            "AES32DSI A0, A1, A2, 0",
            "AES32DSMI A0, A1, A2, 0",
            "AES32ESI A0, A1, A2, 0",
            "AES32ESMI A0, A1, A2, 0",
            "AES64DS A0, A1, A2",
            "AES64DSM A0, A1, A2",
            "AES64ES A0, A1, A2",
            "AES64ESM A0, A1, A2",
            "AES64IM A0, A1",
            "AES64KS1I A0, A1, 1",
            "AES64KS2 A0, A1, A2",
            "SHA256SIG0 A0, A1",
            "SHA256SIG1 A0, A1",
            "SHA256SUM0 A0, A1",
            "SHA256SUM1 A0, A1",
            "SHA512SIG0 A0, A1",
            "SHA512SIG0H A0, A1, A2",
            "SHA512SIG0L A0, A1, A2",
            "SHA512SIG1 A0, A1",
            "SHA512SIG1H A0, A1, A2",
            "SHA512SIG1L A0, A1, A2",
            "SHA512SUM0 A0, A1",
            "SHA512SUM0R A0, A1, A2",
            "SHA512SUM1 A0, A1",
            "SHA512SUM1R A0, A1, A2",
            "SM3P0 A0, A1",
            "SM3P1 A0, A1",
            "SM4ED A0, A1, A2, 0",
            "SM4KS A0, A1, A2, 0",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
            "AES32DSI", "AES32DSMI", "AES32ESI", "AES32ESMI", "AES64DS", "AES64DSM", "AES64ES", "AES64ESM",
            "AES64IM", "AES64KS1I", "AES64KS2", "SHA256SIG0", "SHA256SIG1", "SHA256SUM0", "SHA256SUM1", "SHA512SIG0",
            "SHA512SIG0H", "SHA512SIG0L", "SHA512SIG1", "SHA512SIG1H", "SHA512SIG1L", "SHA512SUM0", "SHA512SUM0R", "SHA512SUM1",
            "SHA512SUM1R", "SM3P0", "SM3P1", "SM4ED", "SM4KS",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZicondAllDye() {
        // Every new Zicond word the probe
        // verified this round (probe-riscv177.py,
        // verified-table-zicond.txt): 2 words,
        // both dotted — czero.eqz / czero.nez.
        // Zihintpause adds no word (pause was
        // already in the plain table as the x86
        // pause). Each word on its own line, in
        // its real operand form; the count below
        // catches any drift between the probe
        // and this test.
        val words = listOf(
        "czero.eqz", "czero.nez",
        )
        assertEquals(2, words.size)
        val text = listOf(
            "czero.eqz a0, a1, a2",
            "czero.nez a0, a1, a2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZicondNotDyed() {
        // Near-miss spellings that do not assemble
        // (probe-riscv177.py boundary): pause + x.
        // The dotted new words are not asserted
        // with a +x form — czero.eqzx still dyes
        // its in-table prefix czero.eqz (the
        // dotted scan takes the longest prefix in
        // the table, same as fence.i2 in v0.1.150)
        // — so the dotted near-misses here are
        // stem-changed forms (czeru.eqz /
        // czero.eqy / czeru.nez / czero.ney),
        // which dye nothing at all. The words
        // already in the table (clmul / bset /
        // max / pause) still dye.
        val nearText = listOf(
        "pausex",
        ).joinToString("\n")
        val nearSpans = highlightAssembly(nearText)
        for (word in listOf(
            "pausex",
        )) {
            assertTrue(
                nearSpans.none {
                    nearText.substring(it.start, it.end) == word
                }
            )
        }
        val dottedNearText = listOf(
        "czero.eqy", "czero.ney", "czeru.eqz", "czeru.nez",
        ).joinToString("\n")
        val dottedNearSpans = highlightAssembly(dottedNearText)
        assertTrue(
            dottedNearSpans.none { it.kind == PythonSpanKind.Keyword }
        )
        val plainText = "clmul a0, a1, a2\nbset a0, a1, a2\nmax a0, a1, a2\npause"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("clmul", "bset", "max", "pause")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZicondSample() {
        // One small Zicond routine, end to end,
        // in the shape of test-highlight-zicond.s:
        // the 2 new words in their real operand
        // forms, pause / clmul / bset / max
        // already in the table, plus a label,
        // registers, a string and a comment — and
        // the directives stay plain.
        // a0 / a1 / a2 are the only registers in
        // this text, so only they are asserted.
        val text = """
            .text
            .globl zicond_demo
        zicond_demo:
            czero.eqz a0, a1, a2
            czero.nez a0, a1, a2
            pause
            clmul a0, a1, a2
            bset a0, a1, a2
            max a0, a1, a2
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf(
            "zicond_demo", "czero.eqz", "czero.nez", "pause", "clmul", "bset", "max", "ret",
            "a0", "a1", "a2",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun riscvZicondCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-riscv177.py
        // boundary, 3/3 uppercase assemble):
        // CZERO.EQZ / CZERO.NEZ dye just like
        // their lowercase spellings, and PAUSE
        // dyes too (it was already in the table
        // as the x86 pause).
        val text = listOf(
            "CZERO.EQZ A0, A1, A2",
            "CZERO.NEZ A0, A1, A2",
            "PAUSE",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
            "CZERO.EQZ", "CZERO.NEZ", "PAUSE",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZfaAllDye() {
        // Every new Zfa word the probe
        // verified this round (probe-zfa186.py,
        // verified-table-zfa186.txt): 11 words,
        // all dotted — fli.s / fli.d / fminm.s /
        // fminm.d / fmaxm.s / fmaxm.d / fround.s /
        // fround.d / froundnx.s / froundnx.d /
        // fcvtmod.w.d. fli.h is a Zfa word but
        // needs Zfh too (probe-zfa186.py 1d step),
        // so it waits for the Zfh version and is
        // not in this list. Each word on its own
        // line, in its real operand form; the
        // count below catches any drift between
        // the probe and this test.
        val words = listOf(
        "fcvtmod.w.d", "fli.d", "fli.s", "fmaxm.d", "fmaxm.s", "fminm.d", "fminm.s", "fround.d",
        "fround.s", "froundnx.d", "froundnx.s",
        )
        assertEquals(11, words.size)
        val text = listOf(
            "fcvtmod.w.d a0, fa0, rtz",
            "fli.d fa0, 1.0",
            "fli.s fa0, 1.0",
            "fmaxm.d fa0, fa1, fa2",
            "fmaxm.s fa0, fa1, fa2",
            "fminm.d fa0, fa1, fa2",
            "fminm.s fa0, fa1, fa2",
            "fround.d fa0, fa1",
            "fround.s fa0, fa1",
            "froundnx.d fa0, fa1",
            "froundnx.s fa0, fa1",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZfaNotDyed() {
        // Near-miss spellings that do not assemble
        // (probe-zfa186.py boundary): stem-changed
        // forms dye nothing at all — they are
        // asserted bare, with no operands, so the
        // zero-Keyword check is not polluted by
        // the fa0 / a0 registers. The +x forms
        // dye nothing at all either — the dotted
        // scan checks the whole dot-suffix segment
        // ("fli.sx" as one lookup, not "fli.s"
        // plus "x"), so a +x form misses the
        // dotted table entirely and falls through
        // to the plain stem lookup, and "fli" /
        // "fminm" / "fcvtmod" are not plain
        // mnemonics. (Unlike "fence" in
        // "fence.i2", whose stem IS a plain
        // mnemonic and dyes. Scratch-probed with
        // a throwaway main, 2026-12-11: fli.sx /
        // fminm.sx / fcvtmod.w.dx / vadd.f32x /
        // czero.eqzx all dye nothing but their
        // registers. The v0.1.177 / v0.1.178 test
        // comments claiming "+x still dyes its
        // in-table prefix" were never asserted
        // and are wrong — do not copy them.)
        // fli.h dyes now: it landed in the Zfh
        // version (v0.1.187, probe-zfh187.py 1e
        // step), so it is no longer in the
        // not-dyed list below — see
        // riscvZfhAllDye.
        // The F words already in the table
        // (fmin.s / fmax.s / fadd.s / fcvt.s.d)
        // still dye — fminm / fmaxm are different
        // words from fmin / fmax (different NaN
        // rules), not repeats.
        val stemText = listOf(
        "fminmx.s", "fmaxmx.d", "froundx.s", "flx.s", "fcvtmodx.w.d",
        "fcvtmod.w.s", "fcvtmod.wu.d",
        ).joinToString("\n")
        val stemSpans = highlightAssembly(stemText)
        assertTrue(
            stemSpans.none { it.kind == PythonSpanKind.Keyword }
        )
        val prefixText = listOf(
        "fli.sx fa0, 1.0",
        "fminm.sx fa0, fa1, fa2",
        "fcvtmod.w.dx a0, fa0, rtz",
        ).joinToString("\n")
        val prefixSpans = highlightAssembly(prefixText)
        for ((whole, prefix) in listOf(
            "fli.sx" to "fli.s",
            "fminm.sx" to "fminm.s",
            "fcvtmod.w.dx" to "fcvtmod.w.d",
        )) {
            assertTrue(
                prefixSpans.none {
                    prefixText.substring(it.start, it.end) == whole
                }
            )
            assertTrue(
                prefixSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        prefixText.substring(it.start, it.end) == prefix
                }
            )
        }
        val plainText = "fmin.s fa0, fa1, fa2\nfmax.s fa0, fa1, fa2\nfadd.s fa0, fa1, fa2\nfcvt.s.d fa0, fa1"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("fmin.s", "fmax.s", "fadd.s", "fcvt.s.d")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZfaSample() {
        // One small Zfa routine, end to end,
        // in the shape of test-highlight-zfa.s:
        // the 11 new words in their real operand
        // forms, fmin.s / fmax.s / fadd.s /
        // fcvt.s.d / add / sub already in the
        // table, plus a label, registers, a
        // string and a comment — and the
        // directives stay plain.
        // a0 / a1 / a2 / fa0 / fa1 / fa2 are
        // the only registers in this text, so
        // only they are asserted.
        val text = """
            .text
            .globl zfa_demo
        zfa_demo:
            fcvtmod.w.d a0, fa0, rtz
            fli.d fa0, 1.0
            fli.s fa0, 1.0
            fmaxm.d fa0, fa1, fa2
            fmaxm.s fa0, fa1, fa2
            fminm.d fa0, fa1, fa2
            fminm.s fa0, fa1, fa2
            fround.d fa0, fa1
            fround.s fa0, fa1
            froundnx.d fa0, fa1
            froundnx.s fa0, fa1
            fadd.s fa0, fa1, fa2
            fmin.s fa0, fa1, fa2
            fmax.s fa0, fa1, fa2
            fcvt.s.d fa0, fa1
            add a0, a1, a2
            sub a0, a1, a2
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf(
            "zfa_demo", "fcvtmod.w.d", "fli.d", "fli.s", "fmaxm.d", "fmaxm.s", "fminm.d", "fminm.s",
            "fround.d", "fround.s", "froundnx.d", "froundnx.s", "fadd.s", "fmin.s", "fmax.s",
            "fcvt.s.d", "add", "sub", "ret",
            "a0", "a1", "a2", "fa0", "fa1", "fa2",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun riscvZfaCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-zfa186.py
        // boundary, 11/11 uppercase assemble):
        // FLI.S / FMINM.S / FCVTMOD.W.D dye just
        // like their lowercase spellings.
        val text = listOf(
            "FCVTMOD.W.D A0, FA0, RTZ",
            "FLI.D FA0, 1.0",
            "FLI.S FA0, 1.0",
            "FMAXM.D FA0, FA1, FA2",
            "FMAXM.S FA0, FA1, FA2",
            "FMINM.D FA0, FA1, FA2",
            "FMINM.S FA0, FA1, FA2",
            "FROUND.D FA0, FA1",
            "FROUND.S FA0, FA1",
            "FROUNDNX.D FA0, FA1",
            "FROUNDNX.S FA0, FA1",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
            "FCVTMOD.W.D", "FLI.D", "FLI.S", "FMAXM.D", "FMAXM.S", "FMINM.D", "FMINM.S", "FROUND.D",
            "FROUND.S", "FROUNDNX.D", "FROUNDNX.S",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZfhAllDye() {
        // Every new Zfh / Zfhmin word the probe
        // verified this round (probe-zfh187.py,
        // verified-table-zfh187.txt): 29 words,
        // all dotted — Zfhmin 6 (fcvt.h.s /
        // fcvt.s.h / fcvt.h.d / fcvt.d.h /
        // fmv.h.x / fmv.x.h) and Zfh-only 23
        // (arithmetic 14, compare / classify 4,
        // integer-to-half converts 4, fli.h).
        // fli.h is a Zfa word but needs Zfh
        // too, so it lands here, not in 186.
        // Each word on its own line, in its
        // real operand form; the count below
        // catches any drift between the probe
        // and this test.
        val zfhmin = listOf(
        "fcvt.d.h", "fcvt.h.d", "fcvt.h.s", "fcvt.s.h", "fmv.h.x", "fmv.x.h",
        )
        val zfhOnly = listOf(
        "fadd.h", "fclass.h", "fcvt.h.w", "fcvt.h.wu", "fcvt.w.h", "fcvt.wu.h", "fdiv.h", "feq.h",
        "fle.h", "fli.h", "flt.h", "fmadd.h", "fmax.h", "fmin.h", "fmsub.h", "fmul.h",
        "fnmadd.h", "fnmsub.h", "fsgnj.h", "fsgnjn.h", "fsgnjx.h", "fsqrt.h", "fsub.h",
        )
        assertEquals(6, zfhmin.size)
        assertEquals(23, zfhOnly.size)
        val words = zfhmin + zfhOnly
        assertEquals(29, words.size)
        val text = listOf(
            "fadd.h fa0, fa1, fa2",
            "fclass.h a0, fa1",
            "fcvt.d.h fa0, fa1",
            "fcvt.h.d fa0, fa1",
            "fcvt.h.s fa0, fa1",
            "fcvt.h.w fa0, a1",
            "fcvt.h.wu fa0, a1",
            "fcvt.s.h fa0, fa1",
            "fcvt.w.h a0, fa1",
            "fcvt.wu.h a0, fa1",
            "fdiv.h fa0, fa1, fa2",
            "feq.h a0, fa1, fa2",
            "fle.h a0, fa1, fa2",
            "fli.h fa0, 1.0",
            "flt.h a0, fa1, fa2",
            "fmadd.h fa0, fa1, fa2, fa3",
            "fmax.h fa0, fa1, fa2",
            "fmin.h fa0, fa1, fa2",
            "fmsub.h fa0, fa1, fa2, fa3",
            "fmul.h fa0, fa1, fa2",
            "fmv.h.x fa0, a1",
            "fmv.x.h a0, fa1",
            "fnmadd.h fa0, fa1, fa2, fa3",
            "fnmsub.h fa0, fa1, fa2, fa3",
            "fsgnj.h fa0, fa1, fa2",
            "fsgnjn.h fa0, fa1, fa2",
            "fsgnjx.h fa0, fa1, fa2",
            "fsqrt.h fa0, fa1",
            "fsub.h fa0, fa1, fa2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZfhNotDyed() {
        // Near-miss spellings that do not assemble
        // (probe-zfh187.py boundary): stem-changed
        // forms dye nothing at all — they are
        // asserted bare, with no operands, so the
        // zero-Keyword check is not polluted by
        // the fa0 / a0 registers. The +x forms
        // whose stem is not a plain mnemonic dye
        // nothing at all either — the dotted scan
        // checks the whole dot-suffix segment
        // ("fli.hx" as one lookup, not "fli.h"
        // plus "x"), so a +x form misses the
        // dotted table entirely and falls through
        // to the plain stem lookup, and "fli" /
        // "fsgnj" / "fclass" / "fmv" are not plain
        // mnemonics. (The v0.1.186 scratch-probe
        // rule: whole word not in the table and
        // stem not a plain mnemonic means the
        // whole string dyes nothing; "fence"
        // in "fence.i2" is the opposite case —
        // its stem IS a plain mnemonic and dyes.)
        // The +x forms whose stem IS a plain
        // mnemonic dye the stem only: "fadd" /
        // "fmin" / "fcvt" are A64 plain words, so
        // "fadd.hx" dyes "fadd", "fmin.hx" dyes
        // "fmin", "fcvt.h.sx" dyes "fcvt" — the
        // fence.i2 case, asserted separately below.
        // (Do not use "fcvtx.h.s" as a stem-changed
        // form: "fcvtx" is itself an A64 plain word
        // and dyes — "fcvty.h.s" is the clean one.)
        // The F / Zfa words already in the table
        // (fmin.s / fmax.s / fadd.s / fcvt.s.d /
        // fli.s / fminm.s) still dye — fmin.h /
        // fmax.h are different words from
        // fmin.s / fmax.s (half vs single
        // precision), not repeats.
        val stemText = listOf(
        "faddx.h", "fminx.h", "fsgnjy.h", "fcvty.h.s", "fmx.h", "fsqrtx.h", "fclassx.h", "flix.h",
        ).joinToString("\n")
        val stemSpans = highlightAssembly(stemText)
        assertTrue(
            stemSpans.none { it.kind == PythonSpanKind.Keyword }
        )
        val prefixText = listOf(
        "fli.hx fa0, 1.0",
        "fsgnj.hx fa0, fa1, fa2",
        "fclass.hx a0, fa1",
        "fmv.x.hx a0, fa1",
        ).joinToString("\n")
        val prefixSpans = highlightAssembly(prefixText)
        for ((whole, prefix) in listOf(
            "fli.hx" to "fli.h",
            "fsgnj.hx" to "fsgnj.h",
            "fclass.hx" to "fclass.h",
            "fmv.x.hx" to "fmv.x.h",
        )) {
            assertTrue(
                prefixSpans.none {
                    prefixText.substring(it.start, it.end) == whole
                }
            )
            assertTrue(
                prefixSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        prefixText.substring(it.start, it.end) == prefix
                }
            )
        }
        val stemDyeText = listOf(
        "fadd.hx fa0, fa1, fa2",
        "fmin.hx fa0, fa1, fa2",
        "fcvt.h.sx fa0, fa1",
        ).joinToString("\n")
        val stemDyeSpans = highlightAssembly(stemDyeText)
        for (stem in listOf("fadd", "fmin", "fcvt")) {
            assertTrue(
                stemDyeSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        stemDyeText.substring(it.start, it.end) == stem
                }
            )
        }
        val plainText = "fmin.s fa0, fa1, fa2\nfmax.s fa0, fa1, fa2\nfadd.s fa0, fa1, fa2\nfcvt.s.d fa0, fa1\nfli.s fa0, 1.0\nfminm.s fa0, fa1, fa2"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("fmin.s", "fmax.s", "fadd.s", "fcvt.s.d", "fli.s", "fminm.s")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZfhSample() {
        // One small Zfh routine, end to end,
        // in the shape of test-highlight-zfh.s:
        // the 29 new words in their real operand
        // forms, fmin.s / fmax.s / fadd.s /
        // fcvt.s.d / fli.s / fminm.s / add / sub
        // already in the table, plus a label,
        // registers, a string and a comment —
        // and the directives stay plain.
        // a0 / a1 / a2 / fa0 / fa1 / fa2 / fa3
        // are the only registers in this text,
        // so only they are asserted.
        val text = """
            .text
            .globl zfh_demo
        zfh_demo:
            fadd.h fa0, fa1, fa2
            fclass.h a0, fa1
            fcvt.d.h fa0, fa1
            fcvt.h.d fa0, fa1
            fcvt.h.s fa0, fa1
            fcvt.h.w fa0, a1
            fcvt.h.wu fa0, a1
            fcvt.s.h fa0, fa1
            fcvt.w.h a0, fa1
            fcvt.wu.h a0, fa1
            fdiv.h fa0, fa1, fa2
            feq.h a0, fa1, fa2
            fle.h a0, fa1, fa2
            fli.h fa0, 1.0
            flt.h a0, fa1, fa2
            fmadd.h fa0, fa1, fa2, fa3
            fmax.h fa0, fa1, fa2
            fmin.h fa0, fa1, fa2
            fmsub.h fa0, fa1, fa2, fa3
            fmul.h fa0, fa1, fa2
            fmv.h.x fa0, a1
            fmv.x.h a0, fa1
            fnmadd.h fa0, fa1, fa2, fa3
            fnmsub.h fa0, fa1, fa2, fa3
            fsgnj.h fa0, fa1, fa2
            fsgnjn.h fa0, fa1, fa2
            fsgnjx.h fa0, fa1, fa2
            fsqrt.h fa0, fa1
            fsub.h fa0, fa1, fa2
            fadd.s fa0, fa1, fa2
            fmin.s fa0, fa1, fa2
            fmax.s fa0, fa1, fa2
            fcvt.s.d fa0, fa1
            fli.s fa0, 1.0
            fminm.s fa0, fa1, fa2
            add a0, a1, a2
            sub a0, a1, a2
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf(
            "zfh_demo", "fadd.h", "fclass.h", "fcvt.d.h", "fcvt.h.d", "fcvt.h.s", "fcvt.h.w",
            "fcvt.h.wu", "fcvt.s.h", "fcvt.w.h", "fcvt.wu.h", "fdiv.h", "feq.h", "fle.h", "fli.h",
            "flt.h", "fmadd.h", "fmax.h", "fmin.h", "fmsub.h", "fmul.h", "fmv.h.x", "fmv.x.h",
            "fnmadd.h", "fnmsub.h", "fsgnj.h", "fsgnjn.h", "fsgnjx.h", "fsqrt.h", "fsub.h",
            "fadd.s", "fmin.s", "fmax.s", "fcvt.s.d", "fli.s", "fminm.s", "add", "sub", "ret",
            "a0", "a1", "a2", "fa0", "fa1", "fa2", "fa3",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun riscvZfhCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-zfh187.py
        // boundary, 29/29 uppercase assemble):
        // FADD.H / FSQRT.H / FCVT.H.S / FLI.H
        // dye just like their lowercase
        // spellings.
        val text = listOf(
            "FADD.H FA0, FA1, FA2",
            "FCLASS.H A0, FA1",
            "FCVT.D.H FA0, FA1",
            "FCVT.H.D FA0, FA1",
            "FCVT.H.S FA0, FA1",
            "FCVT.H.W FA0, A1",
            "FCVT.H.WU FA0, A1",
            "FCVT.S.H FA0, FA1",
            "FCVT.W.H A0, FA1",
            "FCVT.WU.H A0, FA1",
            "FDIV.H FA0, FA1, FA2",
            "FEQ.H A0, FA1, FA2",
            "FLE.H A0, FA1, FA2",
            "FLI.H FA0, 1.0",
            "FLT.H A0, FA1, FA2",
            "FMADD.H FA0, FA1, FA2, FA3",
            "FMAX.H FA0, FA1, FA2",
            "FMIN.H FA0, FA1, FA2",
            "FMSUB.H FA0, FA1, FA2, FA3",
            "FMUL.H FA0, FA1, FA2",
            "FMV.H.X FA0, A1",
            "FMV.X.H A0, FA1",
            "FNMADD.H FA0, FA1, FA2, FA3",
            "FNMSUB.H FA0, FA1, FA2, FA3",
            "FSGNJ.H FA0, FA1, FA2",
            "FSGNJN.H FA0, FA1, FA2",
            "FSGNJX.H FA0, FA1, FA2",
            "FSQRT.H FA0, FA1",
            "FSUB.H FA0, FA1, FA2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
            "FADD.H", "FCLASS.H", "FCVT.D.H", "FCVT.H.D", "FCVT.H.S", "FCVT.H.W", "FCVT.H.WU",
            "FCVT.S.H", "FCVT.W.H", "FCVT.WU.H", "FDIV.H", "FEQ.H", "FLE.H", "FLI.H", "FLT.H",
            "FMADD.H", "FMAX.H", "FMIN.H", "FMSUB.H", "FMUL.H", "FMV.H.X", "FMV.X.H", "FNMADD.H",
            "FNMSUB.H", "FSGNJ.H", "FSGNJN.H", "FSGNJX.H", "FSQRT.H", "FSUB.H",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvbbAllDye() {
        // Every new Zvbb word the probe
        // verified this round (probe-zvbb188.py,
        // verified-table-zvbb188.txt): 13 words,
        // all dotted — count / rotate / reverse
        // / widening shift (vclz.v / vctz.v /
        // vcpop.v / vrol.vv / vrol.vx /
        // vror.vi / vror.vv / vror.vx /
        // vwsll.vv / vwsll.vx / vwsll.vi /
        // vbrev8.v / vrev8.v). vclmul /
        // vclmulh are Zvbc words and vghsh /
        // vgmul are Zvkg words, not Zvbb —
        // they are not in this list.
        // Each word on its own line, in its
        // real operand form; the count below
        // catches any drift between the probe
        // and this test.
        val words = listOf(
        "vbrev8.v", "vclz.v", "vcpop.v", "vctz.v", "vrev8.v", "vrol.vv", "vrol.vx", "vror.vi",
        "vror.vv", "vror.vx", "vwsll.vi", "vwsll.vv", "vwsll.vx",
        )
        assertEquals(13, words.size)
        val text = listOf(
            "vbrev8.v v1, v2",
            "vclz.v v1, v2",
            "vcpop.v v1, v2",
            "vctz.v v1, v2",
            "vrev8.v v1, v2",
            "vrol.vv v1, v2, v3",
            "vrol.vx v1, v2, a0",
            "vror.vi v1, v2, 3",
            "vror.vv v1, v2, v3",
            "vror.vx v1, v2, a0",
            "vwsll.vi v1, v2, 3",
            "vwsll.vv v1, v2, v3",
            "vwsll.vx v1, v2, a0",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvbbNotDyed() {
        // Near-miss spellings that do not assemble
        // (probe-zvbb188.py boundary): stem-changed
        // forms and bare stems dye nothing at all —
        // they are asserted bare, with no operands,
        // so the zero-Keyword check is not polluted
        // by the v1 / v2 / v3 / a0 registers. The +x
        // forms dye nothing at all either — the
        // dotted scan checks the whole dot-suffix
        // segment ("vclz.vx" as one lookup, not
        // "vclz.v" plus "x"), so a +x form misses
        // the dotted table entirely and falls through
        // to the plain stem lookup, and "vclz" /
        // "vrol" / "vwsll" / "vbrev8" / "vrev8" are
        // not plain mnemonics. (The v0.1.186
        // scratch-probe rule: whole word not in the
        // table and stem not a plain mnemonic means
        // the whole string dyes nothing.)
        // The Zvkg words (vghsh.vv / vgmul.vv)
        // used to be in this block too, but
        // v0.1.190 puts them in the table, so
        // they dye now and are asserted in
        // riscvZvkgAllDye instead. The Zvbc words
        // (vclmul.vv / vclmul.vx / vclmulh.vv /
        // vclmulh.vx) used to be in this block
        // too, but v0.1.189 puts them in the
        // table, so they dye now and are asserted
        // in riscvZvbcAllDye instead. The V / F
        // words already in the table (vadd.vv / vadd.vx /
        // fadd.s) still dye — vrol.vv / vrol.vx are
        // different words from vadd.vv / vadd.vx, not
        // repeats.
        val stemText = listOf(
        "vclzx.v", "vrolx.vv", "vwsllx.vv", "vbrevx8.v", "vrevx8.v", "vrol", "vwsll", "vclz",
        ).joinToString("\n")
        val stemSpans = highlightAssembly(stemText)
        assertTrue(
            stemSpans.none { it.kind == PythonSpanKind.Keyword }
        )
        val prefixText = listOf(
        "vclz.vx v1, v2",
        "vrol.vvx v1, v2, v3",
        "vwsll.vix v1, v2, 3",
        "vbrev8.vx v1, v2",
        "vrev8.vx v1, v2",
        ).joinToString("\n")
        val prefixSpans = highlightAssembly(prefixText)
        for ((whole, prefix) in listOf(
            "vclz.vx" to "vclz.v",
            "vrol.vvx" to "vrol.vv",
            "vwsll.vix" to "vwsll.vi",
            "vbrev8.vx" to "vbrev8.v",
            "vrev8.vx" to "vrev8.v",
        )) {
            assertTrue(
                prefixSpans.none {
                    prefixText.substring(it.start, it.end) == whole
                }
            )
            assertTrue(
                prefixSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        prefixText.substring(it.start, it.end) == prefix
                }
            )
        }
        val plainText = "vadd.vv v1, v2, v3\nvadd.vx v1, v2, a0\nfadd.s fa0, fa1, fa2"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvbbSample() {
        // One small Zvbb routine, end to end,
        // in the shape of test-highlight-zvbb.s:
        // the 13 new words in their real operand
        // forms, vadd.vv / vadd.vx / fadd.s /
        // add / sub already in the table, plus
        // a label, registers, a string and a
        // comment — and the directives stay plain.
        // v1 / v2 / v3 / a0 / a1 / a2 / fa0 /
        // fa1 / fa2 are the only registers in
        // this text, so only they are asserted.
        val text = """
            .text
            .globl zvbb_demo
        zvbb_demo:
            vbrev8.v v1, v2
            vclz.v v1, v2
            vcpop.v v1, v2
            vctz.v v1, v2
            vrev8.v v1, v2
            vrol.vv v1, v2, v3
            vrol.vx v1, v2, a0
            vror.vi v1, v2, 3
            vror.vv v1, v2, v3
            vror.vx v1, v2, a0
            vwsll.vi v1, v2, 3
            vwsll.vv v1, v2, v3
            vwsll.vx v1, v2, a0
            vadd.vv v1, v2, v3
            vadd.vx v1, v2, a0
            fadd.s fa0, fa1, fa2
            add a0, a1, a2
            sub a0, a1, a2
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf(
            "zvbb_demo", "vbrev8.v", "vclz.v", "vcpop.v", "vctz.v", "vrev8.v", "vrol.vv",
            "vrol.vx", "vror.vi", "vror.vv", "vror.vx", "vwsll.vi", "vwsll.vv", "vwsll.vx",
            "vadd.vv", "vadd.vx", "fadd.s", "add", "sub", "ret",
            "v1", "v2", "v3", "a0", "a1", "a2", "fa0", "fa1", "fa2",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun riscvZvbbCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-zvbb188.py
        // boundary, 13/13 uppercase assemble):
        // VCLZ.V / VROL.VV / VWSLL.VI / VBREV8.V
        // dye just like their lowercase
        // spellings.
        val text = listOf(
            "VBREV8.V V1, V2",
            "VCLZ.V V1, V2",
            "VCPOP.V V1, V2",
            "VCTZ.V V1, V2",
            "VREV8.V V1, V2",
            "VROL.VV V1, V2, V3",
            "VROL.VX V1, V2, A0",
            "VROR.VI V1, V2, 3",
            "VROR.VV V1, V2, V3",
            "VROR.VX V1, V2, A0",
            "VWSLL.VI V1, V2, 3",
            "VWSLL.VV V1, V2, V3",
            "VWSLL.VX V1, V2, A0",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
            "VBREV8.V", "VCLZ.V", "VCPOP.V", "VCTZ.V", "VREV8.V", "VROL.VV", "VROL.VX",
            "VROR.VI", "VROR.VV", "VROR.VX", "VWSLL.VI", "VWSLL.VV", "VWSLL.VX",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvbcAllDye() {
        // Every new Zvbc word the probe
        // verified this round (probe-zvbc189.py,
        // verified-table-zvbc189.txt): 4 words,
        // all dotted — carryless multiply
        // (vclmul.vv / vclmul.vx /
        // vclmulh.vv / vclmulh.vx). vghsh /
        // vgmul are Zvkg words, not Zvbc —
        // they are not in this list.
        // Each word on its own line, in its
        // real operand form; the count below
        // catches any drift between the probe
        // and this test. The V / F / base
        // words already in the table (vadd.vv /
        // vadd.vx / fadd.s / add / sub) still
        // dye — vclmul.vv / vclmul.vx are
        // different words from vadd.vv /
        // vadd.vx, not repeats.
        val words = listOf(
        "vclmul.vv", "vclmul.vx", "vclmulh.vv", "vclmulh.vx",
        )
        assertEquals(4, words.size)
        val text = listOf(
            "vclmul.vv v1, v2, v3",
            "vclmul.vx v1, v2, a0",
            "vclmulh.vv v1, v2, v3",
            "vclmulh.vx v1, v2, a0",
            "vadd.vv v1, v2, v3",
            "vadd.vx v1, v2, a0",
            "fadd.s fa0, fa1, fa2",
            "add a0, a1, a2",
            "sub a0, a1, a2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s", "add", "sub")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvbcNotDyed() {
        // Near-miss spellings that do not assemble
        // (probe-zvbc189.py boundary): stem-changed
        // forms and bare stems dye nothing at all —
        // they are asserted bare, with no operands,
        // so the zero-Keyword check is not polluted
        // by the v1 / v2 / v3 / a0 registers. The +x
        // forms dye nothing at all either — the
        // dotted scan checks the whole dot-suffix
        // segment ("vclmul.vvx" as one lookup, not
        // "vclmul.vv" plus "x"), so a +x form misses
        // the dotted table entirely and falls through
        // to the plain stem lookup, and "vclmul" /
        // "vclmulh" are not plain mnemonics. (The
        // v0.1.186 scratch-probe rule: whole word
        // not in the table and stem not a plain
        // mnemonic means the whole string dyes
        // nothing.) The .vi forms do not exist
        // (vclmul.vi / vclmulh.vi do not assemble)
        // and dye nothing either. The Zvkg words
        // (vghsh.vv / vgmul.vv) used to be in
        // this block too, but v0.1.190 puts them
        // in the table, so they dye now and are
        // asserted in riscvZvkgAllDye instead.
        // The V / F
        // words already in the table (vadd.vv /
        // vadd.vx / fadd.s) still dye.
        val stemText = listOf(
        "vclmulx.vv", "vclmulhx.vv", "vclmul", "vclmulh",
        ).joinToString("\n")
        val stemSpans = highlightAssembly(stemText)
        assertTrue(
            stemSpans.none { it.kind == PythonSpanKind.Keyword }
        )
        val prefixText = listOf(
        "vclmul.vvx v1, v2, v3",
        "vclmul.vxx v1, v2, a0",
        "vclmulh.vvx v1, v2, v3",
        "vclmulh.vxx v1, v2, a0",
        "vclmul.vi v1, v2, 3",
        "vclmulh.vi v1, v2, 3",
        ).joinToString("\n")
        val prefixSpans = highlightAssembly(prefixText)
        for ((whole, prefix) in listOf(
            "vclmul.vvx" to "vclmul.vv",
            "vclmul.vxx" to "vclmul.vx",
            "vclmulh.vvx" to "vclmulh.vv",
            "vclmulh.vxx" to "vclmulh.vx",
            "vclmul.vi" to "vclmul.vv",
            "vclmulh.vi" to "vclmulh.vv",
        )) {
            assertTrue(
                prefixSpans.none {
                    prefixText.substring(it.start, it.end) == whole
                }
            )
            assertTrue(
                prefixSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        prefixText.substring(it.start, it.end) == prefix
                }
            )
        }
        val plainText = "vadd.vv v1, v2, v3\nvadd.vx v1, v2, a0\nfadd.s fa0, fa1, fa2"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvbcSample() {
        // One small Zvbc routine, end to end,
        // in the shape of test-highlight-zvbc.s:
        // the 4 new words in their real operand
        // forms, vadd.vv / vadd.vx / fadd.s /
        // add / sub already in the table, plus
        // a label, registers, a string and a
        // comment — and the directives stay plain.
        // v1 / v2 / v3 / a0 / a1 / a2 / fa0 /
        // fa1 / fa2 are the only registers in
        // this text, so only they are asserted.
        val text = """
            .text
            .globl zvbc_demo
        zvbc_demo:
            vclmul.vv v1, v2, v3
            vclmul.vx v1, v2, a0
            vclmulh.vv v1, v2, v3
            vclmulh.vx v1, v2, a0
            vadd.vv v1, v2, v3
            vadd.vx v1, v2, a0
            fadd.s fa0, fa1, fa2
            add a0, a1, a2
            sub a0, a1, a2
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf(
            "zvbc_demo", "vclmul.vv", "vclmul.vx", "vclmulh.vv", "vclmulh.vx",
            "vadd.vv", "vadd.vx", "fadd.s", "add", "sub", "ret",
            "v1", "v2", "v3", "a0", "a1", "a2", "fa0", "fa1", "fa2",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun riscvZvbcCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-zvbc189.py
        // boundary, 4/4 uppercase assemble):
        // VCLMUL.VV / VCLMUL.VX / VCLMULH.VV /
        // VCLMULH.VX dye just like their
        // lowercase spellings.
        val text = listOf(
            "VCLMUL.VV V1, V2, V3",
            "VCLMUL.VX V1, V2, A0",
            "VCLMULH.VV V1, V2, V3",
            "VCLMULH.VX V1, V2, A0",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
            "VCLMUL.VV", "VCLMUL.VX", "VCLMULH.VV", "VCLMULH.VX",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvkgAllDye() {
        // Every new Zvkg word the probe
        // verified this round (probe-zvkg190.py,
        // verified-table-zvkg190.txt): 2 words,
        // all dotted — vector GHASH
        // (vghsh.vv / vgmul.vv). Each word on
        // its own line, in its real operand
        // form; the count below catches any
        // drift between the probe and this test.
        // The two words take different operand
        // counts — vghsh.vv takes three
        // (vghsh.vv v1, v2, v3) and vgmul.vv
        // takes two (vgmul.vv v1, v2) — and the
        // wrong-count lines below still dye:
        // the scanner only looks at the word,
        // not the operand count (the assembler
        // is the one that rejects them). The V /
        // F / base words already in the table
        // (vadd.vv / vadd.vx / fadd.s / add /
        // sub) still dye — vghsh.vv / vgmul.vv
        // are different words from vadd.vv /
        // vadd.vx, not repeats.
        val words = listOf(
        "vghsh.vv", "vgmul.vv",
        )
        assertEquals(2, words.size)
        val text = listOf(
            "vghsh.vv v1, v2, v3",
            "vgmul.vv v1, v2",
            "vgmul.vv v1, v2, v3",
            "vghsh.vv v1, v2",
            "vadd.vv v1, v2, v3",
            "vadd.vx v1, v2, a0",
            "fadd.s fa0, fa1, fa2",
            "add a0, a1, a2",
            "sub a0, a1, a2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s", "add", "sub")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvkgNotDyed() {
        // Near-miss spellings that do not assemble
        // (probe-zvkg190.py boundary): stem-changed
        // forms and bare stems dye nothing at all —
        // they are asserted bare, with no operands,
        // so the zero-Keyword check is not polluted
        // by the v1 / v2 / v3 / a0 registers. The +x
        // forms dye nothing at all either — the
        // dotted scan checks the whole dot-suffix
        // segment ("vghsh.vvx" as one lookup, not
        // "vghsh.vv" plus "x"), so a +x form misses
        // the dotted table entirely and falls through
        // to the plain stem lookup, and "vghsh" /
        // "vgmul" are not plain mnemonics. (The
        // v0.1.186 scratch-probe rule: whole word
        // not in the table and stem not a plain
        // mnemonic means the whole string dyes
        // nothing.) The .vx / .vi forms do not exist
        // (vghsh.vx / vgmul.vx / vghsh.vi / vgmul.vi
        // do not assemble) and dye nothing either.
        // The wrong operand counts do NOT belong
        // here — vgmul.vv with three operands and
        // vghsh.vv with two still dye the word
        // (the scanner does not count operands),
        // so they are asserted in riscvZvkgAllDye
        // instead. The V / F words already in the
        // table (vadd.vv / vadd.vx / fadd.s) still
        // dye.
        val stemText = listOf(
        "vghshx.vv", "vgmulx.vv", "vghsh", "vgmul",
        ).joinToString("\n")
        val stemSpans = highlightAssembly(stemText)
        assertTrue(
            stemSpans.none { it.kind == PythonSpanKind.Keyword }
        )
        val prefixText = listOf(
        "vghsh.vvx v1, v2, v3",
        "vgmul.vvx v1, v2",
        "vghsh.vx v1, v2, a0",
        "vgmul.vx v1, v2, a0",
        "vghsh.vi v1, v2, 3",
        "vgmul.vi v1, v2, 3",
        ).joinToString("\n")
        val prefixSpans = highlightAssembly(prefixText)
        for ((whole, prefix) in listOf(
            "vghsh.vvx" to "vghsh.vv",
            "vgmul.vvx" to "vgmul.vv",
            "vghsh.vx" to "vghsh.vv",
            "vgmul.vx" to "vgmul.vv",
            "vghsh.vi" to "vghsh.vv",
            "vgmul.vi" to "vgmul.vv",
        )) {
            assertTrue(
                prefixSpans.none {
                    prefixText.substring(it.start, it.end) == whole
                }
            )
            assertTrue(
                prefixSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        prefixText.substring(it.start, it.end) == prefix
                }
            )
        }
        val plainText = "vadd.vv v1, v2, v3\nvadd.vx v1, v2, a0\nfadd.s fa0, fa1, fa2"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvkgSample() {
        // One small Zvkg routine, end to end,
        // in the shape of test-highlight-zvkg.s:
        // the 2 new words in their real operand
        // forms, vadd.vv / vadd.vx / fadd.s /
        // add / sub already in the table, plus
        // a label, registers, a string and a
        // comment — and the directives stay plain.
        // v1 / v2 / v3 / a0 / a1 / a2 / fa0 /
        // fa1 / fa2 are the only registers in
        // this text, so only they are asserted.
        val text = """
            .text
            .globl zvkg_demo
        zvkg_demo:
            vghsh.vv v1, v2, v3
            vgmul.vv v1, v2
            vadd.vv v1, v2, v3
            vadd.vx v1, v2, a0
            fadd.s fa0, fa1, fa2
            add a0, a1, a2
            sub a0, a1, a2
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf(
            "zvkg_demo", "vghsh.vv", "vgmul.vv",
            "vadd.vv", "vadd.vx", "fadd.s", "add", "sub", "ret",
            "v1", "v2", "v3", "a0", "a1", "a2", "fa0", "fa1", "fa2",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun riscvZvkgCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-zvkg190.py
        // boundary, 2/2 uppercase assemble):
        // VGHSH.VV / VGMUL.VV dye just like their
        // lowercase spellings.
        val text = listOf(
            "VGHSH.VV V1, V2, V3",
            "VGMUL.VV V1, V2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
            "VGHSH.VV", "VGMUL.VV",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvknAllDye() {
        // Every new Zvkn word the probe
        // verified this round (probe-zvkn191.py,
        // verified-table-zvkn191.txt): 10 words,
        // all dotted — vector AES
        // (vaesdf / vaesdm / vaesef / vaesem in
        // .vv and .vs forms, vaeskf1 / vaeskf2
        // in .vi form). Each word on its own
        // line, in its real operand form; the
        // count below catches any drift between
        // the probe and this test. The forms
        // take different operand counts — the
        // .vv and .vs forms take two
        // (vaesdf.vv v1, v2) and the .vi forms
        // take three, the third an immediate
        // round number (vaeskf1.vi v1, v2, 0) —
        // and the wrong-count lines below still
        // dye: the scanner only looks at the
        // word, not the operand count (the
        // assembler is the one that rejects
        // them). The V / F / base words already
        // in the table (vadd.vv / vadd.vx /
        // fadd.s / add / sub) still dye —
        // vaesdf.vv / vaesdf.vs are different
        // words from vadd.vv / vadd.vx, not
        // repeats.
        val words = listOf(
        "vaesdf.vs", "vaesdf.vv", "vaesdm.vs", "vaesdm.vv", "vaesef.vs", "vaesef.vv", "vaesem.vs", "vaesem.vv",
        "vaeskf1.vi", "vaeskf2.vi",
        )
        assertEquals(10, words.size)
        val text = listOf(
            "vaesdf.vv v1, v2",
            "vaesdf.vs v1, v2",
            "vaesdm.vv v1, v2",
            "vaesdm.vs v1, v2",
            "vaesef.vv v1, v2",
            "vaesef.vs v1, v2",
            "vaesem.vv v1, v2",
            "vaesem.vs v1, v2",
            "vaeskf1.vi v1, v2, 0",
            "vaeskf2.vi v1, v2, 0",
            "vaesdf.vv v1, v2, v3",
            "vaeskf1.vi v1, v2",
            "vadd.vv v1, v2, v3",
            "vadd.vx v1, v2, a0",
            "fadd.s fa0, fa1, fa2",
            "add a0, a1, a2",
            "sub a0, a1, a2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s", "add", "sub")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvknNotDyed() {
        // Near-miss spellings that do not assemble
        // (probe-zvkn191.py boundary): stem-changed
        // forms and bare stems dye nothing at all —
        // they are asserted bare, with no operands,
        // so the zero-Keyword check is not polluted
        // by the v1 / v2 registers. The +x
        // forms dye nothing at all either — the
        // dotted scan checks the whole dot-suffix
        // segment ("vaesdf.vvx" as one lookup, not
        // "vaesdf.vv" plus "x"), so a +x form misses
        // the dotted table entirely and falls through
        // to the plain stem lookup, and "vaesdf" /
        // "vaeskf1" are not plain mnemonics. (The
        // v0.1.186 scratch-probe rule: whole word
        // not in the table and stem not a plain
        // mnemonic means the whole string dyes
        // nothing.) The .vx forms do not exist
        // (vaesdf.vx / vaesdm.vx / vaesef.vx /
        // vaesem.vx do not assemble) and dye nothing
        // either. The Zvknhb SHA words
        // (vsha2ms.vv / vsha2ch.vv / vsha2cl.vv)
        // entered the table in v0.1.193
        // (probe-zvknhb193.py), so they dye now
        // and are asserted in riscvZvknhbAllDye
        // instead; vandn.vv / vandn.vx (Zvkb)
        // entered the table in v0.1.194
        // (probe-zvkb194.py), so they dye now
        // and are asserted in riscvZvkbAllDye
        // instead. The wrong operand counts
        // do NOT belong here — vaesdf.vv with three
        // operands and vaeskf1.vi with two still dye
        // the word (the scanner does not count
        // operands), so they are asserted in
        // riscvZvknAllDye instead. The V / F words
        // already in the table (vadd.vv / vadd.vx /
        // fadd.s) still dye.
        val stemText = listOf(
        "vaesdfx.vv", "vaeskf1x.vi", "vaesdf", "vaesdm", "vaesef", "vaesem", "vaeskf1", "vaeskf2",
        ).joinToString("\n")
        val stemSpans = highlightAssembly(stemText)
        assertTrue(
            stemSpans.none { it.kind == PythonSpanKind.Keyword }
        )
        val prefixText = listOf(
        "vaesdf.vvx v1, v2",
        "vaesdm.vvx v1, v2",
        "vaesef.vvx v1, v2",
        "vaesem.vvx v1, v2",
        "vaeskf1.vix v1, v2, 0",
        "vaeskf2.vix v1, v2, 0",
        "vaesdf.vx v1, v2, a0",
        "vaesdm.vx v1, v2, a0",
        "vaesef.vx v1, v2, a0",
        "vaesem.vx v1, v2, a0",
        ).joinToString("\n")
        val prefixSpans = highlightAssembly(prefixText)
        for ((whole, prefix) in listOf(
            "vaesdf.vvx" to "vaesdf.vv",
            "vaesdm.vvx" to "vaesdm.vv",
            "vaesef.vvx" to "vaesef.vv",
            "vaesem.vvx" to "vaesem.vv",
            "vaeskf1.vix" to "vaeskf1.vi",
            "vaeskf2.vix" to "vaeskf2.vi",
            "vaesdf.vx" to "vaesdf.vv",
            "vaesdm.vx" to "vaesdm.vv",
            "vaesef.vx" to "vaesef.vv",
            "vaesem.vx" to "vaesem.vv",
        )) {
            assertTrue(
                prefixSpans.none {
                    prefixText.substring(it.start, it.end) == whole
                }
            )
            assertTrue(
                prefixSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        prefixText.substring(it.start, it.end) == prefix
                }
            )
        }
        val plainText = "vadd.vv v1, v2, v3\nvadd.vx v1, v2, a0\nfadd.s fa0, fa1, fa2"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvknSample() {
        // One small Zvkn routine, end to end,
        // in the shape of test-highlight-zvkn.s:
        // the 10 new words in their real operand
        // forms, vadd.vv / vadd.vx / fadd.s /
        // add / sub already in the table, plus
        // a label, registers, a string and a
        // comment — and the directives stay plain.
        // v1 / v2 / a0 / a1 / a2 / fa0 /
        // fa1 / fa2 are the only registers in
        // this text, so only they are asserted.
        val text = """
            .text
            .globl zvkn_demo
        zvkn_demo:
            vaesdf.vv v1, v2
            vaesdf.vs v1, v2
            vaesdm.vv v1, v2
            vaesdm.vs v1, v2
            vaesef.vv v1, v2
            vaesef.vs v1, v2
            vaesem.vv v1, v2
            vaesem.vs v1, v2
            vaeskf1.vi v1, v2, 0
            vaeskf2.vi v1, v2, 0
            vadd.vv v1, v2, v3
            vadd.vx v1, v2, a0
            fadd.s fa0, fa1, fa2
            add a0, a1, a2
            sub a0, a1, a2
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf(
            "zvkn_demo", "vaesdf.vv", "vaesdf.vs", "vaesdm.vv", "vaesdm.vs",
            "vaesef.vv", "vaesef.vs", "vaesem.vv", "vaesem.vs",
            "vaeskf1.vi", "vaeskf2.vi",
            "vadd.vv", "vadd.vx", "fadd.s", "add", "sub", "ret",
            "v1", "v2", "v3", "a0", "a1", "a2", "fa0", "fa1", "fa2",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun riscvZvknCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-zvkn191.py
        // boundary, 10/10 uppercase assemble):
        // VAESDF.VV / VAESDF.VS / VAESDM.VV /
        // VAESDM.VS / VAESEF.VV / VAESEF.VS /
        // VAESEM.VV / VAESEM.VS / VAESKF1.VI /
        // VAESKF2.VI dye just like their
        // lowercase spellings.
        val text = listOf(
            "VAESDF.VV V1, V2",
            "VAESDF.VS V1, V2",
            "VAESDM.VV V1, V2",
            "VAESDM.VS V1, V2",
            "VAESEF.VV V1, V2",
            "VAESEF.VS V1, V2",
            "VAESEM.VV V1, V2",
            "VAESEM.VS V1, V2",
            "VAESKF1.VI V1, V2, 0",
            "VAESKF2.VI V1, V2, 0",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
            "VAESDF.VV", "VAESDF.VS", "VAESDM.VV", "VAESDM.VS",
            "VAESEF.VV", "VAESEF.VS", "VAESEM.VV", "VAESEM.VS",
            "VAESKF1.VI", "VAESKF2.VI",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvksAllDye() {
        // Every new Zvks word the probe
        // verified this round (probe-zvks192.py,
        // verified-table-zvks192.txt): 4 words,
        // all dotted — vector ShangMi
        // (vsm4r.vs / vsm4k.vi in Zvksed, SM4;
        // vsm3me.vv / vsm3c.vi in Zvksh, SM3).
        // Each word on its own line, in its real
        // operand form; the count below catches
        // any drift between the probe and this
        // test. The forms take different operand
        // counts — vsm4r.vs takes two
        // (vsm4r.vs v1, v2), vsm3me.vv takes
        // three (vsm3me.vv v1, v2, v3) and the
        // .vi forms take three, the third an
        // immediate (vsm4k.vi v1, v2, 0) — and
        // the wrong-count lines below still dye:
        // the scanner only looks at the word,
        // not the operand count (the assembler
        // is the one that rejects them). The V /
        // F / base words already in the table
        // (vadd.vv / vadd.vx / fadd.s / add /
        // sub) still dye.
        val words = listOf(
        "vsm4r.vs", "vsm4k.vi", "vsm3me.vv", "vsm3c.vi",
        )
        assertEquals(4, words.size)
        val text = listOf(
            "vsm4r.vs v1, v2",
            "vsm4k.vi v1, v2, 0",
            "vsm3me.vv v1, v2, v3",
            "vsm3c.vi v1, v2, 0",
            "vsm4r.vs v1, v2, v3",
            "vsm3me.vv v1, v2",
            "vsm4k.vi v1, v2",
            "vadd.vv v1, v2, v3",
            "vadd.vx v1, v2, a0",
            "fadd.s fa0, fa1, fa2",
            "add a0, a1, a2",
            "sub a0, a1, a2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s", "add", "sub")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvksNotDyed() {
        // Near-miss spellings that do not assemble
        // (probe-zvks192.py boundary): stem-changed
        // forms and bare stems dye nothing at all —
        // they are asserted bare, with no operands,
        // so the zero-Keyword check is not polluted
        // by the v1 / v2 registers. The +x
        // forms dye nothing at all either — the
        // dotted scan checks the whole dot-suffix
        // segment ("vsm4r.vsx" as one lookup, not
        // "vsm4r.vs" plus "x"), so a +x form misses
        // the dotted table entirely and falls through
        // to the plain stem lookup, and "vsm4r" /
        // "vsm4k" / "vsm3me" / "vsm3c" are not plain
        // mnemonics. (The v0.1.186 scratch-probe
        // rule: whole word not in the table and stem
        // not a plain mnemonic means the whole string
        // dyes nothing.) vsm4r.vv does not exist
        // (vsm4r is .vs only) and dyes nothing. The
        // Zvknhb SHA words (vsha2ms.vv / vsha2ch.vv /
        // vsha2cl.vv) do not assemble under _zvks,
        // but they entered the table in v0.1.193
        // (probe-zvknhb193.py), so they dye now
        // and are asserted in riscvZvknhbAllDye
        // instead; the vsha256 / vsha512 names
        // (vsha256sig0.vv / vsha512sum0r.vv) do not
        // exist as vector instructions at all;
        // vandn.vv / vandn.vx (Zvkb) entered
        // the table in v0.1.194
        // (probe-zvkb194.py), so they dye now
        // and are asserted in riscvZvkbAllDye
        // instead — the rest dye nothing.
        // The wrong operand
        // counts do NOT belong here — vsm4r.vs with
        // three operands, vsm3me.vv with two and
        // vsm4k.vi with two still dye the word (the
        // scanner does not count operands), so they
        // are asserted in riscvZvksAllDye instead.
        // The V / F words already in the table
        // (vadd.vv / vadd.vx / fadd.s) still dye.
        val stemText = listOf(
        "vsm4rx.vs", "vsm3mex.vv", "vsm4r", "vsm4k", "vsm3me", "vsm3c",
        ).joinToString("\n")
        val stemSpans = highlightAssembly(stemText)
        assertTrue(
            stemSpans.none { it.kind == PythonSpanKind.Keyword }
        )
        val prefixText = listOf(
        "vsm4r.vsx v1, v2",
        "vsm4k.vix v1, v2, 0",
        "vsm3me.vvx v1, v2, v3",
        "vsm3c.vix v1, v2, 0",
        "vsm4r.vv v1, v2, v3",
        "vsha256sig0.vv v1, v2",
        "vsha512sum0r.vv v1, v2",
        ).joinToString("\n")
        val prefixSpans = highlightAssembly(prefixText)
        for ((whole, prefix) in listOf(
            "vsm4r.vsx" to "vsm4r.vs",
            "vsm4k.vix" to "vsm4k.vi",
            "vsm3me.vvx" to "vsm3me.vv",
            "vsm3c.vix" to "vsm3c.vi",
        )) {
            assertTrue(
                prefixSpans.none {
                    prefixText.substring(it.start, it.end) == whole
                }
            )
            assertTrue(
                prefixSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        prefixText.substring(it.start, it.end) == prefix
                }
            )
        }
        for (whole in listOf(
            "vsm4r.vv",
            "vsha256sig0.vv", "vsha512sum0r.vv",
        )) {
            assertTrue(
                prefixSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        prefixText.substring(it.start, it.end) == whole
                }
            )
        }
        val plainText = "vadd.vv v1, v2, v3\nvadd.vx v1, v2, a0\nfadd.s fa0, fa1, fa2"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvksSample() {
        // One small Zvks routine, end to end,
        // in the shape of test-highlight-zvks.s:
        // the 4 new words in their real operand
        // forms, vadd.vv / vadd.vx / fadd.s /
        // add / sub already in the table, plus
        // a label, registers, a string and a
        // comment — and the directives stay plain.
        // v1 / v2 / v3 / a0 / a1 / a2 / fa0 /
        // fa1 / fa2 are the only registers in
        // this text, so only they are asserted.
        val text = """
            .text
            .globl zvks_demo
        zvks_demo:
            vsm4r.vs v1, v2
            vsm4k.vi v1, v2, 0
            vsm3me.vv v1, v2, v3
            vsm3c.vi v1, v2, 0
            vadd.vv v1, v2, v3
            vadd.vx v1, v2, a0
            fadd.s fa0, fa1, fa2
            add a0, a1, a2
            sub a0, a1, a2
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf(
            "zvks_demo", "vsm4r.vs", "vsm4k.vi", "vsm3me.vv", "vsm3c.vi",
            "vadd.vv", "vadd.vx", "fadd.s", "add", "sub", "ret",
            "v1", "v2", "v3", "a0", "a1", "a2", "fa0", "fa1", "fa2",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun riscvZvksCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-zvks192.py
        // boundary, 4/4 uppercase assemble):
        // VSM4R.VS / VSM4K.VI / VSM3ME.VV /
        // VSM3C.VI dye just like their
        // lowercase spellings.
        val text = listOf(
            "VSM4R.VS V1, V2",
            "VSM4K.VI V1, V2, 0",
            "VSM3ME.VV V1, V2, V3",
            "VSM3C.VI V1, V2, 0",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
            "VSM4R.VS", "VSM4K.VI", "VSM3ME.VV", "VSM3C.VI",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvknhbAllDye() {
        // Every new Zvknhb word the probe
        // verified this round (probe-zvknhb193.py,
        // verified-table-zvknhb193.txt): 3 words,
        // all dotted — vector SHA-256
        // (vsha2ms.vv / vsha2ch.vv / vsha2cl.vv).
        // Each word on its own line, in its real
        // operand form; the count below catches
        // any drift between the probe and this
        // test. All three take three operands
        // (vsha2ms.vv v1, v2, v3) — and the
        // wrong-count line below still dyes:
        // the scanner only looks at the word,
        // not the operand count (the assembler
        // is the one that rejects it). The V /
        // F / base words already in the table
        // (vadd.vv / vadd.vx / fadd.s / add /
        // sub) still dye.
        val words = listOf(
        "vsha2ms.vv", "vsha2ch.vv", "vsha2cl.vv",
        )
        assertEquals(3, words.size)
        val text = listOf(
            "vsha2ms.vv v1, v2, v3",
            "vsha2ch.vv v1, v2, v3",
            "vsha2cl.vv v1, v2, v3",
            "vsha2ms.vv v1, v2",
            "vadd.vv v1, v2, v3",
            "vadd.vx v1, v2, a0",
            "fadd.s fa0, fa1, fa2",
            "add a0, a1, a2",
            "sub a0, a1, a2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s", "add", "sub")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvknhbNotDyed() {
        // Near-miss spellings that do not assemble
        // (probe-zvknhb193.py boundary): stem-changed
        // forms and bare stems dye nothing at all —
        // they are asserted bare, with no operands,
        // so the zero-Keyword check is not polluted
        // by the v1 / v2 registers. The +x
        // forms dye nothing at all either — the
        // dotted scan checks the whole dot-suffix
        // segment ("vsha2ms.vvx" as one lookup, not
        // "vsha2ms.vv" plus "x"), so a +x form misses
        // the dotted table entirely and falls through
        // to the plain stem lookup, and "vsha2ms" /
        // "vsha2ch" / "vsha2cl" are not plain
        // mnemonics. (The v0.1.186 scratch-probe
        // rule: whole word not in the table and stem
        // not a plain mnemonic means the whole string
        // dyes nothing.) The .vs / .vx forms do not
        // exist (vsha2ms.vs / vsha2ch.vs /
        // vsha2cl.vs / vsha2ms.vx do not assemble)
        // and dye nothing. vsha2c.vv does not exist
        // as an instruction anywhere; the vsha256 /
        // vsha512 names (vsha256sig0.vv /
        // vsha512sum0r.vv) do not exist as vector
        // instructions at all; vandn.vv / vandn.vx
        // (Zvkb) entered the table in v0.1.194
        // (probe-zvkb194.py), so they dye now and
        // are asserted in riscvZvkbAllDye instead.
        // The wrong operand counts do NOT belong
        // here — vsha2ms.vv
        // with two operands still dyes the word (the
        // scanner does not count operands), so it is
        // asserted in riscvZvknhbAllDye instead.
        // The V / F words already in the table
        // (vadd.vv / vadd.vx / fadd.s) still dye.
        val stemText = listOf(
        "vsha2msx.vv", "vsha2chx.vv", "vsha2ms", "vsha2ch", "vsha2cl",
        ).joinToString("\n")
        val stemSpans = highlightAssembly(stemText)
        assertTrue(
            stemSpans.none { it.kind == PythonSpanKind.Keyword }
        )
        val prefixText = listOf(
        "vsha2ms.vvx v1, v2, v3",
        "vsha2ch.vvx v1, v2, v3",
        "vsha2cl.vvx v1, v2, v3",
        "vsha2ms.vs v1, v2",
        "vsha2ch.vs v1, v2",
        "vsha2cl.vs v1, v2",
        "vsha2ms.vx v1, v2, a0",
        "vsha2c.vv v1, v2, v3",
        "vsha256sig0.vv v1, v2",
        "vsha512sum0r.vv v1, v2",
        ).joinToString("\n")
        val prefixSpans = highlightAssembly(prefixText)
        for ((whole, prefix) in listOf(
            "vsha2ms.vvx" to "vsha2ms.vv",
            "vsha2ch.vvx" to "vsha2ch.vv",
            "vsha2cl.vvx" to "vsha2cl.vv",
        )) {
            assertTrue(
                prefixSpans.none {
                    prefixText.substring(it.start, it.end) == whole
                }
            )
            assertTrue(
                prefixSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        prefixText.substring(it.start, it.end) == prefix
                }
            )
        }
        for (whole in listOf(
            "vsha2ms.vs", "vsha2ch.vs", "vsha2cl.vs", "vsha2ms.vx",
            "vsha2c.vv",
            "vsha256sig0.vv", "vsha512sum0r.vv",
        )) {
            assertTrue(
                prefixSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        prefixText.substring(it.start, it.end) == whole
                }
            )
        }
        val plainText = "vadd.vv v1, v2, v3\nvadd.vx v1, v2, a0\nfadd.s fa0, fa1, fa2"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvknhbSample() {
        // One small Zvknhb routine, end to end,
        // in the shape of test-highlight-zvknhb.s:
        // the 3 new words in their real operand
        // forms, vadd.vv / vadd.vx / fadd.s /
        // add / sub already in the table, plus
        // a label, registers, a string and a
        // comment — and the directives stay plain.
        // v1 / v2 / v3 / a0 / a1 / a2 / fa0 /
        // fa1 / fa2 are the only registers in
        // this text, so only they are asserted.
        val text = """
            .text
            .globl zvknhb_demo
        zvknhb_demo:
            vsha2ms.vv v1, v2, v3
            vsha2ch.vv v1, v2, v3
            vsha2cl.vv v1, v2, v3
            vadd.vv v1, v2, v3
            vadd.vx v1, v2, a0
            fadd.s fa0, fa1, fa2
            add a0, a1, a2
            sub a0, a1, a2
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf(
            "zvknhb_demo", "vsha2ms.vv", "vsha2ch.vv", "vsha2cl.vv",
            "vadd.vv", "vadd.vx", "fadd.s", "add", "sub", "ret",
            "v1", "v2", "v3", "a0", "a1", "a2", "fa0", "fa1", "fa2",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun riscvZvknhbCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-zvknhb193.py
        // boundary, 3/3 uppercase assemble):
        // VSHA2MS.VV / VSHA2CH.VV / VSHA2CL.VV
        // dye just like their lowercase spellings.
        val text = listOf(
            "VSHA2MS.VV V1, V2, V3",
            "VSHA2CH.VV V1, V2, V3",
            "VSHA2CL.VV V1, V2, V3",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
            "VSHA2MS.VV", "VSHA2CH.VV", "VSHA2CL.VV",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvkbAllDye() {
        // Every new Zvkb word the probe
        // verified this round (probe-zvkb194.py,
        // verified-table-zvkb194.txt): 3 words,
        // all dotted — the two vandn words
        // (vandn.vv / vandn.vx) plus the Zvbb
        // fill-in vbrev.v (a real Zvbb word
        // the v0.1.188 probe missed).
        // Each word on its own line, in its real
        // operand form; the count below catches
        // any drift between the probe and this
        // test. The vandn words take three
        // operands (vandn.vv v1, v2, v3) and
        // vbrev.v takes two (vbrev.v v1, v2) —
        // and the wrong-count lines below still
        // dye: the scanner only looks at the
        // word, not the operand count (the
        // assembler is the one that rejects it).
        // The V / F / base words already in the
        // table (vadd.vv / vadd.vx / fadd.s /
        // add / sub) still dye, and the seven
        // overlap words (vbrev8.v / vrev8.v /
        // vrol.vv / vrol.vx / vror.vv / vror.vx /
        // vror.vi) still dye.
        val words = listOf(
        "vandn.vv", "vandn.vx", "vbrev.v",
        )
        assertEquals(3, words.size)
        val text = listOf(
            "vandn.vv v1, v2, v3",
            "vandn.vx v1, v2, a0",
            "vbrev.v v1, v2",
            "vandn.vv v1, v2",
            "vbrev.v v1, v2, v3",
            "vbrev8.v v1, v2",
            "vrev8.v v1, v2",
            "vrol.vv v1, v2, v3",
            "vrol.vx v1, v2, a0",
            "vror.vv v1, v2, v3",
            "vror.vx v1, v2, a0",
            "vror.vi v1, v2, 3",
            "vadd.vv v1, v2, v3",
            "vadd.vx v1, v2, a0",
            "fadd.s fa0, fa1, fa2",
            "add a0, a1, a2",
            "sub a0, a1, a2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        for (word in listOf("vbrev8.v", "vrev8.v", "vrol.vv", "vrol.vx", "vror.vv", "vror.vx", "vror.vi", "vadd.vv", "vadd.vx", "fadd.s", "add", "sub")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvkbNotDyed() {
        // Near-miss spellings that do not assemble
        // (probe-zvkb194.py boundary): stem-changed
        // forms and bare stems dye nothing at all —
        // they are asserted bare, with no operands,
        // so the zero-Keyword check is not polluted
        // by the v1 / v2 registers. The +x
        // forms dye nothing at all either — the
        // dotted scan checks the whole dot-suffix
        // segment ("vandn.vvx" as one lookup, not
        // "vandn.vv" plus "x"), so a +x form misses
        // the dotted table entirely and falls through
        // to the plain stem lookup, and "vandn" /
        // "vbrev" are not plain mnemonics. (The
        // v0.1.186 scratch-probe rule: whole word
        // not in the table and stem not a plain
        // mnemonic means the whole string dyes
        // nothing.) The .vs / .vi forms do not
        // exist (vandn.vs / vandn.vi / vbrev.vs /
        // vbrev.vx do not assemble) and dye nothing.
        // vandn.vi does not exist as an instruction
        // anywhere; vsha2c.vv does not exist either.
        // The wrong operand counts do NOT belong
        // here — vandn.vv with two operands and
        // vbrev.v with three still dye the word (the
        // scanner does not count operands), so they
        // are asserted in riscvZvkbAllDye instead.
        // The V / F words already in the table
        // (vadd.vv / vadd.vx / fadd.s) still dye.
        val stemText = listOf(
        "vandnx.vv", "vbrevx.v", "vandn", "vbrev",
        ).joinToString("\n")
        val stemSpans = highlightAssembly(stemText)
        assertTrue(
            stemSpans.none { it.kind == PythonSpanKind.Keyword }
        )
        val prefixText = listOf(
        "vandn.vvx v1, v2, v3",
        "vbrev.vx v1, v2, a0",
        "vandn.vs v1, v2",
        "vandn.vi v1, v2, 5",
        "vbrev.vs v1, v2",
        "vsha2c.vv v1, v2, v3",
        ).joinToString("\n")
        val prefixSpans = highlightAssembly(prefixText)
        for ((whole, prefix) in listOf(
            "vandn.vvx" to "vandn.vv",
            "vbrev.vx" to "vbrev.v",
        )) {
            assertTrue(
                prefixSpans.none {
                    prefixText.substring(it.start, it.end) == whole
                }
            )
            assertTrue(
                prefixSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        prefixText.substring(it.start, it.end) == prefix
                }
            )
        }
        for (whole in listOf(
            "vandn.vs", "vandn.vi",
            "vbrev.vs",
            "vsha2c.vv",
        )) {
            assertTrue(
                prefixSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        prefixText.substring(it.start, it.end) == whole
                }
            )
        }
        val plainText = "vadd.vv v1, v2, v3\nvadd.vx v1, v2, a0\nfadd.s fa0, fa1, fa2"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvkbSample() {
        // One small Zvkb routine, end to end,
        // in the shape of test-highlight-zvkb.s:
        // the 3 new words in their real operand
        // forms, vadd.vv / vadd.vx / fadd.s /
        // add / sub already in the table, plus
        // a label, registers, a string and a
        // comment — and the directives stay plain.
        // v1 / v2 / v3 / a0 / a1 / a2 / fa0 /
        // fa1 / fa2 are the only registers in
        // this text, so only they are asserted.
        val text = """
            .text
            .globl zvkb_demo
        zvkb_demo:
            vandn.vv v1, v2, v3
            vandn.vx v1, v2, a0
            vbrev.v v1, v2
            vadd.vv v1, v2, v3
            vadd.vx v1, v2, a0
            fadd.s fa0, fa1, fa2
            add a0, a1, a2
            sub a0, a1, a2
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf(
            "zvkb_demo", "vandn.vv", "vandn.vx", "vbrev.v",
            "vadd.vv", "vadd.vx", "fadd.s", "add", "sub", "ret",
            "v1", "v2", "v3", "a0", "a1", "a2", "fa0", "fa1", "fa2",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun riscvZvkbCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-zvkb194.py
        // boundary, 9/9 uppercase assemble):
        // VANDN.VV / VANDN.VX / VBREV.V
        // dye just like their lowercase spellings.
        val text = listOf(
            "VANDN.VV V1, V2, V3",
            "VANDN.VX V1, V2, A0",
            "VBREV.V V1, V2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
            "VANDN.VV", "VANDN.VX", "VBREV.V",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvktAllDye() {
        // Every word the Zvkt probe checked
        // this round (probe-zvkt195.py,
        // verified-table-zvkt195.txt): 33 family
        // words, all already in the dotted table
        // (Zvbb 14 + Zvkb 2 + Zvkned 10 +
        // Zvknhb 3 + Zvksed 2 + Zvksh 2) — Zvkt
        // itself adds no new mnemonic, so this
        // test pins the status quo: the 33 words
        // still dye. Each word on its own line,
        // in its real operand form; the count
        // below catches any drift between the
        // probe and this test. The V / F / base
        // words already in the table (vadd.vv /
        // vadd.vx / fadd.s / add / sub) still dye.
        val words = listOf(
        "vbrev.v", "vbrev8.v", "vclz.v", "vcpop.v", "vctz.v", "vrev8.v", "vrol.vv", "vrol.vx",
        "vror.vi", "vror.vv", "vror.vx", "vwsll.vi", "vwsll.vv", "vwsll.vx", "vandn.vv", "vandn.vx",
        "vaesdf.vs", "vaesdf.vv", "vaesdm.vs", "vaesdm.vv", "vaesef.vs", "vaesef.vv", "vaesem.vs", "vaesem.vv",
        "vaeskf1.vi", "vaeskf2.vi", "vsha2ch.vv", "vsha2cl.vv", "vsha2ms.vv", "vsm3c.vi", "vsm3me.vv",
        "vsm4k.vi", "vsm4r.vs",
        )
        assertEquals(33, words.size)
        val text = listOf(
            "vbrev.v v1, v2",
            "vbrev8.v v1, v2",
            "vclz.v v1, v2",
            "vcpop.v v1, v2",
            "vctz.v v1, v2",
            "vrev8.v v1, v2",
            "vrol.vv v1, v2, v3",
            "vrol.vx v1, v2, a0",
            "vror.vi v1, v2, 3",
            "vror.vv v1, v2, v3",
            "vror.vx v1, v2, a0",
            "vwsll.vi v1, v2, 3",
            "vwsll.vv v1, v2, v3",
            "vwsll.vx v1, v2, a0",
            "vandn.vv v1, v2, v3",
            "vandn.vx v1, v2, a0",
            "vaesdf.vs v1, v2",
            "vaesdf.vv v1, v2",
            "vaesdm.vs v1, v2",
            "vaesdm.vv v1, v2",
            "vaesef.vs v1, v2",
            "vaesef.vv v1, v2",
            "vaesem.vs v1, v2",
            "vaesem.vv v1, v2",
            "vaeskf1.vi v1, v2, 0",
            "vaeskf2.vi v1, v2, 0",
            "vsha2ch.vv v1, v2, v3",
            "vsha2cl.vv v1, v2, v3",
            "vsha2ms.vv v1, v2, v3",
            "vsm3c.vi v1, v2, 0",
            "vsm3me.vv v1, v2, v3",
            "vsm4k.vi v1, v2, 0",
            "vsm4r.vs v1, v2",
            "vadd.vv v1, v2, v3",
            "vadd.vx v1, v2, a0",
            "fadd.s fa0, fa1, fa2",
            "add a0, a1, a2",
            "sub a0, a1, a2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s", "add", "sub")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvktNotDyed() {
        // Made-up "Zvkt-looking" names that do
        // not exist (probe-zvkt195.py invented
        // check: vsha2kt.vv / vkt.vv / vzkt.vv /
        // vaeskt.vv / vsm4kt.vi are unrecognized
        // under every gate) — asserted bare, with
        // no operands, so the zero-Keyword check
        // is not polluted by the v1 / v2
        // registers. The +x forms dye nothing at
        // all either — the dotted scan checks the
        // whole dot-suffix segment, so a +x form
        // misses the dotted table entirely and
        // falls through to the plain stem lookup,
        // and "vandn" / "vsha2ms" / "vsm4r" /
        // "vbrev" are not plain mnemonics. (The
        // v0.1.186 scratch-probe rule: whole word
        // not in the table and stem not a plain
        // mnemonic means the whole string dyes
        // nothing.) The .vs / .vi forms that do
        // not exist (vandn.vs / vandn.vi) and
        // vsha2c.vv do not dye either. The V / F
        // words already in the table (vadd.vv /
        // vadd.vx / fadd.s) still dye.
        val stemText = listOf(
        "vsha2kt.vv", "vkt.vv", "vzkt.vv", "vaeskt.vv", "vsm4kt.vi", "vandn", "vbrev",
        ).joinToString("\n")
        val stemSpans = highlightAssembly(stemText)
        assertTrue(
            stemSpans.none { it.kind == PythonSpanKind.Keyword }
        )
        val prefixText = listOf(
        "vandn.vvx v1, v2, v3",
        "vsha2ms.vvx v1, v2, v3",
        "vsm4r.vsx v1, v2",
        "vbrev.vx v1, v2, a0",
        "vandnx.vv v1, v2, v3",
        "vsha2msx.vv v1, v2, v3",
        "vandn.vs v1, v2",
        "vandn.vi v1, v2, 5",
        "vsha2c.vv v1, v2, v3",
        ).joinToString("\n")
        val prefixSpans = highlightAssembly(prefixText)
        for ((whole, prefix) in listOf(
            "vandn.vvx" to "vandn.vv",
            "vsha2ms.vvx" to "vsha2ms.vv",
            "vsm4r.vsx" to "vsm4r.vs",
            "vbrev.vx" to "vbrev.v",
        )) {
            assertTrue(
                prefixSpans.none {
                    prefixText.substring(it.start, it.end) == whole
                }
            )
            assertTrue(
                prefixSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        prefixText.substring(it.start, it.end) == prefix
                }
            )
        }
        for (whole in listOf(
            "vandnx.vv", "vsha2msx.vv",
            "vandn.vs", "vandn.vi",
            "vsha2c.vv",
        )) {
            assertTrue(
                prefixSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        prefixText.substring(it.start, it.end) == whole
                }
            )
        }
        val plainText = "vadd.vv v1, v2, v3\nvadd.vx v1, v2, a0\nfadd.s fa0, fa1, fa2"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvktSample() {
        // One small Zvkt routine, end to end,
        // in the shape of test-highlight-zvkt.s:
        // two or three words from each family in
        // their real operand forms, vadd.vv /
        // vadd.vx / fadd.s / add / sub already in
        // the table, plus a label, registers, a
        // string and a comment — and the
        // directives stay plain. v1 / v2 / v3 /
        // a0 / a1 / a2 / fa0 / fa1 / fa2 are the
        // only registers in this text, so only
        // they are asserted.
        val text = """
            .text
            .globl zvkt_demo
        zvkt_demo:
            vandn.vv v1, v2, v3
            vandn.vx v1, v2, a0
            vbrev.v v1, v2
            vclz.v v1, v2
            vrol.vv v1, v2, v3
            vaesdf.vv v1, v2
            vaeskf1.vi v1, v2, 0
            vsha2ms.vv v1, v2, v3
            vsm4r.vs v1, v2
            vsm3me.vv v1, v2, v3
            vwsll.vv v1, v2, v3
            vror.vi v1, v2, 3
            vadd.vv v1, v2, v3
            vadd.vx v1, v2, a0
            fadd.s fa0, fa1, fa2
            add a0, a1, a2
            sub a0, a1, a2
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf(
            "zvkt_demo", "vandn.vv", "vandn.vx", "vbrev.v", "vclz.v",
            "vrol.vv", "vaesdf.vv", "vaeskf1.vi", "vsha2ms.vv",
            "vsm4r.vs", "vsm3me.vv", "vwsll.vv", "vror.vi",
            "vadd.vv", "vadd.vx", "fadd.s", "add", "sub", "ret",
            "v1", "v2", "v3", "a0", "a1", "a2", "fa0", "fa1", "fa2",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun riscvZvktCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-zvkt195.py
        // boundary, 33/33 uppercase assemble):
        // all 33 family words in uppercase dye
        // just like their lowercase spellings.
        val text = listOf(
            "VBREV.V V1, V2",
            "VBREV8.V V1, V2",
            "VCLZ.V V1, V2",
            "VCPOP.V V1, V2",
            "VCTZ.V V1, V2",
            "VREV8.V V1, V2",
            "VROL.VV V1, V2, V3",
            "VROL.VX V1, V2, A0",
            "VROR.VI V1, V2, 3",
            "VROR.VV V1, V2, V3",
            "VROR.VX V1, V2, A0",
            "VWSLL.VI V1, V2, 3",
            "VWSLL.VV V1, V2, V3",
            "VWSLL.VX V1, V2, A0",
            "VANDN.VV V1, V2, V3",
            "VANDN.VX V1, V2, A0",
            "VAESDF.VS V1, V2",
            "VAESDF.VV V1, V2",
            "VAESDM.VS V1, V2",
            "VAESDM.VV V1, V2",
            "VAESEF.VS V1, V2",
            "VAESEF.VV V1, V2",
            "VAESEM.VS V1, V2",
            "VAESEM.VV V1, V2",
            "VAESKF1.VI V1, V2, 0",
            "VAESKF2.VI V1, V2, 0",
            "VSHA2CH.VV V1, V2, V3",
            "VSHA2CL.VV V1, V2, V3",
            "VSHA2MS.VV V1, V2, V3",
            "VSM3C.VI V1, V2, 0",
            "VSM3ME.VV V1, V2, V3",
            "VSM4K.VI V1, V2, 0",
            "VSM4R.VS V1, V2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
            "VBREV.V", "VBREV8.V", "VCLZ.V", "VCPOP.V", "VCTZ.V", "VREV8.V", "VROL.VV", "VROL.VX",
            "VROR.VI", "VROR.VV", "VROR.VX", "VWSLL.VI", "VWSLL.VV", "VWSLL.VX", "VANDN.VV", "VANDN.VX",
            "VAESDF.VS", "VAESDF.VV", "VAESDM.VS", "VAESDM.VV", "VAESEF.VS", "VAESEF.VV", "VAESEM.VS", "VAESEM.VV",
            "VAESKF1.VI", "VAESKF2.VI", "VSHA2CH.VV", "VSHA2CL.VV", "VSHA2MS.VV", "VSM3C.VI", "VSM3ME.VV",
            "VSM4K.VI", "VSM4R.VS",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvknhaAllDye() {
        // Every word the Zvknha probe checked
        // this round (probe-zvknha196.py,
        // verified-table-zvknha196.txt): the 3
        // vsha2 words, all already in the dotted
        // table (193 put them there) — Zvknha
        // itself adds no new mnemonic, so this
        // test pins the status quo: the 3 words
        // still dye. Each word on its own line,
        // in its real operand form; the count
        // below catches any drift between the
        // probe and this test. The V / F / base
        // words already in the table (vadd.vv /
        // vadd.vx / fadd.s / add / sub) still dye.
        val words = listOf(
        "vsha2ch.vv", "vsha2cl.vv", "vsha2ms.vv",
        )
        assertEquals(3, words.size)
        val text = listOf(
            "vsha2ch.vv v1, v2, v3",
            "vsha2cl.vv v1, v2, v3",
            "vsha2ms.vv v1, v2, v3",
            "vadd.vv v1, v2, v3",
            "vadd.vx v1, v2, a0",
            "fadd.s fa0, fa1, fa2",
            "add a0, a1, a2",
            "sub a0, a1, a2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s", "add", "sub")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvknhaNotDyed() {
        // The 11 dropped names the Zvknha probe
        // checked and found nowhere
        // (probe-zvknha196.py: vsha256ms.vv /
        // vsha256ch.vv / vsha256cl.vv / vsha2c.vv
        // / vsha2ms.vs / vsha2ch.vs / vsha2cl.vs
        // / vsha2ms.vx / vsha2ch.vx / vsha2cl.vx
        // / vsha2ms.vi are unrecognized under
        // all eight gates) — asserted bare, with
        // no operands, so the zero-Keyword check
        // is not polluted by the v1 / v2
        // registers. The +x forms dye nothing at
        // all either — the dotted scan checks the
        // whole dot-suffix segment, so a +x form
        // misses the dotted table entirely and
        // falls through to the plain stem lookup,
        // and "vsha2ms" / "vsha2ch" / "vsha2cl"
        // are not plain mnemonics. (The
        // v0.1.186 scratch-probe rule: whole word
        // not in the table and stem not a plain
        // mnemonic means the whole string dyes
        // nothing.) The .vs / .vx / .vi forms
        // that do not exist do not dye either.
        // The V / F words already in the table
        // (vadd.vv / vadd.vx / fadd.s) still dye.
        val stemText = listOf(
        "vsha256ms.vv", "vsha256ch.vv", "vsha256cl.vv", "vsha2c.vv",
        "vsha2ms.vs", "vsha2ch.vs", "vsha2cl.vs",
        "vsha2ms.vx", "vsha2ch.vx", "vsha2cl.vx", "vsha2ms.vi",
        "vsha2ms", "vsha2ch", "vsha2cl",
        ).joinToString("\n")
        val stemSpans = highlightAssembly(stemText)
        assertTrue(
            stemSpans.none { it.kind == PythonSpanKind.Keyword }
        )
        val prefixText = listOf(
        "vsha2ms.vvx v1, v2, v3",
        "vsha2ch.vvx v1, v2, v3",
        "vsha2cl.vvx v1, v2, v3",
        "vsha2msx.vv v1, v2, v3",
        "vsha2chx.vv v1, v2, v3",
        "vsha2ms.vs v1, v2",
        "vsha2ch.vs v1, v2",
        "vsha2cl.vs v1, v2",
        "vsha2ms.vx v1, v2, a0",
        "vsha2ch.vx v1, v2, a0",
        "vsha2cl.vx v1, v2, a0",
        "vsha2ms.vi v1, v2, 0",
        "vsha2c.vv v1, v2, v3",
        "vsha256ms.vv v1, v2, v3",
        ).joinToString("\n")
        val prefixSpans = highlightAssembly(prefixText)
        for ((whole, prefix) in listOf(
            "vsha2ms.vvx" to "vsha2ms.vv",
            "vsha2ch.vvx" to "vsha2ch.vv",
            "vsha2cl.vvx" to "vsha2cl.vv",
        )) {
            assertTrue(
                prefixSpans.none {
                    prefixText.substring(it.start, it.end) == whole
                }
            )
            assertTrue(
                prefixSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        prefixText.substring(it.start, it.end) == prefix
                }
            )
        }
        for (whole in listOf(
            "vsha2msx.vv", "vsha2chx.vv",
            "vsha2ms.vs", "vsha2ch.vs", "vsha2cl.vs",
            "vsha2ms.vx", "vsha2ch.vx", "vsha2cl.vx",
            "vsha2ms.vi", "vsha2c.vv", "vsha256ms.vv",
        )) {
            assertTrue(
                prefixSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        prefixText.substring(it.start, it.end) == whole
                }
            )
        }
        val plainText = "vadd.vv v1, v2, v3\nvadd.vx v1, v2, a0\nfadd.s fa0, fa1, fa2"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvknhaSample() {
        // One small Zvknha routine, end to end,
        // in the shape of test-highlight-zvknha.s:
        // the 3 vsha2 words in their real operand
        // forms, vadd.vv / vadd.vx / fadd.s / add
        // / sub already in the table, plus a
        // label, registers, a string and a
        // comment — and the directives stay plain.
        // v1 / v2 / v3 / a0 / a1 / a2 / fa0 / fa1
        // / fa2 are the only registers in this
        // text, so only they are asserted.
        val text = """
            .text
            .globl zvknha_demo
        zvknha_demo:
            vsha2ch.vv v1, v2, v3
            vsha2cl.vv v1, v2, v3
            vsha2ms.vv v1, v2, v3
            vadd.vv v1, v2, v3
            vadd.vx v1, v2, a0
            fadd.s fa0, fa1, fa2
            add a0, a1, a2
            sub a0, a1, a2
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf(
            "zvknha_demo", "vsha2ch.vv", "vsha2cl.vv", "vsha2ms.vv",
            "vadd.vv", "vadd.vx", "fadd.s", "add", "sub", "ret",
            "v1", "v2", "v3", "a0", "a1", "a2", "fa0", "fa1", "fa2",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun riscvZvknhaCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-zvknha196.py
        // boundary, 3/3 uppercase assemble):
        // all 3 vsha2 words in uppercase dye
        // just like their lowercase spellings.
        val text = listOf(
            "VSHA2CH.VV V1, V2, V3",
            "VSHA2CL.VV V1, V2, V3",
            "VSHA2MS.VV V1, V2, V3",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
            "VSHA2CH.VV", "VSHA2CL.VV", "VSHA2MS.VV",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZimopZcmopAllDye() {
        // Every word the Zimop / Zcmop probe
        // checked this round (probe-zimop197.py,
        // verified-table-zimop197.txt): the 40
        // mop words (mop.r.0-mop.r.31 two
        // operands, mop.rr.0-mop.rr.7 three
        // operands) and the 8 odd c.mop words
        // (no operands) — all new in the dotted
        // table this round. Each word on its own
        // line, in its real operand form; the
        // count below catches any drift between
        // the probe and this test. The V / F /
        // base / C words already in the table
        // (vadd.vv / vadd.vx / fadd.s / add /
        // sub / c.addi) still dye.
        val words = listOf(
        "c.mop.1", "c.mop.11", "c.mop.13", "c.mop.15", "c.mop.3", "c.mop.5", "c.mop.7", "c.mop.9",
        "mop.r.0", "mop.r.1", "mop.r.10", "mop.r.11", "mop.r.12", "mop.r.13", "mop.r.14", "mop.r.15",
        "mop.r.16", "mop.r.17", "mop.r.18", "mop.r.19", "mop.r.2", "mop.r.20", "mop.r.21", "mop.r.22",
        "mop.r.23", "mop.r.24", "mop.r.25", "mop.r.26", "mop.r.27", "mop.r.28", "mop.r.29", "mop.r.3",
        "mop.r.30", "mop.r.31", "mop.r.4", "mop.r.5", "mop.r.6", "mop.r.7", "mop.r.8", "mop.r.9",
        "mop.rr.0", "mop.rr.1", "mop.rr.2", "mop.rr.3", "mop.rr.4", "mop.rr.5", "mop.rr.6", "mop.rr.7",
        )
        assertEquals(48, words.size)
        val text = listOf(
            "c.mop.1",
            "c.mop.11",
            "c.mop.13",
            "c.mop.15",
            "c.mop.3",
            "c.mop.5",
            "c.mop.7",
            "c.mop.9",
            "mop.r.0 a0, a1",
            "mop.r.1 a0, a1",
            "mop.r.10 a0, a1",
            "mop.r.11 a0, a1",
            "mop.r.12 a0, a1",
            "mop.r.13 a0, a1",
            "mop.r.14 a0, a1",
            "mop.r.15 a0, a1",
            "mop.r.16 a0, a1",
            "mop.r.17 a0, a1",
            "mop.r.18 a0, a1",
            "mop.r.19 a0, a1",
            "mop.r.2 a0, a1",
            "mop.r.20 a0, a1",
            "mop.r.21 a0, a1",
            "mop.r.22 a0, a1",
            "mop.r.23 a0, a1",
            "mop.r.24 a0, a1",
            "mop.r.25 a0, a1",
            "mop.r.26 a0, a1",
            "mop.r.27 a0, a1",
            "mop.r.28 a0, a1",
            "mop.r.29 a0, a1",
            "mop.r.3 a0, a1",
            "mop.r.30 a0, a1",
            "mop.r.31 a0, a1",
            "mop.r.4 a0, a1",
            "mop.r.5 a0, a1",
            "mop.r.6 a0, a1",
            "mop.r.7 a0, a1",
            "mop.r.8 a0, a1",
            "mop.r.9 a0, a1",
            "mop.rr.0 a0, a1, a2",
            "mop.rr.1 a0, a1, a2",
            "mop.rr.2 a0, a1, a2",
            "mop.rr.3 a0, a1, a2",
            "mop.rr.4 a0, a1, a2",
            "mop.rr.5 a0, a1, a2",
            "mop.rr.6 a0, a1, a2",
            "mop.rr.7 a0, a1, a2",
            "vadd.vv v1, v2, v3",
            "vadd.vx v1, v2, a0",
            "fadd.s fa0, fa1, fa2",
            "add a0, a1, a2",
            "sub a0, a1, a2",
            "c.addi a0, 1",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s", "add", "sub", "c.addi")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZimopZcmopNotDyed() {
        // The 8 dropped names the Zimop / Zcmop
        // probe checked and found nowhere
        // (probe-zimop197.py: the even c.mop
        // numbers c.mop.0 / c.mop.2 / c.mop.4 /
        // c.mop.6 / c.mop.8 / c.mop.10 /
        // c.mop.12 / c.mop.14 are unrecognized
        // under all twelve gates) — asserted
        // bare, with no operands, so the
        // zero-Keyword check is not polluted by
        // the a0 / a1 registers. The stem-changed
        // near-miss forms (mop.q.0 / mop.rz.0 /
        // mop.rrq.0 / c.moq.1) dye nothing at
        // all either — the whole word is not in
        // the table and the stem is not a plain
        // mnemonic (the v0.1.186 scratch-probe
        // rule). The +x forms dye neither the
        // whole string nor the in-table prefix:
        // the dotted scan takes the whole
        // dot-suffix segment at once ("0x" in
        // mop.r.0x), so mop.r.0 never becomes a
        // candidate, and "mop" is not a plain
        // mnemonic — unlike add.uwx, where the
        // plain word add still dyes on its own.
        // The V / F words already in the table
        // (vadd.vv / vadd.vx / fadd.s) still dye.
        val stemText = listOf(
        "c.mop.0", "c.mop.2", "c.mop.4", "c.mop.6",
        "c.mop.8", "c.mop.10", "c.mop.12", "c.mop.14",
        "mop.q.0", "mop.rz.0", "mop.rrq.0", "c.moq.1",
        ).joinToString("\n")
        val stemSpans = highlightAssembly(stemText)
        assertTrue(
            stemSpans.none { it.kind == PythonSpanKind.Keyword }
        )
        val prefixText = listOf(
        "mop.r.0x a0, a1",
        "mop.rr.0x a0, a1, a2",
        "c.mop.1x",
        "c.mop.0",
        "c.mop.2",
        "c.mop.14",
        "mop.q.0 a0, a1",
        "mop.rz.0 a0, a1",
        "mop.rrq.0 a0, a1, a2",
        "c.moq.1",
        ).joinToString("\n")
        val prefixSpans = highlightAssembly(prefixText)
        for ((whole, prefix) in listOf(
            "mop.r.0x" to "mop.r.0",
            "mop.rr.0x" to "mop.rr.0",
            "c.mop.1x" to "c.mop.1",
        )) {
            assertTrue(
                prefixSpans.none {
                    prefixText.substring(it.start, it.end) == whole
                }
            )
            assertTrue(
                prefixSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        prefixText.substring(it.start, it.end) == prefix
                }
            )
        }
        for (whole in listOf(
            "c.mop.0", "c.mop.2", "c.mop.14",
            "mop.q.0", "mop.rz.0", "mop.rrq.0", "c.moq.1",
        )) {
            assertTrue(
                prefixSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        prefixText.substring(it.start, it.end) == whole
                }
            )
        }
        val plainText = "vadd.vv v1, v2, v3\nvadd.vx v1, v2, a0\nfadd.s fa0, fa1, fa2"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZimopZcmopSample() {
        // Two small routines, end to end, in the
        // shape of test-highlight-zimop.s and
        // test-highlight-zcmop.s: the 48 new words
        // in their real operand forms, vadd.vv /
        // vadd.vx / fadd.s / add / sub / c.addi
        // already in the table, plus labels,
        // registers, a string and a comment — and
        // the directives stay plain. v1 / v2 /
        // v3 / a0 / a1 / a2 / fa0 / fa1 / fa2 are
        // the only registers in the zimop text,
        // a0 / a1 / a2 / fa0 / fa1 / fa2 the only
        // ones in the zcmop text, so only they
        // are asserted.
        val zimopText = """
            .text
            .globl zimop_demo
        zimop_demo:
            mop.r.0 a0, a1
            mop.r.1 a0, a1
            mop.r.10 a0, a1
            mop.r.11 a0, a1
            mop.r.12 a0, a1
            mop.r.13 a0, a1
            mop.r.14 a0, a1
            mop.r.15 a0, a1
            mop.r.16 a0, a1
            mop.r.17 a0, a1
            mop.r.18 a0, a1
            mop.r.19 a0, a1
            mop.r.2 a0, a1
            mop.r.20 a0, a1
            mop.r.21 a0, a1
            mop.r.22 a0, a1
            mop.r.23 a0, a1
            mop.r.24 a0, a1
            mop.r.25 a0, a1
            mop.r.26 a0, a1
            mop.r.27 a0, a1
            mop.r.28 a0, a1
            mop.r.29 a0, a1
            mop.r.3 a0, a1
            mop.r.30 a0, a1
            mop.r.31 a0, a1
            mop.r.4 a0, a1
            mop.r.5 a0, a1
            mop.r.6 a0, a1
            mop.r.7 a0, a1
            mop.r.8 a0, a1
            mop.r.9 a0, a1
            mop.rr.0 a0, a1, a2
            mop.rr.1 a0, a1, a2
            mop.rr.2 a0, a1, a2
            mop.rr.3 a0, a1, a2
            mop.rr.4 a0, a1, a2
            mop.rr.5 a0, a1, a2
            mop.rr.6 a0, a1, a2
            mop.rr.7 a0, a1, a2
            vadd.vv v1, v2, v3
            vadd.vx v1, v2, a0
            fadd.s fa0, fa1, fa2
            add a0, a1, a2
            sub a0, a1, a2
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val zcmopText = """
            .text
            .globl zcmop_demo
        zcmop_demo:
            c.mop.1
            c.mop.11
            c.mop.13
            c.mop.15
            c.mop.3
            c.mop.5
            c.mop.7
            c.mop.9
            add a0, a1, a2
            sub a0, a1, a2
            fadd.s fa0, fa1, fa2
            c.addi a0, 1
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        for ((text, words, regs) in listOf(
            Triple(zimopText, listOf(
                "mop.r.0", "mop.r.1", "mop.r.10", "mop.r.11", "mop.r.12", "mop.r.13", "mop.r.14", "mop.r.15",
                "mop.r.16", "mop.r.17", "mop.r.18", "mop.r.19", "mop.r.2", "mop.r.20", "mop.r.21", "mop.r.22",
                "mop.r.23", "mop.r.24", "mop.r.25", "mop.r.26", "mop.r.27", "mop.r.28", "mop.r.29", "mop.r.3",
                "mop.r.30", "mop.r.31", "mop.r.4", "mop.r.5", "mop.r.6", "mop.r.7", "mop.r.8", "mop.r.9",
                "mop.rr.0", "mop.rr.1", "mop.rr.2", "mop.rr.3", "mop.rr.4", "mop.rr.5", "mop.rr.6", "mop.rr.7",
                "vadd.vv", "vadd.vx", "fadd.s", "add", "sub",
            ), listOf("v1", "v2", "v3", "a0", "a1", "a2", "fa0", "fa1", "fa2")),
            Triple(zcmopText, listOf(
                "c.mop.1", "c.mop.11", "c.mop.13", "c.mop.15", "c.mop.3", "c.mop.5", "c.mop.7", "c.mop.9",
                "add", "sub", "fadd.s", "c.addi",
            ), listOf("a0", "a1", "a2", "fa0", "fa1", "fa2")),
        )) {
            val spans = highlightAssembly(text)
            for (word in words + regs + listOf("ret")) {
                assertTrue(
                    spans.any {
                        it.kind == PythonSpanKind.Keyword &&
                            text.substring(it.start, it.end) == word
                    }
                )
            }
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.String &&
                        text.substring(it.start, it.end) == "\"hi\""
                }
            )
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Comment &&
                        text.substring(it.start, it.end) == "// done"
                }
            )
            assertTrue(
                spans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        (text.substring(it.start, it.end) == "text" ||
                            text.substring(it.start, it.end) == "globl" ||
                            text.substring(it.start, it.end) == "asciz")
                }
            )
        }
        val zimopSpans = highlightAssembly(zimopText)
        assertTrue(
            zimopSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    zimopText.substring(it.start, it.end) == "zimop_demo"
            }
        )
        val zcmopSpans = highlightAssembly(zcmopText)
        assertTrue(
            zcmopSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    zcmopText.substring(it.start, it.end) == "zcmop_demo"
            }
        )
    }

    @Test
    fun riscvZimopZcmopCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-zimop197.py
        // boundary, 48/48 uppercase assemble):
        // all 48 new words in uppercase dye
        // just like their lowercase spellings.
        val text = listOf(
            "C.MOP.1",
            "C.MOP.11",
            "C.MOP.13",
            "C.MOP.15",
            "C.MOP.3",
            "C.MOP.5",
            "C.MOP.7",
            "C.MOP.9",
            "MOP.R.0 A0, A1",
            "MOP.R.1 A0, A1",
            "MOP.R.10 A0, A1",
            "MOP.R.11 A0, A1",
            "MOP.R.12 A0, A1",
            "MOP.R.13 A0, A1",
            "MOP.R.14 A0, A1",
            "MOP.R.15 A0, A1",
            "MOP.R.16 A0, A1",
            "MOP.R.17 A0, A1",
            "MOP.R.18 A0, A1",
            "MOP.R.19 A0, A1",
            "MOP.R.2 A0, A1",
            "MOP.R.20 A0, A1",
            "MOP.R.21 A0, A1",
            "MOP.R.22 A0, A1",
            "MOP.R.23 A0, A1",
            "MOP.R.24 A0, A1",
            "MOP.R.25 A0, A1",
            "MOP.R.26 A0, A1",
            "MOP.R.27 A0, A1",
            "MOP.R.28 A0, A1",
            "MOP.R.29 A0, A1",
            "MOP.R.3 A0, A1",
            "MOP.R.30 A0, A1",
            "MOP.R.31 A0, A1",
            "MOP.R.4 A0, A1",
            "MOP.R.5 A0, A1",
            "MOP.R.6 A0, A1",
            "MOP.R.7 A0, A1",
            "MOP.R.8 A0, A1",
            "MOP.R.9 A0, A1",
            "MOP.RR.0 A0, A1, A2",
            "MOP.RR.1 A0, A1, A2",
            "MOP.RR.2 A0, A1, A2",
            "MOP.RR.3 A0, A1, A2",
            "MOP.RR.4 A0, A1, A2",
            "MOP.RR.5 A0, A1, A2",
            "MOP.RR.6 A0, A1, A2",
            "MOP.RR.7 A0, A1, A2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
        "C.MOP.1", "C.MOP.11", "C.MOP.13", "C.MOP.15", "C.MOP.3", "C.MOP.5", "C.MOP.7", "C.MOP.9",
        "MOP.R.0", "MOP.R.1", "MOP.R.10", "MOP.R.11", "MOP.R.12", "MOP.R.13", "MOP.R.14", "MOP.R.15",
        "MOP.R.16", "MOP.R.17", "MOP.R.18", "MOP.R.19", "MOP.R.2", "MOP.R.20", "MOP.R.21", "MOP.R.22",
        "MOP.R.23", "MOP.R.24", "MOP.R.25", "MOP.R.26", "MOP.R.27", "MOP.R.28", "MOP.R.29", "MOP.R.3",
        "MOP.R.30", "MOP.R.31", "MOP.R.4", "MOP.R.5", "MOP.R.6", "MOP.R.7", "MOP.R.8", "MOP.R.9",
        "MOP.RR.0", "MOP.RR.1", "MOP.RR.2", "MOP.RR.3", "MOP.RR.4", "MOP.RR.5", "MOP.RR.6", "MOP.RR.7",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZicacheAllDye() {
        // Every word the Zicbom / Zicboz / Zicbop /
        // Zihintntl probe checked this round
        // (probe-zicache198.py,
        // verified-table-zicache198.txt): the 3
        // cbo words (cbo.clean / cbo.flush /
        // cbo.inval, zero-offset address form),
        // cbo.zero (same form), the 3 prefetch
        // words (prefetch.i / prefetch.r /
        // prefetch.w, same form) and the 4 ntl
        // words (ntl.p1 / ntl.pall / ntl.s1 /
        // ntl.all, no operands) — all new in the
        // dotted table this round. Each word on
        // its own line, in its real operand form;
        // the count below catches any drift
        // between the probe and this test. The V /
        // F / base / C words already in the table
        // (vadd.vv / vadd.vx / fadd.s / add /
        // sub / c.addi) still dye, and the bare
        // word prefetch still dyes too — it was
        // already in the plain table (an x86
        // word), not a Zicbop word.
        val words = listOf(
        "cbo.clean", "cbo.flush", "cbo.inval", "cbo.zero", "ntl.all", "ntl.p1", "ntl.pall", "ntl.s1",
        "prefetch.i", "prefetch.r", "prefetch.w",
        )
        assertEquals(11, words.size)
        val text = listOf(
            "cbo.clean 0(a0)",
            "cbo.flush 0(a0)",
            "cbo.inval 0(a0)",
            "cbo.zero 0(a0)",
            "ntl.all",
            "ntl.p1",
            "ntl.pall",
            "ntl.s1",
            "prefetch.i 0(a0)",
            "prefetch.r 0(a0)",
            "prefetch.w 0(a0)",
            "vadd.vv v1, v2, v3",
            "vadd.vx v1, v2, a0",
            "fadd.s fa0, fa1, fa2",
            "add a0, a1, a2",
            "sub a0, a1, a2",
            "c.addi a0, 1",
            "prefetch 0(a0)",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s", "add", "sub", "c.addi", "prefetch")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZicacheNotDyed() {
        // The near-miss forms the Zicbom / Zicboz /
        // Zicbop / Zihintntl probe checked and found
        // nowhere (probe-zicache198.py): the
        // stem-changed forms (cbo.cleanx /
        // cbo.flushx / cbo.invalx / cbo.zerox /
        // ntl.p2 / ntl.s2 / ntl.p0 / ntl.s0) dye
        // nothing at all — the whole word is not in
        // the table and the stem is not a plain
        // mnemonic (the v0.1.186 scratch-probe
        // rule) — asserted bare, with no operands,
        // so the zero-Keyword check is not polluted
        // by the a0 register. The +x forms dye
        // neither the whole string nor the in-table
        // prefix: the dotted scan takes the whole
        // dot-suffix segment at once ("cleanx" in
        // cbo.cleanx, "ix" in prefetch.ix), so
        // cbo.clean / prefetch.i never become a
        // candidate — unlike add.uwx, where the
        // plain word add still dyes on its own.
        // prefetch.ix is the one exception to the
        // "nothing dyes" shape: its stem prefetch
        // IS a plain mnemonic (an x86 word), so
        // the prefetch segment itself still dyes,
        // exactly like add in add.uwx — asserted
        // below so the behaviour is nailed, not
        // left to drift. The V / F words already
        // in the table (vadd.vv / vadd.vx / fadd.s)
        // still dye.
        val stemText = listOf(
        "cbo.cleanx", "cbo.flushx", "cbo.invalx", "cbo.zerox",
        "ntl.p2", "ntl.s2", "ntl.p0", "ntl.s0",
        ).joinToString("\n")
        val stemSpans = highlightAssembly(stemText)
        assertTrue(
            stemSpans.none { it.kind == PythonSpanKind.Keyword }
        )
        val prefixText = listOf(
        "cbo.cleanx 0(a0)",
        "cbo.zerox 0(a0)",
        "prefetch.ix 0(a0)",
        "prefetch.rx 0(a0)",
        "prefetch.wx 0(a0)",
        "ntl.p1x",
        ).joinToString("\n")
        val prefixSpans = highlightAssembly(prefixText)
        for ((whole, prefix) in listOf(
            "cbo.cleanx" to "cbo.clean",
            "cbo.zerox" to "cbo.zero",
            "prefetch.ix" to "prefetch.i",
            "prefetch.rx" to "prefetch.r",
            "prefetch.wx" to "prefetch.w",
            "ntl.p1x" to "ntl.p1",
        )) {
            assertTrue(
                prefixSpans.none {
                    prefixText.substring(it.start, it.end) == whole
                }
            )
            assertTrue(
                prefixSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        prefixText.substring(it.start, it.end) == prefix
                }
            )
        }
        assertTrue(
            prefixSpans.any {
                it.kind == PythonSpanKind.Keyword &&
                    prefixText.substring(it.start, it.end) == "prefetch"
            }
        )
        val plainText = "vadd.vv v1, v2, v3\nvadd.vx v1, v2, a0\nfadd.s fa0, fa1, fa2"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZicacheSample() {
        // Four small routines, end to end, in the
        // shape of test-highlight-zicbom.s,
        // test-highlight-zicboz.s,
        // test-highlight-zicbop.s and
        // test-highlight-zihintntl.s: the 11 new
        // words in their real operand forms, add /
        // sub / fadd.s / c.addi already in the
        // table, plus labels, registers, a string
        // and a comment — and the directives stay
        // plain. a0 / a1 / a2 / fa0 / fa1 / fa2 are
        // the only registers in every text, so
        // only they are asserted.
        val zicbomText = """
            .text
            .globl zicbom_demo
        zicbom_demo:
            cbo.clean 0(a0)
            cbo.flush 0(a0)
            cbo.inval 0(a0)
            add a0, a1, a2
            sub a0, a1, a2
            fadd.s fa0, fa1, fa2
            c.addi a0, 1
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val zicbozText = """
            .text
            .globl zicboz_demo
        zicboz_demo:
            cbo.zero 0(a0)
            add a0, a1, a2
            sub a0, a1, a2
            fadd.s fa0, fa1, fa2
            c.addi a0, 1
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val zicbopText = """
            .text
            .globl zicbop_demo
        zicbop_demo:
            prefetch.i 0(a0)
            prefetch.r 0(a0)
            prefetch.w 0(a0)
            add a0, a1, a2
            sub a0, a1, a2
            fadd.s fa0, fa1, fa2
            c.addi a0, 1
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val zihintntlText = """
            .text
            .globl zihintntl_demo
        zihintntl_demo:
            ntl.all
            ntl.p1
            ntl.pall
            ntl.s1
            add a0, a1, a2
            sub a0, a1, a2
            fadd.s fa0, fa1, fa2
            c.addi a0, 1
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        for ((text, words, label) in listOf(
            Triple(zicbomText, listOf(
                "cbo.clean", "cbo.flush", "cbo.inval", "add", "sub", "fadd.s", "c.addi",
            ), "zicbom_demo"),
            Triple(zicbozText, listOf(
                "cbo.zero", "add", "sub", "fadd.s", "c.addi",
            ), "zicboz_demo"),
            Triple(zicbopText, listOf(
                "prefetch.i", "prefetch.r", "prefetch.w", "add", "sub", "fadd.s", "c.addi",
            ), "zicbop_demo"),
            Triple(zihintntlText, listOf(
                "ntl.all", "ntl.p1", "ntl.pall", "ntl.s1", "add", "sub", "fadd.s", "c.addi",
            ), "zihintntl_demo"),
        )) {
            val spans = highlightAssembly(text)
            for (word in words + listOf("a0", "a1", "a2", "fa0", "fa1", "fa2", "ret", label)) {
                assertTrue(
                    spans.any {
                        it.kind == PythonSpanKind.Keyword &&
                            text.substring(it.start, it.end) == word
                    }
                )
            }
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.String &&
                        text.substring(it.start, it.end) == "\"hi\""
                }
            )
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Comment &&
                        text.substring(it.start, it.end) == "// done"
                }
            )
            assertTrue(
                spans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        (text.substring(it.start, it.end) == "text" ||
                            text.substring(it.start, it.end) == "globl" ||
                            text.substring(it.start, it.end) == "asciz")
                }
            )
        }
    }

    @Test
    fun riscvZicacheCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-zicache198.py
        // boundary, 11/11 uppercase assemble):
        // all 11 new words in uppercase dye
        // just like their lowercase spellings.
        val text = listOf(
            "CBO.CLEAN 0(A0)",
            "CBO.FLUSH 0(A0)",
            "CBO.INVAL 0(A0)",
            "CBO.ZERO 0(A0)",
            "NTL.ALL",
            "NTL.P1",
            "NTL.PALL",
            "NTL.S1",
            "PREFETCH.I 0(A0)",
            "PREFETCH.R 0(A0)",
            "PREFETCH.W 0(A0)",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
        "CBO.CLEAN", "CBO.FLUSH", "CBO.INVAL", "CBO.ZERO", "NTL.ALL", "NTL.P1", "NTL.PALL", "NTL.S1",
        "PREFETCH.I", "PREFETCH.R", "PREFETCH.W",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvfhAllDye() {
        // The 44 words the Zvfh / Zvfhmin probe
        // verified this round (probe-zvfh199.py,
        // verified-table-zvfh199.txt) that were
        // ALREADY in the dotted table: the 11
        // Zvfhmin conversions (vfncvt.f.f.w /
        // vfncvt.f.x.w / vfncvt.f.xu.w /
        // vfncvt.x.f.w / vfncvt.xu.f.w /
        // vfncvt.rod.f.f.w / vfwcvt.f.f.v /
        // vfwcvt.f.x.v / vfwcvt.f.xu.v /
        // vfwcvt.x.f.v / vfwcvt.xu.f.v, vd, vs2
        // form) and 33 of the Zvfh arithmetic
        // words (vfadd / vfsub / vfmul / vfdiv /
        // vfmin / vfmax / vfmacc / vfmadd /
        // vfmsac / vfmsub / vfmv / vfred* /
        // vfsqrt and friends). This round is a
        // recheck round (missing-words 0), so
        // nothing new enters the table — this
        // test nails that the 44 keep dyeing.
        // Each word on its own line, in its real
        // operand form; the count below catches
        // any drift between the probe and this
        // test. The V / F / base / C words
        // already in the table (vadd.vv / vadd.vx
        // / fadd.s / add / sub / c.addi) still
        // dye.
        val words = listOf(
        "vfadd.vf", "vfadd.vv", "vfdiv.vf", "vfdiv.vv", "vfmacc.vf", "vfmacc.vv", "vfmadd.vf", "vfmadd.vv",
        "vfmax.vv", "vfmin.vv", "vfmsac.vf", "vfmsac.vv", "vfmsub.vf", "vfmsub.vv", "vfmul.vf", "vfmul.vv",
        "vfmv.f.s", "vfmv.v.f", "vfncvt.f.f.w", "vfncvt.f.x.w", "vfncvt.f.xu.w", "vfncvt.rod.f.f.w", "vfncvt.x.f.w", "vfncvt.xu.f.w",
        "vfnmacc.vf", "vfnmacc.vv", "vfnmadd.vf", "vfnmadd.vv", "vfnmsac.vf", "vfnmsac.vv", "vfnmsub.vf", "vfnmsub.vv",
        "vfredmax.vs", "vfredmin.vs", "vfredosum.vs", "vfredusum.vs", "vfsqrt.v", "vfsub.vf", "vfsub.vv", "vfwcvt.f.f.v",
        "vfwcvt.f.x.v", "vfwcvt.f.xu.v", "vfwcvt.x.f.v", "vfwcvt.xu.f.v",
        )
        assertEquals(44, words.size)
        val text = listOf(
            "vfadd.vf v1, v2, fa0",
            "vfadd.vv v1, v2, v3",
            "vfdiv.vf v1, v2, fa0",
            "vfdiv.vv v1, v2, v3",
            "vfmacc.vf v1, fa0, v2",
            "vfmacc.vv v1, v2, v3",
            "vfmadd.vf v1, fa0, v2",
            "vfmadd.vv v1, v2, v3",
            "vfmax.vv v1, v2, v3",
            "vfmin.vv v1, v2, v3",
            "vfmsac.vf v1, fa0, v2",
            "vfmsac.vv v1, v2, v3",
            "vfmsub.vf v1, fa0, v2",
            "vfmsub.vv v1, v2, v3",
            "vfmul.vf v1, v2, fa0",
            "vfmul.vv v1, v2, v3",
            "vfmv.f.s fa0, v1",
            "vfmv.v.f v1, fa0",
            "vfncvt.f.f.w v1, v2",
            "vfncvt.f.x.w v1, v2",
            "vfncvt.f.xu.w v1, v2",
            "vfncvt.rod.f.f.w v1, v2",
            "vfncvt.x.f.w v1, v2",
            "vfncvt.xu.f.w v1, v2",
            "vfnmacc.vf v1, fa0, v2",
            "vfnmacc.vv v1, v2, v3",
            "vfnmadd.vf v1, fa0, v2",
            "vfnmadd.vv v1, v2, v3",
            "vfnmsac.vf v1, fa0, v2",
            "vfnmsac.vv v1, v2, v3",
            "vfnmsub.vf v1, fa0, v2",
            "vfnmsub.vv v1, v2, v3",
            "vfredmax.vs v1, v2, v3",
            "vfredmin.vs v1, v2, v3",
            "vfredosum.vs v1, v2, v3",
            "vfredusum.vs v1, v2, v3",
            "vfsqrt.v v1, v2",
            "vfsub.vf v1, v2, fa0",
            "vfsub.vv v1, v2, v3",
            "vfwcvt.f.f.v v1, v2",
            "vfwcvt.f.x.v v1, v2",
            "vfwcvt.f.xu.v v1, v2",
            "vfwcvt.x.f.v v1, v2",
            "vfwcvt.xu.f.v v1, v2",
            "vadd.vv v1, v2, v3",
            "vadd.vx v1, v2, a0",
            "fadd.s fa0, fa1, fa2",
            "add a0, a1, a2",
            "sub a0, a1, a2",
            "c.addi a0, 1",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s", "add", "sub", "c.addi")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvfhNotDyed() {
        // v0.1.200 flips this test: the 36 words
        // the Zvfh / Zvfhmin probe verified in
        // 199 (probe-zvfh199.py) that were NOT in
        // the table then are IN the table now
        // (probe-zvfh200.py re-verified all 36
        // under _zve32f / rv64gcv) — only the
        // one dropped word vfround.v still stays
        // dark (unrecognized in all 10 gates in
        // 199, not a real mnemonic at all). The
        // +x forms below still dye neither the
        // whole string nor the bare word: the
        // dotted scan takes the whole dot-suffix
        // segment at once ("vvx" in vfadd.vvx),
        // so the bare word never becomes a
        // candidate. The V / F words already in
        // the table (vadd.vv / vadd.vx / fadd.s)
        // still dye. The 36 words themselves now
        // dye — see riscvZvfhLeftoverAllDye.
        val stemText = listOf(
        "vfround.v",
        ).joinToString("\n")
        val stemSpans = highlightAssembly(stemText)
        for (word in listOf(
        "vfround.v",
        )) {
            assertTrue(
                stemSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        stemText.substring(it.start, it.end) == word
                }
            )
        }
        val prefixText = listOf(
        "vfclass.vx v1, v2",
        "vfcvt.f.x.vx v1, v2",
        "vfcvt.f.xu.vx v1, v2",
        "vfcvt.x.f.vx v1, v2",
        "vfcvt.xu.f.vx v1, v2",
        "vfmax.vfx v1, v2, fa0",
        "vfmerge.vfmx v1, v2, fa0, v0",
        "vfmin.vfx v1, v2, fa0",
        "vfrdiv.vfx v1, v2, fa0",
        "vfrsub.vfx v1, v2, fa0",
        "vfsgnj.vfx v1, v2, fa0",
        "vfsgnj.vvx v1, v2, v3",
        "vfsgnjn.vfx v1, v2, fa0",
        "vfsgnjn.vvx v1, v2, v3",
        "vfsgnjx.vfx v1, v2, fa0",
        "vfsgnjx.vvx v1, v2, v3",
        "vfwadd.vfx v1, v2, fa0",
        "vfwadd.vvx v1, v2, v3",
        "vfwadd.wfx v1, v2, fa0",
        "vfwadd.wvx v1, v2, v3",
        "vfwmacc.vfx v1, fa0, v2",
        "vfwmacc.vvx v1, v2, v3",
        "vfwmsac.vfx v1, fa0, v2",
        "vfwmsac.vvx v1, v2, v3",
        "vfwmul.vfx v1, v2, fa0",
        "vfwmul.vvx v1, v2, v3",
        "vfwnmacc.vfx v1, fa0, v2",
        "vfwnmacc.vvx v1, v2, v3",
        "vfwnmsac.vfx v1, fa0, v2",
        "vfwnmsac.vvx v1, v2, v3",
        "vfwredosum.vsx v1, v2, v3",
        "vfwredusum.vsx v1, v2, v3",
        "vfwsub.vfx v1, v2, fa0",
        "vfwsub.vvx v1, v2, v3",
        "vfwsub.wfx v1, v2, fa0",
        "vfwsub.wvx v1, v2, v3",
        ).joinToString("\n")
        val prefixSpans = highlightAssembly(prefixText)
        for ((whole, base) in listOf(
            "vfclass.vx" to "vfclass.v",
            "vfcvt.f.x.vx" to "vfcvt.f.x.v",
            "vfcvt.f.xu.vx" to "vfcvt.f.xu.v",
            "vfcvt.x.f.vx" to "vfcvt.x.f.v",
            "vfcvt.xu.f.vx" to "vfcvt.xu.f.v",
            "vfmax.vfx" to "vfmax.vf",
            "vfmerge.vfmx" to "vfmerge.vfm",
            "vfmin.vfx" to "vfmin.vf",
            "vfrdiv.vfx" to "vfrdiv.vf",
            "vfrsub.vfx" to "vfrsub.vf",
            "vfsgnj.vfx" to "vfsgnj.vf",
            "vfsgnj.vvx" to "vfsgnj.vv",
            "vfsgnjn.vfx" to "vfsgnjn.vf",
            "vfsgnjn.vvx" to "vfsgnjn.vv",
            "vfsgnjx.vfx" to "vfsgnjx.vf",
            "vfsgnjx.vvx" to "vfsgnjx.vv",
            "vfwadd.vfx" to "vfwadd.vf",
            "vfwadd.vvx" to "vfwadd.vv",
            "vfwadd.wfx" to "vfwadd.wf",
            "vfwadd.wvx" to "vfwadd.wv",
            "vfwmacc.vfx" to "vfwmacc.vf",
            "vfwmacc.vvx" to "vfwmacc.vv",
            "vfwmsac.vfx" to "vfwmsac.vf",
            "vfwmsac.vvx" to "vfwmsac.vv",
            "vfwmul.vfx" to "vfwmul.vf",
            "vfwmul.vvx" to "vfwmul.vv",
            "vfwnmacc.vfx" to "vfwnmacc.vf",
            "vfwnmacc.vvx" to "vfwnmacc.vv",
            "vfwnmsac.vfx" to "vfwnmsac.vf",
            "vfwnmsac.vvx" to "vfwnmsac.vv",
            "vfwredosum.vsx" to "vfwredosum.vs",
            "vfwredusum.vsx" to "vfwredusum.vs",
            "vfwsub.vfx" to "vfwsub.vf",
            "vfwsub.vvx" to "vfwsub.vv",
            "vfwsub.wfx" to "vfwsub.wf",
            "vfwsub.wvx" to "vfwsub.wv",
        )) {
            assertTrue(
                prefixSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        prefixText.substring(it.start, it.end) == whole
                }
            )
            assertTrue(
                prefixSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        prefixText.substring(it.start, it.end) == base
                }
            )
        }
        val plainText = "vadd.vv v1, v2, v3\nvadd.vx v1, v2, a0\nfadd.s fa0, fa1, fa2"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvfhSample() {
        // v0.1.200 flips this test: the 36 words
        // that stayed dark here in 199 (the
        // base-V leftovers) are IN the table now
        // (probe-zvfh200.py re-verified all 36
        // under _zve32f / rv64gcv), so the zvfh
        // text dyes all 69 Zvfh words — the
        // zvfhDark list is gone, merged into
        // zvfhDye. The two texts are rebuilt
        // from the probe word lists (alphabetical
        // order, real operand forms), registers
        // as in 199: the zvfhmin text only uses
        // v1 / v2 plus a0 / a1 / a2 / fa0 / fa1 /
        // fa2; the zvfh text also uses v0 / v3 —
        // so only those registers are asserted
        // in each text.
        val zvfhminText = """
            .text
            .globl zvfhmin_demo
        zvfhmin_demo:
            vfncvt.f.f.w v1, v2
            vfncvt.f.x.w v1, v2
            vfncvt.f.xu.w v1, v2
            vfncvt.rod.f.f.w v1, v2
            vfncvt.x.f.w v1, v2
            vfncvt.xu.f.w v1, v2
            vfwcvt.f.f.v v1, v2
            vfwcvt.f.x.v v1, v2
            vfwcvt.f.xu.v v1, v2
            vfwcvt.x.f.v v1, v2
            vfwcvt.xu.f.v v1, v2
            add a0, a1, a2
            sub a0, a1, a2
            fadd.s fa0, fa1, fa2
            c.addi a0, 1
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val zvfhText = """
            .text
            .globl zvfh_demo
        zvfh_demo:
            vfadd.vf v1, v2, fa0
            vfadd.vv v1, v2, v3
            vfclass.v v1, v2
            vfcvt.f.x.v v1, v2
            vfcvt.f.xu.v v1, v2
            vfcvt.x.f.v v1, v2
            vfcvt.xu.f.v v1, v2
            vfdiv.vf v1, v2, fa0
            vfdiv.vv v1, v2, v3
            vfmacc.vf v1, fa0, v2
            vfmacc.vv v1, v2, v3
            vfmadd.vf v1, fa0, v2
            vfmadd.vv v1, v2, v3
            vfmax.vf v1, v2, fa0
            vfmax.vv v1, v2, v3
            vfmerge.vfm v1, v2, fa0, v0
            vfmin.vf v1, v2, fa0
            vfmin.vv v1, v2, v3
            vfmsac.vf v1, fa0, v2
            vfmsac.vv v1, v2, v3
            vfmsub.vf v1, fa0, v2
            vfmsub.vv v1, v2, v3
            vfmul.vf v1, v2, fa0
            vfmul.vv v1, v2, v3
            vfmv.f.s fa0, v1
            vfmv.v.f v1, fa0
            vfnmacc.vf v1, fa0, v2
            vfnmacc.vv v1, v2, v3
            vfnmadd.vf v1, fa0, v2
            vfnmadd.vv v1, v2, v3
            vfnmsac.vf v1, fa0, v2
            vfnmsac.vv v1, v2, v3
            vfnmsub.vf v1, fa0, v2
            vfnmsub.vv v1, v2, v3
            vfrdiv.vf v1, v2, fa0
            vfredmax.vs v1, v2, v3
            vfredmin.vs v1, v2, v3
            vfredosum.vs v1, v2, v3
            vfredusum.vs v1, v2, v3
            vfrsub.vf v1, v2, fa0
            vfsgnj.vf v1, v2, fa0
            vfsgnj.vv v1, v2, v3
            vfsgnjn.vf v1, v2, fa0
            vfsgnjn.vv v1, v2, v3
            vfsgnjx.vf v1, v2, fa0
            vfsgnjx.vv v1, v2, v3
            vfsqrt.v v1, v2
            vfsub.vf v1, v2, fa0
            vfsub.vv v1, v2, v3
            vfwadd.vf v1, v2, fa0
            vfwadd.vv v1, v2, v3
            vfwadd.wf v1, v2, fa0
            vfwadd.wv v1, v2, v3
            vfwmacc.vf v1, fa0, v2
            vfwmacc.vv v1, v2, v3
            vfwmsac.vf v1, fa0, v2
            vfwmsac.vv v1, v2, v3
            vfwmul.vf v1, v2, fa0
            vfwmul.vv v1, v2, v3
            vfwnmacc.vf v1, fa0, v2
            vfwnmacc.vv v1, v2, v3
            vfwnmsac.vf v1, fa0, v2
            vfwnmsac.vv v1, v2, v3
            vfwredosum.vs v1, v2, v3
            vfwredusum.vs v1, v2, v3
            vfwsub.vf v1, v2, fa0
            vfwsub.vv v1, v2, v3
            vfwsub.wf v1, v2, fa0
            vfwsub.wv v1, v2, v3
            add a0, a1, a2
            sub a0, a1, a2
            fadd.s fa0, fa1, fa2
            c.addi a0, 1
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val zvfhminDye = listOf(
        "vfncvt.f.f.w", "vfncvt.f.x.w", "vfncvt.f.xu.w", "vfncvt.rod.f.f.w", "vfncvt.x.f.w", "vfncvt.xu.f.w", "vfwcvt.f.f.v", "vfwcvt.f.x.v",
        "vfwcvt.f.xu.v", "vfwcvt.x.f.v", "vfwcvt.xu.f.v", "add", "sub", "fadd.s", "c.addi",
        )
        val zvfhDye = listOf(
        "vfadd.vf", "vfadd.vv", "vfclass.v", "vfcvt.f.x.v", "vfcvt.f.xu.v", "vfcvt.x.f.v", "vfcvt.xu.f.v", "vfdiv.vf",
        "vfdiv.vv", "vfmacc.vf", "vfmacc.vv", "vfmadd.vf", "vfmadd.vv", "vfmax.vf", "vfmax.vv", "vfmerge.vfm",
        "vfmin.vf", "vfmin.vv", "vfmsac.vf", "vfmsac.vv", "vfmsub.vf", "vfmsub.vv", "vfmul.vf", "vfmul.vv",
        "vfmv.f.s", "vfmv.v.f", "vfnmacc.vf", "vfnmacc.vv", "vfnmadd.vf", "vfnmadd.vv", "vfnmsac.vf", "vfnmsac.vv",
        "vfnmsub.vf", "vfnmsub.vv", "vfrdiv.vf", "vfredmax.vs", "vfredmin.vs", "vfredosum.vs", "vfredusum.vs", "vfrsub.vf",
        "vfsgnj.vf", "vfsgnj.vv", "vfsgnjn.vf", "vfsgnjn.vv", "vfsgnjx.vf", "vfsgnjx.vv", "vfsqrt.v", "vfsub.vf",
        "vfsub.vv", "vfwadd.vf", "vfwadd.vv", "vfwadd.wf", "vfwadd.wv", "vfwmacc.vf", "vfwmacc.vv", "vfwmsac.vf",
        "vfwmsac.vv", "vfwmul.vf", "vfwmul.vv", "vfwnmacc.vf", "vfwnmacc.vv", "vfwnmsac.vf", "vfwnmsac.vv", "vfwredosum.vs",
        "vfwredusum.vs", "vfwsub.vf", "vfwsub.vv", "vfwsub.wf", "vfwsub.wv", "add", "sub", "fadd.s",
        "c.addi",
        )
        val zvfhminSpans = highlightAssembly(zvfhminText)
        for (word in zvfhminDye + listOf("a0", "a1", "a2", "fa0", "fa1", "fa2", "v1", "v2", "ret", "zvfhmin_demo")) {
            assertTrue(
                zvfhminSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        zvfhminText.substring(it.start, it.end) == word
                }
            )
        }
        val zvfhSpans = highlightAssembly(zvfhText)
        for (word in zvfhDye + listOf("a0", "a1", "a2", "fa0", "fa1", "fa2", "v0", "v1", "v2", "v3", "ret", "zvfh_demo")) {
            assertTrue(
                zvfhSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        zvfhText.substring(it.start, it.end) == word
                }
            )
        }
        for ((text, spans) in listOf(zvfhminText to zvfhminSpans, zvfhText to zvfhSpans)) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.String &&
                        text.substring(it.start, it.end) == "\"hi\""
                }
            )
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Comment &&
                        text.substring(it.start, it.end) == "// done"
                }
            )
            assertTrue(
                spans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        (text.substring(it.start, it.end) == "text" ||
                            text.substring(it.start, it.end) == "globl" ||
                            text.substring(it.start, it.end) == "asciz")
                }
            )
        }
    }

    @Test
    fun riscvZvfhCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-zvfh199.py
        // boundary, 80/80 uppercase assemble):
        // all 44 in-table words in uppercase dye
        // just like their lowercase spellings.
        val text = listOf(
            "VFADD.VF V1, V2, FA0",
            "VFADD.VV V1, V2, V3",
            "VFDIV.VF V1, V2, FA0",
            "VFDIV.VV V1, V2, V3",
            "VFMACC.VF V1, FA0, V2",
            "VFMACC.VV V1, V2, V3",
            "VFMADD.VF V1, FA0, V2",
            "VFMADD.VV V1, V2, V3",
            "VFMAX.VV V1, V2, V3",
            "VFMIN.VV V1, V2, V3",
            "VFMSAC.VF V1, FA0, V2",
            "VFMSAC.VV V1, V2, V3",
            "VFMSUB.VF V1, FA0, V2",
            "VFMSUB.VV V1, V2, V3",
            "VFMUL.VF V1, V2, FA0",
            "VFMUL.VV V1, V2, V3",
            "VFMV.F.S FA0, V1",
            "VFMV.V.F V1, FA0",
            "VFNCVT.F.F.W V1, V2",
            "VFNCVT.F.X.W V1, V2",
            "VFNCVT.F.XU.W V1, V2",
            "VFNCVT.ROD.F.F.W V1, V2",
            "VFNCVT.X.F.W V1, V2",
            "VFNCVT.XU.F.W V1, V2",
            "VFNMACC.VF V1, FA0, V2",
            "VFNMACC.VV V1, V2, V3",
            "VFNMADD.VF V1, FA0, V2",
            "VFNMADD.VV V1, V2, V3",
            "VFNMSAC.VF V1, FA0, V2",
            "VFNMSAC.VV V1, V2, V3",
            "VFNMSUB.VF V1, FA0, V2",
            "VFNMSUB.VV V1, V2, V3",
            "VFREDMAX.VS V1, V2, V3",
            "VFREDMIN.VS V1, V2, V3",
            "VFREDOSUM.VS V1, V2, V3",
            "VFREDUSUM.VS V1, V2, V3",
            "VFSQRT.V V1, V2",
            "VFSUB.VF V1, V2, FA0",
            "VFSUB.VV V1, V2, V3",
            "VFWCVT.F.F.V V1, V2",
            "VFWCVT.F.X.V V1, V2",
            "VFWCVT.F.XU.V V1, V2",
            "VFWCVT.X.F.V V1, V2",
            "VFWCVT.XU.F.V V1, V2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
        "VFADD.VF", "VFADD.VV", "VFDIV.VF", "VFDIV.VV", "VFMACC.VF", "VFMACC.VV", "VFMADD.VF", "VFMADD.VV",
        "VFMAX.VV", "VFMIN.VV", "VFMSAC.VF", "VFMSAC.VV", "VFMSUB.VF", "VFMSUB.VV", "VFMUL.VF", "VFMUL.VV",
        "VFMV.F.S", "VFMV.V.F", "VFNCVT.F.F.W", "VFNCVT.F.X.W", "VFNCVT.F.XU.W", "VFNCVT.ROD.F.F.W", "VFNCVT.X.F.W", "VFNCVT.XU.F.W",
        "VFNMACC.VF", "VFNMACC.VV", "VFNMADD.VF", "VFNMADD.VV", "VFNMSAC.VF", "VFNMSAC.VV", "VFNMSUB.VF", "VFNMSUB.VV",
        "VFREDMAX.VS", "VFREDMIN.VS", "VFREDOSUM.VS", "VFREDUSUM.VS", "VFSQRT.V", "VFSUB.VF", "VFSUB.VV", "VFWCVT.F.F.V",
        "VFWCVT.F.X.V", "VFWCVT.F.XU.V", "VFWCVT.X.F.V", "VFWCVT.XU.F.V",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvfhLeftoverAllDye() {
        // The 36 base-V floating-point leftovers the
        // 199 probe found unlisted (probe-zvfh199.py,
        // verified-table-zvfh199.txt) and this round
        // re-verified under _zve32f / rv64gcv
        // (probe-zvfh200.py, verified-table-zvfh200.txt):
        // all 36 enter the dotted table this round.
        // Each word on its own line, in its real
        // operand form; the count below catches
        // any drift between the probe and this
        // test. The V / F / base / C words
        // already in the table (vadd.vv / vadd.vx
        // / fadd.s / add / sub / c.addi) still
        // dye.
        val words = listOf(
        "vfclass.v", "vfcvt.f.x.v", "vfcvt.f.xu.v", "vfcvt.x.f.v", "vfcvt.xu.f.v", "vfmax.vf", "vfmerge.vfm", "vfmin.vf",
        "vfrdiv.vf", "vfrsub.vf", "vfsgnj.vf", "vfsgnj.vv", "vfsgnjn.vf", "vfsgnjn.vv", "vfsgnjx.vf", "vfsgnjx.vv",
        "vfwadd.vf", "vfwadd.vv", "vfwadd.wf", "vfwadd.wv", "vfwmacc.vf", "vfwmacc.vv", "vfwmsac.vf", "vfwmsac.vv",
        "vfwmul.vf", "vfwmul.vv", "vfwnmacc.vf", "vfwnmacc.vv", "vfwnmsac.vf", "vfwnmsac.vv", "vfwredosum.vs", "vfwredusum.vs",
        "vfwsub.vf", "vfwsub.vv", "vfwsub.wf", "vfwsub.wv",
        )
        assertEquals(36, words.size)
        val text = listOf(
            "vfclass.v v1, v2",
            "vfcvt.f.x.v v1, v2",
            "vfcvt.f.xu.v v1, v2",
            "vfcvt.x.f.v v1, v2",
            "vfcvt.xu.f.v v1, v2",
            "vfmax.vf v1, v2, fa0",
            "vfmerge.vfm v1, v2, fa0, v0",
            "vfmin.vf v1, v2, fa0",
            "vfrdiv.vf v1, v2, fa0",
            "vfrsub.vf v1, v2, fa0",
            "vfsgnj.vf v1, v2, fa0",
            "vfsgnj.vv v1, v2, v3",
            "vfsgnjn.vf v1, v2, fa0",
            "vfsgnjn.vv v1, v2, v3",
            "vfsgnjx.vf v1, v2, fa0",
            "vfsgnjx.vv v1, v2, v3",
            "vfwadd.vf v1, v2, fa0",
            "vfwadd.vv v1, v2, v3",
            "vfwadd.wf v1, v2, fa0",
            "vfwadd.wv v1, v2, v3",
            "vfwmacc.vf v1, fa0, v2",
            "vfwmacc.vv v1, v2, v3",
            "vfwmsac.vf v1, fa0, v2",
            "vfwmsac.vv v1, v2, v3",
            "vfwmul.vf v1, v2, fa0",
            "vfwmul.vv v1, v2, v3",
            "vfwnmacc.vf v1, fa0, v2",
            "vfwnmacc.vv v1, v2, v3",
            "vfwnmsac.vf v1, fa0, v2",
            "vfwnmsac.vv v1, v2, v3",
            "vfwredosum.vs v1, v2, v3",
            "vfwredusum.vs v1, v2, v3",
            "vfwsub.vf v1, v2, fa0",
            "vfwsub.vv v1, v2, v3",
            "vfwsub.wf v1, v2, fa0",
            "vfwsub.wv v1, v2, v3",
            "vadd.vv v1, v2, v3",
            "vadd.vx v1, v2, a0",
            "fadd.s fa0, fa1, fa2",
            "add a0, a1, a2",
            "sub a0, a1, a2",
            "c.addi a0, 1",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s", "add", "sub", "c.addi")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvfhLeftoverNotDyed() {
        // The near-miss forms of the 36 leftover
        // words (probe-zvfh200.py, near-miss-
        // zvfh200.txt): word + x, last letter of
        // the dot suffix swapped for x, last
        // letter of the stem swapped for q — all
        // 108 assemble under no gate. The stem
        // swap uses q, not x: swapping x onto
        // vfsgnjn spells the real word vfsgnjx
        // (the probe caught that in its first
        // round). Each form is asserted on its
        // own: no Keyword span whose text is the
        // form itself — never a whole-line
        // zero-Keyword check, the registers on
        // the lines are Keyword themselves. The
        // +x pairs also assert the bare word
        // never dyes (the dotted scan takes the
        // whole dot-suffix segment at once, so
        // the bare word never becomes a
        // candidate); the suffix / stem swaps
        // do not contain the bare word at all,
        // so only the whole form is asserted
        // there. Every near form was checked
        // against the real source before writing
        // this test: no dot-prefix of any of
        // them is in the dotted table, and no
        // stem of any of them is a plain
        // mnemonic.
        val plusxText = listOf(
        "vfclass.vx v1, v2",
        "vfcvt.f.x.vx v1, v2",
        "vfcvt.f.xu.vx v1, v2",
        "vfcvt.x.f.vx v1, v2",
        "vfcvt.xu.f.vx v1, v2",
        "vfmax.vfx v1, v2, fa0",
        "vfmerge.vfmx v1, v2, fa0, v0",
        "vfmin.vfx v1, v2, fa0",
        "vfrdiv.vfx v1, v2, fa0",
        "vfrsub.vfx v1, v2, fa0",
        "vfsgnj.vfx v1, v2, fa0",
        "vfsgnj.vvx v1, v2, v3",
        "vfsgnjn.vfx v1, v2, fa0",
        "vfsgnjn.vvx v1, v2, v3",
        "vfsgnjx.vfx v1, v2, fa0",
        "vfsgnjx.vvx v1, v2, v3",
        "vfwadd.vfx v1, v2, fa0",
        "vfwadd.vvx v1, v2, v3",
        "vfwadd.wfx v1, v2, fa0",
        "vfwadd.wvx v1, v2, v3",
        "vfwmacc.vfx v1, fa0, v2",
        "vfwmacc.vvx v1, v2, v3",
        "vfwmsac.vfx v1, fa0, v2",
        "vfwmsac.vvx v1, v2, v3",
        "vfwmul.vfx v1, v2, fa0",
        "vfwmul.vvx v1, v2, v3",
        "vfwnmacc.vfx v1, fa0, v2",
        "vfwnmacc.vvx v1, v2, v3",
        "vfwnmsac.vfx v1, fa0, v2",
        "vfwnmsac.vvx v1, v2, v3",
        "vfwredosum.vsx v1, v2, v3",
        "vfwredusum.vsx v1, v2, v3",
        "vfwsub.vfx v1, v2, fa0",
        "vfwsub.vvx v1, v2, v3",
        "vfwsub.wfx v1, v2, fa0",
        "vfwsub.wvx v1, v2, v3",
        ).joinToString("\n")
        val plusxSpans = highlightAssembly(plusxText)
        for ((whole, base) in listOf(
            "vfclass.vx" to "vfclass.v",
            "vfcvt.f.x.vx" to "vfcvt.f.x.v",
            "vfcvt.f.xu.vx" to "vfcvt.f.xu.v",
            "vfcvt.x.f.vx" to "vfcvt.x.f.v",
            "vfcvt.xu.f.vx" to "vfcvt.xu.f.v",
            "vfmax.vfx" to "vfmax.vf",
            "vfmerge.vfmx" to "vfmerge.vfm",
            "vfmin.vfx" to "vfmin.vf",
            "vfrdiv.vfx" to "vfrdiv.vf",
            "vfrsub.vfx" to "vfrsub.vf",
            "vfsgnj.vfx" to "vfsgnj.vf",
            "vfsgnj.vvx" to "vfsgnj.vv",
            "vfsgnjn.vfx" to "vfsgnjn.vf",
            "vfsgnjn.vvx" to "vfsgnjn.vv",
            "vfsgnjx.vfx" to "vfsgnjx.vf",
            "vfsgnjx.vvx" to "vfsgnjx.vv",
            "vfwadd.vfx" to "vfwadd.vf",
            "vfwadd.vvx" to "vfwadd.vv",
            "vfwadd.wfx" to "vfwadd.wf",
            "vfwadd.wvx" to "vfwadd.wv",
            "vfwmacc.vfx" to "vfwmacc.vf",
            "vfwmacc.vvx" to "vfwmacc.vv",
            "vfwmsac.vfx" to "vfwmsac.vf",
            "vfwmsac.vvx" to "vfwmsac.vv",
            "vfwmul.vfx" to "vfwmul.vf",
            "vfwmul.vvx" to "vfwmul.vv",
            "vfwnmacc.vfx" to "vfwnmacc.vf",
            "vfwnmacc.vvx" to "vfwnmacc.vv",
            "vfwnmsac.vfx" to "vfwnmsac.vf",
            "vfwnmsac.vvx" to "vfwnmsac.vv",
            "vfwredosum.vsx" to "vfwredosum.vs",
            "vfwredusum.vsx" to "vfwredusum.vs",
            "vfwsub.vfx" to "vfwsub.vf",
            "vfwsub.vvx" to "vfwsub.vv",
            "vfwsub.wfx" to "vfwsub.wf",
            "vfwsub.wvx" to "vfwsub.wv",
        )) {
            assertTrue(
                plusxSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        plusxText.substring(it.start, it.end) == whole
                }
            )
            assertTrue(
                plusxSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        plusxText.substring(it.start, it.end) == base
                }
            )
        }
        val suffixText = listOf(
        "vfclass.x v1, v2",
        "vfcvt.f.x.x v1, v2",
        "vfcvt.f.xu.x v1, v2",
        "vfcvt.x.f.x v1, v2",
        "vfcvt.xu.f.x v1, v2",
        "vfmax.vx v1, v2, fa0",
        "vfmerge.vfx v1, v2, fa0, v0",
        "vfmin.vx v1, v2, fa0",
        "vfrdiv.vx v1, v2, fa0",
        "vfrsub.vx v1, v2, fa0",
        "vfsgnj.vx v1, v2, fa0",
        "vfsgnj.vx v1, v2, v3",
        "vfsgnjn.vx v1, v2, fa0",
        "vfsgnjn.vx v1, v2, v3",
        "vfsgnjx.vx v1, v2, fa0",
        "vfsgnjx.vx v1, v2, v3",
        "vfwadd.vx v1, v2, fa0",
        "vfwadd.vx v1, v2, v3",
        "vfwadd.wx v1, v2, fa0",
        "vfwadd.wx v1, v2, v3",
        "vfwmacc.vx v1, fa0, v2",
        "vfwmacc.vx v1, v2, v3",
        "vfwmsac.vx v1, fa0, v2",
        "vfwmsac.vx v1, v2, v3",
        "vfwmul.vx v1, v2, fa0",
        "vfwmul.vx v1, v2, v3",
        "vfwnmacc.vx v1, fa0, v2",
        "vfwnmacc.vx v1, v2, v3",
        "vfwnmsac.vx v1, fa0, v2",
        "vfwnmsac.vx v1, v2, v3",
        "vfwredosum.vx v1, v2, v3",
        "vfwredusum.vx v1, v2, v3",
        "vfwsub.vx v1, v2, fa0",
        "vfwsub.vx v1, v2, v3",
        "vfwsub.wx v1, v2, fa0",
        "vfwsub.wx v1, v2, v3",
        ).joinToString("\n")
        val suffixSpans = highlightAssembly(suffixText)
        for (whole in listOf(
        "vfclass.x", "vfcvt.f.x.x", "vfcvt.f.xu.x", "vfcvt.x.f.x", "vfcvt.xu.f.x", "vfmax.vx", "vfmerge.vfx", "vfmin.vx",
        "vfrdiv.vx", "vfrsub.vx", "vfsgnj.vx", "vfsgnj.vx", "vfsgnjn.vx", "vfsgnjn.vx", "vfsgnjx.vx", "vfsgnjx.vx",
        "vfwadd.vx", "vfwadd.vx", "vfwadd.wx", "vfwadd.wx", "vfwmacc.vx", "vfwmacc.vx", "vfwmsac.vx", "vfwmsac.vx",
        "vfwmul.vx", "vfwmul.vx", "vfwnmacc.vx", "vfwnmacc.vx", "vfwnmsac.vx", "vfwnmsac.vx", "vfwredosum.vx", "vfwredusum.vx",
        "vfwsub.vx", "vfwsub.vx", "vfwsub.wx", "vfwsub.wx",
        )) {
            assertTrue(
                suffixSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        suffixText.substring(it.start, it.end) == whole
                }
            )
        }
        val stemText = listOf(
        "vfclasq.v v1, v2",
        "vfcvq.f.x.v v1, v2",
        "vfcvq.f.xu.v v1, v2",
        "vfcvq.x.f.v v1, v2",
        "vfcvq.xu.f.v v1, v2",
        "vfmaq.vf v1, v2, fa0",
        "vfmergq.vfm v1, v2, fa0, v0",
        "vfmiq.vf v1, v2, fa0",
        "vfrdiq.vf v1, v2, fa0",
        "vfrsuq.vf v1, v2, fa0",
        "vfsgnq.vf v1, v2, fa0",
        "vfsgnq.vv v1, v2, v3",
        "vfsgnjq.vf v1, v2, fa0",
        "vfsgnjq.vv v1, v2, v3",
        "vfsgnjq.vf v1, v2, fa0",
        "vfsgnjq.vv v1, v2, v3",
        "vfwadq.vf v1, v2, fa0",
        "vfwadq.vv v1, v2, v3",
        "vfwadq.wf v1, v2, fa0",
        "vfwadq.wv v1, v2, v3",
        "vfwmacq.vf v1, fa0, v2",
        "vfwmacq.vv v1, v2, v3",
        "vfwmsaq.vf v1, fa0, v2",
        "vfwmsaq.vv v1, v2, v3",
        "vfwmuq.vf v1, v2, fa0",
        "vfwmuq.vv v1, v2, v3",
        "vfwnmacq.vf v1, fa0, v2",
        "vfwnmacq.vv v1, v2, v3",
        "vfwnmsaq.vf v1, fa0, v2",
        "vfwnmsaq.vv v1, v2, v3",
        "vfwredosuq.vs v1, v2, v3",
        "vfwredusuq.vs v1, v2, v3",
        "vfwsuq.vf v1, v2, fa0",
        "vfwsuq.vv v1, v2, v3",
        "vfwsuq.wf v1, v2, fa0",
        "vfwsuq.wv v1, v2, v3",
        ).joinToString("\n")
        val stemSpans = highlightAssembly(stemText)
        for (whole in listOf(
        "vfclasq.v", "vfcvq.f.x.v", "vfcvq.f.xu.v", "vfcvq.x.f.v", "vfcvq.xu.f.v", "vfmaq.vf", "vfmergq.vfm", "vfmiq.vf",
        "vfrdiq.vf", "vfrsuq.vf", "vfsgnq.vf", "vfsgnq.vv", "vfsgnjq.vf", "vfsgnjq.vv", "vfsgnjq.vf", "vfsgnjq.vv",
        "vfwadq.vf", "vfwadq.vv", "vfwadq.wf", "vfwadq.wv", "vfwmacq.vf", "vfwmacq.vv", "vfwmsaq.vf", "vfwmsaq.vv",
        "vfwmuq.vf", "vfwmuq.vv", "vfwnmacq.vf", "vfwnmacq.vv", "vfwnmsaq.vf", "vfwnmsaq.vv", "vfwredosuq.vs", "vfwredusuq.vs",
        "vfwsuq.vf", "vfwsuq.vv", "vfwsuq.wf", "vfwsuq.wv",
        )) {
            assertTrue(
                stemSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        stemText.substring(it.start, it.end) == whole
                }
            )
        }
        val plainText = "vadd.vv v1, v2, v3\nvadd.vx v1, v2, a0\nfadd.s fa0, fa1, fa2"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("vadd.vv", "vadd.vx", "fadd.s")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun riscvZvfhLeftoverSample() {
        // One small routine, end to end, in the
        // shape of test-highlight-zvfh200.s: the
        // 36 leftover words in their real operand
        // forms, add / sub / fadd.s / c.addi
        // already in the table, plus a label,
        // registers, a string and a comment — and
        // the directives stay plain. The text
        // uses v0 (vfmerge.vfm) / v1 / v2 / v3
        // plus a0 / a1 / a2 / fa0 / fa1 / fa2 —
        // so only those registers are asserted.
        val text = """
            .text
            .globl zvfh_leftover_demo
        zvfh_leftover_demo:
            vfclass.v v1, v2
            vfcvt.f.x.v v1, v2
            vfcvt.f.xu.v v1, v2
            vfcvt.x.f.v v1, v2
            vfcvt.xu.f.v v1, v2
            vfmax.vf v1, v2, fa0
            vfmerge.vfm v1, v2, fa0, v0
            vfmin.vf v1, v2, fa0
            vfrdiv.vf v1, v2, fa0
            vfrsub.vf v1, v2, fa0
            vfsgnj.vf v1, v2, fa0
            vfsgnj.vv v1, v2, v3
            vfsgnjn.vf v1, v2, fa0
            vfsgnjn.vv v1, v2, v3
            vfsgnjx.vf v1, v2, fa0
            vfsgnjx.vv v1, v2, v3
            vfwadd.vf v1, v2, fa0
            vfwadd.vv v1, v2, v3
            vfwadd.wf v1, v2, fa0
            vfwadd.wv v1, v2, v3
            vfwmacc.vf v1, fa0, v2
            vfwmacc.vv v1, v2, v3
            vfwmsac.vf v1, fa0, v2
            vfwmsac.vv v1, v2, v3
            vfwmul.vf v1, v2, fa0
            vfwmul.vv v1, v2, v3
            vfwnmacc.vf v1, fa0, v2
            vfwnmacc.vv v1, v2, v3
            vfwnmsac.vf v1, fa0, v2
            vfwnmsac.vv v1, v2, v3
            vfwredosum.vs v1, v2, v3
            vfwredusum.vs v1, v2, v3
            vfwsub.vf v1, v2, fa0
            vfwsub.vv v1, v2, v3
            vfwsub.wf v1, v2, fa0
            vfwsub.wv v1, v2, v3
            add a0, a1, a2
            sub a0, a1, a2
            fadd.s fa0, fa1, fa2
            c.addi a0, 1
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val dye = listOf(
        "vfclass.v", "vfcvt.f.x.v", "vfcvt.f.xu.v", "vfcvt.x.f.v", "vfcvt.xu.f.v", "vfmax.vf", "vfmerge.vfm", "vfmin.vf",
        "vfrdiv.vf", "vfrsub.vf", "vfsgnj.vf", "vfsgnj.vv", "vfsgnjn.vf", "vfsgnjn.vv", "vfsgnjx.vf", "vfsgnjx.vv",
        "vfwadd.vf", "vfwadd.vv", "vfwadd.wf", "vfwadd.wv", "vfwmacc.vf", "vfwmacc.vv", "vfwmsac.vf", "vfwmsac.vv",
        "vfwmul.vf", "vfwmul.vv", "vfwnmacc.vf", "vfwnmacc.vv", "vfwnmsac.vf", "vfwnmsac.vv", "vfwredosum.vs", "vfwredusum.vs",
        "vfwsub.vf", "vfwsub.vv", "vfwsub.wf", "vfwsub.wv", "add", "sub", "fadd.s", "c.addi",
        )
        val spans = highlightAssembly(text)
        for (word in dye + listOf("a0", "a1", "a2", "fa0", "fa1", "fa2", "v0", "v1", "v2", "v3", "ret", "zvfh_leftover_demo")) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun riscvZvfhLeftoverCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-zvfh200.py
        // boundary, 36/36 uppercase assemble):
        // all 36 leftover words in uppercase dye
        // just like their lowercase spellings.
        val text = listOf(
            "VFCLASS.V V1, V2",
            "VFCVT.F.X.V V1, V2",
            "VFCVT.F.XU.V V1, V2",
            "VFCVT.X.F.V V1, V2",
            "VFCVT.XU.F.V V1, V2",
            "VFMAX.VF V1, V2, FA0",
            "VFMERGE.VFM V1, V2, FA0, V0",
            "VFMIN.VF V1, V2, FA0",
            "VFRDIV.VF V1, V2, FA0",
            "VFRSUB.VF V1, V2, FA0",
            "VFSGNJ.VF V1, V2, FA0",
            "VFSGNJ.VV V1, V2, V3",
            "VFSGNJN.VF V1, V2, FA0",
            "VFSGNJN.VV V1, V2, V3",
            "VFSGNJX.VF V1, V2, FA0",
            "VFSGNJX.VV V1, V2, V3",
            "VFWADD.VF V1, V2, FA0",
            "VFWADD.VV V1, V2, V3",
            "VFWADD.WF V1, V2, FA0",
            "VFWADD.WV V1, V2, V3",
            "VFWMACC.VF V1, FA0, V2",
            "VFWMACC.VV V1, V2, V3",
            "VFWMSAC.VF V1, FA0, V2",
            "VFWMSAC.VV V1, V2, V3",
            "VFWMUL.VF V1, V2, FA0",
            "VFWMUL.VV V1, V2, V3",
            "VFWNMACC.VF V1, FA0, V2",
            "VFWNMACC.VV V1, V2, V3",
            "VFWNMSAC.VF V1, FA0, V2",
            "VFWNMSAC.VV V1, V2, V3",
            "VFWREDOSUM.VS V1, V2, V3",
            "VFWREDUSUM.VS V1, V2, V3",
            "VFWSUB.VF V1, V2, FA0",
            "VFWSUB.VV V1, V2, V3",
            "VFWSUB.WF V1, V2, FA0",
            "VFWSUB.WV V1, V2, V3",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
        "VFCLASS.V", "VFCVT.F.X.V", "VFCVT.F.XU.V", "VFCVT.X.F.V", "VFCVT.XU.F.V", "VFMAX.VF", "VFMERGE.VFM", "VFMIN.VF",
        "VFRDIV.VF", "VFRSUB.VF", "VFSGNJ.VF", "VFSGNJ.VV", "VFSGNJN.VF", "VFSGNJN.VV", "VFSGNJX.VF", "VFSGNJX.VV",
        "VFWADD.VF", "VFWADD.VV", "VFWADD.WF", "VFWADD.WV", "VFWMACC.VF", "VFWMACC.VV", "VFWMSAC.VF", "VFWMSAC.VV",
        "VFWMUL.VF", "VFWMUL.VV", "VFWNMACC.VF", "VFWNMACC.VV", "VFWNMSAC.VF", "VFWNMSAC.VV", "VFWREDOSUM.VS", "VFWREDUSUM.VS",
        "VFWSUB.VF", "VFWSUB.VV", "VFWSUB.WF", "VFWSUB.WV",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a32VfpAllDye() {
        // Every new A32 VFP word the probe
        // verified this round (probe-a32vfp178.py,
        // verified-table-a32vfp.txt): 58 words,
        // 2 plain (vmov / vsqrt) and 56 dotted
        // (arithmetic 18, fused multiply-add 8,
        // two-operand 6, compare 4, convert 18,
        // move 2). Each word on its own line, in
        // its real operand form; the count below
        // catches any drift between the probe
        // and this test.
        val words = listOf(
        "vabs.f32", "vabs.f64", "vadd.f32", "vadd.f64", "vcmp.f32", "vcmp.f64", "vcmpe.f32", "vcmpe.f64",
        "vcvt.f32.f64", "vcvt.f32.s32", "vcvt.f32.u32", "vcvt.f64.f32", "vcvt.f64.s32", "vcvt.f64.u32", "vcvt.s32.f32", "vcvt.s32.f64",
        "vcvt.u32.f32", "vcvt.u32.f64", "vcvtb.f16.f32", "vcvtb.f32.f16", "vcvtr.s32.f32", "vcvtr.s32.f64", "vcvtr.u32.f32", "vcvtr.u32.f64",
        "vcvtt.f16.f32", "vcvtt.f32.f16", "vdiv.f32", "vdiv.f64", "vfma.f32", "vfma.f64", "vfms.f32", "vfms.f64",
        "vfnma.f32", "vfnma.f64", "vfnms.f32", "vfnms.f64", "vmla.f32", "vmla.f64", "vmls.f32", "vmls.f64",
        "vmov", "vmov.f32", "vmov.f64", "vmul.f32", "vmul.f64", "vneg.f32", "vneg.f64", "vnmla.f32",
        "vnmla.f64", "vnmls.f32", "vnmls.f64", "vnmul.f32", "vnmul.f64", "vsqrt", "vsqrt.f32", "vsqrt.f64",
        "vsub.f32", "vsub.f64",
        )
        assertEquals(58, words.size)
        val text = listOf(
            "vabs.f32 s0, s1",
            "vabs.f64 d0, d1",
            "vadd.f32 s0, s1, s2",
            "vadd.f64 d0, d1, d2",
            "vcmp.f32 s0, s1",
            "vcmp.f64 d0, d1",
            "vcmpe.f32 s0, s1",
            "vcmpe.f64 d0, d1",
            "vcvt.f32.f64 s0, d1",
            "vcvt.f32.s32 s0, s1",
            "vcvt.f32.u32 s0, s1",
            "vcvt.f64.f32 d0, s1",
            "vcvt.f64.s32 d0, s1",
            "vcvt.f64.u32 d0, s1",
            "vcvt.s32.f32 s0, s1",
            "vcvt.s32.f64 s0, d1",
            "vcvt.u32.f32 s0, s1",
            "vcvt.u32.f64 s0, d1",
            "vcvtb.f16.f32 s0, s1",
            "vcvtb.f32.f16 s0, s1",
            "vcvtr.s32.f32 s0, s1",
            "vcvtr.s32.f64 s0, d1",
            "vcvtr.u32.f32 s0, s1",
            "vcvtr.u32.f64 s0, d1",
            "vcvtt.f16.f32 s0, s1",
            "vcvtt.f32.f16 s0, s1",
            "vdiv.f32 s0, s1, s2",
            "vdiv.f64 d0, d1, d2",
            "vfma.f32 s0, s1, s2",
            "vfma.f64 d0, d1, d2",
            "vfms.f32 s0, s1, s2",
            "vfms.f64 d0, d1, d2",
            "vfnma.f32 s0, s1, s2",
            "vfnma.f64 d0, d1, d2",
            "vfnms.f32 s0, s1, s2",
            "vfnms.f64 d0, d1, d2",
            "vmla.f32 s0, s1, s2",
            "vmla.f64 d0, d1, d2",
            "vmls.f32 s0, s1, s2",
            "vmls.f64 d0, d1, d2",
            "vmov s0, r0",
            "vmov.f32 s0, s1",
            "vmov.f64 d0, d1",
            "vmul.f32 s0, s1, s2",
            "vmul.f64 d0, d1, d2",
            "vneg.f32 s0, s1",
            "vneg.f64 d0, d1",
            "vnmla.f32 s0, s1, s2",
            "vnmla.f64 d0, d1, d2",
            "vnmls.f32 s0, s1, s2",
            "vnmls.f64 d0, d1, d2",
            "vnmul.f32 s0, s1, s2",
            "vnmul.f64 d0, d1, d2",
            "vsqrt s0, s1",
            "vsqrt.f32 s0, s1",
            "vsqrt.f64 d0, d1",
            "vsub.f32 s0, s1, s2",
            "vsub.f64 d0, d1, d2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a32VfpNotDyed() {
        // Near-miss spellings that do not assemble
        // (probe-a32vfp178.py boundary): the 2 plain
        // words + x (vmovx / vsqrtx), the 56 dotted
        // words with their stem's last letter changed
        // to x (vadx.f32 / vcmx.f32 / vcvtx.f32.f64
        // and 43 more — vmla / vmls, vfma / vfms,
        // vfnma / vfnms and vnmla / vnmls collide
        // on the same changed stem, and vcvt /
        // vcvtr / vcvtb / vcvtt collide on two,
        // so 56 words give 46 distinct
        // near-misses),
        // and the 3 still-dropped words (vcvt.f16.f32 /
        // vcvt.f32.f16 / vsel.f32 — vadd.f16 / vcmp.f16
        // revived in v0.1.179, probe-a32armv8fp179.py,
        // so they are out of this list now). The dotted new words are not
        // asserted with a +x form — vadd.f32x still
        // dyes its in-table prefix vadd.f32 (the
        // dotted scan takes the longest prefix in
        // the table, same as fence.i2 in v0.1.150).
        // The words already in the table (mov / add /
        // sub / ldr / str / cmp / b / bl / push /
        // pop / nop / bx) still dye.
        val nearText = listOf(
        "vmovx", "vsqrtx", "vabx.f32", "vabx.f64", "vadx.f32", "vadx.f64", "vcmpx.f32", "vcmpx.f64",
        "vcmx.f32", "vcmx.f64", "vcvtx.f16.f32", "vcvtx.f32.f16", "vcvtx.s32.f32", "vcvtx.s32.f64", "vcvtx.u32.f32", "vcvtx.u32.f64",
        "vcvx.f32.f64", "vcvx.f32.s32", "vcvx.f32.u32", "vcvx.f64.f32", "vcvx.f64.s32", "vcvx.f64.u32", "vcvx.s32.f32", "vcvx.s32.f64",
        "vcvx.u32.f32", "vcvx.u32.f64", "vdix.f32", "vdix.f64", "vfmx.f32", "vfmx.f64", "vfnmx.f32", "vfnmx.f64",
        "vmlx.f32", "vmlx.f64", "vmox.f32", "vmox.f64", "vmux.f32", "vmux.f64", "vnex.f32", "vnex.f64",
        "vnmlx.f32", "vnmlx.f64", "vnmux.f32", "vnmux.f64", "vsqrx.f32", "vsqrx.f64", "vsux.f32", "vsux.f64",
        "vcvt.f16.f32", "vcvt.f32.f16", "vsel.f32",
        ).joinToString("\n")
        val nearSpans = highlightAssembly(nearText)
        assertTrue(
            nearSpans.none { it.kind == PythonSpanKind.Keyword }
        )
        val plainText = "mov r0, r1\nadd r0, r1, r2\nsub r0, r1, r2\nldr r0, [r1]\nstr r0, [r1]\ncmp r0, r1\nb L_verify\nbl L_verify\npush {r0}\npop {r0}\nnop\nbx lr"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("mov", "add", "sub", "ldr", "str", "cmp", "b", "bl", "push", "pop", "nop", "bx")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a32VfpSample() {
        // One small A32 VFP routine, end to end,
        // in the shape of test-highlight-a32vfp.s:
        // the 58 new words in their real operand
        // forms, the 12 control words already in
        // the table, plus labels, registers, a
        // string and a comment — and the directives
        // stay plain.
        // s0 / s1 / s2 / d0 / d1 / d2 / r0 / r1 /
        // r2 / lr are the only registers in this
        // text, so only they are asserted.
        val text = """
            .text
            .globl a32vfp_demo
        a32vfp_demo:
            vabs.f32 s0, s1
            vabs.f64 d0, d1
            vadd.f32 s0, s1, s2
            vadd.f64 d0, d1, d2
            vcmp.f32 s0, s1
            vcmp.f64 d0, d1
            vcmpe.f32 s0, s1
            vcmpe.f64 d0, d1
            vcvt.f32.f64 s0, d1
            vcvt.f32.s32 s0, s1
            vcvt.f32.u32 s0, s1
            vcvt.f64.f32 d0, s1
            vcvt.f64.s32 d0, s1
            vcvt.f64.u32 d0, s1
            vcvt.s32.f32 s0, s1
            vcvt.s32.f64 s0, d1
            vcvt.u32.f32 s0, s1
            vcvt.u32.f64 s0, d1
            vcvtb.f16.f32 s0, s1
            vcvtb.f32.f16 s0, s1
            vcvtr.s32.f32 s0, s1
            vcvtr.s32.f64 s0, d1
            vcvtr.u32.f32 s0, s1
            vcvtr.u32.f64 s0, d1
            vcvtt.f16.f32 s0, s1
            vcvtt.f32.f16 s0, s1
            vdiv.f32 s0, s1, s2
            vdiv.f64 d0, d1, d2
            vfma.f32 s0, s1, s2
            vfma.f64 d0, d1, d2
            vfms.f32 s0, s1, s2
            vfms.f64 d0, d1, d2
            vfnma.f32 s0, s1, s2
            vfnma.f64 d0, d1, d2
            vfnms.f32 s0, s1, s2
            vfnms.f64 d0, d1, d2
            vmla.f32 s0, s1, s2
            vmla.f64 d0, d1, d2
            vmls.f32 s0, s1, s2
            vmls.f64 d0, d1, d2
            vmov s0, r0
            vmov.f32 s0, s1
            vmov.f64 d0, d1
            vmul.f32 s0, s1, s2
            vmul.f64 d0, d1, d2
            vneg.f32 s0, s1
            vneg.f64 d0, d1
            vnmla.f32 s0, s1, s2
            vnmla.f64 d0, d1, d2
            vnmls.f32 s0, s1, s2
            vnmls.f64 d0, d1, d2
            vnmul.f32 s0, s1, s2
            vnmul.f64 d0, d1, d2
            vsqrt s0, s1
            vsqrt.f32 s0, s1
            vsqrt.f64 d0, d1
            vsub.f32 s0, s1, s2
            vsub.f64 d0, d1, d2
            mov r0, r1
            add r0, r1, r2
            sub r0, r1, r2
            ldr r0, [r1]
            str r0, [r1]
            cmp r0, r1
            b L_verify
            bl L_verify
            push {r0}
            pop {r0}
            nop
            bx lr
        L_verify:
            bx lr
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf(
            "a32vfp_demo", "L_verify", "vabs.f32", "vabs.f64", "vadd.f32", "vadd.f64", "vcmp.f32", "vcmp.f64",
            "vcmpe.f32", "vcmpe.f64", "vcvt.f32.f64", "vcvt.f32.s32", "vcvt.f32.u32", "vcvt.f64.f32", "vcvt.f64.s32", "vcvt.f64.u32",
            "vcvt.s32.f32", "vcvt.s32.f64", "vcvt.u32.f32", "vcvt.u32.f64", "vcvtb.f16.f32", "vcvtb.f32.f16", "vcvtr.s32.f32", "vcvtr.s32.f64",
            "vcvtr.u32.f32", "vcvtr.u32.f64", "vcvtt.f16.f32", "vcvtt.f32.f16", "vdiv.f32", "vdiv.f64", "vfma.f32", "vfma.f64",
            "vfms.f32", "vfms.f64", "vfnma.f32", "vfnma.f64", "vfnms.f32", "vfnms.f64", "vmla.f32", "vmla.f64",
            "vmls.f32", "vmls.f64", "vmov", "vmov.f32", "vmov.f64", "vmul.f32", "vmul.f64", "vneg.f32",
            "vneg.f64", "vnmla.f32", "vnmla.f64", "vnmls.f32", "vnmls.f64", "vnmul.f32", "vnmul.f64", "vsqrt",
            "vsqrt.f32", "vsqrt.f64", "vsub.f32", "vsub.f64", "mov", "add", "sub", "ldr",
            "str", "cmp", "b", "bl", "push", "pop", "nop", "bx",
            "s0", "s1", "s2", "d0", "d1", "d2", "r0", "r1",
            "r2", "lr",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun a32VfpCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-a32vfp178.py
        // boundary, 58/58 uppercase assemble):
        // VADD.F32 / VCMP.F32 / VCVT.F32.F64 /
        // VMOV / VSQRT dye just like their
        // lowercase spellings.
        val text = listOf(
            "VABS.F32 S0, S1",
            "VABS.F64 D0, D1",
            "VADD.F32 S0, S1, S2",
            "VADD.F64 D0, D1, D2",
            "VCMP.F32 S0, S1",
            "VCMP.F64 D0, D1",
            "VCMPE.F32 S0, S1",
            "VCMPE.F64 D0, D1",
            "VCVT.F32.F64 S0, D1",
            "VCVT.F32.S32 S0, S1",
            "VCVT.F32.U32 S0, S1",
            "VCVT.F64.F32 D0, S1",
            "VCVT.F64.S32 D0, S1",
            "VCVT.F64.U32 D0, S1",
            "VCVT.S32.F32 S0, S1",
            "VCVT.S32.F64 S0, D1",
            "VCVT.U32.F32 S0, S1",
            "VCVT.U32.F64 S0, D1",
            "VCVTB.F16.F32 S0, S1",
            "VCVTB.F32.F16 S0, S1",
            "VCVTR.S32.F32 S0, S1",
            "VCVTR.S32.F64 S0, D1",
            "VCVTR.U32.F32 S0, S1",
            "VCVTR.U32.F64 S0, D1",
            "VCVTT.F16.F32 S0, S1",
            "VCVTT.F32.F16 S0, S1",
            "VDIV.F32 S0, S1, S2",
            "VDIV.F64 D0, D1, D2",
            "VFMA.F32 S0, S1, S2",
            "VFMA.F64 D0, D1, D2",
            "VFMS.F32 S0, S1, S2",
            "VFMS.F64 D0, D1, D2",
            "VFNMA.F32 S0, S1, S2",
            "VFNMA.F64 D0, D1, D2",
            "VFNMS.F32 S0, S1, S2",
            "VFNMS.F64 D0, D1, D2",
            "VMLA.F32 S0, S1, S2",
            "VMLA.F64 D0, D1, D2",
            "VMLS.F32 S0, S1, S2",
            "VMLS.F64 D0, D1, D2",
            "VMOV S0, R0",
            "VMOV.F32 S0, S1",
            "VMOV.F64 D0, D1",
            "VMUL.F32 S0, S1, S2",
            "VMUL.F64 D0, D1, D2",
            "VNEG.F32 S0, S1",
            "VNEG.F64 D0, D1",
            "VNMLA.F32 S0, S1, S2",
            "VNMLA.F64 D0, D1, D2",
            "VNMLS.F32 S0, S1, S2",
            "VNMLS.F64 D0, D1, D2",
            "VNMUL.F32 S0, S1, S2",
            "VNMUL.F64 D0, D1, D2",
            "VSQRT S0, S1",
            "VSQRT.F32 S0, S1",
            "VSQRT.F64 D0, D1",
            "VSUB.F32 S0, S1, S2",
            "VSUB.F64 D0, D1, D2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
            "VABS.F32", "VABS.F64", "VADD.F32", "VADD.F64", "VCMP.F32", "VCMP.F64", "VCMPE.F32", "VCMPE.F64",
            "VCVT.F32.F64", "VCVT.F32.S32", "VCVT.F32.U32", "VCVT.F64.F32", "VCVT.F64.S32", "VCVT.F64.U32", "VCVT.S32.F32", "VCVT.S32.F64",
            "VCVT.U32.F32", "VCVT.U32.F64", "VCVTB.F16.F32", "VCVTB.F32.F16", "VCVTR.S32.F32", "VCVTR.S32.F64", "VCVTR.U32.F32", "VCVTR.U32.F64",
            "VCVTT.F16.F32", "VCVTT.F32.F16", "VDIV.F32", "VDIV.F64", "VFMA.F32", "VFMA.F64", "VFMS.F32", "VFMS.F64",
            "VFNMA.F32", "VFNMA.F64", "VFNMS.F32", "VFNMS.F64", "VMLA.F32", "VMLA.F64", "VMLS.F32", "VMLS.F64",
            "VMOV", "VMOV.F32", "VMOV.F64", "VMUL.F32", "VMUL.F64", "VNEG.F32", "VNEG.F64", "VNMLA.F32",
            "VNMLA.F64", "VNMLS.F32", "VNMLS.F64", "VNMUL.F32", "VNMUL.F64", "VSQRT", "VSQRT.F32", "VSQRT.F64",
            "VSUB.F32", "VSUB.F64",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a32Armv8FpAllDye() {
        // Every new A32 ARMv8 FP word the probe
        // verified this round (probe-a32armv8fp179.py,
        // verified-table-a32armv8fp179.txt): 28 words,
        // all dotted (rounding 14, conditional
        // select 8, min/max 4, revived half-precision
        // 2). Each word on its own line, in its real
        // operand form; the count below catches any
        // drift between the probe and this test.
        val words = listOf(
        "vadd.f16", "vcmp.f16", "vmaxnm.f32", "vmaxnm.f64", "vminnm.f32", "vminnm.f64", "vrinta.f32", "vrinta.f64",
        "vrintm.f32", "vrintm.f64", "vrintn.f32", "vrintn.f64", "vrintp.f32", "vrintp.f64", "vrintr.f32", "vrintr.f64",
        "vrintx.f32", "vrintx.f64", "vrintz.f32", "vrintz.f64", "vseleq.f32", "vseleq.f64", "vselge.f32", "vselge.f64",
        "vselgt.f32", "vselgt.f64", "vselvs.f32", "vselvs.f64",
        )
        assertEquals(28, words.size)
        val text = listOf(
            "vadd.f16 s0, s1, s2",
            "vcmp.f16 s0, s1",
            "vmaxnm.f32 s0, s1, s2",
            "vmaxnm.f64 d0, d1, d2",
            "vminnm.f32 s0, s1, s2",
            "vminnm.f64 d0, d1, d2",
            "vrinta.f32 s0, s1",
            "vrinta.f64 d0, d1",
            "vrintm.f32 s0, s1",
            "vrintm.f64 d0, d1",
            "vrintn.f32 s0, s1",
            "vrintn.f64 d0, d1",
            "vrintp.f32 s0, s1",
            "vrintp.f64 d0, d1",
            "vrintr.f32 s0, s1",
            "vrintr.f64 d0, d1",
            "vrintx.f32 s0, s1",
            "vrintx.f64 d0, d1",
            "vrintz.f32 s0, s1",
            "vrintz.f64 d0, d1",
            "vseleq.f32 s0, s1, s2",
            "vseleq.f64 d0, d1, d2",
            "vselge.f32 s0, s1, s2",
            "vselge.f64 d0, d1, d2",
            "vselgt.f32 s0, s1, s2",
            "vselgt.f64 d0, d1, d2",
            "vselvs.f32 s0, s1, s2",
            "vselvs.f64 d0, d1, d2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a32Armv8FpNotDyed() {
        // Near-miss spellings that do not assemble
        // (probe-a32armv8fp179.py boundary): the 28
        // dotted words with their stem's last letter
        // changed (vrinty.f32 / vselgx.f32 /
        // vminnx.f32 / vadx.f16 and 10 more — the
        // vrint family of 14 collides on vrinty.f32
        // / vrinty.f64, and vselge / vselgt collide
        // on vselgx, so 28 words give 14 distinct
        // near-misses), and the 3 still-dropped words
        // (vcvt.f16.f32 / vcvt.f32.f16 / vsel.f32).
        // The dotted new words are not asserted with
        // a +x form — vrintz.f32x still dyes its
        // in-table prefix vrintz.f32 (the dotted
        // scan takes the longest prefix in the
        // table, same as fence.i2 in v0.1.150).
        // The words already in the table (mov / add /
        // sub / ldr / str / cmp / b / bl / push /
        // pop / nop / bx) still dye.
        val nearText = listOf(
        "vadx.f16", "vcmx.f16", "vmaxnx.f32", "vmaxnx.f64", "vminnx.f32", "vminnx.f64", "vrinty.f32", "vrinty.f64",
        "vselex.f32", "vselex.f64", "vselgx.f32", "vselgx.f64", "vselvx.f32", "vselvx.f64", "vcvt.f16.f32", "vcvt.f32.f16",
        "vsel.f32",
        ).joinToString("\n")
        val nearSpans = highlightAssembly(nearText)
        assertTrue(
            nearSpans.none { it.kind == PythonSpanKind.Keyword }
        )
        val plainText = "mov r0, r1\nadd r0, r1, r2\nsub r0, r1, r2\nldr r0, [r1]\nstr r0, [r1]\ncmp r0, r1\nb L_verify\nbl L_verify\npush {r0}\npop {r0}\nnop\nbx lr"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("mov", "add", "sub", "ldr", "str", "cmp", "b", "bl", "push", "pop", "nop", "bx")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a32Armv8FpSample() {
        // One small A32 ARMv8 FP routine, end to end,
        // in the shape of test-highlight-a32armv8fp.s:
        // the 28 new words in their real operand
        // forms, the 12 control words already in
        // the table, plus labels, registers, a
        // string and a comment — and the directives
        // stay plain.
        // s0 / s1 / s2 / d0 / d1 / d2 / r0 / r1 /
        // r2 / lr are the only registers in this
        // text, so only they are asserted.
        val text = """
            .text
            .globl a32armv8fp_demo
        a32armv8fp_demo:
            vadd.f16 s0, s1, s2
            vcmp.f16 s0, s1
            vmaxnm.f32 s0, s1, s2
            vmaxnm.f64 d0, d1, d2
            vminnm.f32 s0, s1, s2
            vminnm.f64 d0, d1, d2
            vrinta.f32 s0, s1
            vrinta.f64 d0, d1
            vrintm.f32 s0, s1
            vrintm.f64 d0, d1
            vrintn.f32 s0, s1
            vrintn.f64 d0, d1
            vrintp.f32 s0, s1
            vrintp.f64 d0, d1
            vrintr.f32 s0, s1
            vrintr.f64 d0, d1
            vrintx.f32 s0, s1
            vrintx.f64 d0, d1
            vrintz.f32 s0, s1
            vrintz.f64 d0, d1
            vseleq.f32 s0, s1, s2
            vseleq.f64 d0, d1, d2
            vselge.f32 s0, s1, s2
            vselge.f64 d0, d1, d2
            vselgt.f32 s0, s1, s2
            vselgt.f64 d0, d1, d2
            vselvs.f32 s0, s1, s2
            vselvs.f64 d0, d1, d2
            mov r0, r1
            add r0, r1, r2
            sub r0, r1, r2
            ldr r0, [r1]
            str r0, [r1]
            cmp r0, r1
            b L_verify
            bl L_verify
            push {r0}
            pop {r0}
            nop
            bx lr
        L_verify:
            bx lr
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf(
            "a32armv8fp_demo", "L_verify", "vadd.f16", "vcmp.f16", "vmaxnm.f32", "vmaxnm.f64", "vminnm.f32", "vminnm.f64",
            "vrinta.f32", "vrinta.f64", "vrintm.f32", "vrintm.f64", "vrintn.f32", "vrintn.f64", "vrintp.f32", "vrintp.f64",
            "vrintr.f32", "vrintr.f64", "vrintx.f32", "vrintx.f64", "vrintz.f32", "vrintz.f64", "vseleq.f32", "vseleq.f64",
            "vselge.f32", "vselge.f64", "vselgt.f32", "vselgt.f64", "vselvs.f32", "vselvs.f64", "mov", "add",
            "sub", "ldr", "str", "cmp", "b", "bl", "push", "pop",
            "nop", "bx", "s0", "s1", "s2", "d0", "d1", "d2",
            "r0", "r1", "r2", "lr",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun a32Armv8FpCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-a32armv8fp179.py
        // boundary, 28/28 uppercase assemble):
        // VRINTZ.F32 / VSELGE.F32 / VMINNM.F32 /
        // VADD.F16 dye just like their
        // lowercase spellings.
        val text = listOf(
            "VADD.F16 S0, S1, S2",
            "VCMP.F16 S0, S1",
            "VMAXNM.F32 S0, S1, S2",
            "VMAXNM.F64 D0, D1, D2",
            "VMINNM.F32 S0, S1, S2",
            "VMINNM.F64 D0, D1, D2",
            "VRINTA.F32 S0, S1",
            "VRINTA.F64 D0, D1",
            "VRINTM.F32 S0, S1",
            "VRINTM.F64 D0, D1",
            "VRINTN.F32 S0, S1",
            "VRINTN.F64 D0, D1",
            "VRINTP.F32 S0, S1",
            "VRINTP.F64 D0, D1",
            "VRINTR.F32 S0, S1",
            "VRINTR.F64 D0, D1",
            "VRINTX.F32 S0, S1",
            "VRINTX.F64 D0, D1",
            "VRINTZ.F32 S0, S1",
            "VRINTZ.F64 D0, D1",
            "VSELEQ.F32 S0, S1, S2",
            "VSELEQ.F64 D0, D1, D2",
            "VSELGE.F32 S0, S1, S2",
            "VSELGE.F64 D0, D1, D2",
            "VSELGT.F32 S0, S1, S2",
            "VSELGT.F64 D0, D1, D2",
            "VSELVS.F32 S0, S1, S2",
            "VSELVS.F64 D0, D1, D2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
            "VADD.F16", "VCMP.F16", "VMAXNM.F32", "VMAXNM.F64", "VMINNM.F32", "VMINNM.F64", "VRINTA.F32", "VRINTA.F64",
            "VRINTM.F32", "VRINTM.F64", "VRINTN.F32", "VRINTN.F64", "VRINTP.F32", "VRINTP.F64", "VRINTR.F32", "VRINTR.F64",
            "VRINTX.F32", "VRINTX.F64", "VRINTZ.F32", "VRINTZ.F64", "VSELEQ.F32", "VSELEQ.F64", "VSELGE.F32", "VSELGE.F64",
            "VSELGT.F32", "VSELGT.F64", "VSELVS.F32", "VSELVS.F64",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a32NeonAllDye() {
        // Every new A32 NEON word the probe
        // verified this round (probe-a32neon180.py,
        // verified-table-a32neon180.txt): 64 words,
        // 61 dotted (vadd 4, vsub 4, vmul 3,
        // vld1 4, vst1 4, vmov 4, vshl 12, vshr
        // 8, vand 3, vorr 3, veor 3, vzip 3,
        // vuzp 3, vtrn 3) plus 3 bare (vand /
        // veor / vorr — the bare logical stems
        // are the .8 forms). Each word on its
        // own line, in its real operand form;
        // the count below catches any drift
        // between the probe and this test.
        val words = listOf(
        "vadd.i16", "vadd.i32", "vadd.i64", "vadd.i8", "vand", "vand.16", "vand.32", "vand.8",
        "veor", "veor.16", "veor.32", "veor.8", "vld1.16", "vld1.32", "vld1.64", "vld1.8",
        "vmov.i16", "vmov.i32", "vmov.i64", "vmov.i8", "vmul.i16", "vmul.i32", "vmul.i8", "vorr",
        "vorr.16", "vorr.32", "vorr.8", "vshl.i16", "vshl.i32", "vshl.i64", "vshl.i8", "vshl.s16",
        "vshl.s32", "vshl.s64", "vshl.s8", "vshl.u16", "vshl.u32", "vshl.u64", "vshl.u8", "vshr.s16",
        "vshr.s32", "vshr.s64", "vshr.s8", "vshr.u16", "vshr.u32", "vshr.u64", "vshr.u8", "vst1.16",
        "vst1.32", "vst1.64", "vst1.8", "vsub.i16", "vsub.i32", "vsub.i64", "vsub.i8", "vtrn.16",
        "vtrn.32", "vtrn.8", "vuzp.16", "vuzp.32", "vuzp.8", "vzip.16", "vzip.32", "vzip.8",
        )
        assertEquals(64, words.size)
        val text = listOf(
            "vadd.i16 d0, d1, d2",
            "vadd.i32 d0, d1, d2",
            "vadd.i64 d0, d1, d2",
            "vadd.i8 d0, d1, d2",
            "vand d0, d1, d2",
            "vand.16 d0, d1, d2",
            "vand.32 d0, d1, d2",
            "vand.8 d0, d1, d2",
            "veor d0, d1, d2",
            "veor.16 d0, d1, d2",
            "veor.32 d0, d1, d2",
            "veor.8 d0, d1, d2",
            "vld1.16 {d0}, [r0]",
            "vld1.32 {d0}, [r0]",
            "vld1.64 {d0}, [r0]",
            "vld1.8 {d0}, [r0]",
            "vmov.i16 d0, #1",
            "vmov.i32 d0, #1",
            "vmov.i64 d0, #0x0101010101010101",
            "vmov.i8 d0, #1",
            "vmul.i16 d0, d1, d2",
            "vmul.i32 d0, d1, d2",
            "vmul.i8 d0, d1, d2",
            "vorr d0, d1, d2",
            "vorr.16 d0, d1, d2",
            "vorr.32 d0, d1, d2",
            "vorr.8 d0, d1, d2",
            "vshl.i16 d0, d1, #3",
            "vshl.i32 d0, d1, #3",
            "vshl.i64 d0, d1, #3",
            "vshl.i8 d0, d1, #3",
            "vshl.s16 d0, d1, d2",
            "vshl.s32 d0, d1, d2",
            "vshl.s64 d0, d1, d2",
            "vshl.s8 d0, d1, d2",
            "vshl.u16 d0, d1, d2",
            "vshl.u32 d0, d1, d2",
            "vshl.u64 d0, d1, d2",
            "vshl.u8 d0, d1, d2",
            "vshr.s16 d0, d1, #3",
            "vshr.s32 d0, d1, #3",
            "vshr.s64 d0, d1, #3",
            "vshr.s8 d0, d1, #3",
            "vshr.u16 d0, d1, #3",
            "vshr.u32 d0, d1, #3",
            "vshr.u64 d0, d1, #3",
            "vshr.u8 d0, d1, #3",
            "vst1.16 {d0}, [r0]",
            "vst1.32 {d0}, [r0]",
            "vst1.64 {d0}, [r0]",
            "vst1.8 {d0}, [r0]",
            "vsub.i16 d0, d1, d2",
            "vsub.i32 d0, d1, d2",
            "vsub.i64 d0, d1, d2",
            "vsub.i8 d0, d1, d2",
            "vtrn.16 d0, d1",
            "vtrn.32 d0, d1",
            "vtrn.8 d0, d1",
            "vuzp.16 d0, d1",
            "vuzp.32 d0, d1",
            "vuzp.8 d0, d1",
            "vzip.16 d0, d1",
            "vzip.32 d0, d1",
            "vzip.8 d0, d1",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a32NeonNotDyed() {
        // Near-miss spellings that do not assemble
        // (probe-a32neon180.py boundary): the 64
        // words with their stem's last letter
        // changed (vadx.i8 / vldx.8 / vmox.i64 /
        // vandx and 52 more — vshl and vshr
        // collide on vshx, so 64 words give 56
        // distinct near-misses), and the dropped
        // vdup.64. The 66 second-half words went
        // into the table in v0.1.181 (they dye
        // now — see a32NeonSecondHalfAllDye),
        // so they no longer belong in this
        // not-dyed list.
        // The dotted new words are not asserted with
        // a +x form — vadd.i8x still dyes its
        // in-table prefix vadd.i8 (the dotted
        // scan takes the longest prefix in the
        // table, same as fence.i2 in v0.1.150).
        // The words already in the table (mov / add /
        // sub / ldr / str / cmp / b / bl / push /
        // pop / nop / bx) still dye.
        val nearText = listOf(
        "vadx.i16", "vadx.i32", "vadx.i64", "vadx.i8", "vandx", "vanx.16", "vanx.32", "vanx.8",
        "vdup.64", "veorx", "veox.16", "veox.32", "veox.8", "vldx.16", "vldx.32", "vldx.64",
        "vldx.8", "vmox.i16", "vmox.i32", "vmox.i64", "vmox.i8", "vmux.i16", "vmux.i32", "vmux.i8",
        "vorrx", "vorx.16", "vorx.32", "vorx.8", "vshx.i16", "vshx.i32", "vshx.i64", "vshx.i8",
        "vshx.s16", "vshx.s32", "vshx.s64", "vshx.s8", "vshx.u16", "vshx.u32", "vshx.u64", "vshx.u8",
        "vstx.16", "vstx.32", "vstx.64", "vstx.8", "vsux.i16", "vsux.i32", "vsux.i64", "vsux.i8",
        "vtrx.16", "vtrx.32", "vtrx.8", "vuzx.16", "vuzx.32", "vuzx.8", "vzix.16", "vzix.32",
        "vzix.8",
        ).joinToString("\n")
        val nearSpans = highlightAssembly(nearText)
        assertTrue(
            nearSpans.none { it.kind == PythonSpanKind.Keyword }
        )
        val plainText = "mov r0, r1\nadd r0, r1, r2\nsub r0, r1, r2\nldr r0, [r1]\nstr r0, [r1]\ncmp r0, r1\nb L_verify\nbl L_verify\npush {r0}\npop {r0}\nnop\nbx lr"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("mov", "add", "sub", "ldr", "str", "cmp", "b", "bl", "push", "pop", "nop", "bx")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a32NeonSample() {
        // One small A32 NEON routine, end to end,
        // in the shape of test-highlight-a32neon.s:
        // the 64 new words in their real operand
        // forms, the 12 control words already in
        // the table, plus labels, registers, a
        // string and a comment — and the directives
        // stay plain.
        // d0 / d1 / d2 / r0 / r1 / r2 / lr are the
        // only registers in this text, so only
        // they are asserted.
        val text = """
            .text
            .globl a32neon_demo
        a32neon_demo:
            vadd.i16 d0, d1, d2
            vadd.i32 d0, d1, d2
            vadd.i64 d0, d1, d2
            vadd.i8 d0, d1, d2
            vand d0, d1, d2
            vand.16 d0, d1, d2
            vand.32 d0, d1, d2
            vand.8 d0, d1, d2
            veor d0, d1, d2
            veor.16 d0, d1, d2
            veor.32 d0, d1, d2
            veor.8 d0, d1, d2
            vld1.16 {d0}, [r0]
            vld1.32 {d0}, [r0]
            vld1.64 {d0}, [r0]
            vld1.8 {d0}, [r0]
            vmov.i16 d0, #1
            vmov.i32 d0, #1
            vmov.i64 d0, #0x0101010101010101
            vmov.i8 d0, #1
            vmul.i16 d0, d1, d2
            vmul.i32 d0, d1, d2
            vmul.i8 d0, d1, d2
            vorr d0, d1, d2
            vorr.16 d0, d1, d2
            vorr.32 d0, d1, d2
            vorr.8 d0, d1, d2
            vshl.i16 d0, d1, #3
            vshl.i32 d0, d1, #3
            vshl.i64 d0, d1, #3
            vshl.i8 d0, d1, #3
            vshl.s16 d0, d1, d2
            vshl.s32 d0, d1, d2
            vshl.s64 d0, d1, d2
            vshl.s8 d0, d1, d2
            vshl.u16 d0, d1, d2
            vshl.u32 d0, d1, d2
            vshl.u64 d0, d1, d2
            vshl.u8 d0, d1, d2
            vshr.s16 d0, d1, #3
            vshr.s32 d0, d1, #3
            vshr.s64 d0, d1, #3
            vshr.s8 d0, d1, #3
            vshr.u16 d0, d1, #3
            vshr.u32 d0, d1, #3
            vshr.u64 d0, d1, #3
            vshr.u8 d0, d1, #3
            vst1.16 {d0}, [r0]
            vst1.32 {d0}, [r0]
            vst1.64 {d0}, [r0]
            vst1.8 {d0}, [r0]
            vsub.i16 d0, d1, d2
            vsub.i32 d0, d1, d2
            vsub.i64 d0, d1, d2
            vsub.i8 d0, d1, d2
            vtrn.16 d0, d1
            vtrn.32 d0, d1
            vtrn.8 d0, d1
            vuzp.16 d0, d1
            vuzp.32 d0, d1
            vuzp.8 d0, d1
            vzip.16 d0, d1
            vzip.32 d0, d1
            vzip.8 d0, d1
            mov r0, r1
            add r0, r1, r2
            sub r0, r1, r2
            ldr r0, [r1]
            str r0, [r1]
            cmp r0, r1
            b L_verify
            bl L_verify
            push {r0}
            pop {r0}
            nop
            bx lr
        L_verify:
            bx lr
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf(
            "a32neon_demo", "L_verify", "vadd.i16", "vadd.i32", "vadd.i64", "vadd.i8", "vand", "vand.16",
            "vand.32", "vand.8", "veor", "veor.16", "veor.32", "veor.8", "vld1.16", "vld1.32",
            "vld1.64", "vld1.8", "vmov.i16", "vmov.i32", "vmov.i64", "vmov.i8", "vmul.i16", "vmul.i32",
            "vmul.i8", "vorr", "vorr.16", "vorr.32", "vorr.8", "vshl.i16", "vshl.i32", "vshl.i64",
            "vshl.i8", "vshl.s16", "vshl.s32", "vshl.s64", "vshl.s8", "vshl.u16", "vshl.u32", "vshl.u64",
            "vshl.u8", "vshr.s16", "vshr.s32", "vshr.s64", "vshr.s8", "vshr.u16", "vshr.u32", "vshr.u64",
            "vshr.u8", "vst1.16", "vst1.32", "vst1.64", "vst1.8", "vsub.i16", "vsub.i32", "vsub.i64",
            "vsub.i8", "vtrn.16", "vtrn.32", "vtrn.8", "vuzp.16", "vuzp.32", "vuzp.8", "vzip.16",
            "vzip.32", "vzip.8", "mov", "add", "sub", "ldr", "str", "cmp",
            "b", "bl", "push", "pop", "nop", "bx", "d0", "d1",
            "d2", "r0", "r1", "r2", "lr",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun a32NeonCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-a32neon180.py
        // boundary, 68/68 uppercase assemble):
        // VADD.I8 / VLD1.8 / VMOV.I64 / VAND /
        // VORR / VEOR / VZIP.8 dye just like
        // their lowercase spellings.
        val text = listOf(
            "VADD.I16 D0, D1, D2",
            "VADD.I32 D0, D1, D2",
            "VADD.I64 D0, D1, D2",
            "VADD.I8 D0, D1, D2",
            "VAND D0, D1, D2",
            "VAND.16 D0, D1, D2",
            "VAND.32 D0, D1, D2",
            "VAND.8 D0, D1, D2",
            "VEOR D0, D1, D2",
            "VEOR.16 D0, D1, D2",
            "VEOR.32 D0, D1, D2",
            "VEOR.8 D0, D1, D2",
            "VLD1.16 {D0}, [R0]",
            "VLD1.32 {D0}, [R0]",
            "VLD1.64 {D0}, [R0]",
            "VLD1.8 {D0}, [R0]",
            "VMOV.I16 D0, #1",
            "VMOV.I32 D0, #1",
            "VMOV.I64 D0, #0X0101010101010101",
            "VMOV.I8 D0, #1",
            "VMUL.I16 D0, D1, D2",
            "VMUL.I32 D0, D1, D2",
            "VMUL.I8 D0, D1, D2",
            "VORR D0, D1, D2",
            "VORR.16 D0, D1, D2",
            "VORR.32 D0, D1, D2",
            "VORR.8 D0, D1, D2",
            "VSHL.I16 D0, D1, #3",
            "VSHL.I32 D0, D1, #3",
            "VSHL.I64 D0, D1, #3",
            "VSHL.I8 D0, D1, #3",
            "VSHL.S16 D0, D1, D2",
            "VSHL.S32 D0, D1, D2",
            "VSHL.S64 D0, D1, D2",
            "VSHL.S8 D0, D1, D2",
            "VSHL.U16 D0, D1, D2",
            "VSHL.U32 D0, D1, D2",
            "VSHL.U64 D0, D1, D2",
            "VSHL.U8 D0, D1, D2",
            "VSHR.S16 D0, D1, #3",
            "VSHR.S32 D0, D1, #3",
            "VSHR.S64 D0, D1, #3",
            "VSHR.S8 D0, D1, #3",
            "VSHR.U16 D0, D1, #3",
            "VSHR.U32 D0, D1, #3",
            "VSHR.U64 D0, D1, #3",
            "VSHR.U8 D0, D1, #3",
            "VST1.16 {D0}, [R0]",
            "VST1.32 {D0}, [R0]",
            "VST1.64 {D0}, [R0]",
            "VST1.8 {D0}, [R0]",
            "VSUB.I16 D0, D1, D2",
            "VSUB.I32 D0, D1, D2",
            "VSUB.I64 D0, D1, D2",
            "VSUB.I8 D0, D1, D2",
            "VTRN.16 D0, D1",
            "VTRN.32 D0, D1",
            "VTRN.8 D0, D1",
            "VUZP.16 D0, D1",
            "VUZP.32 D0, D1",
            "VUZP.8 D0, D1",
            "VZIP.16 D0, D1",
            "VZIP.32 D0, D1",
            "VZIP.8 D0, D1",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
            "VADD.I16", "VADD.I32", "VADD.I64", "VADD.I8", "VAND", "VAND.16", "VAND.32", "VAND.8",
            "VEOR", "VEOR.16", "VEOR.32", "VEOR.8", "VLD1.16", "VLD1.32", "VLD1.64", "VLD1.8",
            "VMOV.I16", "VMOV.I32", "VMOV.I64", "VMOV.I8", "VMUL.I16", "VMUL.I32", "VMUL.I8", "VORR",
            "VORR.16", "VORR.32", "VORR.8", "VSHL.I16", "VSHL.I32", "VSHL.I64", "VSHL.I8", "VSHL.S16",
            "VSHL.S32", "VSHL.S64", "VSHL.S8", "VSHL.U16", "VSHL.U32", "VSHL.U64", "VSHL.U8", "VSHR.S16",
            "VSHR.S32", "VSHR.S64", "VSHR.S8", "VSHR.U16", "VSHR.U32", "VSHR.U64", "VSHR.U8", "VST1.16",
            "VST1.32", "VST1.64", "VST1.8", "VSUB.I16", "VSUB.I32", "VSUB.I64", "VSUB.I8", "VTRN.16",
            "VTRN.32", "VTRN.8", "VUZP.16", "VUZP.32", "VUZP.8", "VZIP.16", "VZIP.32", "VZIP.8",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a32NeonSecondHalfAllDye() {
        // Every new A32 NEON word the probe
        // verified this round (probe-a32neon181.py,
        // verified-table-a32neon181.txt): 66 words,
        // 63 dotted (vrev 6, vdup 3, vtbl 1,
        // vtbx 1, vqadd 8, vhadd 6, vrshl 8,
        // vcge 7, vcgt 7, vceq 7, vbsl 3,
        // vbit 3, vbif 3) plus 3 bare (vbif /
        // vbit / vbsl — the bare logical stems
        // are the .8 forms). Each word on its
        // own line, in its real operand form;
        // the count below catches any drift
        // between the probe and this test.
        val words = listOf(
        "vbif", "vbif.16", "vbif.32", "vbif.8", "vbit", "vbit.16", "vbit.32", "vbit.8",
        "vbsl", "vbsl.16", "vbsl.32", "vbsl.8", "vceq.f32", "vceq.s16", "vceq.s32", "vceq.s8",
        "vceq.u16", "vceq.u32", "vceq.u8", "vcge.f32", "vcge.s16", "vcge.s32", "vcge.s8", "vcge.u16",
        "vcge.u32", "vcge.u8", "vcgt.f32", "vcgt.s16", "vcgt.s32", "vcgt.s8", "vcgt.u16", "vcgt.u32",
        "vcgt.u8", "vdup.16", "vdup.32", "vdup.8", "vhadd.s16", "vhadd.s32", "vhadd.s8", "vhadd.u16",
        "vhadd.u32", "vhadd.u8", "vqadd.s16", "vqadd.s32", "vqadd.s64", "vqadd.s8", "vqadd.u16", "vqadd.u32",
        "vqadd.u64", "vqadd.u8", "vrev16.8", "vrev32.16", "vrev32.8", "vrev64.16", "vrev64.32", "vrev64.8",
        "vrshl.s16", "vrshl.s32", "vrshl.s64", "vrshl.s8", "vrshl.u16", "vrshl.u32", "vrshl.u64", "vrshl.u8",
        "vtbl.8", "vtbx.8",
        )
        assertEquals(66, words.size)
        val text = listOf(
            "vbif d0, d1, d2",
            "vbif.16 d0, d1, d2",
            "vbif.32 d0, d1, d2",
            "vbif.8 d0, d1, d2",
            "vbit d0, d1, d2",
            "vbit.16 d0, d1, d2",
            "vbit.32 d0, d1, d2",
            "vbit.8 d0, d1, d2",
            "vbsl d0, d1, d2",
            "vbsl.16 d0, d1, d2",
            "vbsl.32 d0, d1, d2",
            "vbsl.8 d0, d1, d2",
            "vceq.f32 d0, d1, d2",
            "vceq.s16 d0, d1, d2",
            "vceq.s32 d0, d1, d2",
            "vceq.s8 d0, d1, d2",
            "vceq.u16 d0, d1, d2",
            "vceq.u32 d0, d1, d2",
            "vceq.u8 d0, d1, d2",
            "vcge.f32 d0, d1, d2",
            "vcge.s16 d0, d1, d2",
            "vcge.s32 d0, d1, d2",
            "vcge.s8 d0, d1, d2",
            "vcge.u16 d0, d1, d2",
            "vcge.u32 d0, d1, d2",
            "vcge.u8 d0, d1, d2",
            "vcgt.f32 d0, d1, d2",
            "vcgt.s16 d0, d1, d2",
            "vcgt.s32 d0, d1, d2",
            "vcgt.s8 d0, d1, d2",
            "vcgt.u16 d0, d1, d2",
            "vcgt.u32 d0, d1, d2",
            "vcgt.u8 d0, d1, d2",
            "vdup.16 d0, r0",
            "vdup.32 d0, r0",
            "vdup.8 d0, r0",
            "vhadd.s16 d0, d1, d2",
            "vhadd.s32 d0, d1, d2",
            "vhadd.s8 d0, d1, d2",
            "vhadd.u16 d0, d1, d2",
            "vhadd.u32 d0, d1, d2",
            "vhadd.u8 d0, d1, d2",
            "vqadd.s16 d0, d1, d2",
            "vqadd.s32 d0, d1, d2",
            "vqadd.s64 d0, d1, d2",
            "vqadd.s8 d0, d1, d2",
            "vqadd.u16 d0, d1, d2",
            "vqadd.u32 d0, d1, d2",
            "vqadd.u64 d0, d1, d2",
            "vqadd.u8 d0, d1, d2",
            "vrev16.8 d0, d1",
            "vrev32.16 d0, d1",
            "vrev32.8 d0, d1",
            "vrev64.16 d0, d1",
            "vrev64.32 d0, d1",
            "vrev64.8 d0, d1",
            "vrshl.s16 d0, d1, d2",
            "vrshl.s32 d0, d1, d2",
            "vrshl.s64 d0, d1, d2",
            "vrshl.s8 d0, d1, d2",
            "vrshl.u16 d0, d1, d2",
            "vrshl.u32 d0, d1, d2",
            "vrshl.u64 d0, d1, d2",
            "vrshl.u8 d0, d1, d2",
            "vtbl.8 d0, {d1}, d2",
            "vtbx.8 d0, {d1}, d2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a32NeonSecondHalfNotDyed() {
        // Near-miss spellings that do not assemble
        // (probe-a32neon181.py boundary): the 66
        // words with their stem's last letter
        // changed (vbix.8 / vcgx.s8 / vdux.8 /
        // vqadx.s8 / vtby.8 / vbslx and 49 more
        // — vbif and vbit collide on vbix,
        // vcge and vcgt collide on vcgx, vtbl
        // and vtbx collide on vtby.8, so 66
        // words give 55 distinct near-misses),
        // and the dropped vdup.64.
        // The dotted new words are not asserted with
        // a +x form — vqadd.s8x still dyes its
        // in-table prefix vqadd.s8 (the dotted
        // scan takes the longest prefix in the
        // table, same as fence.i2 in v0.1.150).
        // The words already in the table (mov / add /
        // sub / ldr / str / cmp / b / bl / push /
        // pop / nop / bx) still dye.
        val nearText = listOf(
        "vbifx", "vbitx", "vbix.16", "vbix.32", "vbix.8", "vbslx", "vbsx.16", "vbsx.32",
        "vbsx.8", "vcex.f32", "vcex.s16", "vcex.s32", "vcex.s8", "vcex.u16", "vcex.u32", "vcex.u8",
        "vcgx.f32", "vcgx.s16", "vcgx.s32", "vcgx.s8", "vcgx.u16", "vcgx.u32", "vcgx.u8", "vdup.64",
        "vdux.16", "vdux.32", "vdux.8", "vhadx.s16", "vhadx.s32", "vhadx.s8", "vhadx.u16", "vhadx.u32",
        "vhadx.u8", "vqadx.s16", "vqadx.s32", "vqadx.s64", "vqadx.s8", "vqadx.u16", "vqadx.u32", "vqadx.u64",
        "vqadx.u8", "vrev1x.8", "vrev3x.16", "vrev3x.8", "vrev6x.16", "vrev6x.32", "vrev6x.8", "vrshx.s16",
        "vrshx.s32", "vrshx.s64", "vrshx.s8", "vrshx.u16", "vrshx.u32", "vrshx.u64", "vrshx.u8", "vtby.8",
        ).joinToString("\n")
        val nearSpans = highlightAssembly(nearText)
        assertTrue(
            nearSpans.none { it.kind == PythonSpanKind.Keyword }
        )
        val plainText = "mov r0, r1\nadd r0, r1, r2\nsub r0, r1, r2\nldr r0, [r1]\nstr r0, [r1]\ncmp r0, r1\nb L_verify\nbl L_verify\npush {r0}\npop {r0}\nnop\nbx lr"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("mov", "add", "sub", "ldr", "str", "cmp", "b", "bl", "push", "pop", "nop", "bx")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a32NeonSecondHalfSample() {
        // One small A32 NEON routine, end to end,
        // in the shape of test-highlight-a32neon181.s:
        // the 66 new words in their real operand
        // forms, the 12 control words already in
        // the table, plus labels, registers, a
        // string and a comment — and the directives
        // stay plain.
        // d0 / d1 / d2 / r0 / r1 / r2 / lr are the
        // only registers in this text, so only
        // they are asserted.
        val text = """
            .text
            .globl a32neon_demo
        a32neon_demo:
            vbif d0, d1, d2
            vbif.16 d0, d1, d2
            vbif.32 d0, d1, d2
            vbif.8 d0, d1, d2
            vbit d0, d1, d2
            vbit.16 d0, d1, d2
            vbit.32 d0, d1, d2
            vbit.8 d0, d1, d2
            vbsl d0, d1, d2
            vbsl.16 d0, d1, d2
            vbsl.32 d0, d1, d2
            vbsl.8 d0, d1, d2
            vceq.f32 d0, d1, d2
            vceq.s16 d0, d1, d2
            vceq.s32 d0, d1, d2
            vceq.s8 d0, d1, d2
            vceq.u16 d0, d1, d2
            vceq.u32 d0, d1, d2
            vceq.u8 d0, d1, d2
            vcge.f32 d0, d1, d2
            vcge.s16 d0, d1, d2
            vcge.s32 d0, d1, d2
            vcge.s8 d0, d1, d2
            vcge.u16 d0, d1, d2
            vcge.u32 d0, d1, d2
            vcge.u8 d0, d1, d2
            vcgt.f32 d0, d1, d2
            vcgt.s16 d0, d1, d2
            vcgt.s32 d0, d1, d2
            vcgt.s8 d0, d1, d2
            vcgt.u16 d0, d1, d2
            vcgt.u32 d0, d1, d2
            vcgt.u8 d0, d1, d2
            vdup.16 d0, r0
            vdup.32 d0, r0
            vdup.8 d0, r0
            vhadd.s16 d0, d1, d2
            vhadd.s32 d0, d1, d2
            vhadd.s8 d0, d1, d2
            vhadd.u16 d0, d1, d2
            vhadd.u32 d0, d1, d2
            vhadd.u8 d0, d1, d2
            vqadd.s16 d0, d1, d2
            vqadd.s32 d0, d1, d2
            vqadd.s64 d0, d1, d2
            vqadd.s8 d0, d1, d2
            vqadd.u16 d0, d1, d2
            vqadd.u32 d0, d1, d2
            vqadd.u64 d0, d1, d2
            vqadd.u8 d0, d1, d2
            vrev16.8 d0, d1
            vrev32.16 d0, d1
            vrev32.8 d0, d1
            vrev64.16 d0, d1
            vrev64.32 d0, d1
            vrev64.8 d0, d1
            vrshl.s16 d0, d1, d2
            vrshl.s32 d0, d1, d2
            vrshl.s64 d0, d1, d2
            vrshl.s8 d0, d1, d2
            vrshl.u16 d0, d1, d2
            vrshl.u32 d0, d1, d2
            vrshl.u64 d0, d1, d2
            vrshl.u8 d0, d1, d2
            vtbl.8 d0, {d1}, d2
            vtbx.8 d0, {d1}, d2
            mov r0, r1
            add r0, r1, r2
            sub r0, r1, r2
            ldr r0, [r1]
            str r0, [r1]
            cmp r0, r1
            b L_verify
            bl L_verify
            push {r0}
            pop {r0}
            nop
            bx lr
        L_verify:
            bx lr
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf(
            "a32neon_demo", "L_verify", "vbif", "vbif.16", "vbif.32", "vbif.8", "vbit", "vbit.16",
            "vbit.32", "vbit.8", "vbsl", "vbsl.16", "vbsl.32", "vbsl.8", "vceq.f32", "vceq.s16",
            "vceq.s32", "vceq.s8", "vceq.u16", "vceq.u32", "vceq.u8", "vcge.f32", "vcge.s16", "vcge.s32",
            "vcge.s8", "vcge.u16", "vcge.u32", "vcge.u8", "vcgt.f32", "vcgt.s16", "vcgt.s32", "vcgt.s8",
            "vcgt.u16", "vcgt.u32", "vcgt.u8", "vdup.16", "vdup.32", "vdup.8", "vhadd.s16", "vhadd.s32",
            "vhadd.s8", "vhadd.u16", "vhadd.u32", "vhadd.u8", "vqadd.s16", "vqadd.s32", "vqadd.s64", "vqadd.s8",
            "vqadd.u16", "vqadd.u32", "vqadd.u64", "vqadd.u8", "vrev16.8", "vrev32.16", "vrev32.8", "vrev64.16",
            "vrev64.32", "vrev64.8", "vrshl.s16", "vrshl.s32", "vrshl.s64", "vrshl.s8", "vrshl.u16", "vrshl.u32",
            "vrshl.u64", "vrshl.u8", "vtbl.8", "vtbx.8", "mov", "add", "sub", "ldr",
            "str", "cmp", "b", "bl", "push", "pop", "nop", "bx",
            "d0", "d1", "d2", "r0", "r1", "r2", "lr",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun a32NeonSecondHalfCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-a32neon181.py
        // boundary, 66/66 uppercase assemble):
        // VREV16.8 / VDUP.8 / VQADD.S8 / VBSL /
        // VBIT / VBIF dye just like
        // their lowercase spellings.
        val text = listOf(
            "VBIF D0, D1, D2",
            "VBIF.16 D0, D1, D2",
            "VBIF.32 D0, D1, D2",
            "VBIF.8 D0, D1, D2",
            "VBIT D0, D1, D2",
            "VBIT.16 D0, D1, D2",
            "VBIT.32 D0, D1, D2",
            "VBIT.8 D0, D1, D2",
            "VBSL D0, D1, D2",
            "VBSL.16 D0, D1, D2",
            "VBSL.32 D0, D1, D2",
            "VBSL.8 D0, D1, D2",
            "VCEQ.F32 D0, D1, D2",
            "VCEQ.S16 D0, D1, D2",
            "VCEQ.S32 D0, D1, D2",
            "VCEQ.S8 D0, D1, D2",
            "VCEQ.U16 D0, D1, D2",
            "VCEQ.U32 D0, D1, D2",
            "VCEQ.U8 D0, D1, D2",
            "VCGE.F32 D0, D1, D2",
            "VCGE.S16 D0, D1, D2",
            "VCGE.S32 D0, D1, D2",
            "VCGE.S8 D0, D1, D2",
            "VCGE.U16 D0, D1, D2",
            "VCGE.U32 D0, D1, D2",
            "VCGE.U8 D0, D1, D2",
            "VCGT.F32 D0, D1, D2",
            "VCGT.S16 D0, D1, D2",
            "VCGT.S32 D0, D1, D2",
            "VCGT.S8 D0, D1, D2",
            "VCGT.U16 D0, D1, D2",
            "VCGT.U32 D0, D1, D2",
            "VCGT.U8 D0, D1, D2",
            "VDUP.16 D0, R0",
            "VDUP.32 D0, R0",
            "VDUP.8 D0, R0",
            "VHADD.S16 D0, D1, D2",
            "VHADD.S32 D0, D1, D2",
            "VHADD.S8 D0, D1, D2",
            "VHADD.U16 D0, D1, D2",
            "VHADD.U32 D0, D1, D2",
            "VHADD.U8 D0, D1, D2",
            "VQADD.S16 D0, D1, D2",
            "VQADD.S32 D0, D1, D2",
            "VQADD.S64 D0, D1, D2",
            "VQADD.S8 D0, D1, D2",
            "VQADD.U16 D0, D1, D2",
            "VQADD.U32 D0, D1, D2",
            "VQADD.U64 D0, D1, D2",
            "VQADD.U8 D0, D1, D2",
            "VREV16.8 D0, D1",
            "VREV32.16 D0, D1",
            "VREV32.8 D0, D1",
            "VREV64.16 D0, D1",
            "VREV64.32 D0, D1",
            "VREV64.8 D0, D1",
            "VRSHL.S16 D0, D1, D2",
            "VRSHL.S32 D0, D1, D2",
            "VRSHL.S64 D0, D1, D2",
            "VRSHL.S8 D0, D1, D2",
            "VRSHL.U16 D0, D1, D2",
            "VRSHL.U32 D0, D1, D2",
            "VRSHL.U64 D0, D1, D2",
            "VRSHL.U8 D0, D1, D2",
            "VTBL.8 D0, {D1}, D2",
            "VTBX.8 D0, {D1}, D2",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
            "VBIF", "VBIF.16", "VBIF.32", "VBIF.8", "VBIT", "VBIT.16", "VBIT.32", "VBIT.8",
            "VBSL", "VBSL.16", "VBSL.32", "VBSL.8", "VCEQ.F32", "VCEQ.S16", "VCEQ.S32", "VCEQ.S8",
            "VCEQ.U16", "VCEQ.U32", "VCEQ.U8", "VCGE.F32", "VCGE.S16", "VCGE.S32", "VCGE.S8", "VCGE.U16",
            "VCGE.U32", "VCGE.U8", "VCGT.F32", "VCGT.S16", "VCGT.S32", "VCGT.S8", "VCGT.U16", "VCGT.U32",
            "VCGT.U8", "VDUP.16", "VDUP.32", "VDUP.8", "VHADD.S16", "VHADD.S32", "VHADD.S8", "VHADD.U16",
            "VHADD.U32", "VHADD.U8", "VQADD.S16", "VQADD.S32", "VQADD.S64", "VQADD.S8", "VQADD.U16", "VQADD.U32",
            "VQADD.U64", "VQADD.U8", "VREV16.8", "VREV32.16", "VREV32.8", "VREV64.16", "VREV64.32", "VREV64.8",
            "VRSHL.S16", "VRSHL.S32", "VRSHL.S64", "VRSHL.S8", "VRSHL.U16", "VRSHL.U32", "VRSHL.U64", "VRSHL.U8",
            "VTBL.8", "VTBX.8",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a32VfpTransferAllDye() {
        // Every new A32 VFP transfer / system
        // word the probe verified this round
        // (probe-a32vfp182.py,
        // verified-table-a32vfp182.txt): 36 words,
        // 24 dotted (vldr 4, vstr 4, vldm 4,
        // vstm 4, vpush 4, vpop 4) plus 12 bare
        // (8 stems: vldr / vstr / vldm / vstm /
        // vpush / vpop / vmrs / vmsr, and 4
        // addressing-mode forms: vldmia /
        // vldmdb / vstmia / vstmdb). Each word
        // on its own line, in its real operand
        // form; the count below catches any
        // drift between the probe and this test.
        val words = listOf(
        "vldm", "vldm.32", "vldm.64", "vldm.f32", "vldm.f64", "vldmdb", "vldmia", "vldr",
        "vldr.32", "vldr.64", "vldr.f32", "vldr.f64", "vmrs", "vmsr", "vpop", "vpop.32",
        "vpop.64", "vpop.f32", "vpop.f64", "vpush", "vpush.32", "vpush.64", "vpush.f32", "vpush.f64",
        "vstm", "vstm.32", "vstm.64", "vstm.f32", "vstm.f64", "vstmdb", "vstmia", "vstr",
        "vstr.32", "vstr.64", "vstr.f32", "vstr.f64",
        )
        assertEquals(36, words.size)
        val text = listOf(
            "vldm r0, {s0-s15}",
            "vldm.32 r0, {s0-s15}",
            "vldm.64 r0, {d0-d7}",
            "vldm.f32 r0, {s0-s15}",
            "vldm.f64 r0, {d0-d7}",
            "vldmdb r0!, {s0-s15}",
            "vldmia r0, {s0-s15}",
            "vldr s0, [r0]",
            "vldr.32 s0, [r0]",
            "vldr.64 d0, [r0]",
            "vldr.f32 s0, [r0]",
            "vldr.f64 d0, [r0]",
            "vmrs r0, fpscr",
            "vmsr fpscr, r0",
            "vpop {s0-s15}",
            "vpop.32 {s0-s15}",
            "vpop.64 {d0-d7}",
            "vpop.f32 {s0-s15}",
            "vpop.f64 {d0-d7}",
            "vpush {s0-s15}",
            "vpush.32 {s0-s15}",
            "vpush.64 {d0-d7}",
            "vpush.f32 {s0-s15}",
            "vpush.f64 {d0-d7}",
            "vstm r0, {s0-s15}",
            "vstm.32 r0, {s0-s15}",
            "vstm.64 r0, {d0-d7}",
            "vstm.f32 r0, {s0-s15}",
            "vstm.f64 r0, {d0-d7}",
            "vstmdb r0!, {s0-s15}",
            "vstmia r0, {s0-s15}",
            "vstr s0, [r0]",
            "vstr.32 s0, [r0]",
            "vstr.64 d0, [r0]",
            "vstr.f32 s0, [r0]",
            "vstr.f64 d0, [r0]",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a32VfpTransferNotDyed() {
        // Near-miss spellings that do not assemble
        // (probe-a32vfp182.py boundary): the 36
        // words with their stem's last letter
        // changed (vldx.32 / vstx.64 / vpusx.f32 /
        // vpox.32 / vldrx / vldmx / vldmiax /
        // vldmdbx / vstmiax / vstmdbx / vmrsx /
        // vmsrx and 16 more — vldr and vldm
        // collide on vldx, vstr and vstm collide
        // on vstx, so 36 words give 28 distinct
        // near-misses), and the 8 dropped
        // vmrs / vmsr datatype-suffix forms
        // (vmrs.32 / vmrs.64 / vmrs.f32 /
        // vmrs.f64 / vmsr.32 / vmsr.64 /
        // vmsr.f32 / vmsr.f64 — asserted
        // separately below: their stems vmrs /
        // vmsr are real bare words in the plain
        // table, so the stem dyes and only the
        // whole dotted form stays plain, the
        // same fall-through as vadd.f32x
        // dyeing only its vadd.f32 prefix).
        // The dotted new words are not asserted with
        // a +x form — vldr.32x still dyes its
        // in-table prefix vldr.32 (the dotted
        // scan takes the longest prefix in the
        // table, same as fence.i2 in v0.1.150).
        // The words already in the table (mov / add /
        // sub / ldr / str / cmp / b / bl / push /
        // pop / nop / bx) still dye.
        val nearText = listOf(
        "vldmdbx", "vldmiax", "vldmx", "vldrx", "vldx.32", "vldx.64", "vldx.f32", "vldx.f64",
        "vmrsx", "vmsrx", "vpopx", "vpox.32", "vpox.64", "vpox.f32", "vpox.f64", "vpushx",
        "vpusx.32", "vpusx.64", "vpusx.f32", "vpusx.f64", "vstmdbx", "vstmiax", "vstmx", "vstrx",
        "vstx.32", "vstx.64", "vstx.f32", "vstx.f64",
        ).joinToString("\n")
        val nearSpans = highlightAssembly(nearText)
        assertTrue(
            nearSpans.none { it.kind == PythonSpanKind.Keyword }
        )
        val droppedText = listOf(
        "vmrs.32", "vmrs.64", "vmrs.f32", "vmrs.f64", "vmsr.32", "vmsr.64", "vmsr.f32", "vmsr.f64",
        ).joinToString("\n")
        val droppedSpans = highlightAssembly(droppedText)
        for (word in listOf(
            "vmrs.32", "vmrs.64", "vmrs.f32", "vmrs.f64", "vmsr.32", "vmsr.64", "vmsr.f32", "vmsr.f64",
        )) {
            assertTrue(
                droppedSpans.none {
                    it.kind == PythonSpanKind.Keyword &&
                        droppedText.substring(it.start, it.end) == word
                }
            )
        }
        val plainText = "mov r0, r1\nadd r0, r1, r2\nsub r0, r1, r2\nldr r0, [r1]\nstr r0, [r1]\ncmp r0, r1\nb L_verify\nbl L_verify\npush {r0}\npop {r0}\nnop\nbx lr"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("mov", "add", "sub", "ldr", "str", "cmp", "b", "bl", "push", "pop", "nop", "bx")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun a32VfpTransferSample() {
        // One small A32 VFP routine, end to end,
        // in the shape of test-highlight-a32vfp182.s:
        // the 36 new words in their real operand
        // forms, the 12 control words already in
        // the table, plus labels, registers, a
        // string and a comment — and the directives
        // stay plain.
        // s0 / s15 / d0 / d7 / r0 / r1 / r2 / lr
        // are the only registers in this text,
        // so only they are asserted.
        val text = """
            .text
            .globl a32vfp_demo
        a32vfp_demo:
            vldm r0, {s0-s15}
            vldm.32 r0, {s0-s15}
            vldm.64 r0, {d0-d7}
            vldm.f32 r0, {s0-s15}
            vldm.f64 r0, {d0-d7}
            vldmdb r0!, {s0-s15}
            vldmia r0, {s0-s15}
            vldr s0, [r0]
            vldr.32 s0, [r0]
            vldr.64 d0, [r0]
            vldr.f32 s0, [r0]
            vldr.f64 d0, [r0]
            vmrs r0, fpscr
            vmsr fpscr, r0
            vpop {s0-s15}
            vpop.32 {s0-s15}
            vpop.64 {d0-d7}
            vpop.f32 {s0-s15}
            vpop.f64 {d0-d7}
            vpush {s0-s15}
            vpush.32 {s0-s15}
            vpush.64 {d0-d7}
            vpush.f32 {s0-s15}
            vpush.f64 {d0-d7}
            vstm r0, {s0-s15}
            vstm.32 r0, {s0-s15}
            vstm.64 r0, {d0-d7}
            vstm.f32 r0, {s0-s15}
            vstm.f64 r0, {d0-d7}
            vstmdb r0!, {s0-s15}
            vstmia r0, {s0-s15}
            vstr s0, [r0]
            vstr.32 s0, [r0]
            vstr.64 d0, [r0]
            vstr.f32 s0, [r0]
            vstr.f64 d0, [r0]
            mov r0, r1
            add r0, r1, r2
            sub r0, r1, r2
            ldr r0, [r1]
            str r0, [r1]
            cmp r0, r1
            b L_verify
            bl L_verify
            push {r0}
            pop {r0}
            nop
            bx lr
        L_verify:
            bx lr
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf(
            "a32vfp_demo", "L_verify", "vldm", "vldm.32", "vldm.64", "vldm.f32", "vldm.f64", "vldmdb",
            "vldmia", "vldr", "vldr.32", "vldr.64", "vldr.f32", "vldr.f64", "vmrs", "vmsr",
            "vpop", "vpop.32", "vpop.64", "vpop.f32", "vpop.f64", "vpush", "vpush.32", "vpush.64",
            "vpush.f32", "vpush.f64", "vstm", "vstm.32", "vstm.64", "vstm.f32", "vstm.f64", "vstmdb",
            "vstmia", "vstr", "vstr.32", "vstr.64", "vstr.f32", "vstr.f64", "mov", "add",
            "sub", "ldr", "str", "cmp", "b", "bl", "push", "pop",
            "nop", "bx", "s0", "s15", "d0", "d7", "r0", "r1", "r2", "lr",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun a32VfpTransferCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-a32vfp182.py
        // boundary, 36/36 uppercase assemble):
        // VLDR.32 / VLDM / VLDMIA / VLDMDB /
        // VPUSH / VPOP / VMRS / VMSR dye just
        // like their lowercase spellings.
        val text = listOf(
            "VLDM R0, {S0-S15}",
            "VLDM.32 R0, {S0-S15}",
            "VLDM.64 R0, {D0-D7}",
            "VLDM.F32 R0, {S0-S15}",
            "VLDM.F64 R0, {D0-D7}",
            "VLDMDB R0!, {S0-S15}",
            "VLDMIA R0, {S0-S15}",
            "VLDR S0, [R0]",
            "VLDR.32 S0, [R0]",
            "VLDR.64 D0, [R0]",
            "VLDR.F32 S0, [R0]",
            "VLDR.F64 D0, [R0]",
            "VMRS R0, FPSCR",
            "VMSR FPSCR, R0",
            "VPOP {S0-S15}",
            "VPOP.32 {S0-S15}",
            "VPOP.64 {D0-D7}",
            "VPOP.F32 {S0-S15}",
            "VPOP.F64 {D0-D7}",
            "VPUSH {S0-S15}",
            "VPUSH.32 {S0-S15}",
            "VPUSH.64 {D0-D7}",
            "VPUSH.F32 {S0-S15}",
            "VPUSH.F64 {D0-D7}",
            "VSTM R0, {S0-S15}",
            "VSTM.32 R0, {S0-S15}",
            "VSTM.64 R0, {D0-D7}",
            "VSTM.F32 R0, {S0-S15}",
            "VSTM.F64 R0, {D0-D7}",
            "VSTMDB R0!, {S0-S15}",
            "VSTMIA R0, {S0-S15}",
            "VSTR S0, [R0]",
            "VSTR.32 S0, [R0]",
            "VSTR.64 D0, [R0]",
            "VSTR.F32 S0, [R0]",
            "VSTR.F64 D0, [R0]",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
            "VLDM", "VLDM.32", "VLDM.64", "VLDM.F32", "VLDM.F64", "VLDMDB", "VLDMIA", "VLDR",
            "VLDR.32", "VLDR.64", "VLDR.F32", "VLDR.F64", "VMRS", "VMSR", "VPOP", "VPOP.32",
            "VPOP.64", "VPOP.F32", "VPOP.F64", "VPUSH", "VPUSH.32", "VPUSH.64", "VPUSH.F32", "VPUSH.F64",
            "VSTM", "VSTM.32", "VSTM.64", "VSTM.F32", "VSTM.F64", "VSTMDB", "VSTMIA", "VSTR",
            "VSTR.32", "VSTR.64", "VSTR.F32", "VSTR.F64",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun mpxAllDye() {
        // Every MPX word the GAS probe verified
        // this round (probe-mpx183.py,
        // verified-table-mpx183.txt): 8 words,
        // all bare (bnd / bndcl / bndcn / bndcu /
        // bndldx / bndmk / bndmov / bndstx).
        // Each word on its own line, in its real
        // operand form; bndmov takes the register
        // form here and the memory form in the
        // sample below. The count below catches
        // any drift between the probe and this
        // test. The four bound registers
        // (bnd0–bnd3) dye too, asserted
        // separately — bnd4 does not exist.
        val words = listOf(
        "bnd", "bndcl", "bndcn", "bndcu", "bndldx", "bndmk", "bndmov", "bndstx",
        )
        assertEquals(8, words.size)
        val text = listOf(
            "bnd jmp *(%rax)",
            "bndcl %rax, %bnd0",
            "bndcn %rax, %bnd0",
            "bndcu %rax, %bnd0",
            "bndldx (%rax), %bnd0",
            "bndmk (%rax), %bnd0",
            "bndmov %bnd0, %bnd1",
            "bndstx %bnd0, (%rax)",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in words) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        val regs = listOf("bnd0", "bnd1", "bnd2", "bnd3")
        assertEquals(4, regs.size)
        val regText = "bndmov %bnd0, %bnd1\nbndmov %bnd2, %bnd3"
        val regSpans = highlightAssembly(regText)
        for (word in regs) {
            assertTrue(
                regSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        regText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun mpxNotDyed() {
        // Near-miss spellings that do not assemble
        // (probe-mpx183.py boundary): bndmkk /
        // bndmovv / bndcll / bndcux / bndcnx /
        // bndldxx / bndstxx / bndx / bndmkx /
        // mpx — 10 words, each on its own line
        // in its real operand form. The assertion
        // is per word (no span covers the word
        // itself), not zero Keyword for the whole
        // text: the %bnd0 / %rax in those lines
        // are real registers and dye on their own
        // (161 sysxNotDyed 同款). bnd4 / bnd8 /
        // bnd00 / bnd01 are not registers either
        // (GAS rejects them; bnd00 / bnd01 are
        // stopped by the shared leading-zero
        // guard from v0.1.170), asserted
        // separately. The plain spellings already
        // in the table (rdrand / adcx) still dye.
        val nearText = listOf(
            "bndmkk (%rax), %bnd0",
            "bndmovv %bnd0, %bnd1",
            "bndcll %rax, %bnd0",
            "bndcux %rax, %bnd0",
            "bndcnx %rax, %bnd0",
            "bndldxx (%rax), %bnd0",
            "bndstxx %bnd0, (%rax)",
            "bndx jmp *(%rax)",
            "bndmkx (%rax), %bnd0",
            "mpx",
        ).joinToString("\n")
        val nearSpans = highlightAssembly(nearText)
        for (word in listOf(
            "bndmkk", "bndmovv", "bndcll", "bndcux", "bndcnx", "bndldxx", "bndstxx", "bndx",
            "bndmkx", "mpx",
        )) {
            assertTrue(
                nearSpans.none {
                    nearText.substring(it.start, it.end) == word
                }
            )
        }
        val badRegText = listOf(
            "bndmk (%rax), %bnd4",
            "bndmov %bnd8, %bnd0",
            "bndmk (%rax), %bnd00",
            "bndmov %bnd01, %bnd0",
        ).joinToString("\n")
        val badRegSpans = highlightAssembly(badRegText)
        for (word in listOf("bnd4", "bnd8", "bnd00", "bnd01")) {
            assertTrue(
                badRegSpans.none {
                    badRegText.substring(it.start, it.end) == word
                }
            )
        }
        val plainText = "rdrand %rax\nadcx %rax, %rbx"
        val plainSpans = highlightAssembly(plainText)
        for (word in listOf("rdrand", "adcx")) {
            assertTrue(
                plainSpans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        plainText.substring(it.start, it.end) == word
                }
            )
        }
    }

    @Test
    fun mpxSample() {
        // One small MPX routine, end to end,
        // in the shape of test-highlight-mpx183.s:
        // the 8 new words in their real operand
        // forms (plus the bndmov memory form and
        // a bndmov %bnd2, %bnd3 line, so bnd2 /
        // bnd3 are covered too), the 2 control
        // words already in the table, plus a
        // label, registers, a string and a
        // comment — and the directives stay plain.
        // bnd0 / bnd1 / bnd2 / bnd3 / rax / rbx
        // are the only registers in this text,
        // so only they are asserted.
        val text = """
            .text
            .globl mpx_demo
        mpx_demo:
            bnd jmp *(%rax)
            bndcl %rax, %bnd0
            bndcn %rax, %bnd0
            bndcu %rax, %bnd0
            bndldx (%rax), %bnd0
            bndmk (%rax), %bnd0
            bndmov %bnd0, %bnd1
            bndstx %bnd0, (%rax)
            bndmov %bnd0, (%rax)
            bndmov %bnd2, %bnd3
            rdrand %rax
            adcx %rax, %rbx
            ret
            .asciz "hi"
            // done
        """.trimIndent()
        val spans = highlightAssembly(text)
        for (word in listOf(
            "mpx_demo", "bnd", "bndcl", "bndcn", "bndcu", "bndldx", "bndmk", "bndmov",
            "bndstx", "rdrand", "adcx", "bnd0", "bnd1", "bnd2", "bnd3", "rax",
            "rbx", "ret",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.String &&
                    text.substring(it.start, it.end) == "\"hi\""
            }
        )
        assertTrue(
            spans.any {
                it.kind == PythonSpanKind.Comment &&
                    text.substring(it.start, it.end) == "// done"
            }
        )
        assertTrue(
            spans.none {
                it.kind == PythonSpanKind.Keyword &&
                    (text.substring(it.start, it.end) == "text" ||
                        text.substring(it.start, it.end) == "globl" ||
                        text.substring(it.start, it.end) == "asciz")
            }
        )
    }

    @Test
    fun mpxCaseInsensitive() {
        // The mnemonic lookup runs on the
        // lowercased word (probe-mpx183.py
        // boundary, 6/6 uppercase assemble):
        // BNDMK / BNDMOV / BNDCL / BNDCU /
        // BNDCN / BNDLDX / BNDSTX / BND dye just
        // like their lowercase spellings.
        val text = listOf(
            "BND JMP *(%RAX)",
            "BNDCL %RAX, %BND0",
            "BNDCN %RAX, %BND0",
            "BNDCU %RAX, %BND0",
            "BNDLDX (%RAX), %BND0",
            "BNDMK (%RAX), %BND0",
            "BNDMOV %BND0, %BND1",
            "BNDSTX %BND0, (%RAX)",
        ).joinToString("\n")
        val spans = highlightAssembly(text)
        for (word in listOf(
            "BND", "BNDCL", "BNDCN", "BNDCU", "BNDLDX", "BNDMK", "BNDMOV", "BNDSTX",
        )) {
            assertTrue(
                spans.any {
                    it.kind == PythonSpanKind.Keyword &&
                        text.substring(it.start, it.end) == word
                }
            )
        }
    }

}
