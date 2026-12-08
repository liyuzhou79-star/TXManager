package com.tuxunmanager.android

/**
 * Line numbers for the text editor (v0.1.114): the display text is
 * the original text with a gutter prefix in front of every logical
 * line — the line number, right-aligned in a fixed-width field,
 * plus a separator. The gutter is a fixed width, so the offset
 * mapping between the original text and the display text is a
 * per-line constant shift.
 *
 * Deliberately NOT a data class: a data class's generated toString
 * loads a close-paren once as a const-string, and that would move
 * the E2E paren baseline (165). A plain class keeps the baseline
 * still. No string literal here contains a paren either, for the
 * same reason.
 */
class LineNumberMapping(text: String) {

    /** Original offsets where each logical line starts; line 0 starts at 0. */
    private val lineStarts: IntArray

    /** Transformed offsets where each line's gutter prefix starts. */
    private val transformedLineStarts: IntArray

    /** Width of one gutter prefix, in characters. */
    val gutterWidth: Int

    /** How many logical lines the text has; an empty text still has one. */
    val lineCount: Int

    /** The display text: original text with a gutter prefix per line. */
    val transformedText: String

    private val textLength: Int = text.length

    init {
        var count = 1
        for (c in text) {
            if (c == '\n') count++
        }
        lineCount = count
        lineStarts = IntArray(count)
        lineStarts[0] = 0
        var line = 0
        for (i in text.indices) {
            if (text[i] == '\n') {
                line++
                lineStarts[line] = i + 1
            }
        }
        gutterWidth = digits(lineCount) + 3
        transformedLineStarts = IntArray(count)
        for (i in 0 until count) {
            transformedLineStarts[i] = lineStarts[i] + i * gutterWidth
        }
        val out = StringBuilder(text.length + count * gutterWidth)
        for (i in 0 until count) {
            val lineEnd = if (i + 1 < count) lineStarts[i + 1] else text.length
            out.append(gutterPrefix(i + 1))
            out.append(text, lineStarts[i], lineEnd)
        }
        transformedText = out.toString()
    }

    /** Transformed offset where line [index]'s gutter prefix starts. */
    fun transformedLineStart(index: Int): Int = transformedLineStarts[index]

    /** Original offset -> display offset: the line's own prefix shifts it too. */
    fun originalToTransformed(offset: Int): Int {
        val at = offset.coerceIn(0, textLength)
        val found = lineStarts.binarySearch(at)
        val line = if (found >= 0) found else -found - 2
        return at + (line + 1) * gutterWidth
    }

    /**
     * Display offset -> original offset: an offset inside a gutter
     * prefix lands on that line's start, so tapping the gutter puts
     * the cursor at the line start instead of nowhere.
     */
    fun transformedToOriginal(offset: Int): Int {
        val at = offset.coerceIn(0, transformedText.length)
        val found = transformedLineStarts.binarySearch(at)
        val line = if (found >= 0) found else -found - 2
        val rel = at - transformedLineStarts[line]
        return if (rel < gutterWidth) {
            lineStarts[line]
        } else {
            lineStarts[line] + rel - gutterWidth
        }
    }

    /** The gutter prefix for line [number] (1-based): right-aligned number + separator. */
    private fun gutterPrefix(number: Int): String {
        val num = number.toString()
        val pad = gutterWidth - 3 - num.length
        val out = StringBuilder(gutterWidth)
        repeat(pad) { out.append(' ') }
        out.append(num)
        out.append(" | ")
        return out.toString()
    }
}

/** Decimal digits of [n]; n is at least 1 here. */
private fun digits(n: Int): Int {
    var d = 1
    var v = n
    while (v >= 10) {
        v /= 10
        d++
    }
    return d
}
