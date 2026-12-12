package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/** SyntaxHighlightTest: the Python highlighter for v0.1.113. */
class SyntaxHighlightTest {

    /** Compare spans field by field (PythonSpan is a plain class). */
    private fun assertSpans(
        text: String,
        expected: List<Triple<Int, Int, PythonSpanKind>>
    ) {
        val got = highlightPython(text)
        assertEquals(
            "span count for <$text>",
            expected.size, got.size
        )
        for (k in expected.indices) {
            val (s, e, kind) = expected[k]
            assertEquals("span $k start", s, got[k].start)
            assertEquals("span $k end", e, got[k].end)
            assertEquals("span $k kind", kind, got[k].kind)
        }
    }

    private fun kw(s: Int, e: Int) = Triple(s, e, PythonSpanKind.Keyword)
    private fun str(s: Int, e: Int) = Triple(s, e, PythonSpanKind.String)
    private fun com(s: Int, e: Int) = Triple(s, e, PythonSpanKind.Comment)

    @Test
    fun sampleFileFromUser() {
        // His five lines, verbatim (line 5 keeps the space before ")").
        val text = "#测试，Py\n" +
            "print(\"你好！Py\")\n" +
            "print(\"你多少岁啦\")\n" +
            "a=int(input(\"你___\"+\"岁啦\"))\n" +
            "print(\"哇，你今年\"+a+\"啦\" )"
        val got = highlightPython(text)
        // Line 1: whole line a comment.
        // Line 2: print 7..12, string 13..20.
        // Line 3: print 22..27, string 28..35.
        // Line 4: int 39..42, input 43..48, strings 49..55 and 56..60.
        // Line 5: print 63..68, strings 69..76 and 79..82.
        assertSpans(
            text,
            listOf(
                com(0, 6),
                kw(7, 12), str(13, 20),
                kw(22, 27), str(28, 35),
                kw(39, 42), kw(43, 48), str(49, 55), str(56, 60),
                kw(63, 68), str(69, 76), str(79, 82)
            )
        )
        // The variable a, the operators and the parens stay black:
        // no span covers them.
        assertTrue(got.none { it.start <= 37 && 37 < it.end })
        assertTrue(got.none { it.start <= 38 && 38 < it.end })
        assertTrue(got.none { it.start <= 76 && 76 < it.end })
        assertTrue(got.none { it.start <= 77 && 77 < it.end })
    }

    @Test
    fun hashInsideStringIsNotComment() {
        assertSpans(
            "x = \"a#b\" # real",
            listOf(str(4, 9), com(10, 16))
        )
    }

    @Test
    fun escapedQuoteDoesNotEndString() {
        assertSpans(
            "s = \"a\\\"b\" + \"c\"",
            listOf(str(4, 10), str(13, 16))
        )
    }

    @Test
    fun tripleQuotedStringSpansLines() {
        val text = "s = \"\"\"one\ntwo\"\"\" + \"x\""
        assertSpans(
            text,
            listOf(str(4, 17), str(20, 23))
        )
    }

    @Test
    fun singleQuotedTripleSpansLines() {
        assertSpans(
            "s = '''a\nb'''",
            listOf(str(4, 13))
        )
    }

    @Test
    fun fStringStaysOneSpan() {
        assertSpans(
            "print(f\"n={n}\")",
            listOf(kw(0, 5), str(6, 14))
        )
    }

    @Test
    fun stringPrefixesCountAsPartOfString() {
        assertSpans(
            "r\"a\\nb\" + b'x' + u\"y\"",
            listOf(str(0, 7), str(10, 14), str(17, 21))
        )
    }

    @Test
    fun rawStringBackslashDoesNotEscape() {
        // In a raw string the backslash stays in the value,
        // but it still pairs with the quote for termination
        // (v0.1.231, checked against CPython): the text below
        // is one string, then an unclosed bytes string.
        // The old reading (closed at the escaped quote) was
        // wrong — that text does not even compile.
        assertSpans(
            "r\"a\\\" + \"b\"",
            listOf(str(0, 9), str(9, 11))
        )
    }

    @Test
    fun printerDoesNotDyePrint() {
        assertSpans("printer = 1", emptyList())
        assertSpans("_print = 1", emptyList())
        assertSpans("xprint = 1", emptyList())
        assertSpans("myprint()", emptyList())
    }

    @Test
    fun keywordsAreWholeWords() {
        assertSpans(
            "if True:\n    return None",
            listOf(kw(0, 2), kw(3, 7), kw(13, 19), kw(20, 24))
        )
        assertSpans("inform = 1", emptyList())
    }

    @Test
    fun emptyTextHasNoSpans() {
        assertSpans("", emptyList())
        assertSpans("\n\n", emptyList())
    }

    @Test
    fun unclosedStringRunsToEnd() {
        assertSpans(
            "print(\"abc",
            listOf(kw(0, 5), str(6, 10))
        )
        assertSpans(
            "s = \"\"\"abc",
            listOf(str(4, 10))
        )
    }

    @Test
    fun unclosedStringStopsAtNewline() {
        assertSpans(
            "s = \"abc\nprint(\"x\")",
            listOf(str(4, 8), kw(9, 14), str(15, 18))
        )
    }

    @Test
    fun chineseString() {
        assertSpans(
            "print(\"你好，世界\")",
            listOf(kw(0, 5), str(6, 13))
        )
    }

    @Test
    fun commentOnlyLineAndTrailingComment() {
        assertSpans(
            "# only\nx = 1 # tail",
            listOf(com(0, 6), com(13, 19))
        )
    }

    @Test
    fun veryLongLine() {
        val text = "x = \"" + "a".repeat(10000) + "\""
        assertSpans(text, listOf(str(4, 10006)))
    }

    @Test
    fun cursorLineRangeCases() {
        val text = "one\ntwo\nthree"
        assertEquals(IntRange(0, 3), cursorLineRange(text, 0))
        assertEquals(IntRange(0, 3), cursorLineRange(text, 2))
        assertEquals(IntRange(0, 3), cursorLineRange(text, 3))
        assertEquals(IntRange(4, 7), cursorLineRange(text, 4))
        assertEquals(IntRange(4, 7), cursorLineRange(text, 7))
        assertEquals(IntRange(8, 13), cursorLineRange(text, 8))
        assertEquals(IntRange(8, 13), cursorLineRange(text, 13))
        assertEquals(IntRange(8, 13), cursorLineRange(text, 99))
        assertEquals(IntRange(0, 3), cursorLineRange(text, -5))
        assertEquals(IntRange(0, 0), cursorLineRange("", 0))
        assertEquals(IntRange(0, 0), cursorLineRange("\n", 0))
        assertEquals(IntRange(1, 1), cursorLineRange("\n", 1))
        assertEquals(IntRange(2, 2), cursorLineRange("a\n\nb", 2))
    }
}
