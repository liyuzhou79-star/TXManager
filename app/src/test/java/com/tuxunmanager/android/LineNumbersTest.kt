package com.tuxunmanager.android

import org.junit.Assert.assertEquals
import org.junit.Test

/** Line-number mapping (v0.1.114): gutter text, widths, both mappings. */
class LineNumbersTest {

    @Test
    fun emptyTextHasOneLine() {
        val m = LineNumberMapping("")
        assertEquals(1, m.lineCount)
        assertEquals(4, m.gutterWidth)
        assertEquals("1 | ", m.transformedText)
        assertEquals(4, m.originalToTransformed(0))
        for (t in 0..4) {
            assertEquals(0, m.transformedToOriginal(t))
        }
    }

    @Test
    fun singleLine() {
        val m = LineNumberMapping("abc")
        assertEquals(1, m.lineCount)
        assertEquals(4, m.gutterWidth)
        assertEquals("1 | abc", m.transformedText)
        assertEquals(4, m.originalToTransformed(0))
        assertEquals(5, m.originalToTransformed(1))
        assertEquals(7, m.originalToTransformed(3))
        assertEquals(0, m.transformedToOriginal(0))
        assertEquals(0, m.transformedToOriginal(3))
        assertEquals(0, m.transformedToOriginal(4))
        assertEquals(3, m.transformedToOriginal(7))
    }

    @Test
    fun multiLine() {
        val m = LineNumberMapping("a\nb\nc")
        assertEquals(3, m.lineCount)
        assertEquals(4, m.gutterWidth)
        assertEquals("1 | a\n2 | b\n3 | c", m.transformedText)
        // Original offsets: a=0, \n=1, b=2, \n=3, c=4.
        assertEquals(4, m.originalToTransformed(0))
        assertEquals(5, m.originalToTransformed(1))
        assertEquals(10, m.originalToTransformed(2))
        assertEquals(11, m.originalToTransformed(3))
        assertEquals(16, m.originalToTransformed(4))
        assertEquals(17, m.originalToTransformed(5))
        // Display offsets inside a gutter land on that line's start.
        assertEquals(0, m.transformedToOriginal(0))
        assertEquals(0, m.transformedToOriginal(3))
        assertEquals(2, m.transformedToOriginal(6))
        assertEquals(2, m.transformedToOriginal(9))
        assertEquals(4, m.transformedToOriginal(12))
        assertEquals(2, m.transformedToOriginal(10))
        assertEquals(5, m.transformedToOriginal(17))
    }

    @Test
    fun trailingNewlineMeansAnEmptyLastLine() {
        val m = LineNumberMapping("a\n")
        assertEquals(2, m.lineCount)
        assertEquals("1 | a\n2 | ", m.transformedText)
        assertEquals(4, m.originalToTransformed(0))
        assertEquals(10, m.originalToTransformed(2))
        assertEquals(2, m.transformedToOriginal(6))
        assertEquals(2, m.transformedToOriginal(10))
    }

    @Test
    fun gutterWidensPastNineLines() {
        val nine = (1..9).joinToString("\n") { "x" }
        val m9 = LineNumberMapping(nine)
        assertEquals(9, m9.lineCount)
        assertEquals(4, m9.gutterWidth)
        assertEquals("1 | x", m9.transformedText.substring(0, 5))
        val ten = (1..10).joinToString("\n") { "x" }
        val m10 = LineNumberMapping(ten)
        assertEquals(10, m10.lineCount)
        assertEquals(5, m10.gutterWidth)
        assertEquals(" 1 | x", m10.transformedText.substring(0, 6))
        assertEquals("10 | x", m10.transformedText.substring(9 * 7, 9 * 7 + 6))
        val hundred = (1..100).joinToString("\n") { "x" }
        val m100 = LineNumberMapping(hundred)
        assertEquals(100, m100.lineCount)
        assertEquals(6, m100.gutterWidth)
        assertEquals("  1 | x", m100.transformedText.substring(0, 7))
    }

    @Test
    fun roundTripHoldsEverywhere() {
        val text = "#test\nprint(\"hi\")\n\na=int(input(\"x\"))\n"
        val m = LineNumberMapping(text)
        for (o in 0..text.length) {
            val t = m.originalToTransformed(o)
            assertEquals(o, m.transformedToOriginal(t))
        }
        for (t in 0..m.transformedText.length) {
            val o = m.transformedToOriginal(t)
            val back = m.originalToTransformed(o)
            // Offsets inside a gutter collapse to the line start,
            // so the round trip lands at or before the start offset.
            assertEquals(m.transformedToOriginal(back), o)
        }
    }

    @Test
    fun transformedLineStarts() {
        val m = LineNumberMapping("ab\ncd\nef")
        assertEquals(0, m.transformedLineStart(0))
        assertEquals(7, m.transformedLineStart(1))
        assertEquals(14, m.transformedLineStart(2))
    }

    @Test
    fun usersFiveLineTestFile() {
        val text = "#测试，Py\nprint(\"你好！Py\")\nprint(\"你多少岁啦\")\n" +
            "a=int(input(\"你___\"+\"岁啦\"))\nprint(\"哇，你今年\"+a+\"啦\" )"
        val m = LineNumberMapping(text)
        assertEquals(5, m.lineCount)
        assertEquals(4, m.gutterWidth)
        val lines = m.transformedText.split("\n")
        assertEquals(5, lines.size)
        assertEquals("1 | #测试，Py", lines[0])
        assertEquals("2 | print(\"你好！Py\")", lines[1])
        assertEquals("3 | print(\"你多少岁啦\")", lines[2])
        assertEquals("4 | a=int(input(\"你___\"+\"岁啦\"))", lines[3])
        assertEquals("5 | print(\"哇，你今年\"+a+\"啦\" )", lines[4])
        // The cursor line of the original text maps onto the same
        // line's text (not its gutter) in the display text.
        val line4 = cursorLineRange(text, text.indexOf("a=int"))
        assertEquals(
            line4.first + 4 * m.gutterWidth,
            m.originalToTransformed(line4.first)
        )
        assertEquals(
            line4.last + 4 * m.gutterWidth,
            m.originalToTransformed(line4.last)
        )
    }

    @Test
    fun offsetsAreClamped() {
        val m = LineNumberMapping("ab\ncd")
        assertEquals(4, m.originalToTransformed(-5))
        assertEquals(13, m.originalToTransformed(100))
        assertEquals(0, m.transformedToOriginal(-5))
        assertEquals(5, m.transformedToOriginal(100))
    }
}
