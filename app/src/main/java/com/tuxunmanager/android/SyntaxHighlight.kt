package com.tuxunmanager.android

/** What a [PythonSpan] is: a comment, a keyword / built-in, or a string. */
enum class PythonSpanKind { Comment, Keyword, String }

/**
 * One highlighted range from [highlightPython].
 *
 * Deliberately NOT a data class: a data class's generated toString
 * loads ")" once as a const-string, and that would move the E2E ")"
 * baseline (165). A plain class keeps the baseline still. Tests
 * compare start / end / kind field by field instead of relying on
 * generated equals.
 */
class PythonSpan(val start: Int, val end: Int, val kind: PythonSpanKind)

/**
 * Which language the editor colors the current file as (v0.1.115,
 * KOTLIN added in v0.1.116, JAVA added in v0.1.117, JAVASCRIPT
 * added in v0.1.118, TYPESCRIPT added in v0.1.119, CPLUSPLUS
 * added in v0.1.120, JSON added in v0.1.121, XML added in
 * v0.1.122, HTML added in v0.1.123, CSS added in v0.1.124, YAML
 * added in v0.1.125, SHELL added in v0.1.126, TOML added in
 * v0.1.127, INI added in v0.1.128). AUTO follows
 * the extension: .py gets Python, .kt / .kts gets Kotlin,
 * .java gets Java, .js / .mjs / .cjs gets JavaScript,
 * .ts / .tsx / .mts / .cts gets TypeScript,
 * .c / .h / .cpp / .cc / .cxx / .hpp gets C/C++, .json gets
 * JSON, .xml gets XML, .html / .htm gets HTML, .css gets CSS,
 * .yaml / .yml gets YAML, .sh gets SHELL, .toml gets TOML,
 * .ini / .properties gets INI,
 * anything else stays plain.
 * PYTHON / KOTLIN / JAVA / JAVASCRIPT / TYPESCRIPT / CPLUSPLUS /
 * JSON / XML / HTML / CSS / YAML / SHELL / TOML / INI / PLAIN are
 * the manual override from the ⋮ menu's 语法 item and only cover
 * the file that is open right now — they never touch the file
 * itself. Languages come one version at a time, never several
 * stuffed into one.
 */
enum class SyntaxLanguage { AUTO, PYTHON, KOTLIN, JAVA, JAVASCRIPT, TYPESCRIPT, CPLUSPLUS, JSON, XML, HTML, CSS, YAML, SHELL, TOML, INI, PLAIN }

/**
 * The language to color [fileName] as, given the manual [choice]:
 * a manual choice wins, AUTO falls back to the extension.
 */
fun resolveSyntaxLanguage(fileName: String, choice: SyntaxLanguage): SyntaxLanguage {
    if (choice != SyntaxLanguage.AUTO) return choice
    return when {
        fileName.endsWith(".py", ignoreCase = true) -> SyntaxLanguage.PYTHON
        fileName.endsWith(".kt", ignoreCase = true) ||
            fileName.endsWith(".kts", ignoreCase = true) -> SyntaxLanguage.KOTLIN
        fileName.endsWith(".java", ignoreCase = true) -> SyntaxLanguage.JAVA
        fileName.endsWith(".js", ignoreCase = true) ||
            fileName.endsWith(".mjs", ignoreCase = true) ||
            fileName.endsWith(".cjs", ignoreCase = true) -> SyntaxLanguage.JAVASCRIPT
        fileName.endsWith(".ts", ignoreCase = true) ||
            fileName.endsWith(".tsx", ignoreCase = true) ||
            fileName.endsWith(".mts", ignoreCase = true) ||
            fileName.endsWith(".cts", ignoreCase = true) -> SyntaxLanguage.TYPESCRIPT
        fileName.endsWith(".c", ignoreCase = true) ||
            fileName.endsWith(".h", ignoreCase = true) ||
            fileName.endsWith(".cpp", ignoreCase = true) ||
            fileName.endsWith(".cc", ignoreCase = true) ||
            fileName.endsWith(".cxx", ignoreCase = true) ||
            fileName.endsWith(".hpp", ignoreCase = true) -> SyntaxLanguage.CPLUSPLUS
        fileName.endsWith(".json", ignoreCase = true) -> SyntaxLanguage.JSON
        fileName.endsWith(".xml", ignoreCase = true) -> SyntaxLanguage.XML
        fileName.endsWith(".html", ignoreCase = true) ||
            fileName.endsWith(".htm", ignoreCase = true) -> SyntaxLanguage.HTML
        fileName.endsWith(".css", ignoreCase = true) -> SyntaxLanguage.CSS
        fileName.endsWith(".yaml", ignoreCase = true) ||
            fileName.endsWith(".yml", ignoreCase = true) -> SyntaxLanguage.YAML
        fileName.endsWith(".sh", ignoreCase = true) -> SyntaxLanguage.SHELL
        fileName.endsWith(".toml", ignoreCase = true) -> SyntaxLanguage.TOML
        fileName.endsWith(".ini", ignoreCase = true) ||
            fileName.endsWith(".properties", ignoreCase = true) -> SyntaxLanguage.INI
        else -> SyntaxLanguage.PLAIN
    }
}

/**
 * The highlight spans for [text] in [language]: Python source gets
 * the [highlightPython] spans, Kotlin source gets the
 * [highlightKotlin] spans, Java source gets the [highlightJava]
 * spans, JavaScript source gets the [highlightJavaScript] spans,
 * TypeScript source gets the [highlightTypeScript] spans,
 * C/C++ source gets the [highlightCPlusPlus] spans, JSON source
 * gets the [highlightJson] spans, XML source gets the
 * [highlightXml] spans, HTML source gets the [highlightHtml]
 * spans, CSS source gets the [highlightCss] spans, YAML source
 * gets the [highlightYaml] spans, Shell source gets the
 * [highlightShell] spans, TOML source gets the
 * [highlightToml] spans, INI source gets the
 * [highlightIni] spans,
 * plain text gets none. This is the seam the manual
 * language switch is unit-tested through. All highlighters return
 * the same [PythonSpan] kinds, so the colors are shared: keyword
 * teal, string green, comment gray.
 */
fun spansForLanguage(text: String, language: SyntaxLanguage): List<PythonSpan> =
    when (language) {
        SyntaxLanguage.PYTHON -> highlightPython(text)
        SyntaxLanguage.KOTLIN -> highlightKotlin(text)
        SyntaxLanguage.JAVA -> highlightJava(text)
        SyntaxLanguage.JAVASCRIPT -> highlightJavaScript(text)
        SyntaxLanguage.TYPESCRIPT -> highlightTypeScript(text)
        SyntaxLanguage.CPLUSPLUS -> highlightCPlusPlus(text)
        SyntaxLanguage.JSON -> highlightJson(text)
        SyntaxLanguage.XML -> highlightXml(text)
        SyntaxLanguage.HTML -> highlightHtml(text)
        SyntaxLanguage.CSS -> highlightCss(text)
        SyntaxLanguage.YAML -> highlightYaml(text)
        SyntaxLanguage.SHELL -> highlightShell(text)
        SyntaxLanguage.TOML -> highlightToml(text)
        SyntaxLanguage.INI -> highlightIni(text)
        else -> emptyList()
    }

/** Python 3 keywords, the full set. */
private val PYTHON_KEYWORDS = setOf(
    "False", "None", "True", "and", "as", "assert", "async", "await",
    "break", "class", "continue", "def", "del", "elif", "else",
    "except", "finally", "for", "from", "global", "if", "import",
    "in", "is", "lambda", "nonlocal", "not", "or", "pass", "raise",
    "return", "try", "while", "with", "yield"
)

/**
 * Built-in functions MT dyes the same teal as keywords (print, int,
 * input in the screenshot). Only the common ones — a missing name
 * just stays black, it never dyes wrong.
 */
private val PYTHON_BUILTINS = setOf(
    "abs", "all", "any", "bin", "bool", "bytes", "chr", "dict", "dir",
    "divmod", "enumerate", "filter", "float", "format", "frozenset",
    "getattr", "hasattr", "hash", "hex", "id", "input", "int",
    "isinstance", "issubclass", "iter", "len", "list", "map", "max",
    "min", "next", "object", "oct", "open", "ord", "pow", "print",
    "range", "repr", "reversed", "round", "set", "setattr", "slice",
    "sorted", "str", "sum", "super", "tuple", "type", "vars", "zip"
)

/** A word that can sit right against a quote as a string prefix. */
private fun isStringPrefix(word: String): Boolean {
    if (word.length !in 1..2) return false
    for (c in word) {
        if (c != 'r' && c != 'R' && c != 'b' && c != 'B' &&
            c != 'f' && c != 'F' && c != 'u' && c != 'U'
        ) return false
    }
    return true
}

/**
 * Scan one string starting at the quote at [quoteAt] (the span starts
 * at [spanStart], which is [quoteAt] unless a prefix like r / b / f
 * sits right before it). Returns the offset just past the string.
 * A string is never an error: unclosed runs to the end of the line
 * (single quotes) or the end of the file (triple quotes).
 */
private fun scanString(
    text: String,
    quoteAt: Int,
    spanStart: Int,
    raw: Boolean,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    val quote = text[quoteAt]
    val triple = quoteAt + 2 < n &&
        text[quoteAt + 1] == quote && text[quoteAt + 2] == quote
    if (triple) {
        var j = quoteAt + 3
        while (j < n) {
            if (!raw && text[j] == '\\') {
                j += 2
                continue
            }
            if (text[j] == quote && j + 2 < n &&
                text[j + 1] == quote && text[j + 2] == quote
            ) {
                j += 3
                out.add(PythonSpan(spanStart, j, PythonSpanKind.String))
                return j
            }
            j++
        }
        out.add(PythonSpan(spanStart, n, PythonSpanKind.String))
        return n
    }
    var j = quoteAt + 1
    while (j < n && text[j] != '\n') {
        if (!raw && text[j] == '\\') {
            j += 2
            continue
        }
        if (text[j] == quote) {
            j++
            out.add(PythonSpan(spanStart, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    out.add(PythonSpan(spanStart, j, PythonSpanKind.String))
    return j
}

/**
 * Highlight Python source in one linear pass: strings first, then
 * comments, then identifiers (keyword / built-in, whole words only).
 * A '#' inside a string is not a comment; an escaped quote does not
 * end a string; triple-quoted strings run across lines; f-strings
 * stay one green span, braces and all. Numbers, decorators, self /
 * cls and anything else stay the default color — this version does
 * not dye them (the screenshot has no standalone number to copy
 * the color from, and guessing is not allowed).
 */
fun highlightPython(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    var i = 0
    val n = text.length
    while (i < n) {
        val c = text[i]
        when {
            c == '#' -> {
                var j = i
                while (j < n && text[j] != '\n') j++
                out.add(PythonSpan(i, j, PythonSpanKind.Comment))
                i = j
            }
            c == '"' || c == '\'' -> {
                i = scanString(text, i, i, false, out)
            }
            c.isLetter() || c == '_' -> {
                var j = i
                while (j < n && (text[j].isLetterOrDigit() || text[j] == '_')) j++
                val word = text.substring(i, j)
                if (isStringPrefix(word) && j < n &&
                    (text[j] == '"' || text[j] == '\'')
                ) {
                    i = scanString(
                        text, j, i,
                        word.contains('r', ignoreCase = true), out
                    )
                } else if (word in PYTHON_KEYWORDS || word in PYTHON_BUILTINS) {
                    out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                    i = j
                } else {
                    i = j
                }
            }
            else -> i++
        }
    }
    return out
}

/** Kotlin hard keywords plus the modifiers / soft keywords MT dyes the same way. */
private val KOTLIN_KEYWORDS = setOf(
    "as", "break", "class", "continue", "do", "else", "false", "for",
    "fun", "if", "in", "interface", "is", "null", "object", "package",
    "return", "super", "this", "throw", "true", "try", "typealias",
    "typeof", "val", "var", "when", "while",
    "public", "private", "protected", "internal", "open", "final",
    "abstract", "override", "lateinit", "data", "sealed", "suspend",
    "inline", "const", "companion", "crossinline", "noinline",
    "reified", "tailrec", "operator", "infix", "external", "expect",
    "actual", "by", "get", "set", "constructor", "init", "import",
    "vararg", "out", "where", "enum", "annotation", "delegate", "field"
)

/**
 * Scan one Kotlin string starting at the quote at [quoteAt].
 * Returns the offset just past the string. A string is never an
 * error: unclosed runs to the end of the line (single quotes) or
 * the end of the file (triple quotes). Triple-quoted strings take
 * no escapes; `${…}` interpolation stays inside the one span.
 */
private fun scanKotlinString(
    text: String,
    quoteAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    val triple = quoteAt + 2 < n &&
        text[quoteAt + 1] == '"' && text[quoteAt + 2] == '"'
    if (triple) {
        var j = quoteAt + 3
        while (j < n) {
            if (text[j] == '"' && j + 2 < n &&
                text[j + 1] == '"' && text[j + 2] == '"'
            ) {
                j += 3
                out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
                return j
            }
            j++
        }
        out.add(PythonSpan(quoteAt, n, PythonSpanKind.String))
        return n
    }
    var j = quoteAt + 1
    while (j < n && text[j] != '\n') {
        if (text[j] == '\\') {
            j += 2
            continue
        }
        if (text[j] == '"') {
            j++
            out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
    return j
}

/**
 * Scan one Kotlin character literal starting at the quote at
 * [quoteAt]. Returns the offset just past it, or [quoteAt] + 1
 * with no span when there is no closing quote on this line.
 */
private fun scanKotlinChar(
    text: String,
    quoteAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var j = quoteAt + 1
    while (j < n && text[j] != '\n') {
        if (text[j] == '\\') {
            j += 2
            continue
        }
        if (text[j] == '\'') {
            j++
            out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    return quoteAt + 1
}

/**
 * Scan one Kotlin block comment starting at the '/' at [slashAt]:
 * block comments nest, so the depth is counted, and an unclosed
 * comment runs to the end of the file. Returns the offset just
 * past the comment.
 */
private fun scanKotlinBlockComment(
    text: String,
    slashAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var depth = 1
    var j = slashAt + 2
    while (j < n && depth > 0) {
        if (text[j] == '/' && j + 1 < n && text[j + 1] == '*') {
            depth++
            j += 2
            continue
        }
        if (text[j] == '*' && j + 1 < n && text[j + 1] == '/') {
            depth--
            j += 2
            continue
        }
        j++
    }
    out.add(PythonSpan(slashAt, j, PythonSpanKind.Comment))
    return j
}

/**
 * Highlight Kotlin source in one linear pass: strings and char
 * literals first, then comments, then identifiers (keyword /
 * modifier, whole words only) and annotations. A '//' inside a
 * string is not a comment; an escaped quote does not end a
 * string; triple-quoted strings run across lines; a keyword
 * inside a string or a comment is never dyed. Numbers, function
 * call names and anything else stay the default color — the
 * colors are provisional, copied from the Python set (v0.1.116
 * design card), until a screenshot of MT opening a .kt file
 * says otherwise.
 */
fun highlightKotlin(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    var i = 0
    val n = text.length
    while (i < n) {
        val c = text[i]
        when {
            c == '/' && i + 1 < n && text[i + 1] == '/' -> {
                var j = i
                while (j < n && text[j] != '\n') j++
                out.add(PythonSpan(i, j, PythonSpanKind.Comment))
                i = j
            }
            c == '/' && i + 1 < n && text[i + 1] == '*' -> {
                i = scanKotlinBlockComment(text, i, out)
            }
            c == '"' -> {
                i = scanKotlinString(text, i, out)
            }
            c == '\'' -> {
                i = scanKotlinChar(text, i, out)
            }
            c == '@' && i + 1 < n &&
                (text[i + 1].isLetter() || text[i + 1] == '_') -> {
                var j = i + 1
                while (j < n && (text[j].isLetterOrDigit() || text[j] == '_')) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                i = j
            }
            c.isLetter() || c == '_' -> {
                var j = i
                while (j < n && (text[j].isLetterOrDigit() || text[j] == '_')) j++
                val word = text.substring(i, j)
                if (word in KOTLIN_KEYWORDS) {
                    out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                }
                i = j
            }
            else -> i++
        }
    }
    return out
}

/** Java keywords plus the contextual keywords MT dyes the same way. */
private val JAVA_KEYWORDS = setOf(
    "abstract", "assert", "boolean", "break", "byte", "case",
    "catch", "char", "class", "const", "continue", "default", "do",
    "double", "else", "enum", "extends", "final", "finally",
    "float", "for", "goto", "if", "implements", "import",
    "instanceof", "int", "interface", "long", "native", "new",
    "package", "private", "protected", "public", "return", "short",
    "static", "strictfp", "super", "switch", "synchronized",
    "this", "throw", "throws", "transient", "try", "void",
    "volatile", "while", "true", "false", "null",
    "var", "record", "sealed", "permits", "yield"
)

/**
 * Scan one Java string starting at the quote at [quoteAt].
 * Returns the offset just past the string. A string is never an
 * error: unclosed runs to the end of the line for a single-quoted
 * string, or the end of the file for a text block. Text blocks
 * take escapes, unlike Kotlin raw strings, so a backslash skips
 * the next character there too.
 */
private fun scanJavaString(
    text: String,
    quoteAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    val triple = quoteAt + 2 < n &&
        text[quoteAt + 1] == '"' && text[quoteAt + 2] == '"'
    if (triple) {
        var j = quoteAt + 3
        while (j < n) {
            if (text[j] == '\\') {
                j += 2
                continue
            }
            if (text[j] == '"' && j + 2 < n &&
                text[j + 1] == '"' && text[j + 2] == '"'
            ) {
                j += 3
                out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
                return j
            }
            j++
        }
        out.add(PythonSpan(quoteAt, n, PythonSpanKind.String))
        return n
    }
    var j = quoteAt + 1
    while (j < n && text[j] != '\n') {
        if (text[j] == '\\') {
            j += 2
            continue
        }
        if (text[j] == '"') {
            j++
            out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
    return j
}

/**
 * Scan one Java character literal starting at the quote at
 * [quoteAt]. Returns the offset just past it, or [quoteAt] + 1
 * with no span when there is no closing quote on this line.
 */
private fun scanJavaChar(
    text: String,
    quoteAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var j = quoteAt + 1
    while (j < n && text[j] != '\n') {
        if (text[j] == '\\') {
            j += 2
            continue
        }
        if (text[j] == '\'') {
            j++
            out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    return quoteAt + 1
}

/**
 * Scan one Java block comment starting at the '/' at [slashAt]:
 * unlike Kotlin, Java block comments do NOT nest, so the first
 * closing mark ends it, and an unclosed comment runs to the end
 * of the file. Returns the offset just past the comment.
 */
private fun scanJavaBlockComment(
    text: String,
    slashAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var j = slashAt + 2
    while (j < n) {
        if (text[j] == '*' && j + 1 < n && text[j + 1] == '/') {
            j += 2
            out.add(PythonSpan(slashAt, j, PythonSpanKind.Comment))
            return j
        }
        j++
    }
    out.add(PythonSpan(slashAt, n, PythonSpanKind.Comment))
    return n
}

/**
 * Highlight Java source in one linear pass: strings and char
 * literals first, then comments, then identifiers and
 * annotations. A '//' inside a string is not a comment; an
 * escaped quote does not end a string; text blocks run across
 * lines; a keyword inside a string or a comment is never dyed.
 * Numbers, type names, method names and anything else stay the
 * default color — the colors are provisional, copied from the
 * Python set, until a screenshot of MT opening a .java file
 * says otherwise.
 */
fun highlightJava(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    var i = 0
    val n = text.length
    while (i < n) {
        val c = text[i]
        when {
            c == '/' && i + 1 < n && text[i + 1] == '/' -> {
                var j = i
                while (j < n && text[j] != '\n') j++
                out.add(PythonSpan(i, j, PythonSpanKind.Comment))
                i = j
            }
            c == '/' && i + 1 < n && text[i + 1] == '*' -> {
                i = scanJavaBlockComment(text, i, out)
            }
            c == '"' -> {
                i = scanJavaString(text, i, out)
            }
            c == '\'' -> {
                i = scanJavaChar(text, i, out)
            }
            c == '@' && i + 1 < n &&
                (text[i + 1].isLetter() || text[i + 1] == '_') -> {
                var j = i + 1
                while (j < n && (text[j].isLetterOrDigit() || text[j] == '_')) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                i = j
            }
            c.isLetter() || c == '_' -> {
                var j = i
                while (j < n && (text[j].isLetterOrDigit() || text[j] == '_')) j++
                val word = text.substring(i, j)
                if (word in JAVA_KEYWORDS) {
                    out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                }
                i = j
            }
            else -> i++
        }
    }
    return out
}

/** ECMAScript reserved words plus the common contextual keywords. */
private val JAVASCRIPT_KEYWORDS = setOf(
    "await", "break", "case", "catch", "class", "const", "continue",
    "debugger", "default", "delete", "do", "else", "export",
    "extends", "false", "finally", "for", "function", "if",
    "import", "in", "instanceof", "new", "null", "return", "super",
    "switch", "this", "throw", "true", "try", "typeof", "var",
    "void", "while", "with", "yield", "let", "static", "enum",
    "implements", "package", "protected", "interface", "private",
    "public", "abstract", "boolean", "byte", "char", "double",
    "final", "float", "goto", "int", "long", "native", "short",
    "synchronized", "transient", "volatile",
    "async", "of", "get", "set", "from", "as"
)

/**
 * Scan one JavaScript string starting at the quote at [quoteAt]:
 * a double or single quote runs to the end of the line, a
 * backtick template runs to the end of the file and may span
 * lines. Returns the offset just past the string. A string is
 * never an error: unclosed runs to the end of the line for a
 * quote, or the end of the file for a template. A backslash
 * skips the next character in all three, so an escaped quote
 * never ends the string early; a template's interpolation
 * stays inside the one span, braces and all.
 */
private fun scanJavaScriptString(
    text: String,
    quoteAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    val quote = text[quoteAt]
    val template = quote == '`'
    var j = quoteAt + 1
    while (j < n) {
        if (!template && text[j] == '\n') break
        if (text[j] == '\\') {
            j += 2
            continue
        }
        if (text[j] == quote) {
            j++
            out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
    return j
}

/**
 * Scan one JavaScript block comment starting at the '/' at
 * [slashAt]: like Java, block comments do NOT nest, so the first
 * closing mark ends it, and an unclosed comment runs to the end
 * of the file. Returns the offset just past the comment.
 */
private fun scanJavaScriptBlockComment(
    text: String,
    slashAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var j = slashAt + 2
    while (j < n) {
        if (text[j] == '*' && j + 1 < n && text[j + 1] == '/') {
            j += 2
            out.add(PythonSpan(slashAt, j, PythonSpanKind.Comment))
            return j
        }
        j++
    }
    out.add(PythonSpan(slashAt, n, PythonSpanKind.Comment))
    return n
}

/**
 * Highlight JavaScript source in one linear pass: strings and
 * templates first, then comments, then identifiers. A '//'
 * inside a string is not a comment; an escaped quote does not
 * end a string; template literals run across lines with their
 * interpolation kept inside the one span; a keyword inside a
 * string or a comment is never dyed. Numbers stay the default
 * color — the colors are provisional, copied from the Python
 * set, until a screenshot of MT opening a .js file says
 * otherwise. Regex literals are NOT dyed: a '/' is only ever
 * treated as division here, so a word inside /…/ that looks
 * like a keyword is dyed as ordinary code — a known small
 * flaw, to be revisited once MT's own regex coloring is seen.
 */
fun highlightJavaScript(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    var i = 0
    val n = text.length
    while (i < n) {
        val c = text[i]
        when {
            c == '/' && i + 1 < n && text[i + 1] == '/' -> {
                var j = i
                while (j < n && text[j] != '\n') j++
                out.add(PythonSpan(i, j, PythonSpanKind.Comment))
                i = j
            }
            c == '/' && i + 1 < n && text[i + 1] == '*' -> {
                i = scanJavaScriptBlockComment(text, i, out)
            }
            c == '"' || c == '\'' || c == '`' -> {
                i = scanJavaScriptString(text, i, out)
            }
            c.isLetter() || c == '_' || c == '$' -> {
                var j = i
                while (j < n &&
                    (text[j].isLetterOrDigit() || text[j] == '_' || text[j] == '$')
                ) j++
                val word = text.substring(i, j)
                if (word in JAVASCRIPT_KEYWORDS) {
                    out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                }
                i = j
            }
            else -> i++
        }
    }
    return out
}

/** TypeScript's own type keywords, on top of the JavaScript set. */
private val TYPESCRIPT_KEYWORDS = JAVASCRIPT_KEYWORDS + setOf(
    "type", "namespace", "declare", "readonly", "keyof", "infer",
    "string", "number", "any", "unknown", "never", "undefined",
    "module", "override", "accessor", "asserts", "satisfies",
    "constructor", "is"
)

/**
 * Highlight TypeScript source in one linear pass: the same
 * strings, templates and comments as JavaScript — the two share
 * the scanners — plus decorators and the type keywords. A '//'
 * inside a string is not a comment; an escaped quote does not
 * end a string; template literals run across lines with their
 * interpolation kept inside the one span; a keyword inside a
 * string or a comment is never dyed. Numbers stay the default
 * color — the colors are provisional, copied from the Python
 * set, until a screenshot of MT opening a .ts file says
 * otherwise. Regex literals are NOT dyed, same as JavaScript:
 * a '/' is only ever treated as division here, so a word
 * inside /…/ that looks like a keyword is dyed as ordinary
 * code — a known small flaw, to be revisited once MT's own
 * regex coloring is seen.
 */
fun highlightTypeScript(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    var i = 0
    val n = text.length
    while (i < n) {
        val c = text[i]
        when {
            c == '/' && i + 1 < n && text[i + 1] == '/' -> {
                var j = i
                while (j < n && text[j] != '\n') j++
                out.add(PythonSpan(i, j, PythonSpanKind.Comment))
                i = j
            }
            c == '/' && i + 1 < n && text[i + 1] == '*' -> {
                i = scanJavaScriptBlockComment(text, i, out)
            }
            c == '"' || c == '\'' || c == '`' -> {
                i = scanJavaScriptString(text, i, out)
            }
            c == '@' && i + 1 < n &&
                (text[i + 1].isLetter() || text[i + 1] == '_') -> {
                var j = i + 1
                while (j < n && (text[j].isLetterOrDigit() || text[j] == '_')) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                i = j
            }
            c.isLetter() || c == '_' || c == '$' -> {
                var j = i
                while (j < n &&
                    (text[j].isLetterOrDigit() || text[j] == '_' || text[j] == '$')
                ) j++
                val word = text.substring(i, j)
                if (word in TYPESCRIPT_KEYWORDS) {
                    out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                }
                i = j
            }
            else -> i++
        }
    }
    return out
}

/** C keywords plus the C++ keywords. */
private val CPLUSPLUS_KEYWORDS = setOf(
    "auto", "break", "case", "char", "const", "continue",
    "default", "do", "double", "else", "enum", "extern",
    "float", "for", "goto", "if", "inline", "int", "long",
    "register", "restrict", "return", "short", "signed",
    "sizeof", "static", "struct", "switch", "typedef",
    "union", "unsigned", "void", "volatile", "while",
    "_Bool", "_Complex", "_Imaginary",
    "alignas", "alignof", "and", "and_eq", "asm", "bitand",
    "bitor", "bool", "catch", "class", "compl", "concept",
    "constexpr", "consteval", "constinit", "decltype",
    "delete", "dynamic_cast", "explicit", "export", "false",
    "friend", "mutable", "namespace", "new", "noexcept",
    "not", "not_eq", "nullptr", "operator", "or", "or_eq",
    "private", "protected", "public", "reinterpret_cast",
    "requires", "static_assert", "static_cast", "template",
    "this", "thread_local", "throw", "true", "try", "typeid",
    "typename", "using", "virtual", "xor", "xor_eq"
)

/** Preprocessor directive words after '#'. */
private val CPLUSPLUS_DIRECTIVES = setOf(
    "include", "define", "ifdef", "ifndef", "endif", "pragma",
    "if", "else", "elif", "undef", "error", "warning", "line"
)

/**
 * Scan one C/C++ string starting at the quote at [quoteAt].
 * Returns the offset just past the string. A string is never
 * an error: unclosed runs to the end of the line. A backslash
 * skips the next character, so an escaped quote never ends the
 * string early. Unlike Java there is no triple-quoted text
 * block here: three quotes in a row are just an empty string
 * followed by the next one.
 */
private fun scanCPlusPlusString(
    text: String,
    quoteAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var j = quoteAt + 1
    while (j < n && text[j] != '\n') {
        if (text[j] == '\\') {
            j += 2
            continue
        }
        if (text[j] == '"') {
            j++
            out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
    return j
}

/**
 * Scan one preprocessor directive starting at the '#' at
 * [hashAt], which must be the first non-blank character on
 * its line. The '#' plus the directive word becomes one
 * Keyword span; after #include, the <…> or "…" header name
 * becomes one String span. Returns the offset just past the
 * part this function dyed (the directive word, or the header
 * name for #include); the rest of the line is left for the
 * main loop, so a string in a #define value is still dyed
 * as a string and a macro name stays plain.
 */
private fun scanCPlusPlusDirective(
    text: String,
    hashAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var j = hashAt + 1
    while (j < n && (text[j] == ' ' || text[j] == '\t')) j++
    val wordStart = j
    while (j < n && text[j].isLetter()) j++
    val word = text.substring(wordStart, j)
    if (word !in CPLUSPLUS_DIRECTIVES) return hashAt + 1
    out.add(PythonSpan(hashAt, j, PythonSpanKind.Keyword))
    if (word != "include") return j
    var k = j
    while (k < n && (text[k] == ' ' || text[k] == '\t')) k++
    if (k < n && text[k] == '<') {
        var m = k + 1
        while (m < n && text[m] != '\n' && text[m] != '>') m++
        if (m < n && text[m] == '>') m++
        out.add(PythonSpan(k, m, PythonSpanKind.String))
        return m
    }
    if (k < n && text[k] == '"') {
        return scanCPlusPlusString(text, k, out)
    }
    return j
}

/**
 * Highlight C/C++ source in one linear pass: strings and char
 * literals first, then comments, then preprocessor directives,
 * then identifiers. A '//' inside a string is not a comment;
 * an escaped quote does not end a string; block comments do
 * NOT nest — the first closing mark ends them, like Java;
 * a keyword inside a string, a comment or a header name is
 * never dyed. Numbers and type names (std::string, vector,
 * size_t) stay the default color — the colors are
 * provisional, copied from the Python set, until a screenshot
 * of MT opening a .c / .cpp file says otherwise. Raw strings
 * R"…(…)…" are NOT handled specially: they are read as an
 * ordinary string from the quote, so a quote inside one can
 * end it early — a known small flaw, to be revisited once
 * MT's own raw-string coloring is seen.
 */
fun highlightCPlusPlus(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    var i = 0
    val n = text.length
    while (i < n) {
        val c = text[i]
        when {
            c == '/' && i + 1 < n && text[i + 1] == '/' -> {
                var j = i
                while (j < n && text[j] != '\n') j++
                out.add(PythonSpan(i, j, PythonSpanKind.Comment))
                i = j
            }
            c == '/' && i + 1 < n && text[i + 1] == '*' -> {
                i = scanJavaBlockComment(text, i, out)
            }
            c == '"' -> {
                i = scanCPlusPlusString(text, i, out)
            }
            c == '\'' -> {
                i = scanJavaChar(text, i, out)
            }
            c == '#' -> {
                var j = i - 1
                var lineStart = true
                while (j >= 0 && text[j] != '\n') {
                    if (text[j] != ' ' && text[j] != '\t') {
                        lineStart = false
                        break
                    }
                    j--
                }
                if (lineStart) {
                    i = scanCPlusPlusDirective(text, i, out)
                } else {
                    i++
                }
            }
            c.isLetter() || c == '_' -> {
                var j = i
                while (j < n && (text[j].isLetterOrDigit() || text[j] == '_')) j++
                val word = text.substring(i, j)
                if (word in CPLUSPLUS_KEYWORDS) {
                    out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                }
                i = j
            }
            else -> i++
        }
    }
    return out
}

/** JSON's only keywords: the three literals. Numbers are not dyed. */
private val JSON_KEYWORDS = setOf("true", "false", "null")

/**
 * Highlight JSON source in one linear pass: strings first, then
 * identifiers. A string is a key or a value — JSON does not tell
 * them apart, so both are dyed green; true / false / null are
 * dyed as keywords, whole words only. Numbers stay the default
 * color — the colors are provisional, copied from the Python
 * set, until a screenshot of MT opening a .json file says
 * otherwise. JSON has NO comments: a '//' is ordinary text
 * here, so a word after one that looks like a keyword is dyed
 * as ordinary code — a known small flaw, to be revisited once
 * MT's own JSON coloring is seen. Strings reuse the C/C++
 * scanner: a JSON string never spans lines, and a backslash
 * skips the next character, so an escaped quote never ends it
 * early.
 */
fun highlightJson(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    var i = 0
    val n = text.length
    while (i < n) {
        val c = text[i]
        when {
            c == '"' -> {
                i = scanCPlusPlusString(text, i, out)
            }
            c.isLetter() || c == '_' -> {
                var j = i
                while (j < n && (text[j].isLetterOrDigit() || text[j] == '_')) j++
                val word = text.substring(i, j)
                if (word in JSON_KEYWORDS) {
                    out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                }
                i = j
            }
            else -> i++
        }
    }
    return out
}

/** First character of an XML name: a letter, '_' or ':'. */
private fun isXmlNameStart(c: Char): Boolean =
    c.isLetter() || c == '_' || c == ':'

/** Later characters of an XML name: name-start plus digits, '-' and '.'. */
private fun isXmlNameChar(c: Char): Boolean =
    isXmlNameStart(c) || c.isDigit() || c == '-' || c == '.'

/**
 * Scan one XML comment starting at the '<' at [ltAt]: from <!-- to
 * the first -->, or to the end of the file when it never closes.
 * Returns the offset just past the comment.
 */
private fun scanXmlComment(
    text: String,
    ltAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var j = ltAt + 4
    while (j < n) {
        if (text[j] == '-' && j + 2 < n &&
            text[j + 1] == '-' && text[j + 2] == '>'
        ) {
            j += 3
            out.add(PythonSpan(ltAt, j, PythonSpanKind.Comment))
            return j
        }
        j++
    }
    out.add(PythonSpan(ltAt, n, PythonSpanKind.Comment))
    return n
}

/**
 * Scan one CDATA section starting at the '<' at [ltAt]: from
 * <![CDATA[ to the first ]]>, or to the end of the file when it
 * never closes. The whole section is one String span — its
 * contents are literal character data. Returns the offset just
 * past the section.
 */
private fun scanXmlCdata(
    text: String,
    ltAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var j = ltAt + 9
    while (j < n) {
        if (text[j] == ']' && j + 2 < n &&
            text[j + 1] == ']' && text[j + 2] == '>'
        ) {
            j += 3
            out.add(PythonSpan(ltAt, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    out.add(PythonSpan(ltAt, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one processing instruction starting at the '<' at [ltAt]:
 * from <? to the first ?>, or to the end of the file when it
 * never closes. The whole instruction is one Keyword span —
 * what looks like an attribute inside it is not split out.
 * Returns the offset just past the instruction.
 */
private fun scanXmlProcessingInstruction(
    text: String,
    ltAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var j = ltAt + 2
    while (j < n) {
        if (text[j] == '?' && j + 1 < n && text[j + 1] == '>') {
            j += 2
            out.add(PythonSpan(ltAt, j, PythonSpanKind.Keyword))
            return j
        }
        j++
    }
    out.add(PythonSpan(ltAt, n, PythonSpanKind.Keyword))
    return n
}

/**
 * Scan one <!...> markup declaration starting at the '<' at
 * [ltAt] — a DOCTYPE or anything else that is not a comment or
 * a CDATA section: to the first '>', or to the end of the file
 * when it never closes. One Keyword span. A DOCTYPE with an
 * internal subset [...] that holds another '>' ends early —
 * a known small flaw, those are vanishingly rare in files
 * opened here. Returns the offset just past the declaration.
 */
private fun scanXmlMarkup(
    text: String,
    ltAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var j = ltAt + 2
    while (j < n) {
        if (text[j] == '>') {
            j++
            out.add(PythonSpan(ltAt, j, PythonSpanKind.Keyword))
            return j
        }
        j++
    }
    out.add(PythonSpan(ltAt, n, PythonSpanKind.Keyword))
    return n
}

/**
 * Scan one XML attribute value starting at the quote at
 * [quoteAt]: a double or single quote runs to the matching
 * quote on the same line. XML has no backslash escapes —
 * escaping is done with &...; entities, which never hold the
 * quote, so the value simply runs to the matching quote; a
 * backslash before a quote does not save it, unlike C++.
 * Returns the offset just past the value. A value is never
 * an error: unclosed runs to the end of the line.
 */
private fun scanXmlString(
    text: String,
    quoteAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    val quote = text[quoteAt]
    var j = quoteAt + 1
    while (j < n && text[j] != '\n') {
        if (text[j] == quote) {
            j++
            out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
    return j
}

/**
 * Highlight XML source in one linear pass: comments, CDATA
 * sections, processing instructions and markup declarations
 * first, then tag names and attribute names as keywords and
 * attribute values as strings; the text between tags stays the
 * default color. A '<' that does not start a tag, a comment, a
 * CDATA section, an instruction or a declaration is ordinary
 * text. Attribute values take single or double quotes; the
 * entities inside them never end the value early. Numbers stay
 * the default color — the colors are provisional, copied from
 * the Python set, until a screenshot of MT opening a .xml file
 * says otherwise. AndroidManifest is binary XML and never
 * reaches this highlighter: only .xml text files opened in the
 * text viewer do.
 */
fun highlightXml(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    var i = 0
    val n = text.length
    var inTag = false
    while (i < n) {
        val c = text[i]
        when {
            c == '<' && i + 3 < n && text[i + 1] == '!' &&
                text[i + 2] == '-' && text[i + 3] == '-' -> {
                i = scanXmlComment(text, i, out)
            }
            c == '<' && text.startsWith("<![CDATA[", i) -> {
                i = scanXmlCdata(text, i, out)
            }
            c == '<' && i + 1 < n && text[i + 1] == '?' -> {
                i = scanXmlProcessingInstruction(text, i, out)
            }
            c == '<' && i + 1 < n && text[i + 1] == '!' -> {
                i = scanXmlMarkup(text, i, out)
            }
            c == '<' && i + 1 < n && text[i + 1] == '/' &&
                i + 2 < n && isXmlNameStart(text[i + 2]) -> {
                var j = i + 2
                while (j < n && isXmlNameChar(text[j])) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                i = j
            }
            c == '<' && i + 1 < n && isXmlNameStart(text[i + 1]) -> {
                var j = i + 1
                while (j < n && isXmlNameChar(text[j])) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                inTag = true
                i = j
            }
            inTag && c == '>' -> {
                inTag = false
                i++
            }
            inTag && c == '/' && i + 1 < n && text[i + 1] == '>' -> {
                inTag = false
                i += 2
            }
            inTag && (c == '"' || c == '\'') -> {
                i = scanXmlString(text, i, out)
            }
            inTag && isXmlNameStart(c) -> {
                var j = i
                while (j < n && isXmlNameChar(text[j])) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                i = j
            }
            else -> i++
        }
    }
    return out
}

/**
 * Scan one HTML attribute value without quotes starting at
 * [valueAt]: an unquoted value runs to the next whitespace or
 * '>', a '/' inside it is part of the value — so in
 * <img src=x/> the value is x/, matching how HTML itself reads
 * it. Returns the offset just past the value. A value is never
 * an error: unclosed runs to the end of the line.
 */
private fun scanHtmlUnquotedValue(
    text: String,
    valueAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var j = valueAt
    while (j < n && text[j] != '\n' && !text[j].isWhitespace() && text[j] != '>') {
        j++
    }
    out.add(PythonSpan(valueAt, j, PythonSpanKind.String))
    return j
}

/**
 * Skip the raw text of a <script> or <style> element starting at
 * [from]: everything up to the matching closing tag </[name]
 * (case-insensitive), or to the end of the file when the closing
 * tag never comes. The raw text gets no spans at all — the JS or
 * CSS inside is plain text this version. Returns the offset of
 * the '<' of the closing tag, so the main loop dyes the closing
 * tag itself, or n when there is none. A </script inside a JS
 * string ends the element here too — that is how HTML itself
 * reads it, not a mis-dye.
 */
private fun scanHtmlRawText(text: String, from: Int, name: String): Int {
    val n = text.length
    var i = from
    while (i + 2 + name.length <= n) {
        if (text[i] == '<' && text[i + 1] == '/' &&
            text.regionMatches(i + 2, name, 0, name.length, ignoreCase = true)
        ) {
            val after = i + 2 + name.length
            if (after >= n || text[after] == '>' ||
                text[after] == '/' || text[after].isWhitespace()
            ) {
                return i
            }
        }
        i++
    }
    return n
}

/**
 * Highlight HTML source in one linear pass, on the XML
 * highlighter's bones: comments, tag names and attribute names
 * as keywords and attribute values as strings; the text between
 * tags stays the default color. The three ways HTML differs
 * from XML are handled here: void elements like <br> and <img>
 * have no closing tag and need none — tags are never paired
 * up; an attribute value may have no quotes at all and runs to
 * the next whitespace or '>'; and after a <script> or <style>
 * open tag closes, its contents are skipped as plain text
 * until the matching closing tag. A '<' that does not start a
 * tag, a comment or a markup declaration is ordinary text.
 * CDATA and processing instructions are not split out the way
 * XML does — HTML has no CDATA in body text and no real
 * processing instructions, so <!... and <?... both run to the
 * first '>' as one Keyword span. Numbers stay the default
 * color — the colors are provisional, copied from the Python
 * set, until a screenshot of MT opening a .html file says
 * otherwise.
 */
fun highlightHtml(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    var i = 0
    val n = text.length
    var inTag = false
    var tagName = ""
    while (i < n) {
        val c = text[i]
        when {
            c == '<' && i + 3 < n && text[i + 1] == '!' &&
                text[i + 2] == '-' && text[i + 3] == '-' -> {
                i = scanXmlComment(text, i, out)
            }
            c == '<' && i + 1 < n && text[i + 1] == '!' -> {
                i = scanXmlMarkup(text, i, out)
            }
            c == '<' && i + 1 < n && text[i + 1] == '?' -> {
                i = scanXmlMarkup(text, i, out)
            }
            c == '<' && i + 1 < n && text[i + 1] == '/' &&
                i + 2 < n && isXmlNameStart(text[i + 2]) -> {
                var j = i + 2
                while (j < n && isXmlNameChar(text[j])) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                i = j
            }
            c == '<' && i + 1 < n && isXmlNameStart(text[i + 1]) -> {
                var j = i + 1
                while (j < n && isXmlNameChar(text[j])) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                tagName = text.substring(i + 1, j)
                inTag = true
                i = j
            }
            inTag && c == '>' -> {
                inTag = false
                i++
                if (tagName.equals("script", ignoreCase = true)) {
                    i = scanHtmlRawText(text, i, "script")
                } else if (tagName.equals("style", ignoreCase = true)) {
                    i = scanHtmlRawText(text, i, "style")
                }
                tagName = ""
            }
            inTag && c == '/' && i + 1 < n && text[i + 1] == '>' -> {
                inTag = false
                i += 2
                if (tagName.equals("script", ignoreCase = true)) {
                    i = scanHtmlRawText(text, i, "script")
                } else if (tagName.equals("style", ignoreCase = true)) {
                    i = scanHtmlRawText(text, i, "style")
                }
                tagName = ""
            }
            inTag && (c == '"' || c == '\'') -> {
                i = scanXmlString(text, i, out)
            }
            inTag && c == '=' -> {
                var j = i + 1
                while (j < n && (text[j] == ' ' || text[j] == '\t' ||
                    text[j] == '\n' || text[j] == '\r')
                ) j++
                if (j < n && (text[j] == '"' || text[j] == '\'')) {
                    i = scanXmlString(text, j, out)
                } else if (j < n && text[j] != '>' && !text[j].isWhitespace()) {
                    i = scanHtmlUnquotedValue(text, j, out)
                } else {
                    i = j
                }
            }
            inTag && isXmlNameStart(c) -> {
                var j = i
                while (j < n && isXmlNameChar(text[j])) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                i = j
            }
            else -> i++
        }
    }
    return out
}

/** First character of a CSS name: a letter, '_' or '-'. */
private fun isCssNameStart(c: Char): Boolean =
    c.isLetter() || c == '_' || c == '-'

/** Later characters of a CSS name: name-start plus digits. */
private fun isCssNameChar(c: Char): Boolean =
    isCssNameStart(c) || c.isDigit()

/**
 * Scan one CSS string starting at the quote at [quoteAt]: a
 * double or single quote runs to the matching quote on the same
 * line. CSS has backslash escapes, so a backslash saves the
 * next character — including a newline, which is how a CSS
 * string continues onto the next line. Returns the offset just
 * past the string — or the negated offset when the string never
 * closes (it ran to the end of the line or the file); the
 * caller treats a negative return as an abandoned declaration
 * and starts the next line fresh. A string is never an error:
 * unclosed runs to the end of the line.
 */
private fun scanCssString(
    text: String,
    quoteAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    val quote = text[quoteAt]
    var j = quoteAt + 1
    while (j < n && text[j] != '\n') {
        if (text[j] == '\\') {
            j += 2
            continue
        }
        if (text[j] == quote) {
            j++
            out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
    return -j
}

/**
 * Scan the inside of a url(...) starting at the '(' at [parenAt]:
 * a quoted part is one string span, an unquoted part runs to the
 * ')' as one string span — so the :// inside url(http://x/y.png)
 * never ends it early. Spaces around the unquoted part are not
 * part of the span. Returns the offset of the ')' (or the end of
 * the line / file when it never comes); the ')' itself stays the
 * default color. Like [scanCssString], the return is negated
 * when the url never closes — a quoted part whose string never
 * closes, or an unquoted part that runs to the end of the line
 * or the file — so the caller can abandon the declaration.
 */
private fun scanCssUrl(
    text: String,
    parenAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var j = parenAt + 1
    while (j < n && (text[j] == ' ' || text[j] == '\t')) j++
    if (j < n && (text[j] == '"' || text[j] == '\'')) {
        return scanCssString(text, j, out)
    }
    var k = j
    while (k < n && text[k] != ')' && text[k] != '\n') k++
    var end = k
    while (end > j && (text[end - 1] == ' ' || text[end - 1] == '\t')) end--
    if (end > j) {
        out.add(PythonSpan(j, end, PythonSpanKind.String))
    }
    return if (k < n && text[k] == ')') k else -k
}

/**
 * If the word ending at [wordEnd] is url and the next character
 * is '(', scan the url(...) contents as a string span and return
 * the offset just past them; otherwise return [wordEnd]
 * unchanged, so the caller handles the word itself. A negative
 * return from [scanCssUrl] (an unclosed url) is passed through
 * unchanged, so the caller can abandon the declaration.
 */
private fun tryScanCssUrl(
    text: String,
    wordStart: Int,
    wordEnd: Int,
    out: MutableList<PythonSpan>
): Int {
    if (wordEnd - wordStart != 3) return wordEnd
    if (!text.regionMatches(wordStart, "url", 0, 3, ignoreCase = true)) return wordEnd
    if (wordEnd >= text.length || text[wordEnd] != '(') return wordEnd
    return scanCssUrl(text, wordEnd, out)
}

/**
 * Whether the ':' at [colonAt] is a property colon: after it
 * comes a value, not a pseudo-class name followed by '{'.
 * A name word after the colon whose next non-blank character
 * is '{' means a nested selector like a:hover { — not a
 * property. Anything else (a digit, a '#', a value word
 * followed by ';' or '}', no word at all) is a property.
 */
private fun isPropertyColon(text: String, colonAt: Int): Boolean {
    val n = text.length
    var k = colonAt + 1
    while (k < n && text[k].isWhitespace()) k++
    if (k >= n || !isCssNameStart(text[k])) return true
    while (k < n && isCssNameChar(text[k])) k++
    while (k < n && text[k].isWhitespace()) k++
    return k >= n || text[k] != '{'
}

/**
 * Highlight CSS source in one linear pass: comments, strings,
 * @-rules, selectors and property names as keywords, url(...)
 * contents as strings, and !important as a keyword. A brace
 * stack tracks whether the scanner is in a selector or in a
 * declaration block: '{' pushes a declaration context, '}'
 * pops back. In a declaration, an identifier followed by ':'
 * is a property name and what follows is a value — plain
 * except for strings, url(...) and !important — until ';' or
 * '}'. An identifier not followed by ':' is a nested selector
 * (CSS nesting, @media blocks, @keyframes from / to), and a
 * ':' followed by a name and then '{' is a pseudo-class on a
 * nested selector, not a property colon. The words in an
 * @-rule prelude stay the default color until '{' or ';'.
 * A string or url(...) that never closes runs to the end of
 * the line and abandons the declaration: the next line starts
 * fresh as a selector or a property, never as a leftover value.
 * Numbers, color words like #fff and red, and value function
 * names like calc stay the default color — the colors are
 * provisional, copied from the Python set, until a screenshot
 * of MT opening a .css file says otherwise.
 */
fun highlightCss(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    var i = 0
    val n = text.length
    val blockStack = ArrayList<Boolean>()
    var inAtPrelude = false
    var inValue = false
    while (i < n) {
        val c = text[i]
        val inDecl = blockStack.lastOrNull() ?: false
        when {
            c == '/' && i + 1 < n && text[i + 1] == '*' -> {
                i = scanJavaBlockComment(text, i, out)
            }
            c == '"' || c == '\'' -> {
                val next = scanCssString(text, i, out)
                if (next < 0) {
                    // An unclosed string runs to the end of the
                    // line: the declaration is abandoned, so the
                    // next line starts fresh — value mode and the
                    // @-rule prelude both end here.
                    i = -next
                    inValue = false
                    inAtPrelude = false
                } else {
                    i = next
                }
            }
            c == '{' -> {
                blockStack.add(true)
                inAtPrelude = false
                inValue = false
                i++
            }
            c == '}' -> {
                if (blockStack.isNotEmpty()) {
                    blockStack.removeAt(blockStack.lastIndex)
                }
                inAtPrelude = false
                inValue = false
                i++
            }
            c == ';' -> {
                inAtPrelude = false
                inValue = false
                i++
            }
            inValue -> {
                when {
                    c == '!' && i + 9 < n &&
                        text.regionMatches(i + 1, "important", 0, 9, ignoreCase = true) &&
                        (i + 10 >= n || !isCssNameChar(text[i + 10])) -> {
                        out.add(PythonSpan(i, i + 10, PythonSpanKind.Keyword))
                        i += 10
                    }
                    c.isLetter() || c == '_' || c == '-' -> {
                        var j = i
                        while (j < n && isCssNameChar(text[j])) j++
                        val scanned = tryScanCssUrl(text, i, j, out)
                        if (scanned < 0) {
                            i = -scanned
                            inValue = false
                            inAtPrelude = false
                        } else {
                            i = scanned
                        }
                    }
                    else -> i++
                }
            }
            c == '@' && i + 1 < n && isCssNameStart(text[i + 1]) -> {
                var j = i + 1
                while (j < n && isCssNameChar(text[j])) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                inAtPrelude = true
                i = j
            }
            c == '.' && i + 1 < n && isCssNameStart(text[i + 1]) && !inAtPrelude -> {
                var j = i + 1
                while (j < n && isCssNameChar(text[j])) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                i = j
            }
            c == '#' && i + 1 < n && isCssNameStart(text[i + 1]) && !inAtPrelude -> {
                var j = i + 1
                while (j < n && isCssNameChar(text[j])) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                i = j
            }
            c == ':' && !inAtPrelude -> {
                var j = i
                if (j + 1 < n && text[j + 1] == ':') j++
                j++
                if (j < n && isCssNameStart(text[j])) {
                    while (j < n && isCssNameChar(text[j])) j++
                    out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                    i = j
                } else {
                    i++
                }
            }
            c.isLetter() || c == '_' || c == '-' -> {
                var j = i
                while (j < n && isCssNameChar(text[j])) j++
                val scanned = tryScanCssUrl(text, i, j, out)
                if (scanned < 0) {
                    i = -scanned
                    inValue = false
                    inAtPrelude = false
                } else if (scanned != j) {
                    i = scanned
                } else if (inAtPrelude) {
                    i = j
                } else if (inDecl) {
                    var k = j
                    while (k < n && text[k].isWhitespace()) k++
                    if (k < n && text[k] == ':' && isPropertyColon(text, k)) {
                        out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                        i = k + 1
                        inValue = true
                    } else {
                        out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                        i = j
                    }
                } else {
                    out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                    i = j
                }
            }
            else -> i++
        }
    }
    return out
}

/** YAML's only literal keywords: the three scalars, any case. */
private fun isYamlLiteral(word: String): Boolean =
    word.equals("true", ignoreCase = true) ||
        word.equals("false", ignoreCase = true) ||
        word.equals("null", ignoreCase = true)

/**
 * Scan one YAML quoted string starting at the quote at [quoteAt]
 * (inside the line ending at [lineEnd]). A double-quoted string
 * takes backslash escapes; a single-quoted string takes '' as
 * an escaped quote. Returns the offset just past the string, or
 * the end of the line when it never closes — a YAML quoted
 * string may span lines, but this version only dyes to the end
 * of the line (a known small flaw). Adds no span itself: the
 * caller dyes it String, or Keyword when a ':' follows and it
 * turns out to be a quoted key.
 */
private fun scanYamlQuoted(text: String, quoteAt: Int, lineEnd: Int): Int {
    val quote = text[quoteAt]
    var j = quoteAt + 1
    while (j < lineEnd) {
        if (quote == '"' && text[j] == '\\') {
            j += 2
            continue
        }
        if (quote == '\'' && text[j] == '\'' &&
            j + 1 < lineEnd && text[j + 1] == '\''
        ) {
            j += 2
            continue
        }
        if (text[j] == quote) return j + 1
        j++
    }
    return lineEnd
}

/**
 * The offset of the '#' starting a comment at or after [from]
 * (before [lineEnd]), or -1 when there is none: a '#' only
 * starts a comment after a blank or a newline — a '#' glued
 * to a word (a#b) is part of the scalar.
 */
private fun yamlCommentAt(text: String, from: Int, lineEnd: Int): Int {
    var j = from
    while (j < lineEnd) {
        if (text[j] == '#') {
            if (j == 0) return j
            val prev = text[j - 1]
            if (prev == ' ' || prev == '\t' || prev == '\n') return j
        }
        j++
    }
    return -1
}

/**
 * Dye a bare scalar (a line, or the rest of a line, with no
 * mapping key): it is a keyword only when the whole scalar,
 * blanks trimmed, is true / false / null — 'true false' is one
 * plain scalar, not a literal. A trailing comment is dyed too.
 */
private fun scanYamlBareScalar(
    text: String,
    from: Int,
    lineEnd: Int,
    out: MutableList<PythonSpan>
) {
    val comment = yamlCommentAt(text, from, lineEnd)
    val end = if (comment >= 0) comment else lineEnd
    var start = from
    while (start < end && (text[start] == ' ' || text[start] == '\t')) start++
    var stop = end
    while (stop > start && (text[stop - 1] == ' ' || text[stop - 1] == '\t')) stop--
    if (stop > start && isYamlLiteral(text.substring(start, stop))) {
        out.add(PythonSpan(start, stop, PythonSpanKind.Keyword))
    }
    if (comment >= 0) {
        out.add(PythonSpan(comment, lineEnd, PythonSpanKind.Comment))
    }
}

/**
 * Scan flow content starting at [from] (a '{' or '[' or the
 * first token of a continued flow line) until the end of the
 * line, tracking the flow depth across lines: '{' / '[' push,
 * '}' / ']' pop. Inside, a word followed by ':' and then a
 * blank, a comma, a closer or the end of the line is a key
 * ('{a:1}' reads as one scalar, not a key — checked against a
 * real YAML parser), quoted strings are strings, true / false /
 * null are keywords. Returns the depth at the end of the line
 * (0 when the collection closed on this line).
 */
private fun scanYamlFlow(
    text: String,
    from: Int,
    lineEnd: Int,
    depth: Int,
    out: MutableList<PythonSpan>
): Int {
    var d = depth
    var i = from
    while (i < lineEnd) {
        val c = text[i]
        when {
            c == ' ' || c == '\t' || c == ',' -> i++
            c == '#' -> {
                if (i == 0 || text[i - 1] == ' ' ||
                    text[i - 1] == '\t' || text[i - 1] == '\n'
                ) {
                    out.add(PythonSpan(i, lineEnd, PythonSpanKind.Comment))
                    return d
                }
                i++
            }
            c == '{' || c == '[' -> {
                d++
                i++
            }
            c == '}' || c == ']' -> {
                if (d > 0) d--
                i++
            }
            c == ':' -> i++
            c == '"' || c == '\'' -> {
                val end = scanYamlQuoted(text, i, lineEnd)
                var k = end
                while (k < lineEnd && (text[k] == ' ' || text[k] == '\t')) k++
                if (k < lineEnd && text[k] == ':') {
                    out.add(PythonSpan(i, end, PythonSpanKind.Keyword))
                } else {
                    out.add(PythonSpan(i, end, PythonSpanKind.String))
                }
                i = end
            }
            else -> {
                var j = i
                while (j < lineEnd && !text[j].isWhitespace() &&
                    text[j] != ',' && text[j] != '}' && text[j] != ']' &&
                    text[j] != ':' && text[j] != '#'
                ) j++
                if (j == i) {
                    i++
                } else {
                    // A ':' right after the word makes it a
                    // key, but only when the ':' is followed by
                    // a blank, a comma, a closer or the end of
                    // the line — '{a:1}' is one scalar.
                    if (j < lineEnd && text[j] == ':' &&
                        (j + 1 >= lineEnd || text[j + 1] == ' ' ||
                            text[j + 1] == '\t' || text[j + 1] == ',' ||
                            text[j + 1] == '}' || text[j + 1] == ']')
                    ) {
                        out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                    } else if (isYamlLiteral(text.substring(i, j))) {
                        out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                    }
                    i = j
                }
            }
        }
    }
    return d
}

/**
 * Parse the value after a mapping key colon, starting at [from]
 * (just past the ':'), or after a '---' marker, or after a '-'
 * dash with no key. Returns the flow depth and the block scalar
 * indent (-1 when this value is not a block scalar): a '|'
 * or '>' header (with optional + / - / digit) opens a block
 * scalar whose content lines the caller skips.
 */
private fun scanYamlValue(
    text: String,
    from: Int,
    lineEnd: Int,
    indent: Int,
    depth: Int,
    out: MutableList<PythonSpan>
): Pair<Int, Int> {
    var i = from
    while (i < lineEnd && (text[i] == ' ' || text[i] == '\t')) i++
    if (i >= lineEnd) return Pair(depth, -1)
    if (text[i] == '#') {
        out.add(PythonSpan(i, lineEnd, PythonSpanKind.Comment))
        return Pair(depth, -1)
    }
    // Block scalar: | or > with optional + / - / digit, then a
    // blank, a comment or the end of the line.
    if (text[i] == '|' || text[i] == '>') {
        var k = i + 1
        var seen = 0
        while (k < lineEnd && seen < 2 &&
            (text[k] == '+' || text[k] == '-' || text[k].isDigit())
        ) {
            k++
            seen++
        }
        if (k >= lineEnd || text[k] == ' ' || text[k] == '\t') {
            val comment = yamlCommentAt(text, k, lineEnd)
            if (comment >= 0) {
                out.add(PythonSpan(comment, lineEnd, PythonSpanKind.Comment))
            }
            return Pair(depth, indent)
        }
        // Not a block scalar header after all (e.g. "|x"):
        // fall through and read it as a plain value.
    }
    // Quoted string value.
    if (text[i] == '"' || text[i] == '\'') {
        val end = scanYamlQuoted(text, i, lineEnd)
        out.add(PythonSpan(i, end, PythonSpanKind.String))
        val comment = yamlCommentAt(text, end, lineEnd)
        if (comment >= 0) {
            out.add(PythonSpan(comment, lineEnd, PythonSpanKind.Comment))
        }
        return Pair(depth, -1)
    }
    // Flow collection value.
    if (text[i] == '{' || text[i] == '[') {
        return Pair(scanYamlFlow(text, i, lineEnd, depth, out), -1)
    }
    // Anchor / alias / tag: skip the token, then the real
    // value follows.
    if (text[i] == '&' || text[i] == '*' || text[i] == '!') {
        var k = i + 1
        while (k < lineEnd && !text[k].isWhitespace() && text[k] != '#') k++
        return scanYamlValue(text, k, lineEnd, indent, depth, out)
    }
    // Plain scalar value: one word. It is a literal only when
    // nothing but blanks or a comment follows it — 'true false'
    // is one plain scalar, not a literal.
    var j = i
    while (j < lineEnd && !text[j].isWhitespace() && text[j] != '#') j++
    var k = j
    while (k < lineEnd && (text[k] == ' ' || text[k] == '\t')) k++
    if ((k >= lineEnd || text[k] == '#') &&
        isYamlLiteral(text.substring(i, j))
    ) {
        out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
    }
    val comment = yamlCommentAt(text, j, lineEnd)
    if (comment >= 0) {
        out.add(PythonSpan(comment, lineEnd, PythonSpanKind.Comment))
    }
    return Pair(depth, -1)
}

/**
 * Scan one line of YAML starting at the line's content
 * (after its indent). Returns the flow depth and the block
 * scalar indent (-1 when no block scalar starts on this line).
 */
private fun scanYamlLine(
    text: String,
    lineStart: Int,
    lineEnd: Int,
    indent: Int,
    depth: Int,
    out: MutableList<PythonSpan>
): Pair<Int, Int> {
    var i = lineStart + indent
    // A document marker stays plain; what follows it is a
    // value, never a block mapping — '--- key: value' is not
    // even valid YAML.
    if (text.startsWith("---", i) &&
        (i + 3 >= lineEnd || text[i + 3] == ' ' || text[i + 3] == '\t')
    ) {
        return scanYamlValue(text, i + 3, lineEnd, indent, depth, out)
    }
    if (text.startsWith("...", i) &&
        (i + 3 >= lineEnd || text[i + 3] == ' ' || text[i + 3] == '\t')
    ) {
        return scanYamlValue(text, i + 3, lineEnd, indent, depth, out)
    }
    if (i >= lineEnd) return Pair(depth, -1)
    // A '#' here is a whole-line comment.
    if (text[i] == '#') {
        out.add(PythonSpan(i, lineEnd, PythonSpanKind.Comment))
        return Pair(depth, -1)
    }
    // A sequence dash: '- ' then the entry starts over.
    if (text[i] == '-' &&
        (i + 1 >= lineEnd || text[i + 1] == ' ' || text[i + 1] == '\t')
    ) {
        i++
        while (i < lineEnd && (text[i] == ' ' || text[i] == '\t')) i++
        if (i >= lineEnd) return Pair(depth, -1)
        if (text[i] == '#') {
            out.add(PythonSpan(i, lineEnd, PythonSpanKind.Comment))
            return Pair(depth, -1)
        }
    }
    // Still inside a flow collection from an earlier line.
    if (depth > 0) {
        return Pair(scanYamlFlow(text, i, lineEnd, depth, out), -1)
    }
    // A flow collection or a block scalar right at the entry.
    if (text[i] == '{' || text[i] == '[') {
        return Pair(scanYamlFlow(text, i, lineEnd, depth, out), -1)
    }
    if (text[i] == '|' || text[i] == '>') {
        return scanYamlValue(text, i, lineEnd, indent, depth, out)
    }
    // A quoted key or a quoted value at the entry start.
    if (text[i] == '"' || text[i] == '\'') {
        val end = scanYamlQuoted(text, i, lineEnd)
        var k = end
        while (k < lineEnd && (text[k] == ' ' || text[k] == '\t')) k++
        if (k < lineEnd && text[k] == ':' &&
            (k + 1 >= lineEnd || text[k + 1] == ' ' || text[k + 1] == '\t')
        ) {
            out.add(PythonSpan(i, end, PythonSpanKind.Keyword))
            return scanYamlValue(text, k + 1, lineEnd, indent, depth, out)
        }
        out.add(PythonSpan(i, end, PythonSpanKind.String))
        val comment = yamlCommentAt(text, end, lineEnd)
        if (comment >= 0) {
            out.add(PythonSpan(comment, lineEnd, PythonSpanKind.Comment))
        }
        return Pair(depth, -1)
    }
    // A plain scalar: scan to the key colon, a comment, or the
    // end of the line.
    var j = i
    var keyEnd = -1
    while (j < lineEnd) {
        val c = text[j]
        if (c == ':' &&
            (j + 1 >= lineEnd || text[j + 1] == ' ' || text[j + 1] == '\t')
        ) {
            keyEnd = j
            break
        }
        if (c == '#' && j > i &&
            (text[j - 1] == ' ' || text[j - 1] == '\t')
        ) break
        j++
    }
    if (keyEnd >= 0) {
        var end = keyEnd
        while (end > i && (text[end - 1] == ' ' || text[end - 1] == '\t')) end--
        if (end > i) {
            out.add(PythonSpan(i, end, PythonSpanKind.Keyword))
        }
        return scanYamlValue(text, keyEnd + 1, lineEnd, indent, depth, out)
    }
    // No key: a bare scalar on its own line.
    scanYamlBareScalar(text, i, lineEnd, out)
    return Pair(depth, -1)
}

/**
 * Highlight YAML source line by line: mapping keys as keywords,
 * quoted strings in values as strings, '#' comments as comments,
 * true / false / null as keywords. A block scalar (| or >)
 * opens literal lines that get no spans at all until a line
 * dedents; a flow collection ({ } / [ ]) tracks its depth
 * across lines. Numbers, plain scalar values, anchors /
 * aliases / tags, '---' / '...' markers and yes / no / on /
 * off / '~' stay the default color — the colors are
 * provisional, copied from the Python set, until a screenshot
 * of MT opening a .yaml file says otherwise.
 */
fun highlightYaml(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    val n = text.length
    var blockIndent = -1
    var flowDepth = 0
    var i = 0
    while (i < n) {
        val nl = text.indexOf('\n', i)
        val next = if (nl < 0) n else nl + 1
        // The content of the line, without a trailing '\r'.
        var lineEnd = if (nl < 0) n else nl
        if (lineEnd > i && text[lineEnd - 1] == '\r') lineEnd--
        var indent = 0
        while (i + indent < lineEnd &&
            (text[i + indent] == ' ' || text[i + indent] == '\t')
        ) indent++
        val blank = i + indent >= lineEnd
        if (blockIndent >= 0) {
            if (blank || indent > blockIndent) {
                // Block scalar content: literal text, no spans.
                i = next
                continue
            }
            blockIndent = -1
        }
        if (!blank) {
            val scanned = scanYamlLine(text, i, lineEnd, indent, flowDepth, out)
            flowDepth = scanned.first
            blockIndent = scanned.second
        }
        i = next
    }
    return out
}

/**
 * Shell keywords: the reserved words MT dyes the same teal as
 * commands. "in" is deliberately NOT in this set: it is only a
 * keyword after "for <word>" or "case <word>", and the two header
 * branches in [highlightShell] dye it there — a plain set lookup
 * here would dye the "in" of "grep in file" too.
 */
private val SHELL_KEYWORDS = setOf(
    "if", "then", "else", "elif", "fi", "for", "while", "until",
    "do", "done", "case", "esac", "function", "select",
    "time", "coproc"
)

/** A character that can sit inside a shell word. */
private fun isShellWordChar(c: Char): Boolean =
    c.isLetterOrDigit() || c == '_' || c == '-' || c == '.' ||
        c == '/' || c == '=' || c == '+' || c == ',' || c == ':' ||
        c == '%' || c == '@' || c == '~' || c == '^' || c == '#' ||
        c == '{' || c == '}' || c == '[' || c == ']' || c == '*' ||
        c == '?' || c == '!'

/**
 * Whether [word] is a shell assignment at the start of a command:
 * a name, optionally with an array subscript, then '=' or '+='.
 * "FOO=bar", "FOO+=bar" and "arr[0]=x" count; "a==b" counts too
 * (it assigns "=b" to "a"); "==", "=x" and "1=x" do not.
 */
private fun isShellAssignment(word: String): Boolean {
    if (word.isEmpty()) return false
    val first = word[0]
    if (!first.isLetter() && first != '_') return false
    var i = 1
    while (i < word.length && (word[i].isLetterOrDigit() || word[i] == '_')) i++
    if (i < word.length && word[i] == '[') {
        val close = word.indexOf(']', i + 1)
        if (close < 0) return false
        i = close + 1
    }
    if (i < word.length && word[i] == '+') i++
    return i < word.length && word[i] == '='
}

/**
 * Scan one shell quoted string starting at the quote at [quoteAt].
 * Returns the offset just past the string. A string is never an
 * error: unclosed runs to the end of the file — shell quotes can
 * span lines, so a newline never ends one. Double quotes take
 * backslash escapes; single quotes take none. A '$' inside stays
 * inside the one span.
 */
private fun scanShellQuoted(
    text: String,
    quoteAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    val quote = text[quoteAt]
    var j = quoteAt + 1
    while (j < n) {
        if (quote == '"' && text[j] == '\\') {
            j += 2
            continue
        }
        if (text[j] == quote) {
            j++
            out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    out.add(PythonSpan(quoteAt, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one backquoted command starting at the backquote at
 * [backquoteAt]. Returns the offset just past it. A backslash
 * escapes the next character; unclosed runs to the end of the
 * file. The whole thing is one string span.
 */
private fun scanShellBackquote(
    text: String,
    backquoteAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var j = backquoteAt + 1
    while (j < n) {
        if (text[j] == '\\') {
            j += 2
            continue
        }
        if (text[j] == '`') {
            j++
            out.add(PythonSpan(backquoteAt, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    out.add(PythonSpan(backquoteAt, n, PythonSpanKind.String))
    return n
}

/**
 * Skip one quoted run starting at the quote at [quoteAt]: used
 * inside balanced scans, where a quote character must not count
 * as a bracket. Returns the offset just past the closing quote,
 * or the end of the file when it never closes.
 */
private fun skipShellQuoted(text: String, quoteAt: Int): Int {
    val n = text.length
    val quote = text[quoteAt]
    var j = quoteAt + 1
    while (j < n) {
        if (quote != '\'' && text[j] == '\\') {
            j += 2
            continue
        }
        if (text[j] == quote) return j + 1
        j++
    }
    return n
}

/**
 * Scan one balanced bracketed span starting at the opening bracket
 * at [openAt] ([open] / [close] are the bracket pair). Returns the
 * offset just past the closing bracket, or the end of the file
 * when it never closes. Quotes inside are skipped whole, so a
 * bracket inside a string does not count; a backslash outside
 * quotes escapes the next character. The whole span — brackets
 * included — is one string span, starting at [spanStart].
 */
private fun scanShellBalanced(
    text: String,
    openAt: Int,
    spanStart: Int,
    open: Char,
    close: Char,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var depth = 0
    var j = openAt
    while (j < n) {
        val c = text[j]
        when {
            c == '"' || c == '\'' || c == '`' -> j = skipShellQuoted(text, j)
            c == '\\' -> j += 2
            c == open -> {
                depth++
                j++
            }
            c == close -> {
                depth--
                j++
                if (depth == 0) {
                    out.add(PythonSpan(spanStart, j, PythonSpanKind.String))
                    return j
                }
            }
            else -> j++
        }
    }
    out.add(PythonSpan(spanStart, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one shell variable or expansion starting at the '$' at
 * [dollarAt]. Returns the offset just past it, or [dollarAt] + 1
 * when the '$' is on its own. "$VAR", "${...}", "$(...)" (with
 * nested brackets), "$((...))", "$[...]", "$1", "$@", "$#", "$?",
 * "$$", "$!", "$*", "$-", "$0" are all one string span, brackets
 * included; a lone '$' is not a span at all.
 */
private fun scanShellVariable(
    text: String,
    dollarAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    if (dollarAt + 1 >= n) return dollarAt + 1
    val c = text[dollarAt + 1]
    when {
        c == '{' -> return scanShellBalanced(
            text, dollarAt + 1, dollarAt, '{', '}', out
        )
        c == '(' -> return scanShellBalanced(
            text, dollarAt + 1, dollarAt, '(', ')', out
        )
        c == '[' -> return scanShellBalanced(
            text, dollarAt + 1, dollarAt, '[', ']', out
        )
        c.isLetter() || c == '_' -> {
            var j = dollarAt + 1
            while (j < n && (text[j].isLetterOrDigit() || text[j] == '_')) j++
            out.add(PythonSpan(dollarAt, j, PythonSpanKind.String))
            return j
        }
        c == '$' || c == '?' || c == '#' || c == '@' || c == '*' ||
            c == '!' || c == '-' || c.isDigit() -> {
            out.add(PythonSpan(dollarAt, dollarAt + 2, PythonSpanKind.String))
            return dollarAt + 2
        }
        else -> return dollarAt + 1
    }
}

/**
 * Highlight shell source in one linear pass: the command word in
 * command position and the reserved words come out teal, strings
 * and variable expansions come out green, '#' comments come out
 * gray. Command position is the start of a line or right after
 * ';', '&', '|', '&&', '||', '(', ')', ';;', 'then', 'do', 'else'
 * or 'elif'. A word holding '=' with a name in front of it is an
 * assignment, not a command, and stays plain — and the word after
 * it is still the command. "in" is a keyword only while a 'for'
 * header or a 'case' header is open, so "grep in file" stays
 * plain. 'for' / 'select' headers keep their list words plain
 * until 'do', ';' or a newline; 'case' headers keep the subject
 * plain until 'in', then the pattern words stay plain until ')'
 * or ';;'. A word followed by '(' on the same line is a function
 * definition, not a call, and stays plain. Heredoc bodies
 * (after '<<' / '<<-') are literal text with no spans until the
 * line that is exactly the delimiter. Numbers, operators,
 * redirections and anything else stay the default color — this
 * version does not dye them (there is no screenshot of MT
 * opening a .sh file to copy the colors from, and guessing is
 * not allowed).
 */
fun highlightShell(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    val n = text.length
    var i = 0
    var expectCommand = true
    var inForHeader = false
    var inCaseHeader = false
    var inCaseBody = false
    var inTest = false
    var afterFunction = false
    val heredocQueue = ArrayList<Pair<String, Boolean>>()
    var heredocDelim: String? = null
    var heredocStripTabs = false
    while (i < n) {
        if (heredocDelim != null) {
            // One heredoc body line: literal text, no spans.
            val nl = text.indexOf('\n', i)
            val lineEnd = if (nl < 0) n else nl
            var contentEnd = lineEnd
            if (contentEnd > i && text[contentEnd - 1] == '\r') contentEnd--
            val raw = text.substring(i, contentEnd)
            val check = if (heredocStripTabs) raw.trimStart('\t') else raw
            if (check == heredocDelim) {
                heredocDelim = null
                i = lineEnd
            } else {
                i = if (nl < 0) n else nl + 1
            }
            continue
        }
        val c = text[i]
        when {
            c == '\n' -> {
                if (heredocQueue.isNotEmpty()) {
                    val next = heredocQueue.removeAt(0)
                    heredocDelim = next.first
                    heredocStripTabs = next.second
                }
                // A newline ends a command — except inside a case
                // header or a [[ ]] test, where the next word is
                // still a pattern or a test word, and inside a
                // case body that has not reached a command yet.
                if (!inCaseHeader && !inTest &&
                    !(inCaseBody && !expectCommand)
                ) {
                    expectCommand = true
                }
                inForHeader = false
                afterFunction = false
                i++
            }
            c == ' ' || c == '\t' || c == '\r' -> i++
            c == '\\' && i + 1 < n && text[i + 1] == '\n' -> {
                // Line continuation: the next line is the same
                // logical line, so command position does not reset.
                i += 2
            }
            c == '#' && (i == 0 || text[i - 1] == ' ' ||
                text[i - 1] == '\t' || text[i - 1] == '\n' ||
                text[i - 1] == '\r' || text[i - 1] == ';' ||
                text[i - 1] == '|' || text[i - 1] == '&' ||
                text[i - 1] == '(' || text[i - 1] == '<' ||
                text[i - 1] == '>') -> {
                var j = i
                while (j < n && text[j] != '\n') j++
                out.add(PythonSpan(i, j, PythonSpanKind.Comment))
                i = j
            }
            c == '"' || c == '\'' -> {
                i = scanShellQuoted(text, i, out)
                // A quoted word is a word: after it comes an
                // argument, never a new command.
                expectCommand = false
            }
            c == '`' -> {
                i = scanShellBackquote(text, i, out)
                expectCommand = false
            }
            c == '$' -> {
                i = scanShellVariable(text, i, out)
                // An expansion is a word too: "$cmd args" runs
                // $cmd, "args" is its argument. A lone '$' is a
                // literal word on its own, same rule.
                expectCommand = false
            }
            c == '(' && i + 1 < n && text[i + 1] == '(' -> {
                // Arithmetic ((...)): one string span, brackets in.
                // A spaced "( (" is two subshell opens instead.
                i = scanShellBalanced(text, i, i, '(', ')', out)
                expectCommand = false
            }
            c == '(' -> {
                if (inCaseBody) {
                    // '(' before a case pattern: not a command start.
                    i++
                } else {
                    expectCommand = true
                    i++
                }
            }
            c == ')' -> {
                expectCommand = true
                i++
            }
            c == ';' -> {
                expectCommand = true
                inForHeader = false
                i++
            }
            c == '|' -> {
                expectCommand = true
                i++
            }
            c == '&' -> {
                expectCommand = true
                i++
            }
            c == '<' || c == '>' -> {
                if (c == '>' && i + 1 < n && text[i + 1] == '&') {
                    // >&fd: one redirect, not a background '&'.
                    expectCommand = false
                    i += 2
                } else if (c == '<' && i + 1 < n && text[i + 1] == '&') {
                    // <&fd: one redirect, not a background '&'.
                    expectCommand = false
                    i += 2
                } else if (c == '<' && i + 1 < n && text[i + 1] == '<' &&
                    i + 2 < n && text[i + 2] == '<'
                ) {
                    // <<< herestring: not a heredoc.
                    expectCommand = false
                    i += 3
                } else if (c == '<' && i + 1 < n && text[i + 1] == '<') {
                    // Heredoc: read the delimiter word after '<<'
                    // or '<<-', queue the body for the next line.
                    var stripTabs = false
                    var j = i + 2
                    if (j < n && text[j] == '-') {
                        stripTabs = true
                        j++
                    }
                    while (j < n && (text[j] == ' ' || text[j] == '\t')) j++
                    val delim: String
                    if (j < n && (text[j] == '"' || text[j] == '\'')) {
                        val quote = text[j]
                        var k = j + 1
                        while (k < n && text[k] != quote) k++
                        delim = text.substring(j + 1, k)
                        j = if (k < n) k + 1 else k
                    } else {
                        val start = j
                        while (j < n && (text[j].isLetterOrDigit() ||
                            text[j] == '_' || text[j] == '-' ||
                            text[j] == '.')
                        ) j++
                        delim = text.substring(start, j)
                    }
                    if (delim.isNotEmpty()) {
                        heredocQueue.add(Pair(delim, stripTabs))
                    }
                    expectCommand = false
                    i = j
                } else {
                    expectCommand = false
                    i++
                }
            }
            isShellWordChar(c) || c.isDigit() -> {
                var j = i
                while (j < n) {
                    if (text[j] == '\\' && j + 1 < n) {
                        j += 2
                        continue
                    }
                    if (!isShellWordChar(text[j]) && !text[j].isDigit()) break
                    j++
                }
                val word = text.substring(i, j)
                when {
                    word == "in" && inForHeader -> {
                        out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                    }
                    word == "in" && inCaseHeader -> {
                        out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                        inCaseHeader = false
                        inCaseBody = true
                        expectCommand = false
                    }
                    word in SHELL_KEYWORDS &&
                        (expectCommand || (word == "esac" && inCaseBody)) -> {
                        out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                        when (word) {
                            "for", "select" -> {
                                inForHeader = true
                                expectCommand = false
                            }
                            "case" -> {
                                inCaseHeader = true
                                expectCommand = false
                            }
                            "function" -> {
                                afterFunction = true
                                expectCommand = false
                            }
                            "do" -> {
                                inForHeader = false
                                expectCommand = true
                            }
                            "esac" -> {
                                inCaseBody = false
                                expectCommand = true
                            }
                            "done" -> {
                                inForHeader = false
                                expectCommand = true
                            }
                            else -> expectCommand = true
                        }
                    }
                    word == "[[" && expectCommand -> {
                        out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                        inTest = true
                        expectCommand = false
                    }
                    word == "]]" && inTest -> {
                        out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                        inTest = false
                        expectCommand = true
                    }
                    word == "[" -> {
                        if (expectCommand) {
                            out.add(
                                PythonSpan(i, j, PythonSpanKind.Keyword)
                            )
                            expectCommand = false
                        }
                    }
                    word == "{" || word == "}" || word == "]" -> {
                        // Reserved word / closer: no state change.
                        // '{' at command position leaves command
                        // position on for the word after it, and
                        // '{' as an argument leaves it off.
                    }
                    word == "!" && expectCommand -> {
                        // '! cmd': the word after '!' is the command.
                        out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                    }
                    afterFunction -> {
                        afterFunction = false
                        // After 'function foo' comes '(' or '{',
                        // both of which leave command position on.
                        expectCommand = true
                    }
                    isShellAssignment(word) -> {
                        // An assignment is not a command, and the
                        // word after it still is.
                    }
                    word.all { it.isDigit() } && j < n &&
                        (text[j] == '>' || text[j] == '<') -> {
                        // A bare fd number before a redirect.
                    }
                    expectCommand -> {
                        // A word followed by '(' on this line is a
                        // function definition, not a call.
                        var k = j
                        while (k < n && (text[k] == ' ' || text[k] == '\t')) k++
                        if (k >= n || text[k] != '(') {
                            out.add(
                                PythonSpan(i, j, PythonSpanKind.Keyword)
                            )
                        }
                        expectCommand = false
                    }
                    else -> {
                        // Plain word: argument, list word, pattern.
                    }
                }
                i = j
            }
            else -> i++
        }
    }
    return out
}

/**
 * The line holding [offset] as [IntRange] (start inclusive, end
 * exclusive of the newline): the cursor line, for the pale-yellow
 * band. The offset is clamped into the text.
 */
fun cursorLineRange(text: String, offset: Int): IntRange {
    val at = offset.coerceIn(0, text.length)
    val start = if (at == 0) 0 else text.lastIndexOf('\n', at - 1) + 1
    val end = text.indexOf('\n', at).let { if (it < 0) text.length else it }
    return IntRange(start, end)
}

/** A character that can sit in a TOML bare key: letters, digits, '_' and '-'. */
private fun isTomlBareKeyChar(c: Char): Boolean =
    c.isLetterOrDigit() || c == '_' || c == '-'

/**
 * Scan one TOML string starting at the quote at [quoteAt].
 * Returns the offset just past the string. Four kinds: basic
 * "..." with backslash escapes, literal '...' with none, and
 * the multiline pair """...""" / '''...''' which may span
 * lines. A single-line string that never closes runs to the
 * end of its line; a multiline string that never closes runs
 * to the end of the file. The whole thing is one string span.
 */
private fun scanTomlString(
    text: String,
    quoteAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    val quote = text[quoteAt]
    val multiline = quoteAt + 2 < n &&
        text[quoteAt + 1] == quote && text[quoteAt + 2] == quote
    if (multiline) {
        var j = quoteAt + 3
        while (j + 2 < n) {
            if (text[j] == quote &&
                text[j + 1] == quote && text[j + 2] == quote
            ) {
                j += 3
                out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
                return j
            }
            if (quote == '"' && text[j] == '\\') {
                j += 2
                continue
            }
            j++
        }
        out.add(PythonSpan(quoteAt, n, PythonSpanKind.String))
        return n
    }
    var j = quoteAt + 1
    while (j < n && text[j] != '\n') {
        if (quote == '"' && text[j] == '\\' &&
            j + 1 < n && text[j + 1] != '\n'
        ) {
            j += 2
            continue
        }
        if (text[j] == quote) {
            j++
            out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
    return j
}

/**
 * Scan one single-line TOML quoted string starting at the quote
 * at [quoteAt], for a quoted key segment. Returns the offset
 * just past the closing quote, or -1 when the string never
 * closes on its line. Adds no span: the caller decides whether
 * the segment is a key. Keys are never multiline strings.
 */
private fun skipTomlString(text: String, quoteAt: Int): Int {
    val n = text.length
    val quote = text[quoteAt]
    var j = quoteAt + 1
    while (j < n && text[j] != '\n') {
        if (quote == '"' && text[j] == '\\' &&
            j + 1 < n && text[j + 1] != '\n'
        ) {
            j += 2
            continue
        }
        if (text[j] == quote) return j + 1
        j++
    }
    return -1
}

/**
 * Try to read a TOML key at [from]: bare segments, quoted
 * segments, or dotted chains of both, with spaces allowed
 * around the dots, then '='. On success adds one Keyword span
 * per segment and returns the offset just past '='. On failure
 * adds nothing and returns -1, so the caller can fall back to
 * reading the position as a value instead.
 */
private fun tryScanTomlKey(
    text: String,
    from: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    val found = ArrayList<PythonSpan>()
    var i = from
    while (true) {
        while (i < n && (text[i] == ' ' || text[i] == '\t')) i++
        if (i >= n) return -1
        val c = text[i]
        if (c == '"' || c == '\'') {
            val end = skipTomlString(text, i)
            if (end < 0) return -1
            found.add(PythonSpan(i, end, PythonSpanKind.Keyword))
            i = end
        } else if (isTomlBareKeyChar(c)) {
            val start = i
            while (i < n && isTomlBareKeyChar(text[i])) i++
            found.add(PythonSpan(start, i, PythonSpanKind.Keyword))
        } else {
            return -1
        }
        while (i < n && (text[i] == ' ' || text[i] == '\t')) i++
        if (i < n && text[i] == '.') {
            i++
            continue
        }
        if (i < n && text[i] == '=') {
            out.addAll(found)
            return i + 1
        }
        return -1
    }
}

/**
 * TOML spans for [text]: table headers, keys, strings,
 * comments, true / false. One linear scan over the whole
 * text, like [highlightShell]: multiline strings, multiline
 * arrays and multiline inline tables all span lines, so a
 * line-by-line scan would lose them.
 *
 * A table header is a line that starts with '[': the whole
 * '[...]' or '[[...]]' is one Keyword span. A key is the
 * text before '=' at the start of a statement: at the start
 * of a line, or after '{' or ',' inside an inline table.
 * Inside an array there are no keys. A '#' outside a string
 * is a comment to the end of the line — no leading space is
 * needed, 'a=1# c' is a comment too. true / false are
 * keywords only as whole lowercase words; True / FALSE are
 * not even legal TOML. Dates, times and numbers stay plain:
 * no screenshot proves what MT dyes them.
 */
fun highlightToml(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    val n = text.length
    val stack = StringBuilder()
    var i = 0
    var atStatementStart = true
    while (i < n) {
        val c = text[i]
        if (c == '\n') {
            if (stack.isEmpty()) atStatementStart = true
            i++
            continue
        }
        if (c == ' ' || c == '\t' || c == '\r') {
            i++
            continue
        }
        if (c == '#') {
            var j = i
            while (j < n && text[j] != '\n') j++
            out.add(PythonSpan(i, j, PythonSpanKind.Comment))
            i = j
            continue
        }
        if (atStatementStart) {
            if (stack.isEmpty() && c == '[') {
                var j = i + 1
                if (j < n && text[j] == '[') j++
                while (j < n && text[j] != '\n' && text[j] != ']') j++
                if (j < n && text[j] == ']') {
                    j++
                    if (j < n && text[j] == ']') j++
                }
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                atStatementStart = false
                i = j
                continue
            }
            if (stack.isEmpty() || stack.last() == '{') {
                val keyEnd = tryScanTomlKey(text, i, out)
                if (keyEnd >= 0) {
                    atStatementStart = false
                    i = keyEnd
                    continue
                }
                atStatementStart = false
            }
        }
        when {
            c == '"' || c == '\'' -> i = scanTomlString(text, i, out)
            c == '[' -> {
                stack.append('[')
                i++
            }
            c == '{' -> {
                stack.append('{')
                atStatementStart = true
                i++
            }
            c == ']' -> {
                if (stack.isNotEmpty() && stack.last() == '[') {
                    stack.deleteCharAt(stack.length - 1)
                }
                i++
            }
            c == '}' -> {
                if (stack.isNotEmpty() && stack.last() == '{') {
                    stack.deleteCharAt(stack.length - 1)
                }
                i++
            }
            c == ',' -> {
                if (stack.isNotEmpty() && stack.last() == '{') {
                    atStatementStart = true
                }
                i++
            }
            c.isLetterOrDigit() || c == '_' || c == '-' || c == '+' -> {
                var j = i
                while (j < n && (text[j].isLetterOrDigit() ||
                    text[j] == '_' || text[j] == '-' ||
                    text[j] == '+' || text[j] == '.' ||
                    text[j] == ':')
                ) j++
                val word = text.substring(i, j)
                if (word == "true" || word == "false") {
                    out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                }
                i = j
            }
            else -> i++
        }
    }
    return out
}

/**
 * Scan the quoted strings inside one INI value segment
 * [from]..[end]: a double-quoted run anywhere in the
 * value, a single-quoted run only when it opens at the
 * first non-space character of the segment (a lone
 * apostrophe in the middle of a word, like don't, is
 * not a string). No escapes: INI has none, so a quote
 * closes at the next same quote. An unclosed quote
 * runs to the end of the segment. Each run is one
 * String span.
 */
private fun scanIniValueStrings(
    text: String,
    from: Int,
    end: Int,
    out: MutableList<PythonSpan>
) {
    var first = from
    while (first < end && (text[first] == ' ' || text[first] == '\t')) first++
    var i = from
    while (i < end) {
        val c = text[i]
        if (c == '"') {
            var j = i + 1
            while (j < end && text[j] != '"') j++
            if (j < end) j++
            out.add(PythonSpan(i, j, PythonSpanKind.String))
            i = j
        } else if (c == '\'' && i == first) {
            var j = i + 1
            while (j < end && text[j] != '\'') j++
            if (j < end) j++
            out.add(PythonSpan(i, j, PythonSpanKind.String))
            i = j
        } else {
            i++
        }
    }
}

/**
 * Whether any line after the option line is a
 * continuation of that option: skip blank lines and
 * full-line comment lines (neither breaks a value),
 * then the first real line counts when it is indented
 * deeper than [optionIndent]. Mirrors the
 * configparser rule: a deeper-indented line joins
 * the value even when it carries '=' or looks like
 * a section header.
 */
private fun iniHasContinuationAhead(
    text: String,
    after: Int,
    optionIndent: Int
): Boolean {
    val n = text.length
    var lineStart = after
    while (lineStart < n) {
        val lineEnd = text.indexOf('\n', lineStart).let { if (it < 0) n else it }
        var contentEnd = lineEnd
        if (contentEnd > lineStart && text[contentEnd - 1] == '\r') contentEnd--
        var first = lineStart
        while (first < contentEnd && (text[first] == ' ' || text[first] == '\t')) first++
        if (first >= contentEnd) {
            if (lineEnd >= n) return false
            lineStart = lineEnd + 1
            continue
        }
        val c = text[first]
        if (c == ';' || c == '#' || c == '!') {
            if (lineEnd >= n) return false
            lineStart = lineEnd + 1
            continue
        }
        return first - lineStart > optionIndent
    }
    return false
}

/**
 * INI spans for [text]: section headers, keys, strings
 * inside values, comments, whole-value true / false.
 * One line at a time: INI is line oriented, except a
 * value may continue onto deeper-indented lines.
 *
 * A line whose stripped form starts with ';', '#' or
 * '!' is a comment to the end of the line (';' and '#'
 * are the INI pair, '!' is the .properties one; the
 * single INI mode covers both suffixes). An inline
 * ';' or '#' after a value is not a comment — the
 * default configparser has no inline comments, so it
 * stays part of the value. A section header is a line
 * starting with '[' (after indent): the whole '[' to
 * the last ']' on the line is one Keyword span. A key
 * is the text before the first '=' or ':' on a line,
 * trimmed. A line indented deeper than the option line
 * above it is a continuation of that value, not a new
 * key — even when it carries '=' or looks like a
 * header. true / false dye Keyword only when the whole
 * value is exactly that word, any case (configparser
 * getboolean is case-insensitive; unlike TOML, True
 * and TRUE are legal here) and no continuation
 * follows. Numbers stay plain: no screenshot proves
 * what MT dyes them.
 */
fun highlightIni(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    val n = text.length
    var lineStart = 0
    var hasOption = false
    var optionIndent = 0
    while (lineStart < n) {
        val lineEnd = text.indexOf('\n', lineStart).let { if (it < 0) n else it }
        var contentEnd = lineEnd
        if (contentEnd > lineStart && text[contentEnd - 1] == '\r') contentEnd--
        var first = lineStart
        while (first < contentEnd && (text[first] == ' ' || text[first] == '\t')) first++
        val indent = first - lineStart
        if (first < contentEnd) {
            val c = text[first]
            if (c == ';' || c == '#' || c == '!') {
                out.add(PythonSpan(first, contentEnd, PythonSpanKind.Comment))
            } else if (hasOption && indent > optionIndent) {
                scanIniValueStrings(text, first, contentEnd, out)
            } else {
                optionIndent = indent
                var handled = false
                if (c == '[') {
                    val close = text.lastIndexOf(']', contentEnd - 1)
                    if (close >= first) {
                        out.add(PythonSpan(first, close + 1, PythonSpanKind.Keyword))
                        hasOption = false
                        handled = true
                    }
                }
                if (!handled) {
                    var d = first
                    while (d < contentEnd && text[d] != '=' && text[d] != ':') d++
                    if (d < contentEnd) {
                        var keyEnd = d
                        while (keyEnd > first &&
                            (text[keyEnd - 1] == ' ' || text[keyEnd - 1] == '\t')
                        ) keyEnd--
                        if (keyEnd > first) {
                            out.add(PythonSpan(first, keyEnd, PythonSpanKind.Keyword))
                            hasOption = true
                            scanIniValueStrings(text, d + 1, contentEnd, out)
                            var vStart = d + 1
                            while (vStart < contentEnd &&
                                (text[vStart] == ' ' || text[vStart] == '\t')
                            ) vStart++
                            var vEnd = contentEnd
                            while (vEnd > vStart &&
                                (text[vEnd - 1] == ' ' || text[vEnd - 1] == '\t')
                            ) vEnd--
                            val value = text.substring(vStart, vEnd)
                            if ((value.equals("true", ignoreCase = true) ||
                                value.equals("false", ignoreCase = true)) &&
                                !iniHasContinuationAhead(text, lineEnd + 1, indent)
                            ) {
                                out.add(PythonSpan(vStart, vEnd, PythonSpanKind.Keyword))
                            }
                        }
                    }
                }
            }
        }
        if (lineEnd >= n) break
        lineStart = lineEnd + 1
    }
    return out
}
