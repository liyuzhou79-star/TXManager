package com.tuxunmanager.android

/** What a [PythonSpan] is: a comment, a keyword / built-in, a string, or a removed diff line. */
enum class PythonSpanKind { Comment, Keyword, String, Removed }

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
 * v0.1.127, INI added in v0.1.128, MARKDOWN added in v0.1.129, DIFF added in v0.1.130, SQL added in v0.1.131, RUST added in v0.1.132, GO added in v0.1.133, PHP added in v0.1.134, SWIFT added in v0.1.135, RUBY added in v0.1.136, LUA added in v0.1.137, CSHARP added in v0.1.138, DART added in v0.1.140, GROOVY added in v0.1.141, SCALA added in v0.1.142, HASKELL added in v0.1.143, ELIXIR added in v0.1.144, C added in v0.1.145, OBJECTIVE_C added in v0.1.146, ASSEMBLY added in v0.1.148). AUTO follows
 * the extension: .py gets Python, .kt / .kts gets Kotlin,
 * .java gets Java, .js / .mjs / .cjs gets JavaScript,
 * .ts / .tsx / .mts / .cts gets TypeScript,
 * .c / .h gets C, .m / .mm gets OBJECTIVE_C, .cpp / .cc / .cxx / .hpp gets C/C++, .json gets
 * JSON, .xml gets XML, .html / .htm gets HTML, .css gets CSS,
 * .yaml / .yml gets YAML, .sh gets SHELL, .toml gets TOML,
 * .ini / .properties gets INI, .md / .markdown gets MARKDOWN,
 * .diff / .patch gets DIFF, .sql gets SQL, .rs gets RUST, .go gets GO, .php gets PHP, .swift gets SWIFT, .rb gets RUBY, .lua gets LUA, .cs gets CSHARP, .dart gets DART, .gradle gets GROOVY, .scala gets SCALA, .hs gets HASKELL, .ex / .exs gets ELIXIR, .s / .asm gets ASSEMBLY, anything else stays plain.
 * PYTHON / KOTLIN / JAVA / JAVASCRIPT / TYPESCRIPT / CPLUSPLUS /
 * JSON / XML / HTML / CSS / YAML / SHELL / TOML / INI / MARKDOWN / DIFF / SQL / RUST / GO / PHP / SWIFT / RUBY / LUA / CSHARP / DART / GROOVY / SCALA / HASKELL / ELIXIR / C / OBJECTIVE_C / ASSEMBLY / PLAIN are
 * the manual override from the ⋮ menu's 语法 item and only cover
 * the file that is open right now — they never touch the file
 * itself. Languages come one version at a time, never several
 * stuffed into one. ASSEMBLY added in v0.1.148: .s / .asm files
 * get the assembly highlighter (mnemonics, registers, labels).
 * v0.1.230 audited the whole mapping: 137 extensions and 22
 * well-known file names resolve now, and an extensionless file
 * falls back to its shebang line; the list above names only
 * the first extensions of each language.
 */
enum class SyntaxLanguage { AUTO, PYTHON, KOTLIN, JAVA, JAVASCRIPT, TYPESCRIPT, CPLUSPLUS, JSON, XML, HTML, CSS, YAML, SHELL, TOML, INI, MARKDOWN, DIFF, SQL, RUST, GO, PHP, SWIFT, RUBY, LUA, CSHARP, DART, GROOVY, SCALA, HASKELL, ELIXIR, C, OBJECTIVE_C, ASSEMBLY, PLAIN }

/**
 * The language to color [fileName] as, given the manual [choice]
 * and the file's [firstLine] for the shebang fallback: a manual
 * choice wins; AUTO then tries the well-known file names
 * (Gemfile, .bashrc, Jenkinsfile and friends), then the
 * extension (137 of them, case-insensitive, so .PY and .S both
 * resolve), then — for a file with no extension at all — the
 * shebang interpreter on [firstLine]. Anything else stays plain:
 * Makefile, Dockerfile and .gitignore have no highlighter here
 * and stay plain on purpose. Ambiguous extensions keep their
 * long-standing ruling: .h is C (the .hpp / .hh forms are C++),
 * .m is Objective-C, .inc is assembly (the NASM include form),
 * .sc is Scala. Audited whole in v0.1.230 (probe-ext230.py).
 */
fun resolveSyntaxLanguage(
    fileName: String,
    choice: SyntaxLanguage,
    firstLine: String = ""
): SyntaxLanguage {
    if (choice != SyntaxLanguage.AUTO) return choice
    val byName = when (fileName.lowercase()) {
        "gemfile", "rakefile", "podfile", "brewfile", "vagrantfile",
        "guardfile", "capfile", "fastfile" -> SyntaxLanguage.RUBY
        "jenkinsfile" -> SyntaxLanguage.GROOVY
        ".bashrc", ".bash_profile", ".bash_aliases", ".zshrc",
        ".zprofile", ".profile", ".kshrc" -> SyntaxLanguage.SHELL
        "pipfile", "cargo.lock", "poetry.lock" -> SyntaxLanguage.TOML
        ".editorconfig", ".gitconfig", ".gitmodules" ->
            SyntaxLanguage.INI
        else -> null
    }
    if (byName != null) return byName
    val ext = fileName.substringAfterLast('.', "").lowercase()
    val byExt = when (ext) {
        "py", "pyi", "pyw" -> SyntaxLanguage.PYTHON
        "kt", "kts" -> SyntaxLanguage.KOTLIN
        "java" -> SyntaxLanguage.JAVA
        "js", "mjs", "cjs", "jsx" -> SyntaxLanguage.JAVASCRIPT
        "ts", "tsx", "mts", "cts" -> SyntaxLanguage.TYPESCRIPT
        "c", "h" -> SyntaxLanguage.C
        "m", "mm" -> SyntaxLanguage.OBJECTIVE_C
        "cpp", "cc", "cxx", "hpp", "hh", "hxx", "tpp", "ipp", "inl",
        "c++", "h++", "cu", "cuh" -> SyntaxLanguage.CPLUSPLUS
        "json", "jsonc", "jsonl", "ndjson", "geojson", "webmanifest",
        "ipynb", "har" -> SyntaxLanguage.JSON
        "xml", "svg", "plist", "xsd", "xsl", "xslt", "rss", "atom",
        "kml", "gpx", "ui", "qrc", "storyboard", "xib", "resx",
        "csproj", "fsproj", "vbproj", "vcxproj", "props", "targets",
        "nuspec", "xaml", "axml" -> SyntaxLanguage.XML
        "html", "htm", "xhtml", "shtml" -> SyntaxLanguage.HTML
        "css", "scss", "less" -> SyntaxLanguage.CSS
        "yaml", "yml" -> SyntaxLanguage.YAML
        "sh", "bash", "zsh", "ksh", "mksh", "ash", "dash", "bats" ->
            SyntaxLanguage.SHELL
        "toml" -> SyntaxLanguage.TOML
        "ini", "properties", "cfg", "conf", "cnf", "desktop", "inf",
        "env" -> SyntaxLanguage.INI
        "md", "markdown", "mkd", "mdown" -> SyntaxLanguage.MARKDOWN
        "diff", "patch", "rej" -> SyntaxLanguage.DIFF
        "sql", "ddl" -> SyntaxLanguage.SQL
        "rs" -> SyntaxLanguage.RUST
        "go" -> SyntaxLanguage.GO
        "php", "php3", "php4", "php5", "phps", "phtml" ->
            SyntaxLanguage.PHP
        "swift" -> SyntaxLanguage.SWIFT
        "rb", "rake", "gemspec", "ru", "jbuilder", "podspec",
        "thor" -> SyntaxLanguage.RUBY
        "lua", "luau" -> SyntaxLanguage.LUA
        "cs", "csx" -> SyntaxLanguage.CSHARP
        "dart" -> SyntaxLanguage.DART
        "gradle", "groovy", "gvy", "gy", "gsh" -> SyntaxLanguage.GROOVY
        "scala", "sc", "sbt" -> SyntaxLanguage.SCALA
        "hs", "lhs", "hsc" -> SyntaxLanguage.HASKELL
        "ex", "exs" -> SyntaxLanguage.ELIXIR
        "s", "asm", "nasm", "inc", "sx" -> SyntaxLanguage.ASSEMBLY
        else -> null
    }
    if (byExt != null) return byExt
    // Shebang last, and only for a file with no extension (or a
    // single-dot dotfile): notes.txt stays plain whatever its
    // first line says, script.py stays Python.
    val extensionless = ext.isEmpty() ||
        (fileName.startsWith(".") && fileName.count { it == '.' } == 1)
    if (extensionless) return languageForShebang(firstLine)
    return SyntaxLanguage.PLAIN
}

/**
 * The language of a shebang [firstLine], PLAIN when the line is
 * not a shebang or the interpreter has no highlighter here
 * (perl, fish, pwsh and friends stay plain). The env form,
 * env flags and VAR=value prefixes, and version suffixes like
 * python3.11 are all read through.
 */
private fun languageForShebang(firstLine: String): SyntaxLanguage {
    // A UTF-8 BOM at the head of the file is not part of the
    // shebang (v0.1.240 encoding audit): strip one before
    // reading the interpreter, or a BOM script with no
    // extension resolves to plain text.
    val line = if (firstLine.startsWith('\uFEFF')) {
        firstLine.substring(1)
    } else {
        firstLine
    }
    if (!line.startsWith("#!")) return SyntaxLanguage.PLAIN
    val parts = line.substring(2).trim()
        .split(Regex("\\s+")).filter { it.isNotEmpty() }
    if (parts.isEmpty()) return SyntaxLanguage.PLAIN
    var interp = parts[0].substringAfterLast('/')
    if (interp == "env") {
        var i = 1
        while (i < parts.size &&
            (parts[i].startsWith("-") || parts[i].contains('='))
        ) {
            // -u and -C take the next word as their argument.
            i += if (parts[i] == "-u" || parts[i] == "-C") 2 else 1
        }
        if (i >= parts.size) return SyntaxLanguage.PLAIN
        interp = parts[i].substringAfterLast('/')
    }
    val name = interp.lowercase()
        .trimEnd { it.isDigit() || it == '.' }
    return when (name) {
        "python", "pythonw", "pypy" -> SyntaxLanguage.PYTHON
        "node", "bun", "deno" -> SyntaxLanguage.JAVASCRIPT
        "ts-node" -> SyntaxLanguage.TYPESCRIPT
        "ruby" -> SyntaxLanguage.RUBY
        "php" -> SyntaxLanguage.PHP
        "lua" -> SyntaxLanguage.LUA
        "sh", "bash", "zsh", "ksh", "mksh", "ash", "dash" ->
            SyntaxLanguage.SHELL
        "groovy" -> SyntaxLanguage.GROOVY
        "swift" -> SyntaxLanguage.SWIFT
        else -> SyntaxLanguage.PLAIN
    }
}

/**
 * The end of the shebang line [text] starts with, or 0 when
 * there is none to dye (v0.1.232): only the first line, only
 * when it opens with the hash-bang pair, and only for the
 * languages whose scripts take a shebang — Kotlin, Java,
 * JavaScript, TypeScript, PHP, Swift, Lua, C#, Dart, Groovy,
 * Scala, Haskell and Rust. A bracket right after the bang
 * is not a shebang (that is a Rust inner attribute), and
 * the languages where a hash already opens a comment need
 * no help here. The returned offset excludes the line break.
 * (ProbeCmt232 audit.)
 */
private fun shebangLineEnd(text: String, language: SyntaxLanguage): Int {
    val takesShebang = when (language) {
        SyntaxLanguage.KOTLIN, SyntaxLanguage.JAVA,
        SyntaxLanguage.JAVASCRIPT, SyntaxLanguage.TYPESCRIPT,
        SyntaxLanguage.PHP, SyntaxLanguage.SWIFT,
        SyntaxLanguage.LUA, SyntaxLanguage.CSHARP,
        SyntaxLanguage.DART, SyntaxLanguage.GROOVY,
        SyntaxLanguage.SCALA, SyntaxLanguage.HASKELL,
        SyntaxLanguage.RUST -> true
        else -> false
    }
    if (!takesShebang || !text.startsWith("#!")) return 0
    if (text.length > 2 && text[2] == '[') return 0
    var j = 0
    while (j < text.length && text[j] != '\n') j++
    if (j > 0 && text[j - 1] == '\r') j--
    return j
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
 * [highlightIni] spans, Markdown source gets the
 * [highlightMarkdown] spans, Diff source gets the
 * [highlightDiff] spans, SQL source gets the
 * [highlightSql] spans, Rust source gets the
 * [highlightRust] spans, Go source gets the
 * [highlightGo] spans, PHP source gets the
 * [highlightPhp] spans, Swift source gets the
 * [highlightSwift] spans, Ruby source gets the
 * [highlightRuby] spans, Lua source gets the
 * [highlightLua] spans, C# source gets the
 * [highlightCSharp] spans, Dart source gets the
 * [highlightDart] spans, Groovy source gets the
 * [highlightGroovy] spans, Scala source gets the
 * [highlightScala] spans, Haskell source gets the
 * [highlightHaskell] spans, Elixir source gets the
 * [highlightElixir] spans, C source gets the
 * [highlightC] spans, Objective-C source gets the
 * [highlightObjectiveC] spans (a .mm file passes cpp = true, so
 * the C++ keywords dye too, and the type names inside @encode /
 * @protocol parens dye), assembly source gets the
 * [highlightAssembly] spans (mnemonics, registers and label
 * definitions dye Keyword, strings green, comments gray),
 * plain text gets none. This is the seam the manual
 * language switch is unit-tested through. All highlighters return
 * the same [PythonSpan] kinds, so the colors are shared: keyword
 * teal, string green, comment gray, removed red. [objectiveCpp]
 * only matters for OBJECTIVE_C: a .mm file is ObjC++, so its C++
 * keywords dye too; for every other language it is ignored.
 * A shebang first line dyes Comment whole in the thirteen
 * languages whose scripts take one (v0.1.232), so a keyword-
 * looking word in the interpreter path never dyes; the rest
 * of the file scans as usual. A UTF-8 BOM at the head of
 * the file is skipped before scanning (v0.1.240 encoding
 * audit) and every span shifts back by one, so a first
 * line that only counts at column zero — a Markdown
 * heading, an INI or TOML section, a Diff header, a C
 * include, an assembly label, the shebang itself — dyes
 * the same with or without the BOM. The BOM stays in the
 * text and in the file; only the coloring ignores it.
 * A run of leading BOMs is skipped in one hop and the
 * spans shift by the whole run (v0.1.245). The returned
 * spans are always in bounds, non-empty, ordered and
 * non-overlapping: the exit clamp enforces it even when
 * a scanner meets a pathological input (v0.1.245 fuzz
 * audit), so the editor never colors past the text.
 */
fun spansForLanguage(
    text: String,
    language: SyntaxLanguage,
    objectiveCpp: Boolean = false
): List<PythonSpan> {
    if (text.isNotEmpty() && text[0] == '\uFEFF') {
        // Skip a whole run of leading BOMs in one hop
        // (v0.1.245 fuzz audit): one recursion per BOM
        // overflowed the stack on a file starting with
        // thousands of them, and copied the text each time.
        var bom = 0
        while (bom < text.length && text[bom] == '\uFEFF') bom++
        val rest = spansForLanguage(
            text.substring(bom), language, objectiveCpp
        )
        val out = ArrayList<PythonSpan>(rest.size)
        for (span in rest) {
            out.add(
                PythonSpan(span.start + bom, span.end + bom, span.kind)
            )
        }
        return out
    }
    val shebangEnd = shebangLineEnd(text, language)
    if (shebangEnd > 0) {
        val rest = spansForLanguage(
            text.substring(shebangEnd), language, objectiveCpp
        )
        val out = ArrayList<PythonSpan>(rest.size + 1)
        out.add(PythonSpan(0, shebangEnd, PythonSpanKind.Comment))
        for (span in rest) {
            out.add(
                PythonSpan(
                    span.start + shebangEnd,
                    span.end + shebangEnd,
                    span.kind
                )
            )
        }
        return out
    }
    val raw = when (language) {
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
        SyntaxLanguage.MARKDOWN -> highlightMarkdown(text)
        SyntaxLanguage.DIFF -> highlightDiff(text)
        SyntaxLanguage.SQL -> highlightSql(text)
        SyntaxLanguage.RUST -> highlightRust(text)
        SyntaxLanguage.GO -> highlightGo(text)
        SyntaxLanguage.PHP -> highlightPhp(text)
        SyntaxLanguage.SWIFT -> highlightSwift(text)
        SyntaxLanguage.RUBY -> highlightRuby(text)
        SyntaxLanguage.LUA -> highlightLua(text)
        SyntaxLanguage.CSHARP -> highlightCSharp(text)
        SyntaxLanguage.DART -> highlightDart(text)
        SyntaxLanguage.GROOVY -> highlightGroovy(text)
        SyntaxLanguage.SCALA -> highlightScala(text)
        SyntaxLanguage.HASKELL -> highlightHaskell(text)
        SyntaxLanguage.ELIXIR -> highlightElixir(text)
        SyntaxLanguage.C -> highlightC(text)
        SyntaxLanguage.OBJECTIVE_C -> highlightObjectiveC(text, objectiveCpp)
        SyntaxLanguage.ASSEMBLY -> highlightAssembly(text)
        else -> emptyList()
    }
    // Exit invariant (v0.1.245 fuzz audit): every span the
    // editor receives is in bounds, non-empty, ordered and
    // non-overlapping, whatever a scanner made of a
    // pathological input. A span past the end of the text
    // clamps back, an empty span drops, an overlapping
    // span starts where the previous one ended. Ordinary
    // input already satisfies this and passes unchanged.
    val n = text.length
    var prevEnd = 0
    var clean: ArrayList<PythonSpan>? = null
    for ((index, span) in raw.withIndex()) {
        val start = maxOf(span.start, prevEnd, 0)
        val end = minOf(span.end, n)
        if (start != span.start || end != span.end || start >= end) {
            if (clean == null) {
                clean = ArrayList(raw.subList(0, index))
            }
            if (start < end) {
                clean.add(PythonSpan(start, end, span.kind))
                prevEnd = end
            }
        } else {
            clean?.add(span)
            prevEnd = end
        }
    }
    return clean ?: raw
}

/**
 * Whether the character at [at] in [text] can start an
 * identifier (v0.1.242 identifier charset audit): a BMP
 * letter, or a non-BMP letter read as one code point
 * through its surrogate pair. A combining mark, a ZWNJ
 * or ZWJ, a digit and an emoji never start one, so a
 * mark standing alone in front of a keyword does not
 * glue itself to the keyword, and a keyword glued to
 * an emoji still dyes. Out of range is false.
 */
private fun isIdentStartAt(text: String, at: Int): Boolean {
    if (at < 0 || at >= text.length) return false
    val c = text[at]
    if (c.isLetter()) return true
    if (!c.isHighSurrogate() || at + 1 >= text.length) return false
    val d = text[at + 1]
    if (!d.isLowSurrogate()) return false
    return Character.isLetter(Character.toCodePoint(c, d))
}

/** Whether [cp] is a combining mark: Mn, Mc or Me. */
private fun isIdentMarkCodePoint(cp: Int): Boolean {
    val type = Character.getType(cp)
    return type == Character.NON_SPACING_MARK.toInt() ||
        type == Character.COMBINING_SPACING_MARK.toInt() ||
        type == Character.ENCLOSING_MARK.toInt()
}

/**
 * Whether the character at [at] in [text] is an
 * identifier continue mark (v0.1.242): a combining
 * mark (Mn / Mc / Me, non-BMP marks read through
 * their surrogate pair) or a ZWNJ / ZWJ. These sit
 * inside a word but never start one. The lowest
 * combining mark is U+0300, so anything below it
 * answers at once. Out of range is false.
 */
private fun isIdentMarkAt(text: String, at: Int): Boolean {
    if (at < 0 || at >= text.length) return false
    val c = text[at]
    if (c == '\u200C' || c == '\u200D') return true
    if (c.code < 0x300) return false
    if (c.isHighSurrogate()) {
        if (at + 1 >= text.length) return false
        val d = text[at + 1]
        if (!d.isLowSurrogate()) return false
        return isIdentMarkCodePoint(Character.toCodePoint(c, d))
    }
    if (c.isLowSurrogate()) {
        if (at == 0) return false
        val d = text[at - 1]
        if (!d.isHighSurrogate()) return false
        return isIdentMarkCodePoint(Character.toCodePoint(d, c))
    }
    val cat = c.category
    return cat == CharCategory.NON_SPACING_MARK ||
        cat == CharCategory.COMBINING_SPACING_MARK ||
        cat == CharCategory.ENCLOSING_MARK
}

/**
 * Whether the character at [at] in [text] can sit
 * inside an identifier (v0.1.242): a letter or digit
 * (non-BMP ones read as one code point through
 * their surrogate pair, from either half), a
 * combining mark, or a ZWNJ / ZWJ. A lone surrogate
 * and an emoji are not identifier characters, so a
 * keyword glued to an emoji still dyes and a broken
 * pair never glues. Out of range is false.
 */
private fun isIdentPartAt(text: String, at: Int): Boolean {
    if (at < 0 || at >= text.length) return false
    val c = text[at]
    if (c.isLetterOrDigit()) return true
    if (c.code < 0x300) return false
    if (c == '\u200C' || c == '\u200D') return true
    if (c.isHighSurrogate()) {
        if (at + 1 >= text.length) return false
        val d = text[at + 1]
        if (!d.isLowSurrogate()) return false
        val cp = Character.toCodePoint(c, d)
        return Character.isLetterOrDigit(cp) ||
            isIdentMarkCodePoint(cp)
    }
    if (c.isLowSurrogate()) {
        if (at == 0) return false
        val d = text[at - 1]
        if (!d.isHighSurrogate()) return false
        val cp = Character.toCodePoint(d, c)
        return Character.isLetterOrDigit(cp) ||
            isIdentMarkCodePoint(cp)
    }
    val cat = c.category
    return cat == CharCategory.NON_SPACING_MARK ||
        cat == CharCategory.COMBINING_SPACING_MARK ||
        cat == CharCategory.ENCLOSING_MARK
}

/**
 * Whether a word scan may start at [at] in [text]
 * (v0.1.242): an identifier start, a BMP digit or
 * an underscore. The scanners that read a
 * digit-glued word whole (so a keyword right after
 * a digit never dyes on its own) keep that ruling;
 * a combining mark, a ZWNJ / ZWJ or a non-BMP digit
 * at the front does not start a word, matching the
 * letter-first scanners.
 */
private fun isIdentWordStartAt(text: String, at: Int): Boolean {
    if (isIdentStartAt(text, at)) return true
    if (at < 0 || at >= text.length) return false
    val c = text[at]
    return c.isDigit() || c == '_'
}

/** Python 3 keywords: the 35 hard keywords plus the soft
 * keywords match / case (type dyes through the builtins). */
private val PYTHON_KEYWORDS = setOf(
    "False", "None", "True", "and", "as", "assert", "async", "await",
    "break", "class", "continue", "def", "del", "elif", "else",
    "except", "finally", "for", "from", "global", "if", "import",
    "in", "is", "lambda", "nonlocal", "not", "or", "pass", "raise",
    "return", "try", "while", "with", "yield", "match", "case"
)

/**
 * Built-in functions MT dyes the same teal as keywords (print, int,
 * input in the screenshot). Only the common ones — a missing name
 * just stays black, it never dyes wrong.
 */
private val PYTHON_BUILTINS = PYTHON_PAY_WORDS + setOf(
    "abs", "all", "any", "bin", "bool", "bytes", "chr", "dict", "dir",
    "divmod", "enumerate", "filter", "float", "format", "frozenset",
    "getattr", "hasattr", "hash", "hex", "id", "input", "int",
    "isinstance", "issubclass", "iter", "len", "list", "map", "max",
    "min", "next", "object", "oct", "open", "ord", "pow", "print",
    "range", "repr", "reversed", "round", "set", "setattr", "slice",
    "sorted", "str", "sum", "super", "tuple", "type", "vars", "zip",
    "bytearray", "callable", "classmethod", "compile", "complex",
    "delattr", "eval", "exec", "globals", "help", "locals",
    "memoryview", "property", "staticmethod", "breakpoint",
    "Any", "Callable", "Dict", "FrozenSet", "List", "Optional",
    "Set", "Tuple", "Union",
    // v0.1.243 typing generic names
    "Generic", "TypeVar", "ParamSpec", "TypeVarTuple", "Protocol",
    "TypedDict", "Annotated", "Literal", "Final", "ClassVar",
    "Self", "Never", "NoReturn"
,
    // v0.1.238 built-in functions
    "aiter", "anext", "ascii",
    // v0.1.252 error audit: built-in exception types, the
    // same class as int and str above
    "BaseException", "Exception", "ArithmeticError",
    "AssertionError", "AttributeError", "BufferError",
    "ConnectionError", "EOFError", "ExceptionGroup",
    "BaseExceptionGroup", "FileNotFoundError",
    "FloatingPointError", "GeneratorExit", "ImportError",
    "IndentationError", "IndexError", "KeyboardInterrupt",
    "KeyError", "LookupError", "MemoryError",
    "ModuleNotFoundError", "NameError", "NotImplementedError",
    "OSError", "OverflowError", "PermissionError",
    "RecursionError", "RuntimeError", "StopAsyncIteration",
    "StopIteration", "SyntaxError", "SystemExit",
    "TimeoutError", "TypeError", "UnicodeDecodeError",
    "UnicodeEncodeError", "UnicodeError", "ValueError",
    "ZeroDivisionError",
    // v0.1.253 class audit: the typing class-base
    // constructor, the same class as Protocol above
    "NamedTuple",
    // v0.1.257 import audit: the module-level
    // dunder names every module file carries, the
    // same class as the Ruby pseudo-variables
    "__all__", "__name__"
)

/** A word that can sit right against a quote as a string prefix.
 * The t prefix is the t-string of Python 3.14 (v0.1.258): its
 * interpolation syntax is the f-string one, so the two share
 * the hole scanner. */
private fun isStringPrefix(word: String): Boolean {
    if (word.length !in 1..2) return false
    for (c in word) {
        if (c != 'r' && c != 'R' && c != 'b' && c != 'B' &&
            c != 'f' && c != 'F' && c != 'u' && c != 'U' &&
            c != 't' && c != 'T'
        ) return false
    }
    return true
}

/**
 * Scan one string starting at the quote at [quoteAt] (the span starts
 * at [spanStart], which is [quoteAt] unless a prefix like r / b / f
 * sits right before it). Returns the offset just past the string.
 * A string is never an error: unclosed runs to the end of the line
 * (single quotes) or the end of the file (triple quotes). When
 * [interp] is true — an f-string or a t-string (v0.1.258) — a
 * brace opens a replacement field and the whole hole is skipped
 * by [skipPythonHole], so a nested string with the same quote
 * inside the hole never ends the outer string early; a doubled
 * brace is literal text. [out] is null when the caller only
 * wants to skip past the string, for example inside a hole.
 */
private fun scanString(
    text: String,
    quoteAt: Int,
    spanStart: Int,
    out: MutableList<PythonSpan>?,
    interp: Boolean,
    nest: Int
): Int {
    val n = text.length
    val quote = text[quoteAt]
    val triple = quoteAt + 2 < n &&
        text[quoteAt + 1] == quote && text[quoteAt + 2] == quote
    if (triple) {
        var j = quoteAt + 3
        while (j < n) {
            if (text[j] == '\\') {
                // Raw or not, a backslash pairs with the next
                // char for termination (v0.1.231): in a raw
                // string both chars stay in the value, but an
                // escaped quote still does not end it, and a
                // doubled backslash still lets the quote after
                // it close the string.
                j += 2
                continue
            }
            if (interp && text[j] == '{') {
                if (j + 1 < n && text[j + 1] == '{') {
                    j += 2
                } else {
                    j = skipPythonHole(text, j, nest + 1)
                }
                continue
            }
            if (text[j] == quote && j + 2 < n &&
                text[j + 1] == quote && text[j + 2] == quote
            ) {
                j += 3
                out?.add(PythonSpan(spanStart, j, PythonSpanKind.String))
                return j
            }
            j++
        }
        out?.add(PythonSpan(spanStart, n, PythonSpanKind.String))
        return n
    }
    var j = quoteAt + 1
    while (j < n && text[j] != '\n') {
        if (text[j] == '\\') {
            j += 2
            continue
        }
        if (interp && text[j] == '{') {
            if (j + 1 < n && text[j + 1] == '{') {
                j += 2
            } else {
                j = skipPythonHole(text, j, nest + 1)
            }
            continue
        }
        if (text[j] == quote) {
            j++
            out?.add(PythonSpan(spanStart, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    // A backslash as the last character of the file steps
    // j one past the end; the span clamps back (v0.1.245).
    if (j > n) j = n
    out?.add(PythonSpan(spanStart, j, PythonSpanKind.String))
    return j
}

/**
 * Skip one f-string / t-string replacement field starting at
 * the brace at [braceAt] (v0.1.258): braces nest — a dict
 * display or a nested replacement field in the format spec
 * stays inside — and a string or a comment inside is skipped
 * whole, so a quote or a brace inside one never ends the
 * outer string early. The whole string stays one span.
 * [nest] is the interpolation depth: past 64 levels the hole
 * stops recursing into nested strings and only counts
 * braces, the same cap as the other hole scanners
 * (v0.1.240). Returns the offset just past the closing
 * brace, or the end of the file when it never closes.
 */
private fun skipPythonHole(text: String, braceAt: Int, nest: Int): Int {
    val n = text.length
    var depth = 1
    var j = braceAt + 1
    while (j < n && depth > 0) {
        val c = text[j]
        when {
            c == '#' -> {
                while (j < n && text[j] != '\n') j++
            }
            (c == '"' || c == '\'') && nest <= 64 ->
                j = scanString(text, j, j, null, false, nest)
            (isIdentStartAt(text, j) || c == '_') && nest <= 64 -> {
                var k = j
                while (k < n && (isIdentPartAt(text, k) || text[k] == '_')) k++
                val word = text.substring(j, k)
                if (isStringPrefix(word) && k < n &&
                    (text[k] == '"' || text[k] == '\'')
                ) {
                    val inner = word.any {
                        it == 'f' || it == 'F' || it == 't' || it == 'T'
                    }
                    j = scanString(text, k, j, null, inner, nest)
                } else {
                    j = k
                }
            }
            c == '\\' -> j += 2
            c == '{' -> {
                depth++
                j++
            }
            c == '}' -> {
                depth--
                j++
            }
            else -> j++
        }
    }
    return j
}

/**
 * Highlight Python source in one linear pass: strings first, then
 * comments, then identifiers (keyword / built-in, whole words only).
 * A '#' inside a string is not a comment; an escaped quote does not
 * end a string; triple-quoted strings run across lines; f-strings
 * and t-strings stay one green span, holes and all (v0.1.258).
 * Numbers, decorators, self /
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
                i = scanString(text, i, i, out, false, 0)
            }
            isIdentStartAt(text, i) || c == '_' -> {
                var j = i
                while (j < n && (isIdentPartAt(text, j) || text[j] == '_')) j++
                val word = text.substring(i, j)
                if (isStringPrefix(word) && j < n &&
                    (text[j] == '"' || text[j] == '\'')
                ) {
                    val interp = word.any {
                        it == 'f' || it == 'F' || it == 't' || it == 'T'
                    }
                    i = scanString(text, j, i, out, interp, 0)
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

/** Kotlin hard keywords plus the modifiers / soft keywords
 * MT dyes the same way, and the common built-in types
 * (Int, String, List, Map, Unit, Any and friends, v0.1.237)
 * on the Scala / Dart built-ins precedent. A user type name
 * stays black — there is no capital-letter rule. */
private val KOTLIN_KEYWORDS = KOTLIN_COLLECTION_WORDS +
    KOTLIN_REGEX_WORDS + KOTLIN_MEDIASESSION_WORDS + setOf(
    "as", "break", "class", "continue", "do", "else", "false", "for",
    "fun", "if", "in", "interface", "is", "null", "object", "package",
    "return", "super", "this", "throw", "true", "try", "typealias",
    "val", "var", "when", "while",
    "public", "private", "protected", "internal", "open", "final",
    "abstract", "override", "lateinit", "data", "sealed", "suspend",
    "inline", "const", "companion", "crossinline", "noinline",
    "reified", "tailrec", "operator", "infix", "external", "expect",
    "actual", "by", "get", "set", "constructor", "init", "import",
    "vararg", "out", "where", "enum", "annotation", "delegate", "field",
    "inner", "value", "dynamic",
    "Any", "Array", "Boolean", "Byte", "Char", "Collection",
    "Double", "Float", "Int", "Iterable", "List", "Long",
    "Map", "MutableList", "MutableMap", "MutableSet",
    "Nothing", "Pair", "Result", "Sequence", "Set", "Short",
    "String", "Triple", "UByte", "UInt", "ULong", "UShort",
    "Unit", "BooleanArray", "ByteArray", "CharArray",
    "DoubleArray", "FloatArray", "IntArray", "LongArray",
    "ShortArray"
,
    // v0.1.238 built-in functions
    "listOf", "mapOf", "setOf",
    "mutableListOf", "mutableMapOf", "mutableSetOf", "arrayOf",
    "emptyList", "emptyMap", "emptySet", "println", "print", "readln",
    "check", "require", "error", "TODO", "lazy", "repeat",
    "sequenceOf",
    // v0.1.251 async audit: coroutine builders and types,
    // the same class as lazy and repeat above
    "launch", "async", "flow", "emit", "collect", "delay",
    "withContext", "coroutineScope", "supervisorScope",
    "runBlocking", "await", "Flow", "Job", "Deferred",
    "Dispatchers", "Channel", "Mutex",
    // v0.1.252 error audit: catch and finally join try and
    // throw above; exception types and runCatching join
    // check and require
    "catch", "finally", "runCatching", "Throwable",
    "Exception", "RuntimeException",
    "IllegalArgumentException", "IllegalStateException",
    "IOException"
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
    spanStart: Int,
    out: MutableList<PythonSpan>?,
    nest: Int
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
                out?.add(PythonSpan(spanStart, j, PythonSpanKind.String))
                return j
            }
            if (text[j] == '$' && j + 1 < n && text[j + 1] == '{') {
                j = skipKotlinHole(text, j + 1, nest + 1)
                continue
            }
            j++
        }
        out?.add(PythonSpan(spanStart, n, PythonSpanKind.String))
        return n
    }
    var j = quoteAt + 1
    while (j < n && text[j] != '\n') {
        if (text[j] == '\\') {
            j += 2
            continue
        }
        if (text[j] == '$' && j + 1 < n && text[j + 1] == '{') {
            j = skipKotlinHole(text, j + 1, nest + 1)
            continue
        }
        if (text[j] == '"') {
            j++
            out?.add(PythonSpan(spanStart, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    if (j > n) j = n
    out?.add(PythonSpan(spanStart, j, PythonSpanKind.String))
    return j
}

/**
 * Skip one Kotlin template hole starting at the '{' at
 * [braceAt] (v0.1.231): braces nest, and a string, char
 * literal or comment inside is skipped whole, so a quote or
 * a brace inside one never ends the outer string early —
 * the whole template stays one span, like Dart and Scala.
 * [nest] is the interpolation depth (v0.1.240 encoding
 * audit): past 64 levels the hole stops recursing into
 * nested strings and only counts braces, so a file with
 * thousands of nested templates colors instead of
 * overflowing the stack. The same cap sits in the
 * JavaScript, Swift, Ruby, C#, Dart, Groovy and Elixir
 * hole scanners. Returns the offset just past the closing
 * brace, or the end of the line / file when it never
 * closes.
 */
private fun skipKotlinHole(text: String, braceAt: Int, nest: Int): Int {
    val n = text.length
    var depth = 1
    var j = braceAt + 1
    while (j < n && depth > 0) {
        val c = text[j]
        when {
            c == '"' && nest <= 64 ->
                j = scanKotlinString(text, j, j, null, nest)
            c == '$' && nest <= 64 -> {
                // A multi-dollar string nested in the hole
                // (v0.1.258): a run of dollars glued to a
                // quote opens it, anything else is walked
                // past one char at a time.
                var k = j
                while (k < n && text[k] == '$') k++
                // A dollar run that opens no string is
                // jumped whole (v0.1.265 fuzz audit):
                // recounting it per dollar was quadratic.
                j = if (k - j >= 2 && k < n && text[k] == '"') {
                    scanKotlinString(text, k, j, null, nest)
                } else {
                    k
                }
            }
            c == '\'' -> j = scanKotlinChar(text, j, null)
            c == '/' && j + 1 < n && text[j + 1] == '/' -> {
                while (j < n && text[j] != '\n') j++
            }
            c == '/' && j + 1 < n && text[j + 1] == '*' ->
                j = scanKotlinBlockComment(text, j, null)
            c == '{' -> {
                depth++
                j++
            }
            c == '}' -> {
                depth--
                j++
            }
            else -> j++
        }
    }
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
    out: MutableList<PythonSpan>?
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
            out?.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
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
    out: MutableList<PythonSpan>?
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
    out?.add(PythonSpan(slashAt, j, PythonSpanKind.Comment))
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
                i = scanKotlinString(text, i, i, out, 0)
            }
            c == '$' -> {
                // A multi-dollar string prefix (v0.1.258):
                // two or more dollars glued to a quote make
                // the dollars part of the string span, the
                // way the f prefix dyes in Python; a lone
                // dollar in code is just walked past.
                var k = i
                while (k < n && text[k] == '$') k++
                // A dollar run that opens no string is
                // jumped whole (v0.1.265 fuzz audit):
                // recounting it per dollar was quadratic.
                i = if (k - i >= 2 && k < n && text[k] == '"') {
                    scanKotlinString(text, k, i, out, 0)
                } else {
                    k
                }
            }
            c == '\'' -> {
                i = scanKotlinChar(text, i, out)
            }
            c == '@' && i + 1 < n &&
                (isIdentStartAt(text, i + 1) || text[i + 1] == '_') -> {
                var j = i + 1
                while (j < n && (isIdentPartAt(text, j) || text[j] == '_')) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                i = j
            }
            isIdentStartAt(text, i) || c == '_' -> {
                var j = i
                while (j < n && (isIdentPartAt(text, j) || text[j] == '_')) j++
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

/** Java keywords plus the contextual keywords MT dyes the
 * same way (the pattern guard 'when' joined in v0.1.247),
 * and the common built-in types (String, List,
 * Map, the wrapper classes and friends, v0.1.237) on the
 * Groovy built-ins precedent. A user type name stays black. */
private val JAVA_KEYWORDS = JAVA_COLLECTION_WORDS +
    JAVA_REGEX_WORDS + JAVA_MEDIASESSION_WORDS + setOf(
    "abstract", "assert", "boolean", "break", "byte", "case",
    "catch", "char", "class", "const", "continue", "default", "do",
    "double", "else", "enum", "extends", "final", "finally",
    "float", "for", "goto", "if", "implements", "import",
    "instanceof", "int", "interface", "long", "native", "new",
    "package", "private", "protected", "public", "return", "short",
    "static", "strictfp", "super", "switch", "synchronized",
    "this", "throw", "throws", "transient", "try", "void",
    "volatile", "while", "true", "false", "null",
    "var", "record", "sealed", "permits", "yield", "when",
    "module", "requires", "exports", "opens", "uses", "provides",
    "transitive",
    "Boolean", "Byte", "Character", "Class", "Collection",
    "Double", "Exception", "Float", "Integer", "Iterable",
    "List", "Long", "Map", "Number", "Object", "Optional",
    "Set", "Short", "Stream", "String", "Throwable", "Void",
    // v0.1.251 async audit: concurrency types, the same
    // class as Stream and Optional above
    "Thread", "Runnable", "CompletableFuture",
    "ExecutorService", "Executors",
    // v0.1.252 error audit: common exception types, the
    // same class as Throwable and Exception above
    "RuntimeException", "Error", "IllegalArgumentException",
    "IllegalStateException", "NullPointerException",
    "IOException", "InterruptedException"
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
    if (j > n) j = n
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
    out: MutableList<PythonSpan>,
    spanStart: Int = quoteAt,
    suffix: Boolean = false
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
            // A C++ user-defined literal suffix glued to the
            // closing quote is part of the literal and dyes
            // with it (v0.1.282 affix audit).
            if (suffix) {
                while (j < n && (isIdentPartAt(text, j) ||
                    text[j] == '_')) j++
            }
            out.add(PythonSpan(spanStart, j, PythonSpanKind.String))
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
            c == '\'' && i > 0 && text[i - 1].isDigit() &&
                i + 1 < n && text[i + 1].isDigit() -> {
                // A digit separator (1'000'000), not a char
                // literal (v0.1.231).
                i++
            }
            c == '\'' -> {
                i = scanJavaChar(text, i, out)
            }
            c == '@' && i + 1 < n &&
                (isIdentStartAt(text, i + 1) || text[i + 1] == '_') -> {
                var j = i + 1
                while (j < n && (isIdentPartAt(text, j) || text[j] == '_')) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                i = j
            }
            isIdentStartAt(text, i) || c == '_' -> {
                var j = i
                while (j < n && (isIdentPartAt(text, j) || text[j] == '_')) j++
                val word = text.substring(i, j)
                if (word == "non" && j + 7 <= n &&
                    text.substring(j, j + 7) == "-sealed" &&
                    (j + 7 == n ||
                        !(isIdentPartAt(text, j + 7) ||
                            text[j + 7] == '_'))
                ) {
                    // v0.1.253 class audit: non-sealed is one
                    // contextual keyword; without this guard
                    // only the sealed half dyed.
                    out.add(PythonSpan(i, j + 7, PythonSpanKind.Keyword))
                    i = j + 7
                } else {
                    if (word in JAVA_KEYWORDS) {
                        out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                    }
                    i = j
                }
            }
            else -> i++
        }
    }
    return out
}

/** ECMAScript reserved words plus the common contextual
 * keywords, and the common global constructors (String,
 * Number, Array, Map, Promise and friends, v0.1.237) on
 * the Python built-ins precedent. TypeScript inherits
 * them. A user class name stays black. */
private val JAVASCRIPT_KEYWORDS = JAVASCRIPT_MEDIASESSION_WORDS + setOf(
    "await", "break", "case", "catch", "class", "const", "continue",
    "debugger", "default", "delete", "do", "else", "export",
    "extends", "false", "finally", "for", "function", "if",
    "import", "in", "instanceof", "new", "null", "return", "super",
    "switch", "this", "throw", "true", "try", "typeof", "var",
    "void", "while", "with", "yield", "let", "static", "enum",
    "implements", "package", "protected", "interface", "private",
    "public", "abstract",
    "async", "of", "get", "set", "from", "as", "using",
    "Array", "BigInt", "Boolean", "Date", "Error", "Function",
    "Map", "Number", "Object", "Promise", "RegExp", "Set",
    "String", "Symbol"
,
    // v0.1.238 built-in functions
    "parseInt", "parseFloat",
    "isNaN", "isFinite", "encodeURI", "encodeURIComponent",
    "decodeURI", "decodeURIComponent", "eval", "undefined", "NaN",
    "Infinity",
    // v0.1.252 error audit: error subclasses, the same
    // class as Error above; TypeScript inherits this set
    "TypeError", "RangeError", "ReferenceError",
    "SyntaxError", "EvalError", "URIError", "AggregateError",
    // v0.1.257 import audit: the CommonJS import
    // function, the same class as eval above;
    // TypeScript inherits it for the import-equals
    // require form
    "require"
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
    out: MutableList<PythonSpan>?,
    nest: Int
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
        if (template && text[j] == '$' && j + 1 < n &&
            text[j + 1] == '{'
        ) {
            j = skipJavaScriptHole(text, j + 1, nest + 1)
            continue
        }
        if (text[j] == quote) {
            j++
            out?.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    if (j > n) j = n
    out?.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
    return j
}

/**
 * Skip one template hole starting at the '{' at [braceAt]
 * (v0.1.231): braces nest, and a string, template, comment
 * or regex inside is skipped whole, so a backtick or a
 * brace inside one never ends the outer template early —
 * the whole template stays one span. Returns the offset
 * just past the closing brace, or the end of the file.
 */
private fun skipJavaScriptHole(text: String, braceAt: Int, nest: Int): Int {
    val n = text.length
    var depth = 1
    var j = braceAt + 1
    while (j < n && depth > 0) {
        val c = text[j]
        when {
            nest <= 64 &&
                (c == '"' || c == '\'' || c == '`') ->
                j = scanJavaScriptString(text, j, null, nest)
            c == '/' && j + 1 < n && text[j + 1] == '/' -> {
                while (j < n && text[j] != '\n') j++
            }
            c == '/' && j + 1 < n && text[j + 1] == '*' ->
                j = scanJavaScriptBlockComment(text, j, null)
            c == '/' && slashStartsLiteral(text, j, JS_REGEX_WORDS) ->
                j = skipSlashLiteral(text, j, true)
            c == '{' -> {
                depth++
                j++
            }
            c == '}' -> {
                depth--
                j++
            }
            else -> j++
        }
    }
    return j
}

/** Words after which a '/' starts a regex, not a division. */
private val JS_REGEX_WORDS = setOf(
    "return", "typeof", "case", "in", "of", "new", "delete",
    "void", "instanceof", "do", "else", "yield", "await",
    "throw"
)

/**
 * Whether the '/' at [slashAt] starts a slash literal
 * (ProbeStr231 audit, a
 * regex in JavaScript / Ruby, a slashy string in Groovy)
 * rather than a division (v0.1.231): look back past blanks
 * to the previous token — after an identifier, a number, a
 * closing bracket or a quote it is division; after an
 * operator, an opening bracket, the start of the file or
 * one of [words] it is a literal. A closing brace counts
 * as division, so a regex right after a block is read as
 * division — a known small flaw, kept because the object
 * literal reading is the common one. A postfix increment
 * or decrement before the slash is a value too, so the
 * slash after it is division (v0.1.260 regex audit: the
 * increment form used to swallow the rest of the line
 * hunting for a closing slash).
 */
private fun slashStartsLiteral(
    text: String,
    slashAt: Int,
    words: Set<String>
): Boolean {
    var j = slashAt - 1
    while (j >= 0 && (text[j] == ' ' || text[j] == '\t' ||
            text[j] == '\n' || text[j] == '\r')
    ) j--
    if (j < 0) return true
    val c = text[j]
    if (isIdentPartAt(text, j) || c == '_' || c == '$') {
        var k = j
        while (k >= 0 && (isIdentPartAt(text, k) ||
                text[k] == '_' || text[k] == '$')
        ) k--
        return text.substring(k + 1, j + 1) in words
    }
    if ((c == '+' || c == '-') && j > 0 && text[j - 1] == c) {
        return false
    }
    return c != ')' && c != ']' && c != '}' && c != '"' &&
        c != '\'' && c != '`'
}

/**
 * Skip one slash literal starting at the '/' at [slashAt]
 * (v0.1.231): a backslash escapes the next char, a bracket
 * class runs to its own closing bracket, and the literal
 * must close on the same line — when it does not, this was
 * a division after all and [slashAt] + 1 comes back. The
 * scan caps at 2048 chars (v0.1.240): a long line full of
 * unclosed regex attempts must not rescan per slash. With
 * [flags], identifier chars after the closer (regex flags)
 * are part of the literal. A v-flag pattern may nest
 * character classes; the depth scan wins only when its
 * flags carry the v (v0.1.260). No span is added here: the
 * caller decides whether the literal dyes.
 */
private fun skipSlashLiteral(
    text: String,
    slashAt: Int,
    flags: Boolean
): Int {
    val n = text.length
    fun scan(depthMode: Boolean): Int {
        var j = slashAt + 1
        var depth = 0
        while (j < n && text[j] != '\n' && j - slashAt <= 2048) {
            val c = text[j]
            if (c == '\\') {
                j += 2
                continue
            }
            if (c == '[') {
                depth = if (depthMode) depth + 1 else 1
            }
            if (c == ']' && depth > 0) depth--
            if (c == '/' && depth == 0) {
                j++
                if (flags) {
                    while (j < n && (isIdentPartAt(text, j) ||
                            text[j] == '_' || text[j] == '$')
                    ) j++
                }
                return j
            }
            j++
        }
        return slashAt + 1
    }
    val flat = scan(false)
    if (!flags) return flat
    // A v-flag pattern may nest character classes, so a
    // slash inside the outer class is pattern text, not
    // the closer. The depth scan only wins when its own
    // flags carry the v — without it the nested reading
    // is wrong for a plain pattern whose class holds a
    // bracket, and the flat scan stands.
    val nested = scan(true)
    if (nested != flat && nested > slashAt + 1) {
        var k = nested
        while (k > slashAt && (isIdentPartAt(text, k - 1) ||
                text[k - 1] == '_' || text[k - 1] == '$')
        ) k--
        if (text.substring(k, nested).contains('v')) {
            return nested
        }
    }
    return flat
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
    out: MutableList<PythonSpan>?
): Int {
    val n = text.length
    var j = slashAt + 2
    while (j < n) {
        if (text[j] == '*' && j + 1 < n && text[j + 1] == '/') {
            j += 2
            out?.add(PythonSpan(slashAt, j, PythonSpanKind.Comment))
            return j
        }
        j++
    }
    out?.add(PythonSpan(slashAt, n, PythonSpanKind.Comment))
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
 * otherwise. Regex literals are skipped whole (v0.1.231)
 * so a quote inside one never swallows the rest of the
 * line, but they are NOT dyed — their color waits for an
 * MT screenshot; a '/' after a value is still division.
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
            c == '/' && slashStartsLiteral(text, i, JS_REGEX_WORDS) -> {
                // A regex literal: skipped whole so a quote
                // inside it never starts a string that swallows
                // the rest of the line, but not dyed — its
                // color waits for an MT screenshot (v0.1.231).
                i = skipSlashLiteral(text, i, true)
            }
            c == '"' || c == '\'' || c == '`' -> {
                i = scanJavaScriptString(text, i, out, 0)
            }
            isIdentStartAt(text, i) || c == '_' || c == '$' -> {
                var j = i
                while (j < n &&
                    (isIdentPartAt(text, j) || text[j] == '_' || text[j] == '$')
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
private val TYPESCRIPT_KEYWORDS = JAVASCRIPT_KEYWORDS + TYPESCRIPT_FN_WORDS + setOf(
    "type", "namespace", "declare", "readonly", "keyof", "infer",
    "string", "number", "any", "unknown", "never", "undefined",
    "module", "override", "accessor", "asserts", "satisfies",
    "constructor", "is", "symbol", "bigint", "object", "unique",
    "intrinsic", "boolean", "out",
    "Omit", "Partial", "Pick", "Readonly", "Record", "Required"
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
 * otherwise. Regex literals are skipped whole, same as
 * JavaScript (v0.1.231), but not dyed — their color waits
 * for an MT screenshot.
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
            c == '/' && slashStartsLiteral(text, i, JS_REGEX_WORDS) -> {
                // A regex literal: skipped whole so a quote
                // inside it never starts a string that swallows
                // the rest of the line, but not dyed — its
                // color waits for an MT screenshot (v0.1.231).
                i = skipSlashLiteral(text, i, true)
            }
            c == '"' || c == '\'' || c == '`' -> {
                i = scanJavaScriptString(text, i, out, 0)
            }
            c == '@' && i + 1 < n &&
                (isIdentStartAt(text, i + 1) || text[i + 1] == '_') -> {
                var j = i + 1
                while (j < n && (isIdentPartAt(text, j) || text[j] == '_')) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                i = j
            }
            isIdentStartAt(text, i) || c == '_' || c == '$' -> {
                var j = i
                while (j < n &&
                    (isIdentPartAt(text, j) || text[j] == '_' || text[j] == '$')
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

/** C keywords plus the C++ keywords, and the fixed-width
 * integer types with size_t / ptrdiff_t (v0.1.237). The
 * std container names stay out: bare string / vector are
 * ordinary identifiers too often. */
private val CPLUSPLUS_KEYWORDS = CPLUSPLUS_COLLECTION_WORDS +
    CPLUSPLUS_REGEX_WORDS + CPLUSPLUS_CHR_WORDS + setOf(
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
    "typename", "using", "virtual", "xor", "xor_eq",
    "co_await", "co_return", "co_yield", "char8_t", "char16_t",
    "char32_t", "wchar_t", "const_cast", "override", "final",
    "import", "module",
    "int8_t", "int16_t", "int32_t", "int64_t",
    "uint8_t", "uint16_t", "uint32_t", "uint64_t",
    "intptr_t", "uintptr_t", "ptrdiff_t", "size_t",
    // v0.1.241 case audit: the NULL macro, uppercase only
    "NULL"
,
    // v0.1.238 built-in functions
    "cout", "cin", "cerr", "clog",
    "endl", "printf", "fprintf", "sprintf", "snprintf", "scanf",
    "malloc", "calloc", "realloc", "free", "memcpy", "memset",
    "strlen", "strcpy"
)

/** Preprocessor directive words after '#': the standard set
 * plus the GNU include_next / import / assert / unassert /
 * ident forms (v0.1.236, each checked against gcc -E; the
 * old sccs form is rejected by gcc and stays out).
 */
private val CPLUSPLUS_DIRECTIVES = setOf(
    "include", "define", "ifdef", "ifndef", "endif", "pragma",
    "if", "else", "elif", "undef", "error", "warning", "line",
    "elifdef", "elifndef", "embed", "include_next", "import",
    "assert", "unassert", "ident"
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
    out: MutableList<PythonSpan>,
    suffix: Boolean = false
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
            // A C++ user-defined literal suffix glued to the
            // closing quote is part of the literal and dyes
            // with it (v0.1.282 affix audit).
            if (suffix) {
                while (j < n && (isIdentPartAt(text, j) ||
                    text[j] == '_')) j++
            }
            out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    if (j > n) j = n
    out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
    return j
}

/**
 * Scan one preprocessor directive starting at the '#' at
 * [hashAt], which must be the first non-blank character on
 * its line. The '#' plus the directive word becomes one
 * Keyword span; after a header word, the angle-bracket or
 * quoted header name becomes one String span. Returns the
 * offset just past the part this function dyed (the
 * directive word, or the header name); the rest of the line
 * is left for the main loop, so a string in a #define value
 * is still dyed as a string and a macro name stays plain.
 * Line splices (a backslash tight against the line break,
 * LF or CRLF) are skipped everywhere — between the '#' and
 * the word, inside the word, before the header name and
 * inside it — because translation phase two joins the lines
 * before directives are read (v0.1.236). A block comment in
 * the same gaps is skipped too and dyed Comment, splitting
 * the Keyword span around it; when the word is not a known
 * directive nothing is dyed here and the main loop rescans
 * the comment as usual. The word is read whole (letters,
 * digits, underscore), so include_next dyes whole instead
 * of stopping at the underscore.
 */
private fun scanCPlusPlusDirective(
    text: String,
    hashAt: Int,
    out: MutableList<PythonSpan>,
    directives: Set<String> = CPLUSPLUS_DIRECTIVES,
    headerWords: Set<String> = setOf(
        "include", "include_next", "import"
    )
): Int {
    val n = text.length
    // Offset just past a splice starting at [at], or -1.
    fun spliceEnd(at: Int): Int {
        if (at >= n || text[at] != '\\') return -1
        if (at + 1 < n && text[at + 1] == '\n') return at + 2
        if (at + 2 < n && text[at + 1] == '\r' &&
            text[at + 2] == '\n'
        ) return at + 3
        return -1
    }
    // Skip blanks, splices and block comments from [from];
    // comment spans collect into [pending] when it is given,
    // otherwise they dye straight into [out].
    fun skipGap(
        from: Int,
        pending: MutableList<PythonSpan>?
    ): Int {
        var k = from
        while (k < n) {
            val c = text[k]
            if (c == ' ' || c == '\t') {
                k++
                continue
            }
            val spliced = spliceEnd(k)
            if (spliced > 0) {
                k = spliced
                continue
            }
            if (c == '/' && k + 1 < n && text[k + 1] == '*') {
                val sink = pending ?: out
                k = scanJavaBlockComment(text, k, sink)
                continue
            }
            break
        }
        return k
    }
    val pending = ArrayList<PythonSpan>()
    var j = skipGap(hashAt + 1, pending)
    val wordStart = j
    val word = StringBuilder()
    while (j < n) {
        val c = text[j]
        if (isIdentPartAt(text, j) || c == '_') {
            word.append(c)
            j++
            continue
        }
        val spliced = spliceEnd(j)
        if (spliced > 0 && word.isNotEmpty()) {
            j = spliced
            continue
        }
        break
    }
    val name = word.toString()
    if (name !in directives) return hashAt + 1
    if (pending.isEmpty()) {
        out.add(PythonSpan(hashAt, j, PythonSpanKind.Keyword))
    } else {
        out.add(
            PythonSpan(hashAt, hashAt + 1, PythonSpanKind.Keyword)
        )
        out.addAll(pending)
        out.add(PythonSpan(wordStart, j, PythonSpanKind.Keyword))
    }
    if (name !in headerWords) return j
    val k = skipGap(j, null)
    if (k < n && text[k] == '<') {
        var m = k + 1
        while (m < n && text[m] != '>') {
            if (text[m] == '\n') break
            val spliced = spliceEnd(m)
            m = if (spliced > 0) spliced else m + 1
        }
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
 * Scan one C++ raw string whose prefix starts at [start]
 * and whose opening quote sits at [quoteAt] (v0.1.231):
 * R"delim( … )delim" with an optional u8 / u / U / L
 * prefix before the R. The delimiter is up to sixteen
 * chars with no space, paren or backslash in it; the body
 * may span lines and hold quotes freely. Returns the
 * offset just past the string, or [start] unchanged when
 * this is not a raw string at all (no '(' after the
 * delimiter), so the caller falls back to ordinary code.
 * An unclosed raw string runs to the end of the file.
 */
private fun scanCPlusPlusRawString(
    text: String,
    start: Int,
    quoteAt: Int,
    out: MutableList<PythonSpan>,
    suffix: Boolean = false
): Int {
    val n = text.length
    var j = quoteAt + 1
    while (j < n && text[j] != '(') {
        val c = text[j]
        if (c == ' ' || c == '\t' || c == '\n' || c == ')' ||
            c == '\\' || j - quoteAt > 16
        ) return start
        j++
    }
    if (j >= n) return start
    val delim = text.substring(quoteAt + 1, j)
    // Find the closer by hand: building it as a string
    // would load a paren literal and move the E2E dex
    // baseline, the same trap PythonSpan avoids.
    var at = text.indexOf(delim, j + 2)
    var end = n
    // An empty delimiter matches at every offset and
    // indexOf of it past the end returns the length, not
    // -1, so the at < n guard is what ends the search for
    // an unclosed empty-delimiter raw string (v0.1.245:
    // without it the scanner looped forever at EOF).
    while (at >= 0 && at < n) {
        val after = at + delim.length
        if (text[at - 1] == ')' && after < n && text[after] == '"') {
            end = after + 1
            break
        }
        at = text.indexOf(delim, at + 1)
    }
    // A user-defined literal suffix glued to the closing
    // quote dyes with the raw string (v0.1.282 affix audit).
    if (suffix && end < n) {
        while (end < n && (isIdentPartAt(text, end) ||
            text[end] == '_')) end++
    }
    out.add(PythonSpan(start, end, PythonSpanKind.String))
    return end
}

/**
 * Scan one C-family line comment starting at the first slash
 * at [slashAt] (v0.1.232): to the end of the line, except
 * that a backslash tight against the line break splices the
 * next line into the comment — translation phase two joins
 * the lines before comments are read, so the spliced line
 * is comment too, and it may splice again. Both LF and CRLF
 * line breaks splice; a backslash with spaces after it does
 * not. Returns the offset just past the comment.
 */
private fun scanSplicedLineComment(
    text: String,
    slashAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var j = slashAt
    while (true) {
        while (j < n && text[j] != '\n') j++
        var before = j - 1
        if (before >= slashAt && text[before] == '\r') before--
        if (j < n && j + 1 < n && before >= slashAt &&
            text[before] == '\\'
        ) {
            j++
            continue
        }
        break
    }
    out.add(PythonSpan(slashAt, j, PythonSpanKind.Comment))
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
 * of MT opening a .c / .cpp file says otherwise. Raw strings R"…(…)…" dye whole
 * (v0.1.231), delimiter and all, so a quote inside one
 * never ends it early; a digit separator in 1'000'000 is
 * not a char literal. A line comment whose line ends in a
 * backslash splices the next line in (v0.1.232).
 */
fun highlightCPlusPlus(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    var i = 0
    val n = text.length
    while (i < n) {
        val c = text[i]
        when {
            c == '/' && i + 1 < n && text[i + 1] == '/' -> {
                i = scanSplicedLineComment(text, i, out)
            }
            c == '/' && i + 1 < n && text[i + 1] == '*' -> {
                i = scanJavaBlockComment(text, i, out)
            }
            c == '"' -> {
                i = scanCPlusPlusString(text, i, out, true)
            }
            c == '\'' && i > 0 && text[i - 1].isDigit() &&
                i + 1 < n && text[i + 1].isDigit() -> {
                // A digit separator (1'000'000), not a char
                // literal (v0.1.231).
                i++
            }
            c == '\'' -> {
                i = scanJavaChar(text, i, out, suffix = true)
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
            isIdentStartAt(text, i) || c == '_' -> {
                var j = i
                while (j < n && (isIdentPartAt(text, j) || text[j] == '_')) j++
                val word = text.substring(i, j)
                if ((word == "R" || word == "u8R" || word == "uR" ||
                        word == "UR" || word == "LR") &&
                    j < n && text[j] == '"'
                ) {
                    val next = scanCPlusPlusRawString(
                        text, i, j, out, true
                    )
                    i = if (next == i) j else next
                } else {
                    if (word in CPLUSPLUS_KEYWORDS) {
                        out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                    }
                    i = j
                }
            }
            else -> i++
        }
    }
    return out
}

/** C keywords: the C11 set plus the C23 additions (bool,
 * true, false, nullptr, alignas, alignof, static_assert,
 * thread_local, constexpr, typeof, typeof_unqual, _BitInt,
 * _Decimal32 / 64 / 128). No C++ words here: class, template,
 * namespace, new, delete, private, public, typename, virtual,
 * friend, mutable, explicit, operator, this, try, catch,
 * throw, and, or, not stay plain identifiers in C. The
 * fixed-width integer types, size_t, ptrdiff_t and FILE
 * dye with them (v0.1.237); POSIX names (ssize_t, off_t,
 * pid_t) stay out.
 */
private val C_KEYWORDS = C_CHR_WORDS + setOf(
    "auto", "break", "case", "char", "const", "continue",
    "default", "do", "double", "else", "enum", "extern",
    "float", "for", "goto", "if", "inline", "int", "long",
    "register", "restrict", "return", "short", "signed",
    "sizeof", "static", "struct", "switch", "typedef",
    "union", "unsigned", "void", "volatile", "while",
    "_Bool", "_Complex", "_Imaginary",
    "_Alignas", "_Alignof", "_Atomic", "_Generic", "_Noreturn",
    "_Static_assert", "_Thread_local",
    "bool", "true", "false", "nullptr", "alignas", "alignof",
    "static_assert", "thread_local", "constexpr", "typeof",
    "typeof_unqual", "_BitInt", "_Decimal32", "_Decimal64",
    "_Decimal128",
    "int8_t", "int16_t", "int32_t", "int64_t",
    "uint8_t", "uint16_t", "uint32_t", "uint64_t",
    "intptr_t", "uintptr_t", "ptrdiff_t", "size_t", "FILE",
    // v0.1.241 case audit: the NULL macro, uppercase only
    "NULL"
,
    // v0.1.238 built-in functions
    "printf", "fprintf", "sprintf",
    "snprintf", "scanf", "fscanf", "sscanf", "malloc", "calloc",
    "realloc", "free", "memcpy", "memmove", "memset", "memcmp",
    "strlen", "strcpy", "strncpy", "strcat", "strcmp", "strncmp",
    "exit", "abort", "atoi", "atof", "abs", "puts", "putchar",
    "getchar", "fopen", "fclose", "fread", "fwrite", "fgets",
    // v0.1.252 error audit: non-local jump and signal
    // functions, the same class as exit and abort above
    "setjmp", "longjmp", "perror", "signal", "raise"
)

/**
 * Highlight C source in one linear pass: strings and char
 * literals first, then comments, then preprocessor directives,
 * then identifiers. A '//' inside a string is not a comment;
 * an escaped quote does not end a string; a string never spans
 * a bare line break — only a backslash at the end of the line
 * splices it onto the next one, which the shared string
 * scanner already does by skipping the backslash and the next
 * character; block comments do NOT nest — the first closing
 * mark ends them, like C++; a keyword inside a string, a
 * comment or a header name is never dyed. Numbers and type
 * names (size_t, FILE, Point) stay the default color — the
 * colors are provisional, copied from the Python set, until
 * a screenshot of MT opening a .c file says otherwise. The
 * string, directive, char and block-comment scanners are the
 * C/C++ ones reused as-is; only the keyword table is C-only.
 */
fun highlightC(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    var i = 0
    val n = text.length
    while (i < n) {
        val c = text[i]
        when {
            c == '/' && i + 1 < n && text[i + 1] == '/' -> {
                i = scanSplicedLineComment(text, i, out)
            }
            c == '/' && i + 1 < n && text[i + 1] == '*' -> {
                i = scanJavaBlockComment(text, i, out)
            }
            c == '"' -> {
                i = scanCPlusPlusString(text, i, out)
            }
            c == '\'' && i > 0 && text[i - 1].isDigit() &&
                i + 1 < n && text[i + 1].isDigit() -> {
                // A digit separator (1'000'000), not a char
                // literal (v0.1.231).
                i++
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
            isIdentStartAt(text, i) || c == '_' -> {
                var j = i
                while (j < n && (isIdentPartAt(text, j) || text[j] == '_')) j++
                val word = text.substring(i, j)
                if (word in C_KEYWORDS) {
                    out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                }
                i = j
            }
            else -> i++
        }
    }
    return out
}

/** Objective-C @ directive words: the @ plus the word dyes teal
 * as one span. Bare words (interface, end, property with no @)
 * are plain identifiers — only the @ form is a directive.
 * @import is the modules directive, @available the version check.
 */
private val OBJECTIVE_C_DIRECTIVES = setOf(
    "interface", "implementation", "end", "protocol",
    "property", "synthesize", "dynamic", "class",
    // v0.1.253 class audit: the package access directive,
    // the same class as public and private below
    "public", "private", "protected", "package",
    "optional", "required",
    "selector", "encode", "synchronized", "try", "catch",
    "finally", "throw", "autoreleasepool", "import", "available"
)

/** Objective-C keywords: the C11 set plus the ObjC words.
 * id / Class / SEL are clang built-in types (int SEL = 1 is a
 * redefinition even with no headers); IBOutlet / IBAction are
 * lexer keywords; __strong / __weak / __autoreleasing /
 * __unsafe_unretained are the ARC ownership qualifiers (lexer
 * keywords with ARC off too). self / super / instancetype / in /
 * out / inout / byref / bycopy / oneway are contextual keywords
 * (a file-scope variable named in compiles, but self cannot be
 * redeclared inside a method and in is the for...in keyword) —
 * dyed by convention. nil / YES / NO are objc.h macros and
 * NSString is a Foundation class, not compiler keywords at all
 * (id x = nil does not even compile with no headers), but every
 * real .m imports Foundation, so they dye teal by dispatch —
 * the Python built-ins precedent. The common Foundation
 * type names dye with NSString since v0.1.237 (BOOL,
 * NSInteger, NSUInteger, CGFloat and the everyday
 * collection / value classes); IMP / Nil / nonatomic /
 * strong / IBOutletCollection / try / class are plain
 * identifiers and stay out of this table.
 */
private val OBJECTIVE_C_KEYWORDS = OBJECTIVE_C_REGEX_WORDS +
    OBJECTIVE_C_MEDIASESSION_WORDS + setOf(
    "auto", "break", "case", "char", "const", "continue",
    "default", "do", "double", "else", "enum", "extern",
    "float", "for", "goto", "if", "inline", "int", "long",
    "register", "restrict", "return", "short", "signed",
    "sizeof", "static", "struct", "switch", "typedef",
    "union", "unsigned", "void", "volatile", "while",
    "_Bool", "_Complex", "_Imaginary",
    "_Alignas", "_Alignof", "_Atomic", "_Generic", "_Noreturn",
    "_Static_assert", "_Thread_local",
    "id", "Class", "SEL",
    "IBOutlet", "IBAction",
    "__strong", "__weak", "__autoreleasing", "__unsafe_unretained",
    "self", "super", "instancetype",
    "in", "out", "inout", "byref", "bycopy", "oneway",
    "nil", "YES", "NO", "NULL", "NSString",
    "nullable", "nonnull", "null_unspecified", "__kindof",
    "__covariant", "__contravariant",
    "_Nullable", "_Nonnull", "_Null_unspecified",
    "BOOL", "NSInteger", "NSUInteger", "CGFloat",
    "NSArray", "NSDictionary", "NSSet", "NSNumber",
    "NSData", "NSObject", "NSURL", "NSDate", "NSError"
,
    // v0.1.238 built-in functions
    "NSLog",
    // v0.1.252 error audit: the exception class, the
    // same class as NSError above
    "NSException",
    // v0.1.254 function audit: inline and export
    // declaration macros, the same Foundation class
    // as nil and NSLog above
    "NS_INLINE", "FOUNDATION_EXPORT", "OBJC_EXPORT",
    // v0.1.255 variable audit: the block storage
    // qualifier beside __weak and __strong above,
    // the interface-builder declaration macros
    // beside IBOutlet above, and the typeof
    // declaration forms the C table already dyes
    "__block", "IBInspectable", "IB_DESIGNABLE",
    "typeof", "__typeof__", "__auto_type"
)

/** The preprocessor words that take a header name in ObjC:
 * #include, #include_next and #import all dye the
 * angle-bracket / quoted name green (v0.1.236).
 */
private val OBJECTIVE_C_HEADER_WORDS = setOf(
    "include", "include_next", "import"
)

/** C++-only keywords, dyed only in .mm (ObjC++) files: in a .m
 * file these are plain identifiers (int class = 1 compiles), in
 * a .mm file they are keywords (it does not). Every word here was
 * checked both ways against clang 18.1.3 (-x objective-c++
 * -fsyntax-only must fail as a variable name, -x objective-c
 * -fsyntax-only must pass). Left out on purpose: asm is a GNU
 * extension keyword in both modes, not C++-only; concept /
 * consteval / constinit / requires are C++20 keywords that still
 * compile as variable names under the default standard, so they
 * stay plain here (the .cpp table dyes them — a known mismatch,
 * to be unified once the standard version is pinned). The
 * coroutine / char*_t / override / final words dye here like
 * the .cpp table (v0.1.233).
 */
private val OBJECTIVE_C_CPP_KEYWORDS = setOf(
    "alignas", "alignof", "and", "and_eq", "bitand",
    "bitor", "bool", "catch", "class", "compl",
    "constexpr", "decltype",
    "delete", "dynamic_cast", "explicit", "export", "false",
    "friend", "mutable", "namespace", "new", "noexcept",
    "not", "not_eq", "nullptr", "operator", "or", "or_eq",
    "private", "protected", "public", "reinterpret_cast",
    "static_assert", "static_cast", "template",
    "this", "thread_local", "throw", "true", "try", "typeid",
    "typename", "using", "virtual", "xor", "xor_eq",
    "co_await",
    "co_return", "co_yield", "char8_t", "char16_t", "char32_t",
    "wchar_t", "const_cast", "override", "final"
)

/**
 * Scan the parenthesised type after @encode / @protocol, starting
 * at the '(' at [parenAt]. Every identifier word inside dyes
 * Keyword: the type name itself (Point in @encode(struct Point),
 * Greetable in @protocol(Greetable)) as well as the keywords that
 * were already going to dye (int, const, char). Nested parens
 * count by depth, so @encode(int (*)(void)) dyes int and void.
 * Returns the offset just past the matching close paren, or
 * [parenAt] when there is none on this line — the scan never
 * crosses a line break (the same discipline as the string
 * scanner), so an unterminated @encode never swallows the code
 * after it, and the caller then falls back to the ordinary scan.
 */
private fun scanObjectiveCTypeParens(
    text: String,
    parenAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var depth = 0
    var j = parenAt
    var end = -1
    // Scan cap (v0.1.265 fuzz audit): an unclosed paren
    // rescanned to the line end per @encode, so a long
    // line of them was quadratic. Past the cap the
    // contents scan as ordinary code instead.
    while (j < n && text[j] != '\n' && j - parenAt <= 2048) {
        when (text[j]) {
            '(' -> depth++
            ')' -> {
                depth--
                if (depth == 0) {
                    end = j
                    break
                }
            }
        }
        j++
    }
    if (end < 0) return parenAt
    var k = parenAt + 1
    while (k < end) {
        val c = text[k]
        if (isIdentStartAt(text, k) || c == '_') {
            var m = k
            while (m < end && (isIdentPartAt(text, m) || text[m] == '_')) m++
            out.add(PythonSpan(k, m, PythonSpanKind.Keyword))
            k = m
        } else {
            k++
        }
    }
    return end + 1
}

/**
 * Highlight Objective-C source in one linear pass: @ strings
 * and char literals first, then comments, then @ directives,
 * then preprocessor directives, then identifiers. An @ string
 * dyes from the quote (the @ itself stays plain, like the L in
 * a C wide string); a @ in front of a digit, a bracket or a
 * paren is a boxed literal (@42, @[...], @{...}, @(expr)) — the
 * @ itself is plain and the rest scans as usual, so the digits
 * stay plain, the strings inside a boxed collection still dye
 * green and the code inside @(expr) still colors; a '//' inside
 * a string is not a comment; an escaped quote does not end a
 * string; an @ string never spans a bare line break — only a
 * backslash at the end of the line splices it onto the next
 * one, which the shared string scanner already does by
 * skipping the backslash and the next character; block
 * comments do NOT nest — the first closing mark ends them,
 * like C++; a keyword inside a string, a comment or a header
 * name is never dyed; @selector(...) / @encode(...) contents
 * scan as ordinary code, so a C keyword inside one (int in
 * @encode(int)) dyes — and the type names inside @encode(...) /
 * @protocol(...) parens dye too (Point in @encode(struct Point),
 * Greetable in @protocol(Greetable)), because the parens hold a
 * type, not an expression: @selector(...) holds a method name and
 * @available(...) holds a version list, so their parens stay
 * ordinary code. Numbers and type names (NSObject, size_t, FILE,
 * Point) stay the default color — the colors are provisional,
 * copied from the Python set, until a screenshot of MT opening
 * a .m file says otherwise.
 * The string, directive, char and block-comment scanners are
 * the C/C++ ones reused as-is; only the keyword table, the
 * directive table and the @ handling are ObjC-only. [cpp] is true
 * for .mm (ObjC++) files: the C++-only keywords dye too. A .m
 * file passes false, so class / template / namespace / bool /
 * true / false / try / catch / throw stay plain there, exactly
 * as clang treats them.
 */
fun highlightObjectiveC(text: String, cpp: Boolean = false): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    var i = 0
    val n = text.length
    while (i < n) {
        val c = text[i]
        when {
            c == '/' && i + 1 < n && text[i + 1] == '/' -> {
                i = scanSplicedLineComment(text, i, out)
            }
            c == '/' && i + 1 < n && text[i + 1] == '*' -> {
                i = scanJavaBlockComment(text, i, out)
            }
            c == '@' -> {
                if (i + 1 < n && text[i + 1] == '"') {
                    i = scanCPlusPlusString(text, i + 1, out)
                } else if (i + 1 < n && isIdentStartAt(text, i + 1)) {
                    var j = i + 1
                    while (j < n && (isIdentStartAt(text, j) ||
                        isIdentMarkAt(text, j))) j++
                    val word = text.substring(i + 1, j)
                    if (word in OBJECTIVE_C_DIRECTIVES) {
                        out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                        var next = j
                        if (word == "encode" || word == "protocol") {
                            var k = j
                            while (k < n && (text[k] == ' ' || text[k] == '\t')) k++
                            if (k < n && text[k] == '(') {
                                val after = scanObjectiveCTypeParens(text, k, out)
                                if (after != k) next = after
                            }
                        }
                        i = next
                    } else if (word in OBJECTIVE_C_KEYWORDS) {
                        // Boxed literal word (@YES / @NO in
                        // a collection literal, v0.1.259):
                        // the word dyes, the @ stays plain
                        // like the other boxed forms.
                        out.add(PythonSpan(i + 1, j, PythonSpanKind.Keyword))
                        i = j
                    } else {
                        i = j
                    }
                } else {
                    i++
                }
            }
            c == '"' -> {
                i = scanCPlusPlusString(text, i, out, cpp)
            }
            c == '\'' && i > 0 && text[i - 1].isDigit() &&
                i + 1 < n && text[i + 1].isDigit() -> {
                // A digit separator (1'000'000), not a char
                // literal (v0.1.231).
                i++
            }
            c == '\'' -> {
                i = scanJavaChar(text, i, out, suffix = cpp)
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
                    i = scanCPlusPlusDirective(
                        text, i, out,
                        CPLUSPLUS_DIRECTIVES + "import", OBJECTIVE_C_HEADER_WORDS
                    )
                } else {
                    i++
                }
            }
            isIdentStartAt(text, i) || c == '_' -> {
                var j = i
                while (j < n && (isIdentPartAt(text, j) || text[j] == '_')) j++
                val word = text.substring(i, j)
                if (cpp && (word == "R" || word == "u8R" ||
                        word == "uR" || word == "UR" ||
                        word == "LR") &&
                    j < n && text[j] == '"'
                ) {
                    val next = scanCPlusPlusRawString(
                        text, i, j, out, true
                    )
                    // The raw string body is not code: jump
                    // past it whole (v0.1.245: the i = j
                    // below used to overwrite this and the
                    // body was rescanned as code, dyeing
                    // keywords inside the string).
                    i = if (next == i) j else next
                } else if (word in OBJECTIVE_C_KEYWORDS) {
                    out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                    i = j
                } else if (cpp && word in OBJECTIVE_C_CPP_KEYWORDS) {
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

/** Assembly instruction mnemonics: the verified union
 * across AArch64, ARM32, x86 / x86-64 and RISC-V — 3575 words
 * in this set (630 from v0.1.148, 95 new RISC-V words from
 * v0.1.149, 4 new A64 conditional-compare words from
 * v0.1.153: ccmp / ccmn / fccmp / fccmpe, 38 new x86
 * conditional words from v0.1.154: cmovc / setc / jc and
 * 35 more alias spellings, 37 new x87 words from v0.1.155:
 * faddp / fcom / fcmovb and 34 more — fcmov has 13 spellings,
 * 8 plain + 5 aliases, 44 more x87 words from v0.1.156:
 * finit / fprem / flds and 41 more — control /
 * environment 21, transcendental 7, AT&T
 * memory-suffixed 16, 420 more SIMD words from v0.1.157:
 * addps / cvtsi2ss / vaddps and 427 more — SSE 44,
 * SSE2 101, SSE3 14, SSSE3 16, SSE4 50, AVX 81,
 * AVX2 114, 182 more NEON words from v0.1.158:
 * addv / fmla / ld1 and 179 more — NEON integer
 * 82, NEON shift 41, NEON compare 13, NEON float
 * 36, NEON load/store 12, NEON move 3, 5 more
 * BMI / PCLMUL words from v0.1.159: bzhi /
 * pclmulhqhqdq and 3 more — BMI2 1, PCLMULQDQ
 * aliases 4, 83 more FMA / CET words from
 * v0.1.160: vfmadd132pd / endbr64 and 81 more
 * — FMA3 48, FMA4 20, CET 15, 54 more
 * system-level / extension words from
 * v0.1.161: encls / tilezero and 52 more
 * — SGX 3, TSX 4, AMX 10, KL 11, VNNI 4,
 * GFNI 3, XSAVE64 4, SMAP 2, WAITPKG 3,
 * MOVDIR 2, ENQCMD 2, SERIALIZE 1, CLDEMOTE 1,
 * WBNOINVD 1, PCONFIG 1, MONITORX 2, 266 more
 * SVE / SVE2 words from v0.1.162: ptrue /
 * ld1b and 264 more — predicate 6, count
 * 15, inc/dec 20, while 8, brk 10,
 * vector-length 3, misc 2, integer 27,
 * float 10, load/store 61, dot 3, i8mm 3,
 * complex 4, abs-diff 10, widening 30,
 * shift 14, bit 8, SHA512 4, SM4 2, SHA3 1,
 * bitperm 2, misc 9, LD1RO 4, LD1RQ 4,
 * BF16 4, BF16p1 2 — AES and SHA2 add
 * nothing, already in the table), 12 more
 * SME / SME2 words from v0.1.163: smopa /
 * luti2 and 10 more — state 2, ZA 2,
 * outer-product 4, SME2 outer-product
 * 2, lookup 2), 1 more SME2 word from
 * v0.1.164: addha (the one SME2 word
 * v0.1.163 missed), 640 more A64 words
 * from v0.1.165: the whole A64 general
 * group re-scanned against the ARM
 * manual (probe-a64gen.py,
 * verified-table-a64gen.txt) — atomic /
 * load-store / system / MOPS / GCS /
 * LS64 / MTE, NEON, SVE and SME words
 * the earlier probes missed (cas / cpye /
 * sm3ss1 / braa / ld64b and 635 more), 38 more
 * SME2 multi-vector words from v0.1.166
 * (probe-sme2.py, verified-table-sme2.txt) —
 * outer-product / dot-product / FP8
 * conversion / narrowing / unpack / widening
 * multiply-accumulate (smops / svdot /
 * f1cvt / sqcvt / sunpk / usmlall and
 * 32 more), 43 more words left over from
 * v0.1.165 (probe-leftovers.py,
 * verified-table-leftovers.txt) — QV
 * reductions / wide add-sub / indexed dot /
 * pointer arithmetic / non-temporal gathers /
 * FP8 narrow / indexed dup / reverse /
 * predicate select / range prefetch / branch
 * record / feature check (addqv / saddwb /
 * sudot / madpt / ldnt1sb / fcvtnb / dupq and
 * 36 more), 71 more words the new toolchain
 * (clang 21, NDK r30) could assemble from
 * v0.1.168 (probe-newclang.py,
 * verified-table-newclang.txt) — CBB/CBH
 * branches / LDT/STT atomics / MOP4 /
 * TMOPA / AES multi-vector / pointer auth
 * (cbble / ldtadd / smop4a / ftmopa /
 * aesemc / apas and 65 more), 11 more words
 * the new toolchain (clang 23.0.1, NDK r31
 * Beta 1) could assemble from v0.1.172
 * (probe-r31.py,
 * verified-table-r31.txt) — LSCP
 * load-acquire pairs / GCIE GICv5 CPU
 * interface / HINT aliases (ldap / gic /
 * gcsb / psb / shuh and 6 more), 26 more
 * RISC-V Zba / Zbb words from v0.1.173
 * (probe-riscv173.py,
 * verified-table-zbazbb.txt) — sh1add /
 * add.uw / cpop / sext.b and 22 more, 10 more
 * RISC-V Zbc / Zbs words from v0.1.174
 * (probe-riscv174.py,
 * verified-table-zbczbs.txt) — clmul /
 * bset / bclr and 7 more, 8 more
 * RISC-V Zbk* words from v0.1.175
 * (probe-riscv175.py,
 * verified-table-zbk.txt) — pack /
 * brev8 / xperm8 and 5 more, 29 more
 * RISC-V Zk* words from v0.1.176
 * (probe-riscv176.py,
 * verified-table-zk.txt) — aes64es /
 * sha256sum0 / sm4ed and 26 more, 2 more
 * RISC-V Zicond words from v0.1.177
 * (probe-riscv177.py,
 * verified-table-zicond.txt) — czero.eqz /
 * czero.nez, 58 more
 * A32 VFP words from v0.1.178
 * (probe-a32vfp178.py,
 * verified-table-a32vfp.txt) — vadd.f32 /
 * vcmp.f32 / vcvt.f32.f64 and 55 more, 28 more
 * A32 ARMv8 FP words from v0.1.179
 * (probe-a32armv8fp179.py,
 * verified-table-a32armv8fp179.txt) — vrintz.f32 /
 * vselge.f32 / vminnm.f32 and 25 more, 64 more
 * A32 NEON words from v0.1.180
 * (probe-a32neon180.py,
 * verified-table-a32neon180.txt) — vadd.i8 /
 * vld1.8 / vshl.s8 and 61 more, 66 more
 * A32 NEON words from v0.1.181
 * (probe-a32neon181.py,
 * verified-table-a32neon181.txt) — vrev16.8 /
 * vdup.8 / vqadd.s8 and 60 more, 36 more
 * A32 VFP transfer / system words from v0.1.182
 * (probe-a32vfp182.py,
 * verified-table-a32vfp182.txt) — vldr.32 /
 * vldm.32 / vpush.32 and 21 more, 8 more
 * x86 MPX words from v0.1.183
 * (probe-mpx183.py,
 * verified-table-mpx183.txt) — bndmk /
 * bndmov / bndcl and 5 more (the GAS track
 * has authority over the MPX family only;
 * MPX is a retired extension — dye only,
 * do not recommend), plus
 * 1211 dotted words (635 RISC-V + 108 A32 VFP + 124 A32 NEON
 * + 343 A32 remainder + 1 v0.1.227 straggler) in
 * [ASSEMBLY_DOTTED_MNEMONICS], 4786 words all together,
 * every one assembled as a real instruction against
 * clang 18.1.3 or GNU as 2.42 (probe-asm.py, probe-riscv.py,
 * probe-riscv173.py, probe-mpx183.py),
 * and clang 21.0.0 (NDK r30) for the v0.1.168 words
 * (probe-newclang.py) and the v0.1.174 words
 * (probe-riscv174.py) and the v0.1.175 words
 * (probe-riscv175.py) and the v0.1.176 words
 * (probe-riscv176.py) and the v0.1.177 words
 * (probe-riscv177.py) and the v0.1.178 words
 * (probe-a32vfp178.py) and the v0.1.179 words
 * (probe-a32armv8fp179.py) and the v0.1.180 words
 * (probe-a32neon180.py) and the v0.1.181 words
 * (probe-a32neon181.py) and the v0.1.182 words
 * (probe-a32vfp182.py) and the v0.1.186 words
 * (probe-zfa186.py) and the v0.1.197 words
 * (probe-zimop197.py) and the v0.1.198 words
 * (probe-zicache198.py) and the v0.1.200 words
 * (probe-zvfh200.py) and the v0.1.201 words
 * (probe-bf16201.py) and the v0.1.202 words
 * (probe-svinval202.py) and the v0.1.203 words
 * (probe-h203.py) and the v0.1.204 words
 * (probe-cfi204.py) and the v0.1.205 words
 * (probe-csr205.py) and the v0.1.206 words
 * (probe-pseudo206.py) and the v0.1.207 words
 * (probe-c207.py) and the v0.1.208 words
 * (probe-avx512208.py) and the v0.1.209 words
 * (probe-avx512209.py) and the v0.1.210 words
 * (probe-avx512210.py) and the v0.1.211 words
 * (probe-avx512211.py) and the v0.1.212 words
 * (probe-avx512212.py) and the v0.1.213 words
 * (probe-avx512213.py) and the v0.1.214 words
 * (probe-avx512214.py) and the v0.1.215 words
 * (probe-avx512215.py) and the v0.1.216 words
 * (probe-avx512216.py), and clang 23.0.1 (NDK r31
 * Beta 1) for the v0.1.172 words
 * (probe-r31.py).
 * The groups are only comments; lookup is one set.
 * Left out on purpose: bnv (branch never, deprecated,
 * clang rejects it — the bare A32 word; the dotted A64 form
 * b.nv is a different thing and assembles, cond 0xF). bc is in
 * here as the stem of bc.<cond>: all 18 bc.<cond> assemble
 * (+hbc only, probe-a64gen.py), so bc.eq dyes whole since
 * v0.1.184 (the b.cond branch takes bc too); a bare bc never
 * assembles, so it still over-dyes — a known small flaw.
 * Of the 52 SME2 multi-vector words, 38 went
 * in this version; the 12 MOP4 words (smop4a and
 * friends) and the 6 TMOPA words (ftmopa and
 * friends) went in too, in v0.1.168, once the
 * probe moved to clang 21 (NDK r30) — clang 18
 * did not know the MOP4 words and the TMOPA
 * operand form was unknown to it. Of the 68
 * words clang 18 could not assemble, 53 more
 * went in v0.1.168 (CBB/CBH, LDT/STT
 * atomics, bfscale, expand, fmmla and
 * friends); 11 more went in v0.1.172
 * (ldap / gic / gcsb / psb / shuh and
 * friends) once the probe moved to clang
 * 23.0.1 (NDK r31 Beta 1), and the 4 left
 * (autibza / pacibza, cmlo / cmls) stay out
 * until the toolchain catches up too.
 * The Intel-syntax d-suffixed
 * string ops (insd / lodsd / outsd / scasd / stosd —
 * AT&T uses the l forms, which are in here), and
 * iretd (Intel name for iret, which is in here) and
 * pause (a Zihintpause extension word, not in G;
 * the x86 pause in here already dyes it).
 * The dotted RISC-V mnemonics (fence.i, c.addi,
 * vadd.vv, lr.w, fadd.s and friends) live in
 * [ASSEMBLY_DOTTED_MNEMONICS] instead, because the
 * word scanner never includes a dot — they dye as one
 * span through the dotted check in [highlightAssembly].
 * Case-insensitive at the use site: the highlighter
 * lowercases the word before looking it up, because
 * GAS accepts MOV / Mov just like mov. (RISC-V
 * registers are the exception — clang rejects A0 —
 * but the shared scanner cannot tell the arch apart,
 * so a capital register still dyes; a known small flaw.)
 * For the same reason, a bare condition code that is
 * also an x86 register name (al is the low byte of
 * eax, cs is the code segment) used to dye as a register —
 * so `ccmp x0, x1, #0, al` dyed its al, while eq /
 * ne / ge / le stay plain. Since v0.1.184 the register
 * branch asks [isAlCsConditionCode] first: on a line whose
 * mnemonic takes a condition-code operand, the bare al / cs
 * stays plain; anywhere else (mov al, 1, setc %al, push cs)
 * it still dyes.
 */
private val ASSEMBLY_MNEMONICS = setOf(
    // A64 通用 (1474)
    "abs", "adc", "adclb", "adclt", "adcs", "add", "addg", "addha",
    "addhn", "addhn2", "addhnb", "addhnt", "addp", "addpl", "addpt", "addqv",
    "adds", "addspl", "addsvl", "addv", "addva", "addvl", "adr", "adrp",
    "aesd", "aesdimc", "aese", "aesemc", "aesimc", "aesmc", "and", "andqv",
    "ands", "andv", "apas", "asr", "asrd", "asrr", "asrv", "at",
    "autda", "autdb", "autdza", "autdzb", "autia", "autia1716", "autia171615", "autiasp",
    "autiasppc", "autiasppcr", "autiaz", "autib", "autib1716", "autib171615", "autibsp", "autibsppc",
    "autibsppcr", "autibz", "autiza", "autizb", "axflag", "b", "bc", "bcax",
    "bdep", "bext", "bf1cvt", "bf1cvtl", "bf2cvt", "bf2cvtl", "bfadd", "bfclamp",
    "bfcvt", "bfcvtn", "bfcvtn2", "bfcvtnt", "bfdot", "bfi", "bfm", "bfmax",
    "bfmaxnm", "bfmin", "bfminnm", "bfmla", "bfmlalb", "bfmlalt", "bfmlslb", "bfmlslt",
    "bfmmla", "bfmop4a", "bfmop4s", "bfmopa", "bfmops", "bfmul", "bfscale", "bfsub",
    "bftmopa", "bfvdot", "bfxil", "bgrp", "bic", "bics", "bif", "bit",
    "bl", "blr", "blraa", "blraaz", "blrab", "blrabz", "bmopa", "bmops",
    "br", "braa", "braaz", "brab", "brabz", "brb", "brk", "brka",
    "brkas", "brkb", "brkbs", "brkn", "brkns", "brkpa", "brkpas", "brkpb",
    "brkpbs", "bsl", "bsl1n", "bsl2n", "bti", "cadd", "cas", "casa",
    "casab", "casah", "casal", "casalb", "casalh", "casb", "cash", "casl",
    "caslb", "caslh", "casp", "caspa", "caspal", "caspl", "cbble", "cbblo",
    "cbbls", "cbblt", "cbge", "cbhle", "cbhlo", "cbhls", "cbhlt", "cbhs",
    "cble", "cblo", "cbls", "cblt", "cbnz", "cbz", "ccmn", "ccmp",
    "cdot", "cfinv", "cfp", "chkfeat", "cinc", "cinv", "clasta", "clastb",
    "clrbhb", "clrex", "cls", "clz", "cmeq", "cmge", "cmgt", "cmhi",
    "cmhs", "cmla", "cmle", "cmlt", "cmn", "cmp", "cmpeq", "cmpge",
    "cmpgt", "cmphi", "cmphs", "cmple", "cmplo", "cmpls", "cmplt", "cmpne",
    "cmpp", "cmtst", "cneg", "cnot", "cnt", "cntb", "cntd", "cnth",
    "cntp", "cntw", "compact", "cosp", "cpp", "cpy", "cpye", "cpyen",
    "cpyern", "cpyert", "cpyertn", "cpyertrn", "cpyertwn", "cpyet", "cpyetn", "cpyetrn",
    "cpyetwn", "cpyewn", "cpyewt", "cpyewtn", "cpyewtrn", "cpyewtwn", "cpyfe", "cpyfen",
    "cpyfern", "cpyfert", "cpyfertn", "cpyfertrn", "cpyfertwn", "cpyfet", "cpyfetn", "cpyfetrn",
    "cpyfetwn", "cpyfewn", "cpyfewt", "cpyfewtn", "cpyfewtrn", "cpyfewtwn", "cpyfm", "cpyfmn",
    "cpyfmrn", "cpyfmrt", "cpyfmrtn", "cpyfmrtrn", "cpyfmrtwn", "cpyfmt", "cpyfmtn", "cpyfmtrn",
    "cpyfmtwn", "cpyfmwn", "cpyfmwt", "cpyfmwtn", "cpyfmwtrn", "cpyfmwtwn", "cpyfp", "cpyfpn",
    "cpyfprn", "cpyfprt", "cpyfprtn", "cpyfprtrn", "cpyfprtwn", "cpyfpt", "cpyfptn", "cpyfptrn",
    "cpyfptwn", "cpyfpwn", "cpyfpwt", "cpyfpwtn", "cpyfpwtrn", "cpyfpwtwn", "cpym", "cpymn",
    "cpymrn", "cpymrt", "cpymrtn", "cpymrtrn", "cpymrtwn", "cpymt", "cpymtn", "cpymtrn",
    "cpymtwn", "cpymwn", "cpymwt", "cpymwtn", "cpymwtrn", "cpymwtwn", "cpyp", "cpypn",
    "cpyprn", "cpyprt", "cpyprtn", "cpyprtrn", "cpyprtwn", "cpypt", "cpyptn", "cpyptrn",
    "cpyptwn", "cpypwn", "cpypwt", "cpypwtn", "cpypwtrn", "cpypwtwn", "crc32b", "crc32cb",
    "crc32ch", "crc32cw", "crc32cx", "crc32h", "crc32w", "crc32x", "csdb", "csel",
    "cset", "csetm", "csinc", "csinv", "csneg", "ctermeq", "ctermne", "ctz",
    "dc", "dcps1", "dcps2", "dcps3", "decb", "decd", "dech", "decp",
    "decw", "dfb", "dgh", "dmb", "drps", "dsb", "dup", "dupm",
    "dupq", "dvp", "eon", "eor", "eor3", "eorbt", "eorqv", "eors",
    "eortb", "eorv", "eret", "eretaa", "eretab", "esb", "expand", "ext",
    "extq", "extr", "f1cvt", "f1cvtl", "f1cvtlt", "f2cvt", "f2cvtl", "f2cvtlt",
    "fabd", "fabs", "facge", "facgt", "facle", "faclt", "fadd", "fadda",
    "faddqv", "faddv", "famax", "famin", "fcadd", "fccmp", "fccmpe", "fclamp",
    "fcmeq", "fcmge", "fcmgt", "fcmla", "fcmle", "fcmlt", "fcmne", "fcmp",
    "fcmpe", "fcmuo", "fcpy", "fcsel", "fcvt", "fcvtas", "fcvtau", "fcvtl",
    "fcvtl2", "fcvtlt", "fcvtms", "fcvtmu", "fcvtn", "fcvtn2", "fcvtnb", "fcvtns",
    "fcvtnt", "fcvtnu", "fcvtps", "fcvtpu", "fcvtx", "fcvtxn", "fcvtxn2", "fcvtxnt",
    "fcvtzs", "fcvtzu", "fdiv", "fdot", "fdup", "fexpa", "firstp", "fjcvtzs",
    "flogb", "fmad", "fmadd", "fmax", "fmaxnm", "fmaxnmp", "fmaxnmqv", "fmaxnmv",
    "fmaxp", "fmaxqv", "fmaxv", "fmin", "fminnm", "fminnmp", "fminnmqv", "fminnmv",
    "fminp", "fminqv", "fminv", "fmla", "fmlal", "fmlal2", "fmlalb", "fmlallbb",
    "fmlallbt", "fmlalltb", "fmlalltt", "fmlalt", "fmls", "fmlsl", "fmlsl2", "fmlslb",
    "fmlslt", "fmmla", "fmop4a", "fmop4s", "fmopa", "fmops", "fmov", "fmsb",
    "fmsub", "fmul", "fmulx", "fneg", "fnmad", "fnmadd", "fnmla", "fnmls",
    "fnmsb", "fnmsub", "fnmul", "frecpe", "frecps", "frecpx", "frint32x", "frint32z",
    "frint64x", "frint64z", "frinta", "frinti", "frintm", "frintn", "frintp", "frintx",
    "frintz", "frsqrte", "frsqrts", "fsqrt", "fsub", "ftmad", "ftmopa", "ftsmul",
    "ftssel", "fvdot", "fvdotb", "fvdott", "gcsb", "gcspopcx", "gcspopm", "gcspopx",
    "gcspushm", "gcspushx", "gcsss1", "gcsss2", "gcsstr", "gcssttr", "gic", "gicr",
    "gmi", "gsb", "hint", "hinte", "histcnt", "histseg", "hlt", "hvc",
    "ic", "incb", "incd", "inch", "incp", "incw", "index", "ins",
    "insr", "irg", "isb", "lasta", "lastb", "lastp", "ld1", "ld1b",
    "ld1d", "ld1h", "ld1q", "ld1r", "ld1rb", "ld1rd", "ld1rh", "ld1rob",
    "ld1rod", "ld1roh", "ld1row", "ld1rqb", "ld1rqd", "ld1rqh", "ld1rqw", "ld1rsb",
    "ld1rsh", "ld1rsw", "ld1rw", "ld1sb", "ld1sh", "ld1sw", "ld1w", "ld2",
    "ld2b", "ld2d", "ld2h", "ld2r", "ld2w", "ld3", "ld3b", "ld3d",
    "ld3h", "ld3q", "ld3r", "ld3w", "ld4", "ld4b", "ld4d", "ld4h",
    "ld4r", "ld4w", "ld64b", "ldadd", "ldadda", "ldaddab", "ldaddah", "ldaddal",
    "ldaddalb", "ldaddalh", "ldaddb", "ldaddh", "ldaddl", "ldaddlb", "ldaddlh", "ldap",
    "ldap1", "ldapp", "ldapr", "ldaprb", "ldaprh", "ldapur", "ldapurb", "ldapurh",
    "ldapursb", "ldapursh", "ldapursw", "ldar", "ldarb", "ldarh", "ldatxr", "ldaxp",
    "ldaxr", "ldaxrb", "ldaxrh", "ldclr", "ldclra", "ldclrab", "ldclrah", "ldclral",
    "ldclralb", "ldclralh", "ldclrb", "ldclrh", "ldclrl", "ldclrlb", "ldclrlh", "ldeor",
    "ldeora", "ldeorab", "ldeorah", "ldeoral", "ldeoralb", "ldeoralh", "ldeorb", "ldeorh",
    "ldeorl", "ldeorlb", "ldeorlh", "ldff1b", "ldff1d", "ldff1h", "ldff1sb", "ldff1sh",
    "ldff1sw", "ldff1w", "ldg", "ldgm", "ldiapp", "ldlar", "ldlarb", "ldlarh",
    "ldnf1b", "ldnf1d", "ldnf1h", "ldnf1sb", "ldnf1sh", "ldnf1sw", "ldnf1w", "ldnp",
    "ldnt1b", "ldnt1d", "ldnt1h", "ldnt1sb", "ldnt1sh", "ldnt1sw", "ldnt1w", "ldp",
    "ldpsw", "ldr", "ldraa", "ldrab", "ldrb", "ldrh", "ldrsb", "ldrsh",
    "ldrsw", "ldset", "ldseta", "ldsetab", "ldsetah", "ldsetal", "ldsetalb", "ldsetalh",
    "ldsetb", "ldseth", "ldsetl", "ldsetlb", "ldsetlh", "ldsmax", "ldsmaxa", "ldsmaxab",
    "ldsmaxah", "ldsmaxal", "ldsmaxalb", "ldsmaxalh", "ldsmaxb", "ldsmaxh", "ldsmaxl", "ldsmaxlb",
    "ldsmaxlh", "ldsmin", "ldsmina", "ldsminab", "ldsminah", "ldsminal", "ldsminalb", "ldsminalh",
    "ldsminb", "ldsminh", "ldsminl", "ldsminlb", "ldsminlh", "ldtadd", "ldtadda", "ldtaddal",
    "ldtaddl", "ldtclr", "ldtclra", "ldtclral", "ldtclrl", "ldtnp", "ldtp", "ldtr",
    "ldtrb", "ldtrh", "ldtrsb", "ldtrsh", "ldtrsw", "ldtset", "ldtseta", "ldtsetal",
    "ldtsetl", "ldtxr", "ldumax", "ldumaxa", "ldumaxab", "ldumaxah", "ldumaxal", "ldumaxalb",
    "ldumaxalh", "ldumaxb", "ldumaxh", "ldumaxl", "ldumaxlb", "ldumaxlh", "ldumin", "ldumina",
    "lduminab", "lduminah", "lduminal", "lduminalb", "lduminalh", "lduminb", "lduminh", "lduminl",
    "lduminlb", "lduminlh", "ldur", "ldurb", "ldurh", "ldursb", "ldursh", "ldursw",
    "ldxp", "ldxr", "ldxrb", "ldxrh", "lsl", "lslr", "lslv", "lsr",
    "lsrr", "lsrv", "luti2", "luti4", "mad", "madd", "maddpt", "madpt",
    "match", "mlapt", "mneg", "mov", "movi", "movk", "movn", "movprfx",
    "movz", "mrrs", "mrs", "msb", "msr", "msrr", "msub", "msubpt",
    "mul", "mvn", "mvni", "nand", "nands", "nbsl", "neg", "negs",
    "ngc", "ngcs", "nmatch", "nop", "nor", "nors", "nots", "orn",
    "orns", "orqv", "orr", "orrs", "orv", "pacda", "pacdb", "pacdza",
    "pacdzb", "pacga", "pacia", "pacia1716", "pacia171615", "paciasp", "paciasppc", "paciaz",
    "pacib", "pacib1716", "pacib171615", "pacibsp", "pacibsppc", "pacibz", "paciza", "pacizb",
    "pacm", "pacnbiasppc", "pacnbibsppc", "pfalse", "pfirst", "pmlal", "pmul", "pmull",
    "pmull2", "pmullb", "pmullt", "pnext", "prfb", "prfd", "prfh", "prfm",
    "prfum", "prfw", "psb", "psel", "pssbb", "ptrue", "ptrues", "punpkhi",
    "punpklo", "raddhn", "raddhn2", "raddhnb", "raddhnt", "rax1", "rbit", "rdffr",
    "rdffrs", "rdsvl", "rdvl", "ret", "retaa", "retaasppc", "retaasppcr", "retab",
    "retabsppc", "retabsppcr", "rev", "rev16", "rev32", "rev64", "revb", "revd",
    "revh", "revw", "rmif", "ror", "rorv", "rprfm", "rshrn", "rshrn2",
    "rshrnb", "rshrnt", "rsubhn", "rsubhn2", "rsubhnb", "rsubhnt", "saba", "sabal",
    "sabal2", "sabalb", "sabalt", "sabd", "sabdl", "sabdl2", "sabdlb", "sabdlt",
    "sadalp", "saddl", "saddl2", "saddlb", "saddlbt", "saddlp", "saddlt", "saddlv",
    "saddv", "saddw", "saddw2", "saddwb", "saddwt", "sbc", "sbclb", "sbclt",
    "sbcs", "sbfiz", "sbfm", "sbfx", "sclamp", "scvtf", "sdiv", "sdivr",
    "sdot", "seten", "setet", "setetn", "setf16", "setf8", "setffr", "setgen",
    "setget", "setgetn", "setgm", "setgmn", "setgmt", "setgmtn", "setgp", "setgpn",
    "setgpt", "setgptn", "setm", "setmn", "setmt", "setmtn", "setpn", "setpt",
    "setptn", "sev", "sevl", "sha1c", "sha1h", "sha1m", "sha1p", "sha1su0",
    "sha1su1", "sha256h", "sha256h2", "sha256su0", "sha256su1", "sha512h", "sha512h2", "sha512su0",
    "sha512su1", "shadd", "shl", "shll", "shll2", "shrn", "shrn2", "shrnb",
    "shrnt", "shsub", "shsubr", "shuh", "sli", "sm3partw1", "sm3partw2", "sm3ss1",
    "sm3tt1a", "sm3tt1b", "sm3tt2a", "sm3tt2b", "sm4e", "sm4ekey", "smaddl", "smax",
    "smaxp", "smaxqv", "smaxv", "smc", "smin", "sminp", "sminqv", "sminv",
    "smlal2", "smlalb", "smlalt", "smlsl", "smlsl2", "smlslb", "smlslt", "smnegl",
    "smop4a", "smop4s", "smopa", "smops", "smov", "smstart", "smstop", "smsubl",
    "smulh", "smull", "smull2", "smullb", "smullt", "splice", "sqabs", "sqadd",
    "sqcadd", "sqcvt", "sqcvtn", "sqcvtu", "sqcvtun", "sqdecb", "sqdecd", "sqdech",
    "sqdecp", "sqdecw", "sqdmlal", "sqdmlal2", "sqdmlalb", "sqdmlalbt", "sqdmlalt", "sqdmlsl",
    "sqdmlsl2", "sqdmlslb", "sqdmlslbt", "sqdmlslt", "sqdmulh", "sqdmull", "sqdmull2", "sqdmullb",
    "sqdmullt", "sqincb", "sqincd", "sqinch", "sqincp", "sqincw", "sqneg", "sqrdcmlah",
    "sqrdmlah", "sqrdmlsh", "sqrdmulh", "sqrshl", "sqrshlr", "sqrshr", "sqrshrn", "sqrshrn2",
    "sqrshrnb", "sqrshrnt", "sqrshru", "sqrshrun", "sqrshrun2", "sqrshrunb", "sqrshrunt", "sqshl",
    "sqshlr", "sqshlu", "sqshrn", "sqshrn2", "sqshrnb", "sqshrnt", "sqshrun", "sqshrun2",
    "sqshrunb", "sqshrunt", "sqsub", "sqsubr", "sqxtn", "sqxtn2", "sqxtnb", "sqxtnt",
    "sqxtun", "sqxtun2", "sqxtunb", "sqxtunt", "srhadd", "sri", "srshl", "srshlr",
    "srshr", "srsra", "ssbb", "sshl", "sshll", "sshll2", "sshllb", "sshllt",
    "sshr", "ssra", "ssubl", "ssubl2", "ssublb", "ssublbt", "ssublt", "ssubltb",
    "ssubw", "ssubw2", "ssubwb", "ssubwt", "st1", "st1b", "st1d", "st1h",
    "st1q", "st1w", "st2", "st2b", "st2d", "st2g", "st2h", "st2w",
    "st3", "st3b", "st3d", "st3h", "st3q", "st3w", "st4", "st4b",
    "st4d", "st4h", "st4q", "st4w", "st64b", "st64bv", "st64bv0", "stadd",
    "staddb", "staddh", "staddl", "staddlb", "staddlh", "stclr", "stclrb", "stclrh",
    "stclrl", "stclrlb", "stclrlh", "stcph", "steor", "steorb", "steorh", "steorl",
    "steorlb", "steorlh", "stg", "stgm", "stgp", "stilp", "stl1", "stllr",
    "stllrb", "stllrh", "stlp", "stlr", "stlrb", "stlrh", "stltxr", "stlur",
    "stlurb", "stlurh", "stlxp", "stlxr", "stlxrb", "stlxrh", "stmopa", "stnp",
    "stnt1b", "stnt1d", "stnt1h", "stnt1w", "stp", "str", "strb", "strh",
    "stset", "stsetb", "stseth", "stsetl", "stsetlb", "stsetlh", "stshh", "stsmax",
    "stsmaxb", "stsmaxh", "stsmaxl", "stsmaxlb", "stsmaxlh", "stsmin", "stsminb", "stsminh",
    "stsminl", "stsminlb", "stsminlh", "sttadd", "sttaddl", "sttclr", "sttclrl", "sttnp",
    "sttp", "sttr", "sttrb", "sttrh", "sttset", "sttsetl", "sttxr", "stumax",
    "stumaxb", "stumaxh", "stumaxl", "stumaxlb", "stumaxlh", "stumin", "stuminb", "stuminh",
    "stuminl", "stuminlb", "stuminlh", "stur", "sturb", "sturh", "stxp", "stxr",
    "stxrb", "stxrh", "stz2g", "stzg", "stzgm", "sub", "subg", "subhn",
    "subhn2", "subhnb", "subhnt", "subp", "subpt", "subr", "subs", "sudot",
    "sumop4a", "sumop4s", "sumopa", "sumops", "sunpk", "sunpkhi", "sunpklo", "suqadd",
    "sutmopa", "suvdot", "svc", "svdot", "swp", "swpa", "swpab", "swpah",
    "swpal", "swpalb", "swpalh", "swpb", "swph", "swpl", "swplb", "swplh",
    "sxtb", "sxth", "sxtl", "sxtl2", "sxtw", "sys", "sysl", "sysp",
    "tbl", "tblq", "tbnz", "tbx", "tbxq", "tbz", "tcancel", "tcommit",
    "tlbi", "tlbip", "trcit", "trn1", "trn2", "tsb", "tst", "tstart",
    "ttest", "uaba", "uabal", "uabal2", "uabalb", "uabalt", "uabd", "uabdl",
    "uabdl2", "uabdlb", "uabdlt", "uadalp", "uaddl", "uaddl2", "uaddlb", "uaddlp",
    "uaddlt", "uaddlv", "uaddv", "uaddw", "uaddw2", "uaddwb", "uaddwt", "ubfiz",
    "ubfm", "ubfx", "uclamp", "ucvtf", "udf", "udiv", "udivr", "udot",
    "uhadd", "uhsub", "uhsubr", "umaddl", "umax", "umaxp", "umaxqv", "umaxv",
    "umin", "uminp", "uminqv", "uminv", "umlal2", "umlalb", "umlalt", "umlsl",
    "umlsl2", "umlslb", "umlslt", "ummla", "umnegl", "umop4a", "umop4s", "umopa",
    "umops", "umov", "umsubl", "umulh", "umull", "umull2", "umullb", "umullt",
    "uqadd", "uqcvt", "uqcvtn", "uqdecb", "uqdecd", "uqdech", "uqdecp", "uqdecw",
    "uqincb", "uqincd", "uqinch", "uqincp", "uqincw", "uqrshl", "uqrshlr", "uqrshr",
    "uqrshrn", "uqrshrn2", "uqrshrnb", "uqrshrnt", "uqshl", "uqshlr", "uqshrn", "uqshrn2",
    "uqshrnb", "uqshrnt", "uqsub", "uqsubr", "uqxtn", "uqxtn2", "uqxtnb", "uqxtnt",
    "urecpe", "urhadd", "urshl", "urshlr", "urshr", "ursqrte", "ursra", "usdot",
    "ushl", "ushll", "ushll2", "ushllb", "ushllt", "ushr", "usmlall", "usmmla",
    "usmop4a", "usmop4s", "usmopa", "usmops", "usqadd", "usra", "ustmopa", "usubl",
    "usubl2", "usublb", "usublt", "usubw", "usubw2", "usubwb", "usubwt", "usvdot",
    "utmopa", "uunpk", "uunpkhi", "uunpklo", "uvdot", "uxtb", "uxth", "uxtl",
    "uxtl2", "uxtw", "uzp1", "uzp2", "uzpq1", "uzpq2", "wfe", "wfet",
    "wfi", "wfit", "whilege", "whilegt", "whilehi", "whilehs", "whilele", "whilelo",
    "whilels", "whilelt", "whilerw", "whilewr", "wrffr", "xaflag", "xar", "xpacd",
    "xpaci", "xpaclri", "xtn", "xtn2", "yield", "zero", "zip1", "zip2",
    "zipq1", "zipq2",
    // A32 通用 (120)
    "bal", "bcc", "bcs", "beq", "bfc", "bge", "bgt", "bhi",
    "bhs", "bkpt", "blal", "blcc", "blcs", "ble", "bleq", "blge",
    "blgt", "blhi", "blhs", "blle", "bllo", "blls", "bllt", "blmi",
    "blne", "blo", "blpl", "bls", "blt", "blvc", "blvs", "blx",
    "bmi", "bne", "bpl", "bvc", "bvs", "bx", "cpsid", "cpsie",
    "it", "ldm", "ldmda", "ldmdb", "ldmea", "ldmfd", "ldmia", "ldmib",
    "ldrd", "ldrex", "ldrexb", "ldrexd", "ldrexh", "mla", "mlas", "mls",
    "movs", "movt", "movw", "muls", "pkhbt", "pkhtb", "pld", "pli",
    "pop", "push", "qadd", "qsub", "revsh", "rrx", "rsb", "rsbs",
    "rsc", "rscs", "sel", "setend", "smlabb", "smlabt", "smlad", "smlal",
    "smlals", "smlatb", "smlatt", "smlsd", "smmla", "smmls", "smuad", "smulbb",
    "smulbt", "smulls", "smultb", "smultt", "smusd", "ssat", "stm", "stmda",
    "stmdb", "stmea", "stmfd", "stmia", "stmib", "strd", "strex", "strexb",
    "strexd", "strexh", "swi", "sxtab", "sxtah", "sxtb16", "teq", "umlal",
    "umlals", "umulls", "usad8", "usada8", "usat", "uxtab", "uxtah", "uxtb16",
    // x86 通用 (993)
    "aaa", "aad", "aam", "aas", "adcx", "addpd", "addps", "addsd",
    "addss", "addsubpd", "addsubps", "adox", "aesdec", "aesdec128kl", "aesdec256kl", "aesdeclast",
    "aesdecwide128kl", "aesdecwide256kl", "aesenc", "aesenc128kl", "aesenc256kl", "aesenclast", "aesencwide128kl", "aesencwide256kl",
    "aeskeygenassist", "andn", "andnpd", "andnps", "andpd", "andps", "arpl", "bextr",
    "blendpd", "blendps", "blendvpd", "blendvps", "blsi", "blsmsk", "blsr", "bnd",
    "bndcl", "bndcn", "bndcu", "bndldx", "bndmk", "bndmov", "bndstx", "bound",
    "bsf", "bsr", "bswap", "bt", "btc", "btr", "bts", "bzhi",
    "call", "cbw", "cdq", "cdqe", "clac", "clc", "cld", "cldemote",
    "clflush", "clflushopt", "cli", "clrssbsy", "clwb", "cmc", "cmova", "cmovae",
    "cmovb", "cmovbe", "cmovc", "cmove", "cmovg", "cmovge", "cmovl", "cmovle",
    "cmovna", "cmovnae", "cmovnb", "cmovnbe", "cmovnc", "cmovne", "cmovng", "cmovnge",
    "cmovnl", "cmovnle", "cmovno", "cmovnp", "cmovns", "cmovnz", "cmovo", "cmovp",
    "cmovpe", "cmovpo", "cmovs", "cmovz", "cmps", "cmpsb", "cmpsd", "cmpsl",
    "cmpsq", "cmpsw", "cmpxchg", "cmpxchg16b", "cmpxchg8b", "comisd", "comiss", "cpuid",
    "cqo", "crc32", "cvtdq2pd", "cvtdq2ps", "cvtpd2dq", "cvtpd2pi", "cvtpd2ps", "cvtpi2pd",
    "cvtpi2ps", "cvtps2dq", "cvtps2pd", "cvtps2pi", "cvtsd2si", "cvtsd2ss", "cvtsi2sd", "cvtsi2ss",
    "cvtss2sd", "cvtss2si", "cvttpd2dq", "cvttpd2pi", "cvttps2dq", "cvttps2pi", "cwd", "cwde",
    "daa", "das", "dec", "div", "divpd", "divps", "divsd", "divss",
    "dppd", "dpps", "emms", "encls", "enclu", "enclv", "encodekey128", "encodekey256",
    "endbr32", "endbr64", "enqcmd", "enqcmds", "enter", "extractps", "faddp", "fchs",
    "fclex", "fcmova", "fcmovae", "fcmovb", "fcmovbe", "fcmove", "fcmovna", "fcmovnae",
    "fcmovnb", "fcmovnbe", "fcmovne", "fcmovnu", "fcmovu", "fcmovz", "fcom", "fcomi",
    "fcomip", "fcomp", "fcompp", "fdecstp", "fdivp", "fdivr", "fdivrp", "ffree",
    "fild", "fildl", "fildq", "filds", "fincstp", "finit", "fist", "fistl",
    "fistp", "fistpl", "fistpq", "fistps", "fists", "fisttp", "fisttpl", "fisttpq",
    "fisttps", "fldcw", "fldenv", "fldl", "flds", "fldt", "fmulp", "fnclex",
    "fninit", "fnsave", "fnstcw", "fnstenv", "fnstsw", "fprem", "fprem1", "frndint",
    "frstor", "fsave", "fscale", "fst", "fstcw", "fstenv", "fstl", "fstp",
    "fstpl", "fstps", "fstpt", "fsts", "fstsw", "fsubp", "fsubr", "fsubrp",
    "ftst", "fucom", "fucomi", "fucomip", "fucomp", "fucompp", "fwait", "fxam",
    "fxch", "fxrstor", "fxsave", "fxtract", "gf2p8affineinvqb", "gf2p8affineqb", "gf2p8mulb", "haddpd",
    "haddps", "hsubpd", "hsubps", "idiv", "imul", "in", "inc", "incsspd",
    "incsspq", "insb", "insertps", "insl", "insw", "int", "int3", "into",
    "invlpg", "invpcid", "iret", "iretq", "ja", "jae", "jb", "jbe",
    "jc", "jcxz", "je", "jecxz", "jg", "jge", "jl", "jle",
    "jmp", "jna", "jnae", "jnb", "jnbe", "jnc", "jne", "jng",
    "jnge", "jnl", "jnle", "jno", "jnp", "jns", "jnz", "jo",
    "jp", "jpe", "jpo", "jrcxz", "js", "jz", "lahf", "lar",
    "lddqu", "ldmxcsr", "lea", "leave", "lfence", "lgdt", "lidt", "lldt",
    "lmsw", "loadiwkey", "lods", "lodsb", "lodsl", "lodsq", "lodsw", "loop",
    "loope", "loopne", "loopnz", "loopz", "ltr", "lzcnt", "maskmovdqu", "maxpd",
    "maxps", "maxsd", "maxss", "mfence", "minpd", "minps", "minsd", "minss",
    "monitor", "monitorx", "movapd", "movaps", "movbe", "movd", "movddup", "movdir64b",
    "movdiri", "movdqa", "movdqu", "movhlps", "movhpd", "movhps", "movlhps", "movlpd",
    "movlps", "movmskpd", "movmskps", "movntdq", "movntdqa", "movnti", "movntpd", "movntps",
    "movntq", "movq", "movsb", "movsd", "movshdup", "movsl", "movsldup", "movslq",
    "movsq", "movss", "movsw", "movsx", "movupd", "movups", "movzx", "mpsadbw",
    "mulpd", "mulps", "mulsd", "mulss", "mulx", "mwait", "mwaitx", "not",
    "or", "orpd", "orps", "out", "outs", "outsb", "outsl", "outsw",
    "pabsb", "pabsd", "pabsw", "packssdw", "packsswb", "packusdw", "packuswb", "paddb",
    "paddd", "paddq", "paddsb", "paddsw", "paddusb", "paddusw", "paddw", "palignr",
    "pand", "pandn", "pause", "pavgb", "pavgw", "pblendvb", "pblendw", "pclmulhqhqdq",
    "pclmulhqlqdq", "pclmullqhqdq", "pclmullqlqdq", "pclmulqdq", "pcmpeqb", "pcmpeqd", "pcmpeqq", "pcmpeqw",
    "pcmpestri", "pcmpestrm", "pcmpgtb", "pcmpgtd", "pcmpgtq", "pcmpgtw", "pcmpistri", "pcmpistrm",
    "pconfig", "pdep", "pext", "pextrb", "pextrd", "pextrq", "pextrw", "phaddd",
    "phaddsw", "phaddw", "phsubd", "phsubsw", "phsubw", "pinsrb", "pinsrd", "pinsrq",
    "pinsrw", "pmaddubsw", "pmaddwd", "pmaxsb", "pmaxsd", "pmaxsw", "pmaxub", "pmaxud",
    "pmaxuw", "pminsb", "pminsd", "pminsw", "pminub", "pminud", "pminuw", "pmovmskb",
    "pmovsxbd", "pmovsxbw", "pmovsxdq", "pmovsxwd", "pmovsxwq", "pmovzxbd", "pmovzxbw", "pmovzxdq",
    "pmovzxwd", "pmovzxwq", "pmuldq", "pmulhrsw", "pmulhuw", "pmulhw", "pmulld", "pmullw",
    "pmuludq", "popa", "popcnt", "popf", "popfd", "popfl", "popfq", "popfw",
    "por", "prefetch", "prefetchnta", "prefetcht0", "prefetcht1", "prefetcht2", "psadbw", "pshufb",
    "pshufd", "pshufhw", "pshuflw", "pshufw", "psignb", "psignd", "psignw", "pslld",
    "pslldq", "psllq", "psllw", "psrad", "psraw", "psrld", "psrldq", "psrlq",
    "psrlw", "psubb", "psubd", "psubq", "psubsb", "psubsw", "psubusb", "psubusw",
    "psubw", "ptest", "punpckhbw", "punpckhdq", "punpckhqdq", "punpckhwd", "punpcklbw", "punpckldq",
    "punpcklqdq", "punpcklwd", "pusha", "pushf", "pushfd", "pushfl", "pushfq", "pushfw",
    "pxor", "rcl", "rcpps", "rcpss", "rcr", "rdfsbase", "rdgsbase", "rdmsr",
    "rdrand", "rdseed", "rdsspd", "rdsspq", "rdtsc", "rdtscp", "rep", "repe",
    "repne", "repnz", "repz", "retf", "retn", "rol", "rorx", "roundpd",
    "roundps", "roundsd", "roundss", "rsqrtps", "rsqrtss", "rstorssp", "sahf", "sal",
    "sar", "sarx", "saveprevssp", "sbb", "scas", "scasb", "scasl", "scasq",
    "scasw", "serialize", "seta", "setae", "setb", "setbe", "setc", "sete",
    "setg", "setge", "setl", "setle", "setna", "setnae", "setnb", "setnbe",
    "setnc", "setne", "setng", "setnge", "setnl", "setnle", "setno", "setnp",
    "setns", "setnz", "seto", "setp", "setpe", "setpo", "sets", "setssbsy",
    "setz", "sfence", "sgdt", "sha1msg1", "sha1msg2", "sha1nexte", "sha1rnds4", "sha256msg1",
    "sha256msg2", "sha256rnds2", "shld", "shlx", "shr", "shrd", "shrx", "shufps",
    "sidt", "sldt", "smsw", "sqrtpd", "sqrtps", "sqrtsd", "sqrtss", "stac",
    "stc", "std", "sti", "stmxcsr", "stos", "stosb", "stosl", "stosq",
    "stosw", "subpd", "subps", "subsd", "subss", "syscall", "sysenter", "sysexit",
    "sysret", "tdpbf16ps", "tdpbssd", "tdpbsud", "tdpbusd", "tdpbuud", "tdpfp16ps", "test",
    "testui", "tileloadd", "tileloaddt1", "tilestored", "tilezero", "tpause", "tzcnt", "ucomisd",
    "ucomiss", "ud1", "ud2", "umonitor", "umwait", "unpckhps", "unpcklps", "vaddpd",
    "vaddps", "vaddsd", "vaddss", "vandnpd", "vandnps", "vandpd", "vandps", "vbroadcastf128",
    "vbroadcasti128", "vbroadcastsd", "vbroadcastss", "vcomisd", "vcomiss", "vcvtpd2ps", "vcvtps2pd", "vcvtsd2si",
    "vcvtsd2ss", "vcvtsi2sd", "vcvtsi2ss", "vcvttsd2si", "vcvttss2si", "vdivpd", "vdivps", "vdivsd",
    "vdivss", "verr", "verw", "vextractf128", "vextracti128", "vfmadd132pd", "vfmadd132ps", "vfmadd132sd",
    "vfmadd132ss", "vfmadd213pd", "vfmadd213ps", "vfmadd213sd", "vfmadd213ss", "vfmadd231pd", "vfmadd231ps", "vfmadd231sd",
    "vfmadd231ss", "vfmaddpd", "vfmaddps", "vfmaddsd", "vfmaddss", "vfmaddsub132pd", "vfmaddsub132ps", "vfmaddsub213pd",
    "vfmaddsub213ps", "vfmaddsub231pd", "vfmaddsub231ps", "vfmaddsubpd", "vfmaddsubps", "vfmsub132pd", "vfmsub132ps", "vfmsub132sd",
    "vfmsub132ss", "vfmsub213pd", "vfmsub213ps", "vfmsub213sd", "vfmsub213ss", "vfmsub231pd", "vfmsub231ps", "vfmsub231sd",
    "vfmsub231ss", "vfmsubadd132pd", "vfmsubadd132ps", "vfmsubadd213pd", "vfmsubadd213ps", "vfmsubadd231pd", "vfmsubadd231ps", "vfmsubaddpd",
    "vfmsubaddps", "vfmsubpd", "vfmsubps", "vfmsubsd", "vfmsubss", "vfnmadd132pd", "vfnmadd132ps", "vfnmadd132sd",
    "vfnmadd132ss", "vfnmadd213pd", "vfnmadd213ps", "vfnmadd213sd", "vfnmadd213ss", "vfnmadd231pd", "vfnmadd231ps", "vfnmadd231sd",
    "vfnmadd231ss", "vfnmaddpd", "vfnmaddps", "vfnmaddsd", "vfnmaddss", "vfnmsub132pd", "vfnmsub132ps", "vfnmsub132sd",
    "vfnmsub132ss", "vfnmsub213pd", "vfnmsub213ps", "vfnmsub213sd", "vfnmsub213ss", "vfnmsub231pd", "vfnmsub231ps", "vfnmsub231sd",
    "vfnmsub231ss", "vfnmsubpd", "vfnmsubps", "vfnmsubsd", "vfnmsubss", "vgatherdpd", "vgatherdps", "vgatherqpd",
    "vgatherqps", "vinsertf128", "vinserti128", "vlddqu", "vldmxcsr", "vmaskmovpd", "vmaskmovps", "vmaxpd",
    "vmaxps", "vmaxsd", "vmaxss", "vminpd", "vminps", "vminsd", "vminss", "vmovapd",
    "vmovaps", "vmovd", "vmovdqa", "vmovdqu", "vmovmskpd", "vmovmskps", "vmovntdq", "vmovntdqa",
    "vmovntpd", "vmovntps", "vmovq", "vmovsd", "vmovss", "vmovupd", "vmovups", "vmulpd",
    "vmulps", "vmulsd", "vmulss", "vorpd", "vorps", "vpabsb", "vpabsd", "vpabsw",
    "vpackssdw", "vpacksswb", "vpackusdw", "vpackuswb", "vpaddb", "vpaddd", "vpaddq", "vpaddw",
    "vpalignr", "vpand", "vpandn", "vpblendd", "vpblendvb", "vpblendw", "vpbroadcastb", "vpbroadcastd",
    "vpbroadcastq", "vpbroadcastw", "vpcmpeqb", "vpcmpeqd", "vpcmpeqw", "vpcmpgtb", "vpcmpgtd", "vpcmpgtq",
    "vpcmpgtw", "vpdpbusd", "vpdpbusds", "vpdpwssd", "vpdpwssds", "vperm2f128", "vperm2i128", "vpermd",
    "vpermilpd", "vpermilps", "vpermpd", "vpermps", "vpermq", "vpextrb", "vpextrd", "vpextrq",
    "vpextrw", "vpgatherdd", "vpgatherdq", "vpgatherqd", "vpgatherqq", "vphaddd", "vphaddsw", "vphaddw",
    "vphsubd", "vphsubsw", "vphsubw", "vpinsrb", "vpinsrd", "vpinsrq", "vpinsrw", "vpmaddubsw",
    "vpmaddwd", "vpmaskmovd", "vpmaskmovq", "vpmovmskb", "vpmovsxbd", "vpmovsxbw", "vpmovsxdq", "vpmovsxwd",
    "vpmovsxwq", "vpmovzxbd", "vpmovzxbw", "vpmovzxdq", "vpmovzxwd", "vpmovzxwq", "vpmuldq", "vpmulhrsw",
    "vpmulhuw", "vpmulhw", "vpmulld", "vpmullw", "vpmuludq", "vpor", "vpsadbw", "vpshufb",
    "vpshufd", "vpshufhw", "vpshuflw", "vpsignb", "vpsignd", "vpsignw", "vpslld", "vpslldq",
    "vpsllq", "vpsllvd", "vpsllw", "vpsrad", "vpsravd", "vpsraw", "vpsrld", "vpsrldq",
    "vpsrlq", "vpsrlvd", "vpsrlw", "vpsubb", "vpsubd", "vpsubq", "vpsubw", "vptest",
    "vpunpckhbw", "vpunpckhdq", "vpunpckhqdq", "vpunpckhwd", "vpunpcklbw", "vpunpckldq", "vpunpcklqdq", "vpunpcklwd",
    "vpxor", "vshufpd", "vshufps", "vsqrtpd", "vsqrtps", "vsqrtsd", "vsqrtss", "vstmxcsr",
    "vsubpd", "vsubps", "vsubsd", "vsubss", "vtestpd", "vtestps", "vucomisd", "vucomiss",
    "vunpckhpd", "vunpckhps", "vunpcklpd", "vunpcklps", "vxorpd", "vxorps", "vzeroall", "vzeroupper",
    "wait", "wbinvd", "wbnoinvd", "wrfsbase", "wrgsbase", "wrmsr", "wrssd", "wrssq",
    "wrussd", "wrussq", "xabort", "xadd", "xbegin", "xchg", "xend", "xgetbv",
    "xlat", "xlatb", "xor", "xorpd", "xorps", "xrstor", "xrstor64", "xrstors",
    "xrstors64", "xsave", "xsave64", "xsavec", "xsaveopt", "xsaves", "xsaves64", "xsetbv",
    "xtest",
    // RISC-V RV64I (77 new; 17 overlap the table above and are not repeated:
    // add, and, beq, bge, bgt, ble, blt, bne, call, neg, nop, not, or, ret,
    // sub, wfi, xor)
    "addi", "addiw", "addw", "andi", "auipc", "beqz", "bgeu", "bgez",
    "bgtu", "bgtz", "bleu", "blez", "bltu", "bltz", "bnez", "csrc",
    "csrci", "csrr", "csrrc", "csrrci", "csrrs", "csrrsi", "csrrw", "csrrwi",
    "csrs", "csrsi", "csrw", "csrwi", "ebreak", "ecall", "fence", "j",
    "jal", "jalr", "jr", "la", "lb", "lbu", "ld", "lh",
    "lhu", "li", "lui", "lw", "lwu", "mv", "ori", "rdcycle",
    "rdinstret", "rdtime", "sb", "sd", "seqz", "sgtz", "sh", "sll",
    "slli", "slliw", "sllw", "slt", "slti", "sltiu", "sltu", "sltz",
    "snez", "sra", "srai", "sraiw", "sraw", "srl", "srli", "srliw",
    "srlw", "subw", "sw", "tail", "xori",
    // RISC-V M (11 new; div and mul overlap the table above)
    "divu", "divuw", "divw", "mulh", "mulhsu", "mulhu", "mulw", "rem",
    "remu", "remuw", "remw",
    // RISC-V F (2)
    "flw", "fsw",
    // RISC-V D (2)
    "fld", "fsd",
    // RISC-V V (3)
    "vsetivli", "vsetvl", "vsetvli",
    // RISC-V Zba (3)
    "sh1add", "sh2add", "sh3add",
    // RISC-V Zbb (14)
    "clzw", "cpop", "cpopw", "ctzw", "max", "maxu", "min", "minu",
    "rev8", "rolw", "rori", "roriw", "rorw", "xnor",
    // RISC-V Zbc (3)
    "clmul", "clmulh", "clmulr",
    // RISC-V Zbs (7)
    "bclr", "bclri", "bexti", "binv", "binvi", "bset", "bseti",
    // RISC-V Zbkb (6)
    "brev8", "pack", "packh", "packw", "unzip", "zip",
    // RISC-V Zbkx (2)
    "xperm4", "xperm8",
    // RISC-V Zkn (11)
    "aes32dsi", "aes32dsmi", "aes32esi", "aes32esmi", "aes64ds", "aes64dsm", "aes64es", "aes64esm",
    "aes64im", "aes64ks1i", "aes64ks2",
    // RISC-V Zknh (14)
    "sha256sig0", "sha256sig1", "sha256sum0", "sha256sum1", "sha512sig0", "sha512sig0h", "sha512sig0l", "sha512sig1",
    "sha512sig1h", "sha512sig1l", "sha512sum0", "sha512sum0r", "sha512sum1", "sha512sum1r",
    // RISC-V Zks (4)
    "sm3p0", "sm3p1", "sm4ed", "sm4ks",
    // A32 VFP (2)
    "vmov", "vsqrt",
    // A32 NEON (3)
    "vand", "veor", "vorr",
    // A32 NEON (3)
    "vbif", "vbit", "vbsl",
    // A32 VFP (12)
    "vldm", "vldmdb", "vldmia", "vldr", "vmrs", "vmsr", "vpop", "vpush",
    "vstm", "vstmdb", "vstmia", "vstr",
    // RISC-V Zicfilp/Zicfiss CFI（v0.1.204 探针，4）
    "lpad", "sspopchk", "sspush", "ssrdp",
    // RISC-V CSR counter high-half（v0.1.205 探针，3）
    "rdcycleh", "rdinstreth", "rdtimeh",
    // RISC-V pseudo plain（v0.1.206 探针，2）
    "lla", "negw",
    // x86 AVX-512 permute/mask-move/align/blend/ternlog（v0.1.208 探针，28）
    "valignd", "valignq", "vblendmpd", "vblendmps",
    "vpblendmb", "vpblendmd", "vpblendmq", "vpblendmw",
    "vpermb", "vpermi2b", "vpermi2d", "vpermi2q",
    "vpermi2w", "vpermt2b", "vpermt2d", "vpermt2q",
    "vpermt2w", "vpermw", "vpmovb2m", "vpmovd2m",
    "vpmovm2b", "vpmovm2d", "vpmovm2q", "vpmovm2w",
    "vpmovq2m", "vpmovw2m", "vpternlogd", "vpternlogq",
    // x86 AVX-512 downconvert/expand/compress/scatter（v0.1.209 探针，34）
    "vcompresspd", "vcompressps", "vexpandpd", "vexpandps",
    "vpcompressd", "vpcompressq", "vpexpandd", "vpexpandq",
    "vpmovdb", "vpmovdw", "vpmovqb", "vpmovqd",
    "vpmovqw", "vpmovsdb", "vpmovsdw", "vpmovsqb",
    "vpmovsqd", "vpmovsqw", "vpmovswb", "vpmovusdb",
    "vpmovusdw", "vpmovusqb", "vpmovusqd", "vpmovusqw",
    "vpmovuswb", "vpmovwb", "vpscatterdd", "vpscatterdq",
    "vpscatterqd", "vpscatterqq", "vscatterdpd", "vscatterdps",
    "vscatterqpd", "vscatterqps",
    // x86 AVX-512 conflict/range/scale/mask（v0.1.210 探针，89）
    "kaddb", "kaddd", "kaddq", "kaddw",
    "kandb", "kandd", "kandnb", "kandnd",
    "kandnq", "kandnw", "kandq", "kandw",
    "kmovb", "kmovd", "kmovq", "kmovw",
    "knotb", "knotd", "knotq", "knotw",
    "korb", "kord", "korq", "kortestb",
    "kortestd", "kortestq", "kortestw", "korw",
    "kshiftlb", "kshiftld", "kshiftlq", "kshiftlw",
    "kshiftrb", "kshiftrd", "kshiftrq", "kshiftrw",
    "ktestb", "ktestd", "ktestq", "ktestw",
    "kunpckbw", "kunpckdq", "kunpckwd", "kxnorb",
    "kxnord", "kxnorq", "kxnorw", "kxorb",
    "kxord", "kxorq", "kxorw", "vfixupimmpd",
    "vfixupimmps", "vfixupimmsd", "vfixupimmss", "vfpclasspd",
    "vfpclassps", "vfpclasssd", "vfpclassss", "vgetexppd",
    "vgetexpps", "vgetexpsd", "vgetexpss", "vgetmantpd",
    "vgetmantps", "vgetmantsd", "vgetmantss", "vpconflictd",
    "vpconflictq", "vplzcntd", "vplzcntq", "vpopcntd",
    "vpopcntq", "vrangepd", "vrangeps", "vrangesd",
    "vrangess", "vreducepd", "vreduceps", "vreducesd",
    "vreducess", "vrndscalepd", "vrndscaleps", "vrndscalesd",
    "vrndscaless", "vscalefpd", "vscalefps", "vscalefsd",
    "vscalefss",
    // x86 AVX-512 IFMA/VBMI2/VBITALG/INT8（v0.1.211 探针，26）
    "vpcompressb", "vpcompressw", "vpdpbssd", "vpdpbssds",
    "vpdpwsud", "vpdpwsuds", "vpexpandb", "vpexpandw",
    "vpmadd52huq", "vpmadd52luq", "vpmultishiftqb", "vpopcntb",
    "vpopcntw", "vpshldd", "vpshldq", "vpshldvd",
    "vpshldvq", "vpshldvw", "vpshldw", "vpshrdd",
    "vpshrdq", "vpshrdvd", "vpshrdvq", "vpshrdvw",
    "vpshrdw", "vpshufbitqmb",
    // x86 AVX-512 BF16/ER/PF/4FMAPS（v0.1.212 探针，37）
    "v4fmaddps", "v4fmaddss", "v4fnmaddps", "v4fnmaddss",
    "vcvtne2ps2bf16", "vcvtneps2bf16", "vdpbf16ps", "vexp2pd",
    "vexp2ps", "vgatherpf0dpd", "vgatherpf0dps", "vgatherpf0qpd",
    "vgatherpf0qps", "vgatherpf1dpd", "vgatherpf1dps", "vgatherpf1qpd",
    "vgatherpf1qps", "vp4dpwssd", "vp4dpwssds", "vpdpbsud",
    "vpdpbsuds", "vrcp28pd", "vrcp28ps", "vrcp28sd",
    "vrcp28ss", "vrsqrt28pd", "vrsqrt28ps", "vrsqrt28sd",
    "vrsqrt28ss", "vscatterpf0dpd", "vscatterpf0dps", "vscatterpf0qpd",
    "vscatterpf0qps", "vscatterpf1dpd", "vscatterpf1dps", "vscatterpf1qpd",
    "vscatterpf1qps",
    // x86 AVX-512 compare-to-mask/test/intersect (v0.1.213, 23)
    "vcmppd", "vcmpps", "vcmpsd", "vcmpss",
    "vp2intersectd", "vp2intersectq", "vpcmpb", "vpcmpd",
    "vpcmpq", "vpcmpub", "vpcmpud", "vpcmpuq",
    "vpcmpuw", "vpcmpw", "vpmullq", "vptestmb",
    "vptestmd", "vptestmq", "vptestmw", "vptestnmb",
    "vptestnmd", "vptestnmq", "vptestnmw",
    // x86 AVX-512 rotate/varshift/convert (v0.1.214, 29)
    "vcvtpd2qq", "vcvtpd2udq", "vcvtpd2uqq", "vcvtps2qq",
    "vcvtps2udq", "vcvtps2uqq", "vcvtqq2pd", "vcvtqq2ps",
    "vcvttpd2qq", "vcvttpd2udq", "vcvttpd2uqq", "vcvttps2qq",
    "vcvttps2udq", "vcvttps2uqq", "vcvtudq2pd", "vcvtudq2ps",
    "vcvtuqq2pd", "vcvtuqq2ps", "vprold", "vprolq",
    "vprolvd", "vprolvq", "vprord", "vprorq",
    "vprorvd", "vprorvq", "vpsraq", "vpsravq",
    "vpsravw",
    // x86 AVX-512 SHA512/SM3/SM4/FP16-convert (v0.1.215, 26)
    "vcvtdq2ph", "vcvtpd2ph", "vcvtph2dq", "vcvtph2pd",
    "vcvtph2psx", "vcvtph2qq", "vcvtph2udq", "vcvtph2uqq",
    "vcvtph2uw", "vcvtph2w", "vcvtqq2ph", "vcvttph2dq",
    "vcvttph2uw", "vcvttph2w", "vcvtudq2ph", "vcvtuqq2ph",
    "vcvtuw2ph", "vcvtw2ph", "vsha512msg1", "vsha512msg2",
    "vsha512rnds2", "vsm3msg1", "vsm3msg2", "vsm3rnds2",
    "vsm4key4", "vsm4rnds4",
    // x86 AVX-512 FP16 arith/FMA/classify-scale (v0.1.216, 58)
    "vaddph", "vaddsh", "vcmpph", "vcomish",
    "vdivph", "vdivsh", "vfmadd132ph", "vfmadd132sh",
    "vfmadd213ph", "vfmadd213sh", "vfmadd231ph", "vfmadd231sh",
    "vfmsub132ph", "vfmsub132sh", "vfmsub213ph", "vfmsub213sh",
    "vfmsub231ph", "vfmsub231sh", "vfnmadd132ph", "vfnmadd132sh",
    "vfnmadd213ph", "vfnmadd213sh", "vfnmadd231ph", "vfnmadd231sh",
    "vfnmsub132ph", "vfnmsub132sh", "vfnmsub213ph", "vfnmsub213sh",
    "vfnmsub231ph", "vfnmsub231sh", "vfpclassph", "vfpclasssh",
    "vgetexpph", "vgetexpsh", "vgetmantph", "vgetmantsh",
    "vmaxph", "vmaxsh", "vminph", "vminsh",
    "vmovsh", "vmulph", "vmulsh", "vrcpph",
    "vrcpsh", "vreduceph", "vreducesh", "vrndscaleph",
    "vrndscalesh", "vrsqrtph", "vrsqrtsh", "vscalefph",
    "vscalefsh", "vsqrtph", "vsqrtsh", "vsubph",
    "vsubsh", "vucomish",
    // x86 APX / CMPCCXADD / RAO-INT / USER_MSR / VNNI /
    // AVX10 recent extensions (v0.1.218, 141)
    "aadd", "aand", "aor", "axor",
    "ccmpa", "ccmpae", "ccmpb", "ccmpbe",
    "ccmpc", "ccmpe", "ccmpg", "ccmpge",
    "ccmpl", "ccmple", "ccmpna", "ccmpnae",
    "ccmpnb", "ccmpnbe", "ccmpnc", "ccmpne",
    "ccmpng", "ccmpnge", "ccmpnl", "ccmpnle",
    "ccmpno", "ccmpns", "ccmpnz", "ccmpo",
    "ccmps", "ccmpz", "cfcmova", "cfcmovae",
    "cfcmovb", "cfcmovbe", "cfcmovc", "cfcmove",
    "cfcmovg", "cfcmovge", "cfcmovl", "cfcmovle",
    "cfcmovna", "cfcmovnae", "cfcmovnb", "cfcmovnbe",
    "cfcmovnc", "cfcmovne", "cfcmovng", "cfcmovnge",
    "cfcmovnl", "cfcmovnle", "cfcmovno", "cfcmovnp",
    "cfcmovns", "cfcmovnz", "cfcmovo", "cfcmovp",
    "cfcmovpe", "cfcmovpo", "cfcmovs", "cfcmovz",
    "cmpaexadd", "cmpaxadd", "cmpbexadd", "cmpbxadd",
    "cmpcxadd", "cmpexadd", "cmpgexadd", "cmpgxadd",
    "cmplexadd", "cmplxadd", "cmpnaexadd", "cmpnaxadd",
    "cmpnbexadd", "cmpnbxadd", "cmpncxadd", "cmpnexadd",
    "cmpngexadd", "cmpngxadd", "cmpnlexadd", "cmpnlxadd",
    "cmpnoxadd", "cmpnpxadd", "cmpnsxadd", "cmpnzxadd",
    "cmpoxadd", "cmppexadd", "cmppoxadd", "cmppxadd",
    "cmpsxadd", "cmpzxadd", "ctesta", "ctestae",
    "ctestb", "ctestbe", "ctestc", "cteste",
    "ctestg", "ctestge", "ctestl", "ctestle",
    "ctestna", "ctestnae", "ctestnb", "ctestnbe",
    "ctestnc", "ctestne", "ctestng", "ctestnge",
    "ctestnl", "ctestnle", "ctestno", "ctestns",
    "ctestnz", "ctesto", "ctests", "ctestz",
    "jmpabs", "movabs", "pop2", "pop2p",
    "popp", "push2", "push2p", "pushp",
    "urdmsr", "uwrmsr", "vcomxsd", "vcomxsh",
    "vcomxss", "vminmaxpd", "vminmaxph", "vminmaxps",
    "vminmaxsd", "vminmaxsh", "vminmaxss", "vmpsadbw",
    "vpdpwusd", "vpdpwusds", "vucomxsd", "vucomxsh",
    "vucomxss",
    // RISC-V Zfhmin load/store (v0.1.219, 2)
    "flh", "fsh",
    // A64 CMPBR-remainder 16 (v0.1.220)
    "cbbeq", "cbbge", "cbbgt", "cbbhi",
    "cbbhs", "cbbne", "cbeq", "cbgt",
    "cbheq", "cbhge", "cbhgt", "cbhhi",
    "cbhhs", "cbhi", "cbhne", "cbne",
    // A64 LSE128 12 (v0.1.220)
    "ldclrp", "ldclrpa", "ldclrpal", "ldclrpl",
    "ldsetp", "ldsetpa", "ldsetpal", "ldsetpl",
    "swpp", "swppa", "swppal", "swppl",
    // A64 NEON-alias 2 (v0.1.220)
    "cmlo", "cmls",
    // x86 AMX-new/AVX10.2/MOVRS/NE-CONVERT (v0.1.221, 121)
    "ldtilecfg", "movrs", "prefetchrst2", "sttilecfg",
    "t2rpntlvwz0", "t2rpntlvwz0rs", "t2rpntlvwz0rst1", "t2rpntlvwz0t1",
    "t2rpntlvwz1", "t2rpntlvwz1rs", "t2rpntlvwz1rst1", "t2rpntlvwz1t1",
    "tcmmimfp16ps", "tcmmrlfp16ps", "tconjtcmmimfp16ps", "tconjtfp16",
    "tcvtrowd2ps", "tcvtrowps2bf16h", "tcvtrowps2bf16l", "tcvtrowps2phh",
    "tcvtrowps2phl", "tdpbf8ps", "tdpbhf8ps", "tdphbf8ps",
    "tdphf8ps", "tileloaddrs", "tileloaddrst1", "tilemovrow",
    "tilerelease", "tmmultf32ps", "ttcmmimfp16ps", "ttcmmrlfp16ps",
    "ttdpbf16ps", "ttdpfp16ps", "ttmmultf32ps", "ttransposed",
    "vaddbf16", "vbcstnebf162ps", "vbcstnesh2ps", "vcmpbf16",
    "vcomisbf16", "vcvt2ph2bf8", "vcvt2ph2bf8s", "vcvt2ph2hf8",
    "vcvt2ph2hf8s", "vcvt2ps2phx", "vcvtbf162ibs", "vcvtbf162iubs",
    "vcvtbiasph2bf8", "vcvtbiasph2bf8s", "vcvtbiasph2hf8", "vcvtbiasph2hf8s",
    "vcvthf82ph", "vcvtneebf162ps", "vcvtneeph2ps", "vcvtneobf162ps",
    "vcvtneoph2ps", "vcvtph2bf8", "vcvtph2bf8s", "vcvtph2hf8",
    "vcvtph2hf8s", "vcvtph2ibs", "vcvtph2iubs", "vcvtps2ibs",
    "vcvtps2iubs", "vcvtps2phx", "vcvttbf162ibs", "vcvttbf162iubs",
    "vcvttpd2dqs", "vcvttpd2qqs", "vcvttpd2udqs", "vcvttpd2uqqs",
    "vcvttph2ibs", "vcvttph2iubs", "vcvttps2dqs", "vcvttps2ibs",
    "vcvttps2iubs", "vcvttps2qqs", "vcvttps2udqs", "vcvttps2uqqs",
    "vcvttsd2sis", "vcvttsd2usis", "vcvttss2sis", "vcvttss2usis",
    "vdivbf16", "vdpphps", "vfmadd132bf16", "vfmadd213bf16",
    "vfmadd231bf16", "vfmsub132bf16", "vfmsub213bf16", "vfmsub231bf16",
    "vfnmadd132bf16", "vfnmadd213bf16", "vfnmadd231bf16", "vfnmsub132bf16",
    "vfnmsub213bf16", "vfnmsub231bf16", "vfpclassbf16", "vgetexpbf16",
    "vgetmantbf16", "vmaxbf16", "vminbf16", "vminmaxbf16",
    "vmovrsb", "vmovrsd", "vmovrsq", "vmovrsw",
    "vmovw", "vmulbf16", "vpdpbuud", "vpdpbuuds",
    "vpdpwuud", "vpdpwuuds", "vrcpbf16", "vreducebf16",
    "vrndscalebf16", "vrsqrtbf16", "vscalefbf16", "vsqrtbf16",
    "vsubbf16",
    // A32 remainder (v0.1.222, 155)
    "blxns", "bxj", "bxns", "cdp",
    "cdp2", "clrm", "cps", "cx1",
    "cx1a", "cx1d", "cx1da", "cx2",
    "cx2a", "cx3", "cx3a", "dbg",
    "ite", "itee", "iteee", "iteet",
    "itet", "itete", "itett", "itt",
    "itte", "ittee", "ittet", "ittt",
    "ittte", "itttt", "lda", "ldab",
    "ldaex", "ldaexb", "ldaexd", "ldaexh",
    "ldah", "ldc", "ldc2", "ldc2l",
    "ldcl", "ldrbt", "ldrht", "ldrsbt",
    "ldrsht", "ldrt", "mcr", "mcr2",
    "mcrr", "mcrr2", "mrc", "mrc2",
    "mrrc", "mrrc2", "pldw", "qadd16",
    "qadd8", "qasx", "qdadd", "qdsub",
    "qsax", "qsub16", "qsub8", "rfeda",
    "rfedb", "rfeia", "rfeib", "sadd16",
    "sadd8", "sasx", "sg", "shadd16",
    "shadd8", "shasx", "shsax", "shsub16",
    "shsub8", "smi", "smladx", "smlalbb",
    "smlalbt", "smlald", "smlaldx", "smlaltb",
    "smlaltt", "smlawb", "smlawt", "smlsdx",
    "smlsld", "smlsldx", "smmlar", "smmlsr",
    "smmul", "smmulr", "smuadx", "smulwb",
    "smulwt", "smusdx", "srsda", "srsdb",
    "srsia", "srsib", "ssat16", "ssax",
    "ssub16", "ssub8", "stc2", "stc2l",
    "stcl", "stl", "stlb", "stlex",
    "stlexb", "stlexd", "stlexh", "stlh",
    "strbt", "strht", "strt", "sxtab16",
    "tbb", "tbh", "uadd16", "uadd8",
    "uasx", "uhadd16", "uhadd8", "uhasx",
    "uhsax", "uhsub16", "uhsub8", "umaal",
    "uqadd16", "uqadd8", "uqasx", "uqsax",
    "uqsub16", "uqsub8", "usat16", "usax",
    "usub16", "usub8", "uxtab16", "vbic",
    "vcx1", "vcx1a", "vcx2", "vcx2a",
    "vcx3", "vcx3a", "vlldm", "vlstm",
    "vmvn", "vorn", "vpsel",
    // v0.1.227 straggler re-probe (probe-stragglers227.py)
    "vpst",
)

/** Dotted instruction mnemonics: 1211 words, every one
 * assembled as a real instruction against clang 18.1.3
 * (--target=riscv64-linux-gnu -march=rv64gcv, probe-riscv.py,
 * probe-riscv150.py, probe-riscv173.py, probe-zfa186.py,
 * probe-zfh187.py, probe-zvbb188.py, probe-zvbc189.py,
 * probe-zvkg190.py, probe-zvkn191.py, probe-zvks192.py,
 * probe-zvknhb193.py, probe-zvkb194.py, probe-zimop197.py,
 * probe-zicache198.py, probe-zvfh200.py, probe-bf16201.py,
 * probe-svinval202.py, probe-h203.py, probe-cfi204.py,
 * probe-csr205.py, probe-pseudo206.py, probe-c207.py).
 * They live in their own set because the word scanner in
 * [highlightAssembly] never includes a dot in a word, so
 * fence.i / c.addi / vadd.vv / lr.w / fadd.s dye as one span
 * only through the dotted check there. The groups are only
 * comments; lookup is one set. Case-insensitive at the use
 * site, like [ASSEMBLY_MNEMONICS]. Not in here on purpose:
 * the whole-register store is vs1r.v, not vs1re* (clang
 * rejects vs1re8.v / vs1re16.v / vs1re32.v / vs1re64.v);
 * segment loads / stores only take nf 2..8 (vlseg1e32.v and
 * vlseg9e32.v do not assemble); there is no fault-only-first
 * store (vse32ff.v does not assemble); the widening converts
 * only take a .v suffix and the narrowing converts only a
 * .w suffix (vfwcvt.xu.f.w / vfncvt.xu.f.v do not assemble).
 * The V gap from v0.1.149 (vlseg* / vsseg*, vlse* / vsse*,
 * vluxei* / vloxei* / vsuxei* / vsoxei*, vle*ff, vl1re* /
 * vs1r.v, vfmacc* and friends, vfwcvt* / vfncvt*, vfred*)
 * was filled in v0.1.150 — 125 words.
 * The Zba / Zbb words from v0.1.173 (sh1add / add.uw /
 * cpop / sext.b and 20 more, probe-riscv173.py) need
 * -march=rv64gc_zba_zbb; without _zba / _zbb they do
 * not assemble, and slli.uw takes a 6-bit immediate
 * 0..63 (64 fails), rori 0..63, roriw 0..31.
 * The Zbc / Zbs words from v0.1.174 (clmul / bset /
 * bclr and 7 more, probe-riscv174.py) are all plain,
 * no dotted words; they need -march=rv64gc_zbc_zbs,
 * bseti / bexti take a 6-bit immediate 0..63 (64
 * fails), and the old draft spellings sbset / sbclr /
 * sbinv / sbext do not assemble at all.
 * The Zbk* words from v0.1.175 (pack / brev8 /
 * xperm8 and 5 more, probe-riscv175.py) are all plain,
 * no dotted words; they need
 * -march=rv64gc_zbkb_zbkc_zbkx, and zip / unzip
 * are RV32-only (they do not assemble under rv64,
 * clang says "instruction requires RV32I").
 * The Zk* words from v0.1.176 (aes64es /
 * sha256sum0 / sm4ed and 26 more, probe-riscv176.py)
 * are all plain, no dotted words; they need
 * -march=rv64gc_zkn_zknh_zks_zkr (rv32:
 * rv32gc_zkn_zknh_zks_zkr); aes32* and the
 * sha512 h/l/r forms are RV32-only, aes64* and
 * the sha512 two-operand forms are RV64-only,
 * aes32* / sm4* take a bs immediate 0..3 (4
 * fails), aes64ks1i takes rnum 0..10 (11 fails),
 * and Zkr adds no mnemonic at all (the entropy
 * source is just the seed CSR).
 * The Zicond words from v0.1.177 (czero.eqz /
 * czero.nez, probe-riscv177.py) are both dotted,
 * no plain words; they need
 * -march=rv64gc_zicond_zihintpause (rv32:
 * rv32gc_zicond_zihintpause); pause
 * (Zihintpause, no operands) was already in
 * the plain table as the x86 pause, so
 * Zihintpause adds no word this round.
 * The Zfa words from v0.1.186 (fli.s /
 * fli.d / fminm.s / fmaxm.s / fround.s /
 * froundnx.s / fcvtmod.w.d and 4 more,
 * probe-zfa186.py) are all dotted, no
 * plain words; they need
 * -march=rv64gc_zfa (rv32:
 * rv32gc_zfa). fli.h is a Zfa word
 * but needs Zfh too (plain _zfa
 * rejects it), so it waits for the
 * Zfh version. fcvtmod.w.d takes a
 * rounding-mode third operand and
 * only rtz assembles; fli takes one
 * of 32 immediate constants (1.0 /
 * 0.5 / 2.0 and friends — 3.14159 /
 * 0.0 do not).
 * The Zfh / Zfhmin words from v0.1.187
 * (probe-zfh187.py) are all dotted, no
 * plain words; they need
 * -march=rv64gc_zfh (rv32:
 * rv32gc_zfh). Zfhmin is only the
 * float-to-half converts and the moves
 * (fcvt.h.s / fcvt.s.h / fcvt.h.d /
 * fcvt.d.h / fmv.h.x / fmv.x.h, 6
 * words) — the integer-to-half converts
 * (fcvt.w.h / fcvt.wu.h / fcvt.h.w /
 * fcvt.h.wu) need full Zfh, not
 * Zfhmin. fli.h is a Zfa word but
 * needs Zfh too, so it lands in this
 * round, in the Zfh-only group.
 * The Zvbb words from v0.1.188
 * (probe-zvbb188.py) are all dotted, no
 * plain words; they need
 * -march=rv64gcv_zvbb (rv32:
 * rv32gcv_zvbb). vclmul / vclmulh are
 * Zvbc words and vghsh / vgmul are
 * Zvkg words, not Zvbb — they do not
 * assemble under _zvbb at all, so they
 * wait for their own versions. vgmul
 * takes two operands (vgmul.vv v1, v2),
 * not three.
 * The Zvbc words from v0.1.189
 * (probe-zvbc189.py) are all dotted, no
 * plain words; they need
 * -march=rv64gcv_zvbc (rv32:
 * rv32gcv_zvbc). There is no .vi form
 * (vclmul.vi / vclmulh.vi do not
 * assemble); only .vv / .vx exist.
 * The Zvkg words from v0.1.190
 * (probe-zvkg190.py) are all dotted, no
 * plain words; they need
 * -march=rv64gcv_zvkg (rv32:
 * rv32gcv_zvkg). There is no .vx / .vi
 * form (vghsh.vx / vgmul.vx / vghsh.vi /
 * vgmul.vi do not assemble); only .vv
 * exists. The two words take different
 * operand counts: vghsh.vv takes three
 * (vghsh.vv v1, v2, v3) and vgmul.vv
 * takes two (vgmul.vv v1, v2) — vgmul
 * with three operands is rejected with
 * invalid operand, vghsh with two with
 * too few operands.
 * The Zvkn words from v0.1.191
 * (probe-zvkn191.py) are all dotted, no
 * plain words; they need
 * -march=rv64gcv_zvkn (rv32:
 * rv32gcv_zvkn). There is no .vx form
 * (vaesdf.vx / vaesdm.vx / vaesef.vx /
 * vaesem.vx do not assemble); only .vv /
 * .vs / .vi exist. The .vv and .vs forms
 * take two operands (vaesdf.vv v1, v2)
 * and the .vi forms take three, the third
 * an immediate round number (vaeskf1.vi
 * v1, v2, 0) — a .vv form with three
 * operands is rejected with invalid
 * operand, a .vi form with two with too
 * few operands. Zvkn is a composite
 * extension (Zvkned + Zvknha / Zvknhb +
 * Zvkb + Zvkt), so under _zvkn seven
 * Zvbb words (vbrev8 / vrev8 / vrol /
 * vror) and the three Zvknhb SHA words
 * (vsha2ms / vsha2ch / vsha2cl) assemble
 * too — the Zvbb seven are already in
 * the table, the SHA three entered the
 * table in v0.1.193 (probe-zvknhb193.py),
 * and vandn.vv / vandn.vx entered the
 * table in v0.1.194 (probe-zvkb194.py).
 * The Zvks words from v0.1.192
 * (probe-zvks192.py) are all dotted, no
 * plain words; they need
 * -march=rv64gcv_zvks (rv32:
 * rv32gcv_zvks). Zvks is a composite
 * extension (Zvksed + Zvksh + Zvkb +
 * Zvkt) and does NOT include Zvknhb, so
 * the vsha2 words do not assemble under
 * _zvks at all, and the vsha256 / vsha512
 * names from the original work order do
 * not exist as vector instructions
 * anywhere (unrecognized instruction
 * mnemonic in both clang 21.0.0 and
 * 23.0.1). The real Zvks words are four:
 * vsm4r.vs / vsm4k.vi (SM4, Zvksed) and
 * vsm3me.vv / vsm3c.vi (SM3, Zvksh).
 * vsm4r.vs takes two operands
 * (vsm4r.vs v1, v2) and there is no .vv
 * form; vsm3me.vv takes three
 * (vsm3me.vv v1, v2, v3); the .vi forms
 * take three, the third an immediate
 * (vsm4k.vi v1, v2, 0) — a .vs form with
 * three operands is rejected with invalid
 * operand, a .vi form with two with too
 * few operands, and the immediate only
 * has to fit in 5 bits (0–31 assemble,
 * 32 does not). Under _zvks nine Zvkb
 * words assemble too — the seven Zvbb
 * words above are already in the table
 * and vandn.vv / vandn.vx entered the
 * table in v0.1.194 (probe-zvkb194.py).
 * The Zvknhb words from v0.1.193
 * (probe-zvknhb193.py) are all dotted, no
 * plain words; they need
 * -march=rv64gcv_zvknhb (rv32:
 * rv32gcv_zvknhb). All three take three
 * operands (vsha2ms.vv v1, v2, v3) — a
 * .vv form with two is rejected with too
 * few operands, and there is no .vs /
 * .vx form at all. Zvknhb is a sub-extension
 * of Zvkn, so the three words assemble
 * under _zvkn too; LLVM's predicate for
 * them is 'Zvknha' or 'Zvknhb', so they
 * assemble under _zvknha as well (the
 * manual difference is only the SEW:
 * Zvknha runs SHA-256 at SEW=32, Zvknhb
 * adds SHA-512 at SEW=64, and the
 * assembler does not check SEW). The
 * scalar SHA words (sha256sig0 / sha256sum0)
 * are Zknh words, not Zvknha — they take
 * two operands and only assemble under
 * _zknh. The vsha2c.vv name from the
 * riscv-crypto manual does not exist as
 * an instruction anywhere (unrecognized
 * instruction mnemonic under _zvknhb /
 * _zvkn / _zvknha / _zvks / _zknh).
 * The Zvkb words from v0.1.194
 * (probe-zvkb194.py) are all dotted, no
 * plain words; they need
 * -march=rv64gcv_zvkb (rv32:
 * rv32gcv_zvkb). Two are new Zvkb words
 * (vandn.vv / vandn.vx); the other seven
 * that assemble under _zvkb were already
 * in the table from v0.1.188 (Zvbb).
 * The two vandn words take three
 * operands (vandn.vv v1, v2, v3 /
 * vandn.vx v1, v2, a0) — a .vv form
 * with two is rejected with too few
 * operands, and there is no .vs / .vi
 * form at all: vandn.vi does not exist
 * as an instruction anywhere
 * (unrecognized instruction mnemonic
 * under _zvkb / _zvkn / _zvbb / _zvks /
 * _zvknhb). Zvkb is a sub-extension of
 * Zvkn and of Zvks, so the nine words
 * assemble under _zvkn and _zvks too;
 * in LLVM Zvkb is a subset of Zvbb, so
 * the nine assemble under _zvbb as
 * well, but none of them assemble under
 * _zvknhb (Zvknhb holds no Zvkb). The
 * Zvbb-only words (vbrev.v / vclz.v /
 * vctz.v / vcpop.v / vwsll.vv / vwsll.vx
 * / vwsll.vi) do not assemble under
 * _zvkb at all — the assembler only
 * accepts them under _zvbb. vbrev.v is
 * a Zvbb word the v0.1.188 probe missed
 * (its candidate list never had it); it
 * entered the table in v0.1.194 as a
 * Zvbb fill-in, not a Zvkb word.
 * The Zimop / Zcmop words from v0.1.197
 * (probe-zimop197.py) are all dotted, no
 * plain words; mop.r.0-mop.r.31 take two
 * operands (mop.r.0 a0, a1) and mop.rr.0-
 * mop.rr.7 take three (mop.rr.0 a0, a1, a2)
 * under -march=rv64gcv_zimop (rv32:
 * rv32gcv_zimop); the eight c.mop words
 * (c.mop.1 / c.mop.3 / c.mop.5 / c.mop.7 /
 * c.mop.9 / c.mop.11 / c.mop.13 / c.mop.15,
 * no operands) need -march=rv64gc_zcmop
 * (rv32: rv32gc_zcmop). Only the odd c.mop
 * numbers exist — the even ones (c.mop.0 /
 * c.mop.2 / ... / c.mop.14) are unrecognized
 * instruction mnemonics under every gate;
 * c.mop.0's encoding slot is c.nop (0001),
 * which was already in the table. The two
 * families only assemble under their own
 * gates (both open under _zimop_zcmop) and
 * never under _zvkn / _zba / _zbb.
 * The Zicbom / Zicboz / Zicbop /
 * Zihintntl words from v0.1.198
 * (probe-zicache198.py) are all dotted,
 * no plain words; cbo.clean / cbo.flush
 * / cbo.inval take a zero-offset address
 * (cbo.clean 0(a0)) under
 * -march=rv64gc_zicbom (rv32:
 * rv32gc_zicbom), cbo.zero the same
 * under -march=rv64gc_zicboz (rv32:
 * rv32gc_zicboz), prefetch.i / prefetch.r
 * / prefetch.w the same under
 * -march=rv64gc_zicbop (rv32:
 * rv32gc_zicbop) — a bare register or a
 * nonzero offset is rejected (the offset
 * must be 0); ntl.p1 / ntl.pall / ntl.s1
 * / ntl.all take no operands under
 * -march=rv64gc_zihintntl (rv32:
 * rv32gc_zihintntl). There is no bare
 * prefetch form and no ntl.p2 / ntl.s2 /
 * ntl.p0 / ntl.s0 — all unrecognized
 * instruction mnemonics; the bare word
 * prefetch was already in the plain table
 * (an x86 word). Each family only
 * assembles under its own gate (all four
 * open under the combined gate) and never
 * under _zvkn / _zba / _zbb.
 * The 36 base-V floating-point leftovers from v0.1.200
 * (probe-zvfh200.py) are all dotted, no plain words:
 * the 199 probe found them unlisted (vfclass.v /
 * vfsgnj.vv / vfwadd.vv / vfwmacc.vv / vfmerge.vfm
 * and friends) and this round re-verified every one
 * under _zve32f (rv64gcv_zve32f) and rv64gcv — all 36
 * assemble under both gates, 6 spot-checked under
 * rv32gcv_zve32f, none under rv64gc. Conversions and
 * unary forms (vfclass.v / vfcvt.f.x.v / vfcvt.f.xu.v
 * / vfcvt.x.f.v / vfcvt.xu.f.v) take vd, vs2; plain
 * arithmetic .vf forms take vd, vs2, rs1; the fused
 * multiply-add family .vf forms (vfwmacc / vfwmsac /
 * vfwnmacc / vfwnmsac) take vd, rs1, vs2; .vv / .wv /
 * .vs forms take vd, vs2, vs3; vfmerge.vfm takes vd,
 * vs2, rs1, v0. The highlighter does not check gates
 * — a word in the table dyes wherever it appears.
 * The 6 BF16 words from v0.1.201
 * (probe-bf16201.py) are all dotted, no plain words:
 * scalar Zfbfmin converts (fcvt.bf16.s / fcvt.s.bf16,
 * both operands floating-point registers, optional
 * , dyn) take fa0, fa1; vector Zvfbfmin converts
 * (vfncvtbf16.f.f.w / vfwcvtbf16.f.f.v) take vd, vs2
 * (masked , v0.t allowed); widening multiply-add
 * Zvfbfwma (vfwmaccbf16.vv / vfwmaccbf16.vf) takes
 * vd, vs2, vs3 for .vv and vd, rs1, vs2 for .vf.
 * Each word only assembles under its own gate
 * (fcvt.* under rv64gc_zfbfmin, vfncvtbf16 /
 * vfwcvtbf16 under rv64gcv_zvfbfmin, vfwmaccbf16
 * under rv64gcv_zvfbfwma), none under rv64gcv or
 * rv64gc; Zvfbfwma implies Zvfbfmin, so the two
 * converts also assemble under the _zvfbfwma gate.
 * The dotted spellings in the manual (vfncvt.bf16.f.w
 * / vfwcvt.f.bf16.v / vfwmacc.bf16.vv and friends) do
 * not assemble in clang 21 — LLVM spells bf16 fused
 * into the stem. The highlighter does not check gates
 * — a word in the table dyes wherever it appears.
 * The 3 Svinval words from v0.1.202
 * (probe-svinval202.py) are all dotted, no plain words:
 * no-operand forms (sfence.inval.ir / sfence.w.inval)
 * take no operands at all — one operand is already
 * invalid; the two-operand form (sinval.vma a0, a1,
 * vaddr, asid) takes exactly two — one or zero
 * operands is too few, three is invalid. Each word
 * only assembles under its own gate (rv64gc_svinval),
 * none under rv64gc; the bare sfence.inval spelling
 * does not assemble at all (unrecognized, did-you-mean
 * sfence.w.inval), and sfence.vma — the old spelling
 * it replaces — was already in the table. Svinval is
 * complete with these 3 words; there is no fourth.
 * Encodings (readelf -x .text, twice identical):
 * sfence.inval.ir 18100073, sfence.w.inval 18000073,
 * sinval.vma 16b50073. The highlighter does not check
 * gates — a word in the table dyes wherever it appears.
 * The 17 hypervisor words from v0.1.203
 * (probe-h203.py) are all dotted, no plain words.
 * rv64h is not a legal march at all (invalid arch
 * name); the real gate is rv64gc_h. Fifteen words
 * assemble only under the H gate: the fences
 * (hfence.gvma / hfence.vvma, two-register form
 * a0, a1 — the one-register and bare forms are
 * x0-default abbreviations that assemble even
 * under plain rv64gc, an assembler quirk pinned
 * in the probe) and the virtual-memory accesses
 * (hlv.b / hlv.bu / hlv.h / hlv.hu / hlv.w /
 * hlv.wu / hlv.d / hlvx.hu / hlvx.wu loads and
 * hsv.b / hsv.h / hsv.w / hsv.d stores, a0, (a1)
 * form, nonzero offset rejected). The other two
 * (hinval.gvma / hinval.vvma, exactly two
 * registers) assemble only under _svinval, not
 * under _h alone — they are the Svinval
 * hypervisor invalidations, so their gate lives
 * with Svinval. hlv.d / hlv.wu / hsv.d are the
 * 64-bit forms and reject on rv32 (requires
 * RV64I); the other 14 assemble on rv32 too.
 * Encodings (readelf -x .text, twice identical):
 * hfence.gvma 62b50073, hfence.vvma 22b50073,
 * hinval.gvma 66b50073, hinval.vvma 26b50073,
 * hlv.b 6005c573, hlv.bu 6015c573, hlv.d
 * 6c05c573, hlv.h 6405c573, hlv.hu 6415c573,
 * hlv.w 6805c573, hlv.wu 6815c573, hlvx.hu
 * 6435c573, hlvx.wu 6835c573, hsv.b 62a5c073,
 * hsv.d 6ea5c073, hsv.h 66a5c073, hsv.w
 * 6aa5c073. The highlighter does not check
 * gates — a word in the table dyes wherever it appears.
 * The 6 CFI words from v0.1.204
 * (probe-cfi204.py) split across the tables:
 * 4 plain (lpad / sspopchk / sspush / ssrdp)
 * and 2 dotted (ssamoswap.d / ssamoswap.w).
 * The bare _zicfilp / _zicfiss gates are
 * experimental extensions in both clang 21.0.0
 * and 23.0.1: without the experimental switch
 * they are rejected, and with the switch but
 * no version number they are rejected too —
 * the real gates are the switch plus
 * _zicfilp1p0 / _zicfiss1p0. lpad assembles
 * only under the Zicfilp gate, exactly one
 * immediate 0..1048575 (lpad 0; a register
 * form and a bare form do not exist). The
 * other five assemble only under the Zicfiss
 * gate: sspush / sspopchk take only ra or t0
 * (x1 / x5 are the same form; a0 is rejected
 * with register must be ra or t0), ssrdp
 * takes one general register (ssrdp a0), and
 * ssamoswap.w / ssamoswap.d take three
 * operands a0, a1, (a2) (a zero offset may be
 * written, a nonzero offset is rejected; the
 * bare ssamoswap is not a mnemonic at all).
 * The .aq / .rl / .aqrl suffix forms of
 * ssamoswap assemble too but are not listed
 * separately — the same rule as the older AMO
 * family (amoswap.w.aq assembles, only
 * amoswap.w is in the table), so the scanner
 * dyes the ssamoswap.w span and leaves the
 * .aq tail plain. ssamoswap.d is the 64-bit
 * form and rejects on rv32 (requires RV64I);
 * the other five assemble on rv32 too.
 * Encodings (readelf -x .text, twice identical):
 * lpad 0 is 00000017, ssamoswap.d 48b6352f,
 * ssamoswap.w 48b6252f, sspopchk cdc0c073,
 * sspush ce104073, ssrdp cdc04573 (the ra /
 * a0 / a0, a1, (a2) forms). The highlighter
 * does not check gates — a word in the table
 * dyes wherever it appears.
 * The 3 CSR counter words from v0.1.205
 * (probe-csr205.py) are all plain:
 * rdcycleh / rdinstreth / rdtimeh, the
 * RV32 high-half counter reads. The probe
 * covered 13 candidates: 10 were already
 * in the plain table (rdcycle / rdtime /
 * rdinstret and the CSR pseudo-instructions
 * csrr / csrw / csrs / csrc / csrwi /
 * csrsi / csrci) and only the 3 high-half
 * forms were missing; the 6 controls
 * csrrw / csrrs / csrrc / csrrwi / csrrsi /
 * csrrci were already in the table too.
 * Each high-half word takes exactly one
 * general register (rdcycleh a0; a bare
 * form and a two-operand form reject) and
 * assembles only on rv32 — on rv64 clang
 * rejects it with requires RV32I Base
 * Instruction Set, the normal RV32-only
 * drop, not a bug. Encodings (readelf -x
 * .text, twice identical): rdcycleh
 * c8002573, rdinstreth c8202573, rdtimeh
 * c8102573 (the a0 forms). The highlighter
 * does not check width — a word in the
 * table dyes wherever it appears.
 * The 6 pseudo-instruction words from
 * v0.1.206 (probe-pseudo206.py) split
 * across the tables: 2 plain (lla /
 * negw) and 4 dotted (vmv1r.v / vmv2r.v
 * / vmv4r.v / vmv8r.v, the whole-register
 * vector moves). The probe covered 37
 * candidates (9 vector moves, 28 scalar
 * pseudo-instructions): 31 were already
 * in the tables (vmv.v.v / vmv.v.x /
 * vmv.v.i / vmv.s.x / vmv.x.s dotted and
 * mv / not / neg / sext.w / seqz / snez
 * / sltz / sgtz / beqz / bnez / blez /
 * bgez / bltz / bgtz / bgt / ble / bgtu
 * / bleu / j / jr / ret / call / tail /
 * nop / li / la) and only these 6 were
 * missing. The round first rechecked
 * the NDK: r31 stable is still not out
 * (latest LTS r30, latest pre-release
 * r31 beta 1), so the 4 A64 leftovers
 * (autibza / pacibza / cmlo / cmls) stay
 * out. Each vmvNr.v takes exactly two
 * vector registers (vmv1r.v v8, v16; a
 * bare form, a one-operand form and the
 * nonexistent vmv3r.v / vmv16r.v /
 * vmv1r.x reject) and assembles on rv32
 * too. negw takes two general registers
 * (negw a0, a1) and is the 64-bit form:
 * on rv32 clang rejects it with requires
 * RV64I Base Instruction Set, like the
 * already-tabled sext.w. lla takes a
 * register and a symbol (lla a0, foo)
 * and assembles on rv32 too. Encodings
 * (llvm-objdump -d, twice identical):
 * vmv1r.v 9f003457, vmv2r.v 9f00b457,
 * vmv4r.v 9f01b457, vmv8r.v 9f03b457,
 * negw 40b0053b (the v8, v16 / a0, a1
 * forms), lla 00000517 (the auipc first
 * word of the two-word expansion). The
 * highlighter does not check width — a
 * word in the table dyes wherever it
 * appears.
 * The 18 compressed words from v0.1.207
 * (probe-c207.py) are all dotted, no
 * plain words. The probe covered 59
 * candidates (43 C base forms, 12 Zcb
 * forms, 4 128-bit forms): 37 were
 * already in the table (c.add / c.addi /
 * c.addi16sp / c.addi4spn / c.addiw /
 * c.addw / c.and / c.andi / c.beqz /
 * c.bnez / c.ebreak / c.fld / c.fldsp /
 * c.fsd / c.fsdsp / c.j / c.jalr / c.jr /
 * c.ld / c.ldsp / c.li / c.lui / c.lw /
 * c.lwsp / c.mv / c.nop / c.or / c.sd /
 * c.sdsp / c.slli / c.srai / c.srli /
 * c.sub / c.subw / c.sw / c.swsp /
 * c.xor) and only these 18 were missing.
 * Five are RV32-only (c.flw / c.flwsp /
 * c.fsw / c.fswsp / c.jal — on rv64
 * clang rejects them, their encoding
 * slots belong to c.ld / c.ldsp / c.sd /
 * c.sdsp / c.addiw there; c.flw and c.ld
 * share 6188), c.unimp assembles on
 * both widths (0000), and the 12 Zcb
 * words (c.lbu / c.lhu / c.lh / c.sb /
 * c.sh / c.zext.b / c.sext.b / c.zext.h /
 * c.sext.h / c.zext.w / c.not / c.mul)
 * need _zcb — c.sext.b / c.zext.h /
 * c.sext.h need _zbb on top, c.zext.w
 * needs _zba on top and is RV64-only.
 * The 128-bit forms c.lq / c.sq / c.lqsp /
 * c.sqsp assemble under no gate and stay
 * out. Encodings (llvm-objdump -d, twice
 * identical): c.flw 6188, c.flwsp 6502,
 * c.fsw e188, c.fswsp e02a, c.jal 2001,
 * c.lbu 8188, c.lh 85c8, c.lhu 8588,
 * c.mul 9d4d, c.not 9d75, c.sb 8988,
 * c.sext.b 9d65, c.sext.h 9d6d, c.sh
 * 8d88, c.unimp 0000, c.zext.b 9d61,
 * c.zext.h 9d69, c.zext.w 9d71 (the a0 /
 * fa0 forms). The highlighter does not
 * check width — a word in the table dyes
 * wherever it appears.
 * The 14 Zvbb words and the 2 Zvkg
 * words (vghsh / vgmul) do not assemble
 * under _zvbc at all, and the 4 Zvbc
 * words do not assemble under _zvbb —
 * each family dyes only under its own
 * extension.
 * The A32 VFP words from v0.1.178 (vadd.f32 /
 * vcmp.f32 / vcvt.f32.f64 and 53 more dotted,
 * probe-a32vfp178.py) need
 * --target=armv7-linux-gnueabi -mcpu=cortex-a15
 * -mfpu=vfpv4; without _vfpv4 the fused
 * multiply-add words (vfma / vfms / vfnma /
 * vfnms) do not assemble. The bare stems
 * (vadd / vcmp / vcvt and friends) do not
 * assemble at all — a VFP data-processing
 * word needs its precision suffix — except
 * bare vsqrt (it assembles as vsqrt.f32,
 * same encoding eeb10ae0) and bare vmov
 * (the core-to-VFP moves: vmov s0, r0 /
 * vmov r0, s0 / vmov d0, r0, r1 / vmov r0,
 * r1, d0), which are the only two plain
 * words this round. The half-precision
 * converts only take the vcvtb / vcvtt
 * spellings (vcvt.f16.f32 does not
 * assemble); scalar half-precision
 * arithmetic (vadd.f16) needs full
 * half-float, which armv7 does not have.
 * The fixed-point convert needs the same
 * register twice (vcvt.s32.f32 s0, s0, #8).
 * The vrint / vsel / vminnm / vmaxnm words
 * are ARMv8 (FPARMv8), not VFPv4 — they
 * assemble under -mfpu=fp-armv8 only, and
 * stay out until the next A32 round.
 * The A32 ARMv8 FP words from v0.1.179
 * (vrintz.f32 / vselge.f32 / vminnm.f32
 * and 25 more dotted, probe-a32armv8fp179.py)
 * are that next A32 round: vrint* (vrinta /
 * vrintn / vrintp / vrintm / vrintx /
 * vrintz / vrintr, 2 operands), vsel*
 * (vselge / vseleq / vselgt / vselvs, 3
 * operands — the condition code is part
 * of the stem, bare vsel.f32 is not a
 * word) and vminnm / vmaxnm (3 operands)
 * need --target=armv7-linux-gnueabi
 * -mcpu=cortex-a15 -mfpu=fp-armv8; under
 * plain vfpv4 none of them assemble.
 * vminnm / vmaxnm are not predicable
 * (vminnmeq.f32 is rejected, unlike
 * vaddeq.f32), and vrintz takes no #0
 * immediate in LLVM's A32 assembler (too
 * many operands). The bare stems (vrint /
 * vsel / vminnm / vmaxnm) do not assemble
 * — same precision-suffix rule as VFP.
 * The two revived half-precision words
 * (vadd.f16 / vcmp.f16) need
 * -march=armv8-a+fp16 (or armv8.2-a+fp16);
 * no -mfpu form turns them on.
 * vcvt.f16.f32 / vcvt.f32.f16 still do
 * not assemble under any flag — only
 * vcvtb / vcvtt spellings exist. That
 * closes A32 scalar floating-point: VFP
 * (v0.1.178) plus ARMv8 FP plus
 * half-precision, all verified.
 * The A32 NEON words from v0.1.180
 * (probe-a32neon180.py) are the first
 * half of the NEON family: vadd.i8 /
 * vsub.i8 / vmul.i8 (3 operands, d
 * form), vld1.8 / vst1.8 ({d0}, [r0]),
 * vmov.i8 (d0, #1 — vmov.i64 takes a
 * repeating-byte immediate like
 * #0x0101010101010101, #1 does not
 * assemble), vshl.s8 (register form)
 * and vshl.i8 (immediate #3) / vshr.s8
 * (immediate only), vand.8 / vorr.8 /
 * veor.8 (3 operands) and vzip.8 /
 * vuzp.8 / vtrn.8 (2 operands), all
 * under --target=armv7-linux-gnueabi
 * -mcpu=cortex-a15 -mfpu=neon; under
 * plain vfpv4 none of them assemble.
 * The bare logical stems (vand / vorr
 * / veor) assemble too — they are the
 * .8 forms (same encoding as vand.8),
 * so they live in the plain table.
 * vdup.64 has no form that assembles
 * (scalar and lane forms both fail),
 * and the second half (vdup / vtbl /
 * vtbx / vqadd / vhadd / vrshl / vcge
 * / vcgt / vceq / vbsl / vbit / vbif)
 * stays out until v0.1.181.
 * The second half from v0.1.181
 * (probe-a32neon181.py) closes NEON:
 * vrev16.8 / vrev32.8 / vrev64.32 (2
 * operands, d form), vdup.8 (d0, r0 —
 * .64 has no scalar form), vtbl.8 /
 * vtbx.8 (d0, {d1}, d2), vqadd.s8 /
 * vhadd.s8 (3 operands — vhadd has
 * no .s64 / .u64 form) / vrshl.s8,
 * vcge.s8 / vcgt.s8 / vceq.s8 (3
 * operands, .f32 too), vbsl.8 / vbit.8
 * / vbif.8 (3 operands), all under the
 * same neon target; under plain vfpv4
 * none of them assemble. The bare
 * logical stems (vbsl / vbit / vbif)
 * assemble too — they are the .8
 * forms (same encoding as vbsl.8),
 * so they live in the plain table.
 * vdup.64 still has no form that
 * assembles, and stays out.
 * The VFP transfer / system words from v0.1.182
 * (probe-a32vfp182.py) close that queue:
 * vldr.32 / vldr.64 (s0 / d0, [r0] — .32
 * is the same encoding as .f32, .64 the
 * same as .f64, and the bare vldr is the
 * .32 form), vstr.32 / vstr.64 the same
 * way, vldm.32 (r0, {s0-s15}) / vldm.64
 * (r0, {d0-d7}) / vstm.32 / vstm.64, the
 * addressing-mode forms vldmia / vstmia
 * (same encoding as the bare vldm /
 * vstm — ia is the default mode) and
 * vldmdb / vstmdb (writeback is
 * mandatory: r0!, {...} assembles, r0
 * without ! does not), vpush.32 /
 * vpop.32 ({s0-s15}) / vpush.64 /
 * vpop.64 ({d0-d7}), all under the same
 * vfpv4 target; under neon they assemble
 * too. The bare stems (vldr / vstr /
 * vldm / vstm / vpush / vpop) assemble
 * too, so they live in the plain table.
 * vmrs / vmsr (r0, fpscr / fpscr, r0)
 * take no datatype suffix: vmrs.32 and
 * friends have no form that assembles,
 * and stay out.
 * The A32 remainder dotted words
 * from v0.1.222
 * (probe-a32rest222.py) are 343
 * more: b.w / bl.w, the crypto
 * forms aesd.8 / sha1h.32 /
 * sha256h.32 / vmull.p64, the
 * MVE forms vctp.8 / vldrb.8 /
 * vldrb.u8 / vstrw.32 (both
 * spellings assemble, both are
 * in), the NEON/MVE .s/.u suffix
 * sweep vadd.s8 / vmla.s32 /
 * vmax.u16 / vshl.s8 / vshr.s8 /
 * vshrn.i32 / vqshrn.s32 and
 * friends, the long forms
 * vaddl.s8 / vmull.s8 / vmlal.s8,
 * vcmla.f32 / vcadd.s16 and the
 * complex forms, vmladav.s16 /
 * vmlaldav.s16 and the DSP
 * accumulate forms, vrinta.f16
 * and the FP16 q forms, vmax.f32
 * / vmin.f32, vfma.f16 and the
 * scalar FP16 remainder
 * vsub.f16 / vabs.f16. The 4
 * stragglers vcvt.f16.f32 /
 * vcvt.f32.f16 / vsel.f32 /
 * vdup.64 were re-probed in MVE
 * q form and still assemble
 * under no gate.
 */
private val ASSEMBLY_DOTTED_MNEMONICS = setOf(
    // RV64I 带点 (5)
    "fence.i", "fence.tso", "sext.w", "sfence.vma", "zext.w",
    // A 带点 (22)
    "amoadd.d", "amoadd.w", "amoand.d", "amoand.w", "amomax.d", "amomax.w", "amomaxu.d", "amomaxu.w",
    "amomin.d", "amomin.w", "amominu.d", "amominu.w", "amoor.d", "amoor.w", "amoswap.d", "amoswap.w",
    "amoxor.d", "amoxor.w", "lr.d", "lr.w", "sc.d", "sc.w",
    // F 带点 (28)
    "fadd.s", "fclass.s", "fcvt.l.s", "fcvt.lu.s", "fcvt.s.l", "fcvt.s.lu", "fcvt.s.w", "fcvt.s.wu",
    "fcvt.w.s", "fcvt.wu.s", "fdiv.s", "feq.s", "fle.s", "flt.s", "fmadd.s", "fmax.s",
    "fmin.s", "fmsub.s", "fmul.s", "fmv.w.x", "fmv.x.w", "fnmadd.s", "fnmsub.s", "fsgnj.s",
    "fsgnjn.s", "fsgnjx.s", "fsqrt.s", "fsub.s",
    // D 带点 (30)
    "fadd.d", "fclass.d", "fcvt.d.l", "fcvt.d.lu", "fcvt.d.s", "fcvt.d.w", "fcvt.d.wu", "fcvt.l.d",
    "fcvt.lu.d", "fcvt.s.d", "fcvt.w.d", "fcvt.wu.d", "fdiv.d", "feq.d", "fle.d", "flt.d",
    "fmadd.d", "fmax.d", "fmin.d", "fmsub.d", "fmul.d", "fmv.d.x", "fmv.x.d", "fnmadd.d",
    "fnmsub.d", "fsgnj.d", "fsgnjn.d", "fsgnjx.d", "fsqrt.d", "fsub.d",
    // C 带点 (37)
    "c.add", "c.addi", "c.addi16sp", "c.addi4spn", "c.addiw", "c.addw", "c.and", "c.andi",
    "c.beqz", "c.bnez", "c.ebreak", "c.fld", "c.fldsp", "c.fsd", "c.fsdsp", "c.j",
    "c.jalr", "c.jr", "c.ld", "c.ldsp", "c.li", "c.lui", "c.lw", "c.lwsp",
    "c.mv", "c.nop", "c.or", "c.sd", "c.sdsp", "c.slli", "c.srai", "c.srli",
    "c.sub", "c.subw", "c.sw", "c.swsp", "c.xor",
    // V 带点 (100)
    "vadd.vi", "vadd.vv", "vadd.vx", "vand.vi", "vand.vv", "vand.vx", "vcompress.vm", "vdiv.vv",
    "vdiv.vx", "vfadd.vf", "vfadd.vv", "vfdiv.vf", "vfdiv.vv", "vfirst.m", "vfmax.vv", "vfmin.vv",
    "vfmul.vf", "vfmul.vv", "vfmv.f.s", "vfmv.s.f", "vfmv.v.f", "vfsqrt.v", "vfsub.vf", "vfsub.vv",
    "vid.v", "viota.m", "vle16.v", "vle32.v", "vle64.v", "vle8.v", "vlm.v", "vmand.mm",
    "vmax.vv", "vmax.vx", "vmerge.vim", "vmerge.vvm", "vmerge.vxm", "vmin.vv", "vmin.vx", "vmor.mm",
    "vmsbf.m", "vmseq.vi", "vmseq.vv", "vmseq.vx", "vmsgt.vx", "vmsif.m", "vmsle.vv", "vmsle.vx",
    "vmslt.vv", "vmslt.vx", "vmsne.vi", "vmsne.vv", "vmsne.vx", "vmsof.m", "vmul.vv", "vmul.vx",
    "vmulh.vv", "vmulhu.vv", "vmv.s.x", "vmv.v.i", "vmv.v.v", "vmv.v.x", "vmv.x.s", "vmxor.mm",
    "vor.vi", "vor.vv", "vor.vx", "vpopc.m", "vredand.vs", "vredmax.vs", "vredmin.vs", "vredsum.vs",
    "vrem.vv", "vrem.vx", "vrgather.vi", "vrgather.vv", "vrgather.vx", "vse16.v", "vse32.v", "vse64.v",
    "vse8.v", "vsext.vf2", "vsext.vf4", "vslide1down.vx", "vslide1up.vx", "vslidedown.vx", "vslideup.vx", "vsm.v",
    "vsub.vv", "vsub.vx", "vwadd.vv", "vwaddu.vv", "vwmul.vv", "vwsub.vv", "vwsubu.vv", "vxor.vi",
    "vxor.vv", "vxor.vx", "vzext.vf2", "vzext.vf4",
    // V 分段读写 (56)
    "vlseg2e16.v", "vlseg2e32.v", "vlseg2e64.v", "vlseg2e8.v", "vlseg3e16.v", "vlseg3e32.v", "vlseg3e64.v", "vlseg3e8.v",
    "vlseg4e16.v", "vlseg4e32.v", "vlseg4e64.v", "vlseg4e8.v", "vlseg5e16.v", "vlseg5e32.v", "vlseg5e64.v", "vlseg5e8.v",
    "vlseg6e16.v", "vlseg6e32.v", "vlseg6e64.v", "vlseg6e8.v", "vlseg7e16.v", "vlseg7e32.v", "vlseg7e64.v", "vlseg7e8.v",
    "vlseg8e16.v", "vlseg8e32.v", "vlseg8e64.v", "vlseg8e8.v", "vsseg2e16.v", "vsseg2e32.v", "vsseg2e64.v", "vsseg2e8.v",
    "vsseg3e16.v", "vsseg3e32.v", "vsseg3e64.v", "vsseg3e8.v", "vsseg4e16.v", "vsseg4e32.v", "vsseg4e64.v", "vsseg4e8.v",
    "vsseg5e16.v", "vsseg5e32.v", "vsseg5e64.v", "vsseg5e8.v", "vsseg6e16.v", "vsseg6e32.v", "vsseg6e64.v", "vsseg6e8.v",
    "vsseg7e16.v", "vsseg7e32.v", "vsseg7e64.v", "vsseg7e8.v", "vsseg8e16.v", "vsseg8e32.v", "vsseg8e64.v", "vsseg8e8.v",
    // V 步长读写 (8)
    "vlse16.v", "vlse32.v", "vlse64.v", "vlse8.v", "vsse16.v", "vsse32.v", "vsse64.v", "vsse8.v",
    // V 索引读写 (16)
    "vloxei16.v", "vloxei32.v", "vloxei64.v", "vloxei8.v", "vluxei16.v", "vluxei32.v", "vluxei64.v", "vluxei8.v",
    "vsoxei16.v", "vsoxei32.v", "vsoxei64.v", "vsoxei8.v", "vsuxei16.v", "vsuxei32.v", "vsuxei64.v", "vsuxei8.v",
    // V 首错读写 (4)
    "vle16ff.v", "vle32ff.v", "vle64ff.v", "vle8ff.v",
    // V 整寄存器读写 (5)
    "vl1re16.v", "vl1re32.v", "vl1re64.v", "vl1re8.v", "vs1r.v",
    // V 浮点乘加 (16)
    "vfmacc.vf", "vfmacc.vv", "vfmadd.vf", "vfmadd.vv", "vfmsac.vf", "vfmsac.vv", "vfmsub.vf", "vfmsub.vv",
    "vfnmacc.vf", "vfnmacc.vv", "vfnmadd.vf", "vfnmadd.vv", "vfnmsac.vf", "vfnmsac.vv", "vfnmsub.vf", "vfnmsub.vv",
    // V 浮点宽窄转换 (15)
    "vfncvt.f.f.w", "vfncvt.f.x.w", "vfncvt.f.xu.w", "vfncvt.rod.f.f.w", "vfncvt.rtz.x.f.w", "vfncvt.rtz.xu.f.w", "vfncvt.x.f.w", "vfncvt.xu.f.w",
    "vfwcvt.f.f.v", "vfwcvt.f.x.v", "vfwcvt.f.xu.v", "vfwcvt.rtz.x.f.v", "vfwcvt.rtz.xu.f.v", "vfwcvt.x.f.v", "vfwcvt.xu.f.v",
    // V 浮点规约 (5)
    "vfredmax.vs", "vfredmin.vs", "vfredosum.vs", "vfredsum.vs", "vfredusum.vs",
    // Zba 带点 (5)
    "add.uw", "sh1add.uw", "sh2add.uw", "sh3add.uw", "slli.uw",
    // Zbb 带点 (4)
    "orc.b", "sext.b", "sext.h", "zext.h",
    // RISC-V Zicond (2)
    "czero.eqz", "czero.nez",
    // RISC-V Zfa (11)
    "fcvtmod.w.d", "fli.d", "fli.s", "fmaxm.d", "fmaxm.s", "fminm.d", "fminm.s", "fround.d",
    "fround.s", "froundnx.d", "froundnx.s",
    // RISC-V Zfhmin (转换／移动，6)
    "fcvt.d.h", "fcvt.h.d", "fcvt.h.s", "fcvt.s.h", "fmv.h.x", "fmv.x.h",
    // RISC-V Zfh (算术／比较／分类／fli.h，23)
    "fadd.h", "fclass.h", "fcvt.h.w", "fcvt.h.wu", "fcvt.w.h", "fcvt.wu.h", "fdiv.h", "feq.h",
    "fle.h", "fli.h", "flt.h", "fmadd.h", "fmax.h", "fmin.h", "fmsub.h", "fmul.h",
    "fnmadd.h", "fnmsub.h", "fsgnj.h", "fsgnjn.h", "fsgnjx.h", "fsqrt.h", "fsub.h",
    // RISC-V Zvbb (计数／旋转／反转／加宽移位，14)
    "vbrev.v", "vbrev8.v", "vclz.v", "vcpop.v", "vctz.v", "vrev8.v", "vrol.vv", "vrol.vx",
    "vror.vi", "vror.vv", "vror.vx", "vwsll.vi", "vwsll.vv", "vwsll.vx",
    // RISC-V Zvbc (无进位乘，4)
    "vclmul.vv", "vclmul.vx", "vclmulh.vv", "vclmulh.vx",
    // RISC-V Zvkg (向量 GHASH，2)
    "vghsh.vv", "vgmul.vv",
    // RISC-V Zvkn (向量 AES，10)
    "vaesdf.vs", "vaesdf.vv", "vaesdm.vs", "vaesdm.vv", "vaesef.vs", "vaesef.vv", "vaesem.vs", "vaesem.vv",
    "vaeskf1.vi", "vaeskf2.vi",
    // RISC-V Zvksed (SM4，2)
    "vsm4k.vi", "vsm4r.vs",
    // RISC-V Zvksh (SM3，2)
    "vsm3c.vi", "vsm3me.vv",
    // RISC-V Zvknhb (向量 SHA-256，3)
    "vsha2ch.vv", "vsha2cl.vv", "vsha2ms.vv",
    // RISC-V Zvkb (向量位操作，2)
    "vandn.vv", "vandn.vx",
    // VFP 算术 .f32 (9)
    "vadd.f32", "vdiv.f32", "vmla.f32", "vmls.f32", "vmul.f32", "vnmla.f32", "vnmls.f32", "vnmul.f32",
    "vsub.f32",
    // VFP 算术 .f64 (9)
    "vadd.f64", "vdiv.f64", "vmla.f64", "vmls.f64", "vmul.f64", "vnmla.f64", "vnmls.f64", "vnmul.f64",
    "vsub.f64",
    // VFP 融合乘加 .f32 (4)
    "vfma.f32", "vfms.f32", "vfnma.f32", "vfnms.f32",
    // VFP 融合乘加 .f64 (4)
    "vfma.f64", "vfms.f64", "vfnma.f64", "vfnms.f64",
    // VFP 二元 .f32 (3)
    "vabs.f32", "vneg.f32", "vsqrt.f32",
    // VFP 二元 .f64 (3)
    "vabs.f64", "vneg.f64", "vsqrt.f64",
    // VFP 比较 .f32 (2)
    "vcmp.f32", "vcmpe.f32",
    // VFP 比较 .f64 (2)
    "vcmp.f64", "vcmpe.f64",
    // VFP 转换 (18)
    "vcvt.f32.f64", "vcvt.f32.s32", "vcvt.f32.u32", "vcvt.f64.f32", "vcvt.f64.s32", "vcvt.f64.u32", "vcvt.s32.f32", "vcvt.s32.f64",
    "vcvt.u32.f32", "vcvt.u32.f64", "vcvtb.f16.f32", "vcvtb.f32.f16", "vcvtr.s32.f32", "vcvtr.s32.f64", "vcvtr.u32.f32", "vcvtr.u32.f64",
    "vcvtt.f16.f32", "vcvtt.f32.f16",
    // VFP 移动 (2)
    "vmov.f32", "vmov.f64",
    // ARMv8 舍入 .f32 (7)
    "vrinta.f32", "vrintm.f32", "vrintn.f32", "vrintp.f32", "vrintr.f32", "vrintx.f32", "vrintz.f32",
    // ARMv8 舍入 .f64 (7)
    "vrinta.f64", "vrintm.f64", "vrintn.f64", "vrintp.f64", "vrintr.f64", "vrintx.f64", "vrintz.f64",
    // ARMv8 条件选择 .f32 (4)
    "vseleq.f32", "vselge.f32", "vselgt.f32", "vselvs.f32",
    // ARMv8 条件选择 .f64 (4)
    "vseleq.f64", "vselge.f64", "vselgt.f64", "vselvs.f64",
    // ARMv8 最小最大 .f32 (2)
    "vmaxnm.f32", "vminnm.f32",
    // ARMv8 最小最大 .f64 (2)
    "vmaxnm.f64", "vminnm.f64",
    // VFP 半精度复活 (2)
    "vadd.f16", "vcmp.f16",
    // NEON vadd (4)
    "vadd.i16", "vadd.i32", "vadd.i64", "vadd.i8",
    // NEON vsub (4)
    "vsub.i16", "vsub.i32", "vsub.i64", "vsub.i8",
    // NEON vmul (3)
    "vmul.i16", "vmul.i32", "vmul.i8",
    // NEON vld1 (4)
    "vld1.16", "vld1.32", "vld1.64", "vld1.8",
    // NEON vst1 (4)
    "vst1.16", "vst1.32", "vst1.64", "vst1.8",
    // NEON vmov (4)
    "vmov.i16", "vmov.i32", "vmov.i64", "vmov.i8",
    // NEON vshl (12)
    "vshl.i16", "vshl.i32", "vshl.i64", "vshl.i8", "vshl.s16", "vshl.s32", "vshl.s64", "vshl.s8",
    "vshl.u16", "vshl.u32", "vshl.u64", "vshl.u8",
    // NEON vshr (8)
    "vshr.s16", "vshr.s32", "vshr.s64", "vshr.s8", "vshr.u16", "vshr.u32", "vshr.u64", "vshr.u8",
    // NEON vand (3)
    "vand.16", "vand.32", "vand.8",
    // NEON vorr (3)
    "vorr.16", "vorr.32", "vorr.8",
    // NEON veor (3)
    "veor.16", "veor.32", "veor.8",
    // NEON vzip (3)
    "vzip.16", "vzip.32", "vzip.8",
    // NEON vuzp (3)
    "vuzp.16", "vuzp.32", "vuzp.8",
    // NEON vtrn (3)
    "vtrn.16", "vtrn.32", "vtrn.8",
    // NEON vrev (6)
    "vrev16.8", "vrev32.16", "vrev32.8", "vrev64.16", "vrev64.32", "vrev64.8",
    // NEON vdup (3)
    "vdup.16", "vdup.32", "vdup.8",
    // NEON vtbl (1)
    "vtbl.8",
    // NEON vtbx (1)
    "vtbx.8",
    // NEON vqadd (8)
    "vqadd.s16", "vqadd.s32", "vqadd.s64", "vqadd.s8", "vqadd.u16", "vqadd.u32", "vqadd.u64", "vqadd.u8",
    // NEON vhadd (6)
    "vhadd.s16", "vhadd.s32", "vhadd.s8", "vhadd.u16", "vhadd.u32", "vhadd.u8",
    // NEON vrshl (8)
    "vrshl.s16", "vrshl.s32", "vrshl.s64", "vrshl.s8", "vrshl.u16", "vrshl.u32", "vrshl.u64", "vrshl.u8",
    // NEON vcge (7)
    "vcge.f32", "vcge.s16", "vcge.s32", "vcge.s8", "vcge.u16", "vcge.u32", "vcge.u8",
    // NEON vcgt (7)
    "vcgt.f32", "vcgt.s16", "vcgt.s32", "vcgt.s8", "vcgt.u16", "vcgt.u32", "vcgt.u8",
    // NEON vceq (7)
    "vceq.f32", "vceq.s16", "vceq.s32", "vceq.s8", "vceq.u16", "vceq.u32", "vceq.u8",
    // NEON vbsl (3)
    "vbsl.16", "vbsl.32", "vbsl.8",
    // NEON vbit (3)
    "vbit.16", "vbit.32", "vbit.8",
    // NEON vbif (3)
    "vbif.16", "vbif.32", "vbif.8",
    // VFP vldr (4)
    "vldr.32", "vldr.64", "vldr.f32", "vldr.f64",
    // VFP vstr (4)
    "vstr.32", "vstr.64", "vstr.f32", "vstr.f64",
    // VFP vldm (4)
    "vldm.32", "vldm.64", "vldm.f32", "vldm.f64",
    // VFP vstm (4)
    "vstm.32", "vstm.64", "vstm.f32", "vstm.f64",
    // VFP vpush (4)
    "vpush.32", "vpush.64", "vpush.f32", "vpush.f64",
    // VFP vpop (4)
    "vpop.32", "vpop.64", "vpop.f32", "vpop.f64",
    // RISC-V Zimop (may-be-operations，40)
    "mop.r.0", "mop.r.1", "mop.r.10", "mop.r.11", "mop.r.12", "mop.r.13", "mop.r.14", "mop.r.15",
    "mop.r.16", "mop.r.17", "mop.r.18", "mop.r.19", "mop.r.2", "mop.r.20", "mop.r.21", "mop.r.22",
    "mop.r.23", "mop.r.24", "mop.r.25", "mop.r.26", "mop.r.27", "mop.r.28", "mop.r.29", "mop.r.3",
    "mop.r.30", "mop.r.31", "mop.r.4", "mop.r.5", "mop.r.6", "mop.r.7", "mop.r.8", "mop.r.9",
    "mop.rr.0", "mop.rr.1", "mop.rr.2", "mop.rr.3", "mop.rr.4", "mop.rr.5", "mop.rr.6", "mop.rr.7",
    // RISC-V Zcmop (compressed may-be-operations，8)
    "c.mop.1", "c.mop.11", "c.mop.13", "c.mop.15", "c.mop.3", "c.mop.5", "c.mop.7", "c.mop.9",
    // RISC-V Zicbom (cache-block management，3)
    "cbo.clean", "cbo.flush", "cbo.inval",
    // RISC-V Zicboz (cache-block zero，1)
    "cbo.zero",
    // RISC-V Zicbop (cache-block prefetch，3)
    "prefetch.i", "prefetch.r", "prefetch.w",
    // RISC-V Zihintntl (non-temporal locality hints，4)
    "ntl.all", "ntl.p1", "ntl.pall", "ntl.s1",
    // RISC-V 底 V 浮点漏网（36，v0.1.199 探针发现、v0.1.200 补齐）
    "vfclass.v", "vfcvt.f.x.v", "vfcvt.f.xu.v", "vfcvt.x.f.v", "vfcvt.xu.f.v", "vfmax.vf", "vfmerge.vfm", "vfmin.vf",
    "vfrdiv.vf", "vfrsub.vf", "vfsgnj.vf", "vfsgnj.vv", "vfsgnjn.vf", "vfsgnjn.vv", "vfsgnjx.vf", "vfsgnjx.vv",
    "vfwadd.vf", "vfwadd.vv", "vfwadd.wf", "vfwadd.wv", "vfwmacc.vf", "vfwmacc.vv", "vfwmsac.vf", "vfwmsac.vv",
    "vfwmul.vf", "vfwmul.vv", "vfwnmacc.vf", "vfwnmacc.vv", "vfwnmsac.vf", "vfwnmsac.vv", "vfwredosum.vs", "vfwredusum.vs",
    "vfwsub.vf", "vfwsub.vv", "vfwsub.wf", "vfwsub.wv",
    // RISC-V BF16（Zfbfmin／Zvfbfmin／Zvfbfwma，v0.1.201 探针）
    "fcvt.bf16.s", "fcvt.s.bf16", "vfncvtbf16.f.f.w", "vfwcvtbf16.f.f.v", "vfwmaccbf16.vf", "vfwmaccbf16.vv",
    // RISC-V Svinval（v0.1.202 探针）
    "sfence.inval.ir", "sfence.w.inval", "sinval.vma",
    // RISC-V H hypervisor + hinval（v0.1.203 探针）
    "hfence.gvma", "hfence.vvma", "hinval.gvma", "hinval.vvma", "hlv.b", "hlv.bu",
    "hlv.d", "hlv.h", "hlv.hu", "hlv.w", "hlv.wu", "hlvx.hu",
    "hlvx.wu", "hsv.b", "hsv.d", "hsv.h", "hsv.w",
    // RISC-V Zicfiss CFI（v0.1.204 探针，2）
    "ssamoswap.d", "ssamoswap.w",
    // RISC-V whole-register vector move（v0.1.206 探针，4）
    "vmv1r.v", "vmv2r.v", "vmv4r.v", "vmv8r.v",
    // RISC-V compressed C/Zcb（v0.1.207 探针，18）
    "c.flw", "c.flwsp", "c.fsw", "c.fswsp",
    "c.jal", "c.lbu", "c.lh", "c.lhu",
    "c.mul", "c.not", "c.sb", "c.sext.b",
    "c.sext.h", "c.sh", "c.unimp", "c.zext.b",
    "c.zext.h", "c.zext.w",
    // RISC-V Zawrs 2 (v0.1.219)
    "wrs.nto", "wrs.sto",
    // RISC-V Zacas 3 (v0.1.219)
    "amocas.d", "amocas.q", "amocas.w",
    // RISC-V Zabha 18 (v0.1.219)
    "amoadd.b", "amoadd.h", "amoand.b", "amoand.h",
    "amomax.b", "amomax.h", "amomaxu.b", "amomaxu.h",
    "amomin.b", "amomin.h", "amominu.b", "amominu.h",
    "amoor.b", "amoor.h", "amoswap.b", "amoswap.h",
    "amoxor.b", "amoxor.h",
    // RISC-V Zalasr 16 (v0.1.219)
    "lb.aq", "lb.aqrl", "ld.aq", "ld.aqrl",
    "lh.aq", "lh.aqrl", "lw.aq", "lw.aqrl",
    "sb.aqrl", "sb.rl", "sd.aqrl", "sd.rl",
    "sh.aqrl", "sh.rl", "sw.aqrl", "sw.rl",
    // RISC-V Zvqdotq 6 (v0.1.219)
    "vqdot.vv", "vqdot.vx", "vqdotsu.vv", "vqdotsu.vx",
    "vqdotu.vv", "vqdotu.vx",
    // RISC-V Zcmp 6 (v0.1.219)
    "cm.mva01s", "cm.mvsa01", "cm.pop", "cm.popret",
    "cm.popretz", "cm.push",
    // RISC-V Zcmt 2 (v0.1.219)
    "cm.jalt", "cm.jt",
    // A32 remainder dotted (v0.1.222, 343)
    "aesd.8", "aese.8", "aesimc.8", "aesmc.8",
    "b.w", "bl.w", "sha1c.32", "sha1h.32",
    "sha1m.32", "sha1p.32", "sha1su0.32", "sha1su1.32",
    "sha256h.32", "sha256h2.32", "sha256su0.32", "sha256su1.32",
    "vaba.s16", "vaba.s32", "vaba.s8", "vaba.u16",
    "vaba.u32", "vaba.u8", "vabal.s16", "vabal.s32",
    "vabal.s8", "vabal.u16", "vabal.u32", "vabal.u8",
    "vabd.s16", "vabd.s32", "vabd.s8", "vabd.u16",
    "vabd.u32", "vabd.u8", "vabdl.s16", "vabdl.s32",
    "vabdl.s8", "vabdl.u16", "vabdl.u32", "vabdl.u8",
    "vabs.f16", "vabs.s16", "vabs.s32", "vabs.s8",
    "vadd.s16", "vadd.s32", "vadd.s8", "vadd.u16",
    "vadd.u32", "vadd.u8", "vaddl.s16", "vaddl.s32",
    "vaddl.s8", "vaddl.u16", "vaddl.u32", "vaddl.u8",
    "vaddw.s16", "vaddw.s32", "vaddw.s8", "vaddw.u16",
    "vaddw.u32", "vaddw.u8", "vbic.16", "vbic.32",
    "vbic.8", "vcadd.f16", "vcadd.f32", "vcadd.s16",
    "vcadd.s32", "vcls.s16", "vcls.s32", "vcls.s8",
    "vclz.s16", "vclz.s32", "vclz.s8", "vcmla.f16",
    "vcmla.f32", "vcmul.f16", "vcmul.f32", "vcnt.8",
    "vctp.16", "vctp.32", "vctp.64", "vctp.8",
    "vdiv.f16", "vext.8", "vfma.f16", "vfms.f16",
    "vfnma.f16", "vfnms.f16", "vhsub.s16", "vhsub.s32",
    "vhsub.s8", "vhsub.u16", "vhsub.u32", "vhsub.u8",
    "vldrb.8", "vldrb.u8", "vldrh.16", "vldrh.u16",
    "vldrw.32", "vldrw.u32", "vmax.f16", "vmax.f32",
    "vmax.s16", "vmax.s32", "vmax.s8", "vmax.u16",
    "vmax.u32", "vmax.u8", "vmaxnm.f16", "vmin.f16",
    "vmin.f32", "vmin.s16", "vmin.s32", "vmin.s8",
    "vmin.u16", "vmin.u32", "vmin.u8", "vminnm.f16",
    "vmla.f16", "vmla.s16", "vmla.s32", "vmla.s8",
    "vmla.u16", "vmla.u32", "vmla.u8", "vmladav.s16",
    "vmladav.s32", "vmladava.s16", "vmladava.s32", "vmladavx.s16",
    "vmladavx.s32", "vmlal.s16", "vmlal.s32", "vmlal.s8",
    "vmlal.u16", "vmlal.u32", "vmlal.u8", "vmlaldav.s16",
    "vmlaldav.s32", "vmlaldava.s16", "vmlaldava.s32", "vmlaldavx.s16",
    "vmlaldavx.s32", "vmls.f16", "vmls.s16", "vmls.s32",
    "vmls.s8", "vmls.u16", "vmls.u32", "vmls.u8",
    "vmlsdav.s16", "vmlsdav.s32", "vmlsdava.s16", "vmlsdava.s32",
    "vmlsdavx.s16", "vmlsdavx.s32", "vmlsl.s16", "vmlsl.s32",
    "vmlsl.s8", "vmlsl.u16", "vmlsl.u32", "vmlsl.u8",
    "vmlsldav.s16", "vmlsldav.s32", "vmlsldava.s16", "vmlsldava.s32",
    "vmlsldavx.s16", "vmlsldavx.s32", "vmul.f16", "vmul.s16",
    "vmul.s32", "vmul.s8", "vmul.u16", "vmul.u32",
    "vmul.u8", "vmull.p64", "vmull.p8", "vmull.s16",
    "vmull.s32", "vmull.s8", "vmull.u16", "vmull.u32",
    "vmull.u8", "vmvn.16", "vmvn.32", "vmvn.8",
    "vneg.f16", "vneg.s16", "vneg.s32", "vneg.s8",
    "vnmla.f16", "vnmls.f16", "vnmul.f16", "vpadal.s16",
    "vpadal.s32", "vpadal.s8", "vpadal.u16", "vpadal.u32",
    "vpadal.u8", "vpadd.f32", "vpadd.s16", "vpadd.s32",
    "vpadd.s8", "vpadd.u16", "vpadd.u32", "vpadd.u8",
    "vpmax.f32", "vpmax.s16", "vpmax.s32", "vpmax.s8",
    "vpmax.u16", "vpmax.u32", "vpmax.u8", "vpmin.f32",
    "vpmin.s16", "vpmin.s32", "vpmin.s8", "vpmin.u16",
    "vpmin.u32", "vpmin.u8", "vqdmlal.s16", "vqdmlal.s32",
    "vqdmlsl.s16", "vqdmlsl.s32", "vqdmulh.s32", "vqdmull.s16",
    "vqdmull.s32", "vqrdmulh.s32", "vqrshl.s16", "vqrshl.s32",
    "vqrshl.s8", "vqrshl.u16", "vqrshl.u32", "vqrshl.u8",
    "vqrshrn.s16", "vqrshrn.s32", "vqrshrn.s64", "vqrshrn.u16",
    "vqrshrn.u32", "vqrshrn.u64", "vqshl.s16", "vqshl.s32",
    "vqshl.s8", "vqshl.u16", "vqshl.u32", "vqshl.u8",
    "vqshrn.s16", "vqshrn.s32", "vqshrn.s64", "vqshrn.u16",
    "vqshrn.u32", "vqshrn.u64", "vqsub.s16", "vqsub.s32",
    "vqsub.s8", "vqsub.u16", "vqsub.u32", "vqsub.u8",
    "vrhadd.s16", "vrhadd.s32", "vrhadd.s8", "vrhadd.u16",
    "vrhadd.u32", "vrhadd.u8", "vrinta.f16", "vrintm.f16",
    "vrintn.f16", "vrintp.f16", "vrintx.f16", "vrintz.f16",
    "vrmlaldavh.s32", "vrmlaldavha.s32", "vrmlaldavhx.s32", "vrmlsldavh.s32",
    "vrmlsldavha.s32", "vrmlsldavhx.s32", "vrshr.s16", "vrshr.s32",
    "vrshr.s8", "vrshr.u16", "vrshr.u32", "vrshr.u8",
    "vrshrn.i16", "vrshrn.i32", "vrshrn.i64", "vrshrn.s16",
    "vrshrn.s32", "vrshrn.s64", "vrshrn.u16", "vrshrn.u32",
    "vrshrn.u64", "vrsra.s16", "vrsra.s32", "vrsra.s8",
    "vrsra.u16", "vrsra.u32", "vrsra.u8", "vshrn.i16",
    "vshrn.i32", "vshrn.i64", "vshrn.s16", "vshrn.s32",
    "vshrn.s64", "vshrn.u16", "vshrn.u32", "vshrn.u64",
    "vsli.32", "vsqrt.f16", "vsra.s16", "vsra.s32",
    "vsra.s8", "vsra.u16", "vsra.u32", "vsra.u8",
    "vsri.32", "vstrb.8", "vstrb.u8", "vstrh.16",
    "vstrh.u16", "vstrw.32", "vstrw.u32", "vsub.f16",
    "vsub.s16", "vsub.s32", "vsub.s8", "vsub.u16",
    "vsub.u32", "vsub.u8", "vsubl.s16", "vsubl.s32",
    "vsubl.s8", "vsubl.u16", "vsubl.u32", "vsubl.u8",
    "vsubw.s16", "vsubw.s32", "vsubw.s8", "vsubw.u16",
    "vsubw.u32", "vsubw.u8", "vswp.8",
    // v0.1.227 straggler re-probe (probe-stragglers227.py)
    "vrintr.f16",
)

/** Assembly condition codes: the suffix after the dot in b.eq.
 * A bare eq / ne is not a mnemonic — only the dotted form after
 * b dyes, and the span covers the whole b.eq. The dotted bl.eq
 * form does NOT dye as one span: A64 has no conditional BL
 * (bl.eq does not assemble; A32 only has the bare bleq / blal
 * forms, which are in [ASSEMBLY_MNEMONICS] and dye on their
 * own). b.nv assembles in A64 (cond 0xF) — it is not the A32
 * bare word bnv, which clang rejects. The same 18 codes are
 * the last operand of the conditional select words (csel x0,
 * x1, x2, eq), but the operand itself never dyes; and the four
 * alias words cinc / cinv / cset / csetm only take the 16
 * codes from eq to le (al and nv fail with "condition codes
 * AL and NV are invalid for this instruction"). The four
 * conditional compare words (ccmp x0, x1, #0, eq) take all
 * 18 codes as their last operand, with an nzcv flags immediate
 * #0..#15 as the third operand — the operands themselves never
 * dye, only the word does. There is no ccmpe (only fccmpe has
 * the raising variant). Verified against clang 18.1.3
 * (--target=aarch64-linux-gnu, probe-a64condsel.py,
 * verified-table-a64condsel.txt) and clang 18.0.4 for the
 * compare words (probe-a64condcmp.py,
 * verified-table-a64condcmp.txt). On x86 the condition is a
 * suffix pasted on the end of the word (cmovc / setc / jc),
 * not an operand: each of the three families takes all 30
 * suffix spellings for the 16 conditions (o / no / b = c =
 * nae / ae = nb = nc / e = z / ne = nz / be = na / a = nbe /
 * s / ns / p = pe / np = po / l = nge / ge = nl / le = ng /
 * g = nle), and an alias encodes exactly like its plain
 * spelling (cmovc = cmovb, setc = setb, jc = jb — readelf on
 * real bytes, probe-x86cond.py, verified-table-x86cond.txt).
 * The bare family names cmov / set do not assemble and are
 * not in the table; a bare j does not assemble on x86 either,
 * but it is already in the table as the RISC-V jump, so it
 * dyes anyway — a shared-scanner flaw of the same class as
 * the old al / cs one (bare al / cs in a condition-code
 * position stopped dyeing in v0.1.184; bare j stays).
 * On x86 the x87 floating-point conditional move takes 13
 * spellings, not 8: the 8 plain ones (fcmovb / fcmove /
 * fcmovbe / fcmovu / fcmovnb / fcmovne / fcmovnbe / fcmovnu)
 * plus 5 aliases (fcmovnae / fcmovae / fcmovz / fcmovna /
 * fcmova), each alias encoding exactly like its plain spelling
 * (fcmovnae = fcmovb, fcmovz = fcmove — readelf on real bytes,
 * probe-x87.py, verified-table-x87.txt). fcmovc / fcmovnc /
 * fcmovnz look like aliases but do not assemble, and a bare
 * fcmov does not assemble either. The memory-only x87 words
 * fild / fist / fistp take a size suffix in AT&T syntax
 * (fildl / fistl / fistpl), so the bare word only appears in
 * Intel-syntax files. The suffixed spellings are in the table
 * since v0.1.156 — all 16 that assemble (flds / fldl / fldt /
 * filds / fildl / fildq / fists / fistl / fistps / fistpl /
 * fistpq / fsts / fstl / fstps / fstpl / fstpt), probed
 * word by word (probe-x87rest.py,
 * verified-table-x87rest.txt); the 14 that
 * do not assemble (fldq / fldw / fstt / fstq / fstw / fstpq /
 * fstpw / fildt / fildw / fistpt / fistpw / fistq / fistt /
 * fistw) are not. fninit / wait are the no-wait / bare
 * spellings of finit / fwait and encode the same (db e3 /
 * 9b). ffree takes %st(i) and never stands alone; fxch
 * may stand alone (fxch = fxch %st(1), d9 c9).
 * The SIMD words from v0.1.157 (probe-simd.py,
 * verified-table-simd.txt): fisttp is another
 * memory-only word whose bare spelling only appears in
 * Intel-syntax files (fisttp dword ptr [rax]); its AT&T
 * suffix spellings fisttps / fisttpl / fisttpq are in the
 * table. The imm8 words (pshufd / shufps / pinsrw /
 * roundps / dpps and the VEX ones) do not assemble
 * without the immediate, and movnt* only stores to
 * memory. The mixed-width gathers need the matching
 * index width (vpgatherdq takes an xmm index,
 * vpgatherqd a ymm index). vmovd is a real AVX word,
 * not a near-miss. The NEON words from v0.1.158
 * (probe-neon.py, verified-table-neon.txt):
 * sqrshr / uqrshr are not NEON words — the
 * shift-by-immediate opcode table has no slot
 * for them (only the narrowing sqrshrn / uqrshrn
 * and the register sqrshl / uqrshl are real) —
 * but v0.1.166 verified them as SME2
 * multi-vector words (sqrshr z0.h, { z0.s,
 * z1.s }, #16), so the bare word is in the
 * table now.
 * tbl / tbx take a 16b table list (tbl v0.8b,
 * {v1.16b}, v2.8b); mvni has no .8b form (the
 * encoding is taken by scalar movi); SHA / AES /
 * RDM need their arch extensions (.arch_extension
 * sha2 / aes / rdm); frecpx is scalar-only.
 * The BMI / AES / SHA words from v0.1.159
 * (probe-bmi.py, verified-table-bmi.txt):
 * pclmulqdq has 4 MASM-style alias spellings
 * (pclmulhqhqdq / pclmulhqlqdq / pclmullqhqdq /
 * pclmullqlqdq) that take no immediate — each
 * one fixes the selector (hqhq = 0x11,
 * lqlq = 0x00, hqlq = 0x01, lqhq = 0x10)
 * and encodes exactly like pclmulqdq with
 * that immediate. sha256rnds2 takes its
 * destination as a source too, and in AT&T
 * syntax the destination comes last
 * (sha256rnds2 (%rax), %xmm1 stores to
 * xmm1). x86 SHA needs -msha (the default
 * haswell target does not enable it).
 * VAES / VPCLMULQDQ are AVX-512 words and
 * are not in the table yet; the first
 * AVX-512 slice (permute / mask-move /
 * align / blend / ternlog, 28 words)
 * went in in v0.1.208
 * (probe-avx512208.py,
 * verified-table-avx512208.txt): 32
 * candidates, vpermd / vpermq /
 * vpermps / vpermpd were already in
 * (AVX2 words, the zmm forms take the
 * same mnemonic), the other 28 were
 * missing. clang does not gate AVX-512
 * on -march at all — vpermb assembles
 * with no -march, with -march=x86-64
 * and with -mno-avx512bw alike, so
 * there is no gate split to record.
 * The mask registers k0-k7 dye
 * since v0.1.217 (the k prefix in
 * isAssemblyRegister, probe-mask217.py;
 * zmm0-zmm31 already dyed); this
 * slice itself only added
 * mnemonics. Encodings (llvm-objdump
 * -d): vpermb 62f275488dc2, vpermw
 * 62f2f5488dc2, vpermi2b
 * 62f2754875c2, vpermt2b
 * 62f275487dc2, vpmovb2m
 * 62f27e4829c9, vpmovm2b
 * 62f27e4828c1, valignd
 * 62f3754803c203, vblendmps
 * 62f2754965c2, vpblendmb
 * 62f2754966c2, vpternlogd
 * 62f3754825c203. The second AVX-512
 * slice (downconvert / expand /
 * compress / gather / scatter, 34
 * words) went in in v0.1.209
 * (probe-avx512209.py,
 * verified-table-avx512209.txt): 42
 * candidates, the 8 gather words
 * (vpgatherdd / vgatherdps and 6
 * more) were already in (AVX2 words,
 * the zmm forms take the same
 * mnemonic), the other 34 were
 * missing — 18 downconvert
 * (vpmovdb xmm0, zmm1 / vpmovwb
 * ymm0, zmm1 shapes), 8 expand /
 * compress (vexpandps zmm0{k1},
 * zmm1, mask optional, compress
 * also takes a memory destination)
 * and 8 scatter (vpscatterdd
 * [rax+zmm2*4]{k1}, zmm1, mask
 * required, like gather). clang
 * still does not gate AVX-512 on
 * -march (spot-checked again in
 * 209). The mask registers k0-k7
 * dye since v0.1.217
 * (probe-mask217.py). Encodings
 * (llvm-objdump -d): vpmovdb
 * 62f27e4831c8, vpmovwb
 * 62f27e4830c8, vpmovsdb
 * 62f27e4821c8, vpmovusdb
 * 62f27e4811c8, vexpandps
 * 62f27d4988c1, vpexpandd
 * 62f27d4989c1, vcompressps
 * 62f27d498ac8, vpcompressd
 * 62f27d498bc8, vpscatterdd
 * 62f27d49a00c90, vscatterdps
 * 62f27d49a20c90. The third AVX-512
 * slice (conflict / count, range /
 * scale / classify, mask-register
 * ops, 89 words) went in in
 * v0.1.210 (probe-avx512210.py,
 * verified-table-avx512210.txt): 89
 * candidates, none already in, all
 * 89 missing — 6 conflict / count
 * (vpconflictd zmm0, zmm1 shape), 32
 * range / scale / classify
 * (vrangeps zmm0, zmm1, zmm2, 0 and
 * vrangess xmm0, xmm1, xmm2, 0 and
 * vfpclassps k1, zmm0, 0 shapes; the
 * dispatched vreducem spellings are
 * rejected by the assembler, the
 * real spellings are vreduceps and
 * friends) and 51 mask ops (kmovw
 * k1, eax / kandw k1, k2, k3 /
 * knotw k1, k2 / kshiftlw k1, k2, 1
 * shapes). clang still does not
 * gate AVX-512 on -march
 * (spot-checked again in 210). The
 * mask registers k0-k7 dye since
 * v0.1.217 (probe-mask217.py), so
 * k1 in a mask-op line dyes too. Encodings
 * (llvm-objdump -d): vpconflictd
 * 62f27d48c4c1, vpopcntd
 * 62f27d4855c1, vrangeps
 * 62f3754850c200, vscalefps
 * 62f275482cc2, vgetexpps
 * 62f27d4842c1, vfixupimmps
 * 62f3754854c200, vrndscaleps
 * 62f37d4808c100, vreduceps
 * 62f37d4856c100, vfpclassps
 * 62f37d4866c800, kmovw c5f892c8,
 * kandw c5ec41cb, kunpckbw
 * c5ed4bcb. The fourth AVX-512
 * slice (VNNI, IFMA, VBMI2,
 * VBITALG, INT8 dot products, 26
 * words) went in in v0.1.211
 * (probe-avx512211.py,
 * verified-table-avx512211.txt): 30
 * real candidates, the 4 VNNI
 * words (vpdpbusd and friends)
 * were already in, 26 missing —
 * 2 IFMA (vpmadd52luq zmm0, zmm1,
 * zmm2 shape), 17 VBMI2
 * (vpcompressb zmm0, zmm1 and
 * vpshldd zmm0, zmm1, zmm2, 1 and
 * vpshldvd zmm0, zmm1, zmm2 and
 * vpmultishiftqb shapes; the
 * dispatched bare vpshld /
 * vpshldv / vpshrd / vpshrdv
 * spellings are rejected, the
 * real words carry a w / d / q
 * width suffix), 3 VBITALG
 * (vpshufbitqmb k1, zmm0, zmm1
 * and vpopcntb zmm0, zmm1
 * shapes) and 4 INT8 (vpdpbssd /
 * vpdpbssds / vpdpwsud /
 * vpdpwsuds; the dispatched
 * vpdpwsudss double-s spelling
 * is rejected). clang still does
 * not gate AVX-512 on -march
 * (spot-checked again in 211).
 * The mask registers k0-k7 dye
 * since v0.1.217 (probe-mask217.py),
 * so k1 in a vpcompressb line
 * dyes too. Encodings
 * (llvm-objdump -d): vpmadd52luq
 * 62f2f548b4c2, vpcompressb
 * 62f27d4963c8, vpexpandb
 * 62f27d4962c1, vpshldd
 * 62f3754871c201, vpshldvd
 * 62f2754871c2, vpmultishiftqb
 * 62f2f54883c2, vpshufbitqmb
 * 62f27d488fc9, vpopcntb
 * 62f27d4854c1, vpdpbssd
 * 62f2774850c2, vpdpwsuds
 * 62f27648d3c2. The fifth AVX-512
 * slice (the vpdpbsud pair left
 * over from 211, BF16, ER, PF,
 * 4FMAPS / 4VNNIW, 37 words) went
 * in in v0.1.212
 * (probe-avx512212.py,
 * verified-table-avx512212.txt): 37
 * candidates, none already in,
 * all 37 missing — 2 INT8
 * (vpdpbsud zmm0, zmm1, zmm2
 * shape), 3 BF16 (vcvtneps2bf16
 * ymm0, zmm1 and vdpbf16ps
 * shapes; the convert target is
 * one size narrower, a zmm
 * target is rejected), 10 ER
 * (vexp2ps zmm0, zmm1 packed
 * shape — zmm only, ymm / xmm
 * rejected — and vrcp28ss xmm0,
 * xmm1, xmm2 scalar shape), 16
 * PF prefetch words
 * (vgatherpf0dps and friends;
 * clang's Intel syntax rejects
 * every PF form, the AT&T form
 * assembles — mask required,
 * k0 rejected, the dpd index is
 * ymm and the rest zmm) and 6
 * 4FMAPS / 4VNNIW (v4fmaddps
 * zmm0, zmm4, [rax] and
 * v4fmaddss xmm0, xmm4, [rax]
 * shapes; the third operand is
 * memory only, a register group
 * is rejected). clang still does
 * not gate AVX-512 on -march
 * (spot-checked again in 212).
 * The mask registers k0-k7 dye
 * since v0.1.217 (probe-mask217.py),
 * so k2 in a PF line dyes too. Encodings
 * (llvm-objdump -d): vpdpbsud
 * 62f2764850c2, vcvtneps2bf16
 * 62f27e4872c1, vdpbf16ps
 * 62f2764852c2, vexp2ps
 * 62f27d48c8c1, vrcp28ss
 * 62f27508cbc2, vgatherpf0dps
 * 62f27d4ac60c88, vscatterpf1qpd
 * 62f2fd4ac734c8, v4fmaddps
 * 62f25f489a00, v4fmaddss
 * 62f25f089b00, vp4dpwssd
 * 62f25f485200. The sixth AVX-512
 * slice (compare-to-mask, the
 * test group, vp2intersect and
 * vpmullq, 23 words) went in in
 * v0.1.213 (probe-avx512213.py,
 * verified-table-avx512213.txt):
 * 25 candidates, 2 already in
 * (vtestps and vtestpd, the AVX
 * ymm / xmm shapes writing
 * EFLAGS — no zmm shape, no
 * mask destination), 23 missing
 * — 8 integer compares (vpcmpd
 * k1, zmm0, zmm1, 0 shape), 4
 * float compares (vcmpps k1,
 * zmm0, zmm1, 0 packed shape and
 * vcmpss k1, xmm0, xmm1, 0 scalar
 * EVEX shape; the extra-xmm
 * shape is rejected), 8 test-to-
 * mask words (vptestmb k1, zmm0,
 * zmm1 shape), vp2intersectd /
 * vp2intersectq (one mask only,
 * k2, zmm0, zmm1 shape — the
 * two-mask shape is rejected and
 * an odd k encodes as the even
 * pair base) and vpmullq (zmm0,
 * zmm1, zmm2 shape). clang still
 * does not gate AVX-512 on
 * -march (spot-checked again in
 * 213). The mask registers k0-k7
 * dye since v0.1.217
 * (probe-mask217.py), so k1 in a
 * compare line dyes too. Encodings (llvm-objdump
 * -d): vpcmpd 62f37d481fc900,
 * vcmpps 62f17c48c2c900, vcmpss
 * 62f17e08c2c900, vtestps
 * c4e27d0ec1, vptestmb
 * 62f27d4826c9, vptestnmb
 * 62f27e4826c9, vp2intersectd
 * 62f27f4868d1, vpmullq
 * 62f2f54840c2. The seventh
 * AVX-512 slice (rotate, variable
 * shift and the unsigned / quad
 * conversions, 29 words) went in
 * in v0.1.214 (probe-avx512214.py,
 * verified-table-avx512214.txt):
 * 30 candidates, 1 already in
 * (vpsravd), 29 missing — 8 rotates
 * (vprold zmm0, zmm1, 8 immediate
 * shape and vprolvd zmm0, zmm1,
 * zmm2 variable shape; giving the
 * immediate form a register, or
 * the variable form an immediate,
 * is rejected), 3 variable shifts
 * (vpsravw and vpsravq zmm0, zmm1,
 * zmm2 shape, vpsraq zmm0, zmm1, 8
 * immediate shape) and 18
 * conversions (vcvtps2udq zmm0,
 * zmm1 shape, vcvtpd2udq ymm0,
 * zmm1 and vcvtudq2pd zmm0, ymm1
 * one-size-narrower shapes and
 * vcvtqq2pd zmm0, zmm1 shape;
 * a mismatched width is rejected).
 * clang still does not gate
 * AVX-512 on -march (spot-checked
 * again in 214). The mask registers
 * k0-k7 dye since v0.1.217
 * (probe-mask217.py), so k1 in a
 * masked line dyes too.
 * Encodings (llvm-objdump -d):
 * vprold 62f17d4872c908, vprolvd
 * 62f2754815c2, vprorvq
 * 62f2f54814c2, vpsravw
 * 62f2f54811c2, vpsraq
 * 62f1fd4872e108, vcvtps2udq
 * 62f17c4879c1, vcvtqq2pd
 * 62f1fe48e6c1, vcvttpd2uqq
 * 62f1fd4878c1. The eighth
 * AVX-512 slice (SHA512, SM3, SM4
 * and the FP16 conversions, 26
 * words) went in in v0.1.215
 * (probe-avx512215.py,
 * verified-table-avx512215.txt):
 * 26 candidates, 0 already in,
 * 26 missing — SHA512 is a ymm
 * shape (vsha512msg1 ymm0, xmm1,
 * vsha512msg2 ymm0, ymm1 and
 * vsha512rnds2 ymm0, ymm1, xmm2;
 * memory sources and masks are
 * rejected), SM3 is an xmm shape
 * (vsm3msg1 xmm0, xmm1, xmm2 and
 * vsm3rnds2 xmm0, xmm1, xmm2, 0,
 * the immediate is required), SM4
 * takes xmm / ymm / zmm
 * (vsm4key4 zmm0, zmm1, zmm2) but
 * rejects a mask, and the 18 FP16
 * conversions have width-matched
 * shapes (vcvtph2dq zmm0, ymm1,
 * vcvtph2pd zmm0, xmm1, vcvtph2w
 * zmm0, zmm1 same-width and
 * vcvtph2psx zmm0, ymm1; a
 * mismatched width is rejected).
 * clang still does not gate
 * AVX-512 on -march (spot-checked
 * again in 215). The mask registers
 * k0-k7 dye since v0.1.217
 * (probe-mask217.py), so k1 in a
 * masked line dyes too.
 * Encodings (llvm-objdump -d):
 * vsha512msg1 c4e27fccc1,
 * vsha512rnds2 c4e277cbc2,
 * vsm3msg1 c4e270dac2, vsm3rnds2
 * c4e371dec200, vsm4key4
 * 62f27648dac2, vcvtph2dq
 * 62f57d485bc1, vcvtph2pd
 * 62f57c485ac1, vcvtph2w
 * 62f57d487dc1, vcvtph2psx
 * 62f67d4813c1. The ninth
 * AVX-512 slice (the FP16
 * arithmetic, FMA and
 * classify / scale words, 58
 * words) went in in v0.1.216
 * (probe-avx512216.py,
 * verified-table-avx512216.txt):
 * 60 dispatched, the dispatched
 * vcmph is a misspelling of
 * vcmpph and vrangeph / vrangesh
 * do not exist (Intel and AT&T
 * both reject them), so 58 real
 * candidates, 0 already in,
 * 58 missing — the packed
 * shapes are zmm (vaddph zmm0,
 * zmm1, zmm2, vfmadd132ph zmm0,
 * zmm1, zmm2 and vfpclassph k1,
 * zmm1, 0, the immediate is
 * required), the scalar shapes
 * are xmm (vaddsh xmm0, xmm1,
 * xmm2, vfmadd132sh xmm0, xmm1,
 * xmm2 and vscalefsh xmm0, xmm1,
 * xmm2; a zmm scalar shape is
 * rejected), vcomish / vucomish
 * take two xmm operands and
 * vmovsh is three-register or a
 * store (vmovsh xmm0, xmm1, xmm2
 * and vmovsh [rax], xmm1; the
 * two-operand form is rejected).
 * clang still does not gate
 * AVX-512 on -march (spot-checked
 * again in 216). The mask registers
 * k0-k7 dye since v0.1.217
 * (probe-mask217.py), so k1 in a
 * masked line dyes too.
 * Encodings (llvm-objdump -d):
 * vaddph 62f5744858c2, vcmpph
 * 62f37448c2ca00, vcomish
 * 62f57c082fc1, vaddsh
 * 62f5760858c2, vmovsh
 * 62f5760810c2, vfmadd132ph
 * 62f6754898c2, vfmadd132sh
 * 62f6750899c2, vfpclassph
 * 62f37c4866c900, vgetexpph
 * 62f67d4842c1, vscalefph
 * 62f675482cc2, vrcpph
 * 62f67d484cc1; the AT&T size-suffix
 * spellings (andnl / andnq / bzhiq / tzcntq /
 * pdepq / mulxq / rorxq) are the same
 * instruction, not separate mnemonics.
 * The x86 recent-extension words
 * (APX / CMPCCXADD / RAO-INT /
 * USER_MSR / AVX-VNNI-INT16+INT8
 * VEX forms / AVX10 additions /
 * SHA512-SM3-SM4 non-EVEX forms,
 * 141 words) went in in v0.1.218
 * (probe-x86recent218.py,
 * verified-table-x86recent218.txt):
 * 160 candidates, 19 were already
 * in (the VNNI vpdpwsud / vpdpbssd
 * families, vpopcntb / vpopcntw /
 * vpshufbitqmb, and the SHA512 /
 * SM3 / SM4 vsha512msg1 / vsm3msg1 /
 * vsm4key4 families — the VEX and
 * EVEX shapes take the same
 * mnemonic), the other 141 were
 * missing — APX push2 / pop2 /
 * push2p / pop2p / pushp / popp /
 * jmpabs plus the stray movabs,
 * the conditional families ccmp+cc
 * and ctest+cc (26 each: the dfv
 * decorator is required, ccmpe
 * {dfv=of} shape, and the parity
 * conditions p / np / pe / po are
 * rejected), cfcmov+cc and
 * cmp+cc+xadd (30 each; cmpccxadd
 * itself is not a word), RAO-INT
 * aadd / aand / aor / axor,
 * USER_MSR urdmsr / uwrmsr, the
 * VNNI-INT16 pair vpdpwusd /
 * vpdpwusds, the AVX10 vminmax
 * and vcomx / vucomx families,
 * and the stray vmpsadbw. NDK r31
 * final was still not out when
 * this was probed (31.0.16996043
 * preview, beta channel; stable
 * is r30 30.0.16248370), so the
 * four A64 words autibza /
 * pacibza / cmlo / cmls keep
 * waiting. clang does not gate
 * this batch on -march either
 * (push2 / ccmpe / aadd / urdmsr
 * assemble with no -march and
 * with -march=x86-64 alike). The
 * APX extended registers r16-r31
 * dye since v0.1.218 too (the r
 * branch in isAssemblyRegister).
 * Encodings (llvm-objdump -d):
 * push2 62f47c18fff3, pop2
 * 62f47c188fc3, pushp d50850,
 * jmpabs d500a13412000000000000,
 * movabs 48b834120000000000,
 * ccmpe 62f4c40439d8, cteste
 * 62f4c40485d8, cfcmove
 * 62f4fc0c44d8, cmpexadd
 * c4e2f1e418, aadd 480f38fc18,
 * urdmsr f20f38f8c1, uwrmsr
 * f30f38f8c8, vpdpwusd
 * c4e275d2c2, vminmaxps
 * 62f3754852c200, vcomxss
 * 62f17e082fc1, vmpsadbw
 * c4e37542c200.
 * The RISC-V recent-extension
 * remainder words (Zawrs /
 * Zacas / Zabha / Zfhmin flh+fsh /
 * Zalasr / Zvqdotq / Zcmp / Zcmt,
 * 55 words: 2 plain + 53 dotted)
 * went in in v0.1.219
 * (probe-riscvrecent219.py,
 * verified-table-riscvrecent219.txt):
 * 84 candidates, 16 were already
 * in (vfwmaccbf16.vv / .vf,
 * vfwcvtbf16.f.f.v,
 * vfncvtbf16.f.f.w, the Zilsd /
 * Zclsd ld / sd / c.ld family,
 * czero.eqz, ntl.p1, prefetch.i,
 * cbo.clean, lpad, sspush), 13
 * have no gate in clang 21
 * (Zvabd vabs.v / vabd.vv and 7
 * more, Zvfofp8min
 * vfncvtbf16.sat.f.f.w /
 * vfncvt.f.f.q /
 * vfncvt.sat.f.f.q, Zvfofp4min
 * vfext.vf2 — unsupported
 * extension even with the
 * experimental switch and
 * versioned spellings, so they
 * stay out until a newer clang),
 * the other 55 were missing.
 * Zalasr and Zvqdotq are
 * experimental (zalasr0p1 /
 * zvqdotq0p0 with the
 * experimental switch); amocas.q
 * is RV64-only; cm.push and
 * friends need a march without
 * F / D (zcmp clashes with c when
 * d is on). The .aq / .rl suffix
 * shapes (amocas.w.aq,
 * amoswap.b.aq) assemble but are
 * not separate words — only the
 * stem dyes, the AMO-family rule.
 * Encodings (llvm-objdump -d):
 * wrs.nto 00d00073, wrs.sto
 * 01d00073, amocas.w 28b6252f,
 * amocas.q 28c7452f, amoswap.b
 * 08b6052f, flh 00051507, fsh
 * 00a51027, lb.aq 3405852f,
 * sb.rl 3aa5802f, vqdot.vv
 * b2432157, cm.push b842,
 * cm.jt a002.
 * The A64 recent-extension
 * remainder words (CMPBR alias
 * remainder / LSE128 / NEON alias
 * cmlo / cmls, 30 plain words)
 * went in in v0.1.220
 * (probe-a64recent220.py,
 * verified-table-a64recent220.txt):
 * 230 candidates, 187 were
 * already in (GCS gcspushm and 9
 * more, MTE irg / stg and 11
 * more, CSSC abs / cnt / ctz /
 * smax / smin / umax / umin, HBC
 * chkfeat / bc, LS64 ld64b /
 * st64b / st64bv / st64bv0, dgh,
 * BF16 bfcvt / bfdot / bfmmla /
 * bfmlalb / bfmlalt, I8MM smmla
 * and 6 more, famin / famax /
 * fclamp / bfclamp, the CMPBR
 * le / lo / ls / lt words, the
 * MOPS cpy / set families 120),
 * 2 are system-register names,
 * not mnemonics (rndr / rndrrs,
 * read with mrs, out by the
 * standing CSR-name rule), 11
 * spellings do not exist or are
 * still refused in clang 21
 * (gcssb is a misspelling of
 * gcsb; faminp / famaxp and the
 * ldsmaxp family do not exist;
 * autibza / pacibza wait for a
 * newer NDK), the other 30 were
 * missing. famin / famax need
 * the faminmax gate, not fp8;
 * bc.eq and friends dye whole
 * through the condition-suffix
 * rule; cmlo / cmls assemble
 * on plain armv8-a. Encodings
 * (llvm-objdump -d): cbgt
 * f4010000, cbhi f4410000, cbeq
 * f4c10000, cbne f4e10000, cbbgt
 * 74018000, cbhgt 7401c000,
 * cmlo 2e213440, cmls 2e213c40,
 * swpp 19218040, swppal
 * 19e18040, ldclrp 19211040,
 * ldsetpal 19e13040.
 * The x86 AMX new-group and
 * AVX10.2 remainder words
 * (AMX-FP16 / COMPLEX / FP8 /
 * AVX512 / MOVRS / TF32 /
 * TRANSPOSE, AVX10.2 BF16
 * arithmetic, FP8 and saturating
 * conversions, MOVRS,
 * AVX-NE-CONVERT, 121 plain
 * words) went in in v0.1.221
 * (probe-amxavx10221.py,
 * verified-table-amxavx10221.txt):
 * 164 candidates, 38 were
 * already in (tdpfp16ps and the
 * AMX base tileloadd family,
 * vminmaxps and 5 more, vcomxss
 * and 5 more, vcvtph2psx, the
 * vpdpbssd dot family 8,
 * vmpsadbw / vmovd / vpopcntb /
 * vpopcntw / vpshufbitqmb /
 * vpsadbw, AVX-IFMA vpmadd52luq
 * / vpmadd52huq, vcvtneps2bf16 /
 * vcvtne2ps2bf16), 5 ACE words
 * (bsrinit / bsrmovf / bsrmovh /
 * bsrmovl / tilemovcol) are not
 * recognised by clang 21 and
 * stay out until a newer clang,
 * the other 121 were missing
 * (ldtilecfg / sttilecfg /
 * tilerelease were base-AMX
 * misses from v0.1.161). The
 * dispatched spellings
 * ttmmrlfp16ps / ttmmimfp16ps /
 * tilemovrs / tdptf32ps do not
 * exist (the real words are
 * tilemovrow and the tcvtrow
 * family, tileloaddrs,
 * tmmultf32ps); scalar BF16
 * (vaddsbf16 and friends) and
 * the early vaddnepbf16 names do
 * not exist; movrsb and friends
 * are the AT&T suffix shapes of
 * the one word movrs, not
 * separate words; the
 * NE-CONVERT vbcstnebf162ps /
 * vcvtneebf162ps family is
 * VEX-only (ymm / xmm, memory
 * source). clang does not gate
 * any of these on -march (no
 * march, x86-64, pantherlake and
 * graniterapids all assemble).
 * Encodings (llvm-objdump -d):
 * ldtilecfg c4e2784900,
 * tcmmimfp16ps c4e2696cc1,
 * tdpfp16ps c4e26b5cc1,
 * tileloaddrs c4e27b4a0408,
 * tilemovrow 62f27d484ac1,
 * tmmultf32ps c4e26948c1,
 * vaddbf16 62f5754858c2,
 * vminmaxbf16 62f3774852c200,
 * vcvt2ps2phx 62f2754867c2,
 * vcvtph2ibs 62f57c4869c1,
 * vpdpbuud 62f2744850c2, movrs
 * 480f388b03, vmovrsb
 * 62f57f486f00, vbcstnebf162ps
 * c4e27eb100.
 * The A32 remainder words
 * (Thumb-2 remainder, DSP,
 * M-profile remainder, A32
 * atomics remainder, coprocessor,
 * CRC32, A32 crypto, Helium/MVE
 * dotted forms with the NEON
 * .s/.u suffix sweep, CDE, PAC
 * A32 shapes, scalar FP16
 * remainder, 155 plain + 343
 * dotted words) went in in
 * v0.1.222 (probe-a32rest222.py,
 * verified-table-a32rest222.txt):
 * 753 candidates across seven
 * gates (armv7-a thumb/arm,
 * armv8-a+crc+crypto+fp16
 * thumb/arm, armv7e-m+fp,
 * armv8-m.main+dsp+fp,
 * armv8.1-m.main+dsp+mve.fp
 * +pacbti+cdecp0; the thumb
 * gates need a .thumb directive
 * in the source, the -mthumb
 * flag alone does not turn
 * Thumb-2 on under the armv7
 * triple), 194 were already in
 * (cbz / movw / bfi and the
 * Thumb-2 core, smlabb and the
 * DSP core, mrs / msr / wfi /
 * sev / yield, ldrex / strex /
 * swp, stc, all 6 CRC32 words,
 * vadd.f32 / vadd.f16 and the
 * MVE core, bti), 61 assemble
 * under no gate and stay out
 * (the 4 stragglers from
 * v0.1.185 re-probed in MVE q
 * form — vcvt.f16.f32 /
 * vcvt.f32.f16 / vsel.f32 /
 * vdup.64 still fail everywhere,
 * the bare crypto stems aese /
 * sha1h and friends, which need
 * the .8/.32 suffix in A32, the
 * PAC A32 shapes pacia and
 * friends plus pac / aut /
 * pacbti, cx2d / cx3d which do
 * not exist, sb, vscclrm,
 * vcmla.s16 / vcmul.s16 integer
 * complex forms, vldrd.64 /
 * vstrd.64, vpt / vpst,
 * vqrshrn.i / vqshrn.i, the
 * vrintr q forms, the
 * vrmlaldavh .s16 forms,
 * vshlc.32), the other 498 were
 * missing (tbb / tbh and the it
 * family, qadd8 and the parallel
 * add/sub family, sg / clrm /
 * vlldm, lda / stlex and the
 * acquire/release family, cdp /
 * mcr / mrc / ldc and the
 * coprocessor family, aesd.8 /
 * sha1h.32 and the crypto
 * dotted forms, vctp.8 /
 * vldrb.u8 / vadd.s8 and the
 * MVE/NEON dotted sweep,
 * cx1 and the CDE family,
 * vsub.f16 and the scalar FP16
 * remainder). Encodings
 * (llvm-objdump -d): tbb
 * e8dff000, itt bf04, qadd8
 * fa81f012, cdp ee010f02, sg
 * e97fe97f, aesd.8 f3b00342,
 * vadd.s8 ef020844, vctp.8
 * f000e801, vcmla.f32 fcb20844.
 * The FMA / CET words from v0.1.160
 * (probe-fma.py, verified-table-fma.txt):
 * FMA3 takes 3 operands (vfmadd132ps
 * %xmm0, %xmm1, %xmm2), FMA4 takes 4
 * (vfmaddps %xmm0, %xmm1, %xmm2,
 * %xmm3); the destination must be a
 * register in both. clrssbsy takes no
 * bare form in this clang — it needs a
 * memory operand (clrssbsy (%rax)).
 * The FMA4 scalar addsub spellings
 * (vfmaddsubss / vfmaddsubsd /
 * vfmsubaddss / vfmsubaddsd) are not
 * real mnemonics — AMD FMA4 only defines
 * the packed addsub / subadd forms
 * (ps / pd). FMA4 is an AMD extension
 * (Intel CPUs do not have it); the zmm
 * EVEX forms use the same FMA3 mnemonic
 * (vfmadd132ps %zmm0, %zmm1, %zmm2).
 * The system-level / extension words
 * from v0.1.161 (probe-sysx.py,
 * verified-table-sysx.txt): the SGX leaf
 * names (ecreate / eenter / eexit / ...)
 * are not mnemonics at all — they are
 * leaf functions of ENCLS / ENCLU /
 * ENCLV, and the real mnemonics are
 * encls / enclu / enclv. The MPX words
 * (bndmk / bndmov / bndcl / ...) are
 * real mnemonics in GNU as 2.42 and have
 * been in the table since v0.1.183
 * (probe-mpx183.py, verified-table-
 * mpx183.txt): this clang (LLVM 10
 * dropped MPX) cannot assemble them, so
 * the GAS track has authority over the
 * MPX family only, and the clang track
 * keeps authority over every other
 * family. MPX is a retired extension —
 * dye only, do not recommend. bndcl /
 * bndcu / bndcn take the r/m operand
 * first and the bound register second
 * (bndcl %rax, %bnd0); bndmk / bndldx
 * take the memory operand first
 * (bndmk (%rax), %bnd0) and bndstx the
 * bound register first (bndstx %bnd0,
 * (%rax)); in Intel syntax bndmk /
 * bndldx flip (bndmk bnd0, [rax]) and
 * assemble to the same bytes. The bnd
 * prefix also sits on call / ret (bnd
 * call *(%rax), bnd ret), never on nop.
 * encodekey128 takes two
 * 32-bit registers (encodekey128 %eax,
 * %eax); the wide KL forms take a
 * single memory operand
 * (aesencwide128kl (%rax)). umonitor
 * takes a 32-bit or a 64-bit register;
 * movdir64b writes to a register
 * (movdir64b (%rax), %rbx). The AMX
 * tile registers tmm0–tmm7 dye since
 * v0.1.169 (probe-tmm.py,
 * verified-table-tmm.txt): tilezero /
 * tileloadd / tilestored / tdpbssd forms
 * verified for every number, tmm8 does
 * not assemble.
 * The SVE / SVE2 words from v0.1.162
 * (probe-sve.py, verified-table-sve.txt):
 * most predicated forms are destructive
 * (add z0.b, p0/m, z0.b, z1.b — the
 * destination must be the first source),
 * but fmla / fmad are not (fmla z0.s,
 * p0/m, z1.s, z2.s assembles with four
 * distinct registers). sdiv / udiv take
 * only .s / .d. fcvtps has a NEON form
 * only (fcvtps v0.4s, v1.4s); the SVE
 * predicated form does not assemble.
 * uaddlbt / usublbt / uqshrunb /
 * uqshrunt are not real words at all.
 * The SME / SME2 words from v0.1.163
 * (probe-sme.py, verified-table-sme.txt):
 * outer products take two predicates
 * (smopa za0.s, p0/m, p1/m, z0.b, z1.b)
 * and so does addva (addva za0.s, p0/m,
 * p0/m, z0.s). fmopa with a .s tile
 * also takes .h inputs (FP16 to FP32
 * widening). mova is not a mnemonic at
 * all — clang emits mov for it (mov
 * za0h.q[w12, 0], p0/m, z0.q). luti2 /
 * luti4 take a segment index on the
 * source (luti2 z5.h, zt0, z0[2]). The
 * bare fmlal / fmlall / bfmlal /
 * bfmlall do not exist; fmlalb /
 * fmlalt / bfmlalb / bfmlalt are SVE2
 * vector words, already in the table.
 * The one SME2 word v0.1.163 missed,
 * addha (probe-za.py,
 * verified-table-za.txt): like addva it
 * takes two predicates (addha za0.s,
 * p0/m, p0/m, z0.s) and the .d form
 * needs +sme-i16i64; clang accepts it
 * under +sme too, it does not gate on
 * the manual's SME2. The ZA tiles are
 * za0–za3 with an optional h / v slice
 * suffix (za0h / za0v), the slice index
 * register is w12–w15, zt0 takes no
 * suffix, and za0.q does not exist.
 */
private val ASSEMBLY_COND_CODES = setOf(
    "eq", "ne", "cs", "hs", "cc", "lo", "mi", "pl",
    "vs", "vc", "hi", "ls", "ge", "lt", "gt", "le", "al", "nv"
)

/** Condition-code suffixes that paste straight onto the end of
 * an A32 mnemonic, with no dot (moveq / addne): 17 codes, every
 * one of [ASSEMBLY_COND_CODES] except nv — nv fails for every
 * word (movnv: invalid instruction, did you mean: mov, mvn?).
 * Verified word by word against clang 18.1.3
 * (--target=armv7-linux-gnueabi -mcpu=cortex-a15, probe-a32cond.py).
 */
private val ASSEMBLY_COND_SUFFIXES = setOf(
    "eq", "ne", "cs", "hs", "cc", "lo", "mi", "pl",
    "vs", "vc", "hi", "ls", "ge", "lt", "gt", "le", "al"
)

/** A32 bare mnemonics that take a condition-code suffix pasted
 * on the end (moveq / addne / ldreq / stmdbgt / pushne / bxge):
 * 137 words, each one verified with all 17 codes in
 * [ASSEMBLY_COND_SUFFIXES] against clang 18.1.3
 * (--target=armv7-linux-gnueabi -mcpu=cortex-a15, probe-a32cond.py,
 * verified-table-a32cond.txt). b / bl are NOT in here on purpose:
 * their suffixed forms (beq / bal / bleq and friends) are already
 * in [ASSEMBLY_MNEMONICS], so the plain lookup dyes them and the
 * suffix strip never runs for them. The S-flag forms are in here
 * (movs / adds / adcs and friends), so movseq / addsne dye too.
 * Case-insensitive at the use site, like the main table.
 */
private val ASSEMBLY_COND_MNEMONICS = setOf(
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

/** A32 bare mnemonics that take ONLY the al suffix: 11 words.
 * Their encodings have no condition field, so only the AL form
 * assembles (bkptal / dmbal / isbal / cpsidal / setendal and
 * friends); any other suffix (iteq / bkpteq / dmbeq / pldeq /
 * setendeq) does not assemble. Verified against clang 18.1.3
 * (probe-a32cond.py). it is the odd one: `ital eq` assembles in
 * ARM state and opens a Thumb IT block, so the next instruction
 * must carry the block's condition (it eq followed by moveq is
 * fine, followed by movne it is not) — the probe matrix still
 * holds, because every dropped pair was re-assembled on its own
 * and no elimination mis-kill survived. sevl takes no suffix at
 * all (sevlal needs armv8), so it is in neither this set nor
 * [ASSEMBLY_COND_MNEMONICS].
 */
private val ASSEMBLY_AL_ONLY_MNEMONICS = setOf(
    "bkpt", "clrex", "cpsid", "cpsie", "dmb", "dsb", "isb", "it",
    "pld", "pli", "setend",
)

/**
 * Mnemonics whose last operand is a bare condition code, so a
 * bare al / cs on the same line is the condition, not a register
 * (v0.1.184, probe-alcs184.py): the A64 conditional selects
 * csel / csinc / csinv / csneg / fcsel take all 18 codes
 * (probe-a64condsel.py), the A64 conditional sets cinc / cinv /
 * cset / csetm take only the 16 codes from eq to le (al and nv
 * fail with "condition codes AL and NV are invalid for this
 * instruction", probe-a64condsel.py) — but the operand is still
 * a condition-code position, so the rule is positional, not
 * "does it assemble": cinc x0, x1, al stays plain even though
 * the assembler rejects it. The A64 conditional compares ccmp /
 * ccmn / fccmp / fccmpe take all 18 codes (probe-a64condcmp.py,
 * 4 words x 18 codes = 72 pairs). The A32 IT instruction it
 * takes one condition code as its only operand (it al opens a
 * block whose next instruction carries the al condition,
 * probe-alcs184.py). ccmpe / ccmne are not real mnemonics
 * (clang: unrecognized instruction mnemonic, did you mean:
 * ccmp / ccmn), so they are not in here. Every word in here
 * is in [ASSEMBLY_MNEMONICS] too, so the mnemonic itself dyes;
 * this set is only consulted by [isAlCsConditionCode] to decide
 * whether a bare al / cs on the same line is a condition code.
 * Case-insensitive at the use site, like the main table.
 */
private val ASSEMBLY_COND_CODE_MNEMONICS = setOf(
    "csel", "csinc", "csinv", "csneg", "fcsel",
    "cinc", "cinv", "cset", "csetm",
    "ccmp", "ccmn", "fccmp", "fccmpe",
    "it",
)

/**
 * Assembly system-register names: 647 words in this set
 * (v0.1.224 first batch 210, v0.1.225 second batch 437,
 * probe-sysreg224.py / probe-sysreg225.py, clang 21.0.0,
 * NDK r30) — the whole-class dye the v0.1.223 register
 * audit left for its own version, filled in by group.
 * A32 67 (apsr / cpsr / spsr and their field spellings,
 * fpscr / fpsid / fpexc / mvfr0 / mvfr1 / fpinst, and the
 * banked sp_irq / lr_svc / elr_hyp family) + A32
 * M-profile 15 (primask / basepri / faultmask / control /
 * iapsr / eapsr and friends) + A64 491 (nzcv / fpcr /
 * fpsr / spsel / daif / currentel / rndr / sp_el0 /
 * elr_el1 / midr_el1 / id_aa64pfr0_el1 from the first
 * batch, then the EL2/EL3, ID, debug, PMU, timer, GIC,
 * pointer-auth-key and MTE/SME/SVE groups: vttbr_el2 /
 * vtcr_el2 / id_aa64dfr1_el1 / dbgbcr0_el1 /
 * pmevtyper0_el0 / cntp_tval_el0 / icc_iar1_el1 /
 * apiakeylo_el1 / gcr_el1 and friends) + RISC-V CSR 71
 * (mstatus / sstatus / mtvec / satp / mhartid / cycle and
 * friends) + rv32 high-half counters 3 (cycleh / timeh /
 * instreth). The RISC-V numbered CSR families are not in
 * this table: pmpcfg0-pmpcfg15 / pmpaddr0-pmpaddr63 /
 * hpmcounter3-hpmcounter31 / mhpmcounter3-mhpmcounter31
 * / mhpmevent3-mhpmevent31 and the rv32 high halves
 * hpmcounter3h-hpmcounter31h / mhpmcounter3h-
 * mhpmcounter31h dye through the prefix rule in
 * [isAssemblyRegister] (v0.1.225), like c0-c15. Every
 * name here assembled as a real operand (mrs / msr, vmrs
 * / vmsr, csrr / csrw) in the probes; 233 + 477
 * candidates, 210 + 437 in. Left out because the
 * assembler rejects them: mvfr2, the A64 banked
 * elr_fiq / elr_irq / elr_abt / elr_und, sp_el3,
 * lorr_el1, smr_el1, the apsr field spellings past
 * nzcv / g / nzcvq / nzcvqg, the GIC virtualization
 * icv family and ich_elsr_el2 (clang 21 does not know
 * those names at all), the RISC-V ustatus family and
 * sedeleg / sideleg. The x86 names eflags / rflags /
 * xcr0 / gdtr / idtr stay plain (ldtr dyes already, as a
 * mnemonic): no AT&T percent spelling assembles, and the
 * names never appear in pushfq / popfq / xgetbv / sgdt
 * either — they are not operand registers (the Intel
 * spellings that look like they assemble are the
 * memory-symbol fallback, like tr6). Filled in by group,
 * still not the full set: A64 has more system registers
 * outside the groups covered so far, so an unlisted real
 * name still stays plain. Case-insensitive at the use
 * site, like every register: APSR / NZCV / MSTATUS /
 * VTTBR_EL2 dye (clang accepts the capitals in all three
 * arches, probe-checked). The scanner word includes
 * underscores, so sp_el0 and id_aa64pfr0_el1 are one word
 * each. A label that collides (mstatus: at line start)
 * dyes as a label, and a same-named symbol in operand
 * position mis-dyes as a register, like x0 — the shared
 * scanner cannot tell a symbol from a register, and it
 * cannot tell the arch apart either, so nzcv dyes in a
 * RISC-V file too.
 */
private val ASSEMBLY_SYSTEM_REGISTERS = setOf(
    // A32 系统名 (67)
    "apsr", "apsr_g", "apsr_nzcv", "apsr_nzcvq", "apsr_nzcvqg", "cpsr",
    "cpsr_c", "cpsr_cf", "cpsr_cs", "cpsr_csf", "cpsr_cx", "cpsr_cxf",
    "cpsr_cxs", "cpsr_cxsf", "cpsr_f", "cpsr_s", "cpsr_sf", "cpsr_x",
    "cpsr_xf", "cpsr_xs", "cpsr_xsf", "elr_hyp", "fpexc", "fpinst",
    "fpinst2", "fpscr", "fpsid", "lr_abt", "lr_fiq", "lr_irq", "lr_mon",
    "lr_svc", "lr_und", "lr_usr", "mvfr0", "mvfr1", "r10_fiq", "r11_fiq",
    "r12_fiq", "r8_fiq", "r9_fiq", "sp_abt", "sp_fiq", "sp_hyp", "sp_irq",
    "sp_mon", "sp_svc", "sp_und", "sp_usr", "spsr", "spsr_c", "spsr_cf",
    "spsr_cs", "spsr_csf", "spsr_cxf", "spsr_cxs", "spsr_cxsf", "spsr_f",
    "spsr_hyp", "spsr_mon", "spsr_s", "spsr_sf", "spsr_svc", "spsr_x",
    "spsr_xf", "spsr_xs", "spsr_xsf",
    // A32 M-profile 特殊寄存器 (15)
    "basepri", "basepri_max", "control", "eapsr", "epsr", "faultmask",
    "iapsr", "iepsr", "ipsr", "msp", "msplim", "primask", "psp", "psplim",
    "xpsr",
    // A64 系统寄存器 (491)
    "actlr_el1", "actlr_el2", "actlr_el3", "afsr0_el1", "afsr0_el2",
    "afsr1_el1", "afsr1_el2", "aidr_el1", "amair_el1", "amair_el2",
    "amair_el3", "amcfgr_el0", "amcgcr_el0", "amcntenclr0_el0",
    "amcntenclr1_el0", "amcntenset0_el0", "amcntenset1_el0", "amcr_el0",
    "amevcntr00_el0", "amevcntr01_el0", "amevcntr02_el0",
    "amevcntr03_el0", "amevcntr10_el0", "amevcntr11_el0",
    "amevcntr12_el0", "amevcntr13_el0", "amevtyper00_el0",
    "amevtyper01_el0", "amevtyper02_el0", "amevtyper03_el0",
    "amevtyper10_el0", "amevtyper11_el0", "amevtyper12_el0",
    "amevtyper13_el0", "amuserenr_el0", "apdakeyhi_el1", "apdakeylo_el1",
    "apdbkeyhi_el1", "apdbkeylo_el1", "apgakeyhi_el1", "apgakeylo_el1",
    "apiakeyhi_el1", "apiakeylo_el1", "apibkeyhi_el1", "apibkeylo_el1",
    "ccsidr2_el1", "ccsidr_el1", "clidr_el1", "cntfrq_el0", "cnthctl_el2",
    "cnthp_ctl_el2", "cnthp_cval_el2", "cnthp_tval_el2", "cnthv_ctl_el2",
    "cnthv_cval_el2", "cnthv_tval_el2", "cntkctl_el1", "cntp_ctl_el0",
    "cntp_cval_el0", "cntp_tval_el0", "cntpct_el0", "cntpctss_el0",
    "cntpoff_el2", "cntps_ctl_el1", "cntps_cval_el1", "cntps_tval_el1",
    "cntv_ctl_el0", "cntv_cval_el0", "cntv_tval_el0", "cntvct_el0",
    "cntvctss_el0", "cntvoff_el2", "contextidr_el1", "contextidr_el2",
    "cpacr_el1", "cptr_el2", "cptr_el3", "csselr_el1", "ctr_el0",
    "currentel", "daif", "daifclr", "daifset", "dbgauthstatus_el1",
    "dbgbcr0_el1", "dbgbcr10_el1", "dbgbcr11_el1", "dbgbcr12_el1",
    "dbgbcr13_el1", "dbgbcr14_el1", "dbgbcr15_el1", "dbgbcr1_el1",
    "dbgbcr2_el1", "dbgbcr3_el1", "dbgbcr4_el1", "dbgbcr5_el1",
    "dbgbcr6_el1", "dbgbcr7_el1", "dbgbcr8_el1", "dbgbcr9_el1",
    "dbgbvr0_el1", "dbgbvr10_el1", "dbgbvr11_el1", "dbgbvr12_el1",
    "dbgbvr13_el1", "dbgbvr14_el1", "dbgbvr15_el1", "dbgbvr1_el1",
    "dbgbvr2_el1", "dbgbvr3_el1", "dbgbvr4_el1", "dbgbvr5_el1",
    "dbgbvr6_el1", "dbgbvr7_el1", "dbgbvr8_el1", "dbgbvr9_el1",
    "dbgclaimclr_el1", "dbgclaimset_el1", "dbgdtr_el0", "dbgdtrrx_el0",
    "dbgdtrtx_el0", "dbgwcr0_el1", "dbgwcr10_el1", "dbgwcr11_el1",
    "dbgwcr12_el1", "dbgwcr13_el1", "dbgwcr14_el1", "dbgwcr15_el1",
    "dbgwcr1_el1", "dbgwcr2_el1", "dbgwcr3_el1", "dbgwcr4_el1",
    "dbgwcr5_el1", "dbgwcr6_el1", "dbgwcr7_el1", "dbgwcr8_el1",
    "dbgwcr9_el1", "dbgwvr0_el1", "dbgwvr10_el1", "dbgwvr11_el1",
    "dbgwvr12_el1", "dbgwvr13_el1", "dbgwvr14_el1", "dbgwvr15_el1",
    "dbgwvr1_el1", "dbgwvr2_el1", "dbgwvr3_el1", "dbgwvr4_el1",
    "dbgwvr5_el1", "dbgwvr6_el1", "dbgwvr7_el1", "dbgwvr8_el1",
    "dbgwvr9_el1", "dczid_el0", "disr_el1", "dit", "elr_el1", "elr_el2",
    "elr_el3", "erridr_el1", "errselr_el1", "erxaddr_el1", "erxctlr_el1",
    "erxfr_el1", "erxmisc0_el1", "erxmisc1_el1", "erxstatus_el1",
    "esr_el1", "esr_el2", "esr_el3", "far_el1", "far_el2", "far_el3",
    "fpcr", "fpmr", "fpsr", "gcr_el1", "gmid_el1", "hacr_el2", "hcr_el2",
    "hcrx_el2", "hdfgrtr_el2", "hdfgwtr_el2", "hfgitr_el2", "hfgrtr_el2",
    "hfgwtr_el2", "hpfar_el2", "hstr_el2", "icc_asgi1r_el1",
    "icc_bpr0_el1", "icc_bpr1_el1", "icc_ctlr_el1", "icc_ctlr_el3",
    "icc_dir_el1", "icc_eoir0_el1", "icc_eoir1_el1", "icc_hppir0_el1",
    "icc_hppir1_el1", "icc_iar0_el1", "icc_iar1_el1", "icc_igrpen0_el1",
    "icc_igrpen1_el1", "icc_pmr_el1", "icc_rpr_el1", "icc_sgi0r_el1",
    "icc_sgi1r_el1", "icc_sre_el1", "icc_sre_el2", "icc_sre_el3",
    "ich_ap0r0_el2", "ich_ap0r1_el2", "ich_ap0r2_el2", "ich_ap0r3_el2",
    "ich_ap1r0_el2", "ich_ap1r1_el2", "ich_ap1r2_el2", "ich_ap1r3_el2",
    "ich_eisr_el2", "ich_hcr_el2", "ich_lr0_el2", "ich_lr10_el2",
    "ich_lr11_el2", "ich_lr12_el2", "ich_lr13_el2", "ich_lr14_el2",
    "ich_lr15_el2", "ich_lr1_el2", "ich_lr2_el2", "ich_lr3_el2",
    "ich_lr4_el2", "ich_lr5_el2", "ich_lr6_el2", "ich_lr7_el2",
    "ich_lr8_el2", "ich_lr9_el2", "ich_misr_el2", "ich_vmcr_el2",
    "ich_vtr_el2", "id_aa64afr0_el1", "id_aa64afr1_el1",
    "id_aa64dfr0_el1", "id_aa64dfr1_el1", "id_aa64dfr2_el1",
    "id_aa64fpfr0_el1", "id_aa64isar0_el1", "id_aa64isar1_el1",
    "id_aa64isar2_el1", "id_aa64isar3_el1", "id_aa64mmfr0_el1",
    "id_aa64mmfr1_el1", "id_aa64mmfr2_el1", "id_aa64mmfr3_el1",
    "id_aa64mmfr4_el1", "id_aa64pfr0_el1", "id_aa64pfr1_el1",
    "id_aa64pfr2_el1", "id_aa64smfr0_el1", "id_aa64zfr0_el1",
    "id_afr0_el1", "id_dfr0_el1", "id_dfr1_el1", "id_isar0_el1",
    "id_isar1_el1", "id_isar2_el1", "id_isar3_el1", "id_isar4_el1",
    "id_isar5_el1", "id_isar6_el1", "id_mmfr0_el1", "id_mmfr1_el1",
    "id_mmfr2_el1", "id_mmfr3_el1", "id_mmfr4_el1", "id_mmfr5_el1",
    "id_pfr0_el1", "id_pfr1_el1", "id_pfr2_el1", "isr_el1", "lorc_el1",
    "lorea_el1", "lorn_el1", "mair_el1", "mair_el2", "mair_el3",
    "mdccint_el1", "mdccsr_el0", "mdcr_el2", "mdcr_el3", "mdscr_el1",
    "midr_el1", "mpam0_el1", "mpam1_el1", "mpam2_el2", "mpam3_el3",
    "mpamhcr_el2", "mpamidr_el1", "mpamvpm0_el2", "mpamvpm1_el2",
    "mpamvpm2_el2", "mpamvpm3_el2", "mpamvpm4_el2", "mpamvpm5_el2",
    "mpamvpm6_el2", "mpamvpm7_el2", "mpamvpmv_el2", "mpidr_el1", "nzcv",
    "osdlr_el1", "osdtrrx_el1", "osdtrtx_el1", "oseccr_el1", "oslar_el1",
    "pan", "par_el1", "pir_el1", "pir_el2", "pir_el3", "pire0_el1",
    "pire0_el2", "pmblimitr_el1", "pmbptr_el1", "pmbsr_el1",
    "pmccfiltr_el0", "pmccntr_el0", "pmceid0_el0", "pmceid1_el0",
    "pmcntenclr_el0", "pmcntenset_el0", "pmcr_el0", "pmevcntr0_el0",
    "pmevcntr10_el0", "pmevcntr11_el0", "pmevcntr12_el0",
    "pmevcntr13_el0", "pmevcntr14_el0", "pmevcntr15_el0",
    "pmevcntr16_el0", "pmevcntr17_el0", "pmevcntr18_el0",
    "pmevcntr19_el0", "pmevcntr1_el0", "pmevcntr20_el0", "pmevcntr21_el0",
    "pmevcntr22_el0", "pmevcntr23_el0", "pmevcntr24_el0",
    "pmevcntr25_el0", "pmevcntr26_el0", "pmevcntr27_el0",
    "pmevcntr28_el0", "pmevcntr29_el0", "pmevcntr2_el0", "pmevcntr30_el0",
    "pmevcntr3_el0", "pmevcntr4_el0", "pmevcntr5_el0", "pmevcntr6_el0",
    "pmevcntr7_el0", "pmevcntr8_el0", "pmevcntr9_el0", "pmevtyper0_el0",
    "pmevtyper10_el0", "pmevtyper11_el0", "pmevtyper12_el0",
    "pmevtyper13_el0", "pmevtyper14_el0", "pmevtyper15_el0",
    "pmevtyper16_el0", "pmevtyper17_el0", "pmevtyper18_el0",
    "pmevtyper19_el0", "pmevtyper1_el0", "pmevtyper20_el0",
    "pmevtyper21_el0", "pmevtyper22_el0", "pmevtyper23_el0",
    "pmevtyper24_el0", "pmevtyper25_el0", "pmevtyper26_el0",
    "pmevtyper27_el0", "pmevtyper28_el0", "pmevtyper29_el0",
    "pmevtyper2_el0", "pmevtyper30_el0", "pmevtyper3_el0",
    "pmevtyper4_el0", "pmevtyper5_el0", "pmevtyper6_el0",
    "pmevtyper7_el0", "pmevtyper8_el0", "pmevtyper9_el0", "pmicfiltr_el0",
    "pmicntr_el0", "pmintenclr_el1", "pmintenset_el1", "pmmir_el1",
    "pmovsclr_el0", "pmovsset_el0", "pmscr_el1", "pmscr_el2",
    "pmselr_el0", "pmsevfr_el1", "pmsidr_el1", "pmslatfr_el1",
    "pmswinc_el0", "pmuserenr_el0", "pmxevcntr_el0", "pmxevtyper_el0",
    "por_el0", "por_el1", "por_el2", "por_el3", "revidr_el1", "rgsr_el1",
    "rndr", "rndrrs", "s2pir_el2", "s2por_el1", "scr_el3", "sctlr2_el1",
    "sctlr2_el2", "sctlr2_el3", "sctlr_el1", "sctlr_el2", "sctlr_el3",
    "scxtnum_el0", "scxtnum_el1", "scxtnum_el2", "scxtnum_el3",
    "sder32_el3", "smcr_el1", "smcr_el2", "smcr_el3", "smidr_el1",
    "smpri_el1", "sp_el0", "sp_el1", "sp_el2", "spmcntenclr_el0",
    "spmcntenset_el0", "spmcr_el0", "spsel", "spsr_abt", "spsr_el1",
    "spsr_el2", "spsr_el3", "spsr_fiq", "spsr_irq", "spsr_und", "ssbs",
    "svcr", "tcr2_el1", "tcr2_el2", "tcr_el1", "tcr_el2", "tcr_el3",
    "tfsr_el1", "tfsr_el2", "tfsr_el3", "tfsre0_el1", "tpidr2_el0",
    "tpidr_el0", "tpidr_el1", "tpidrro_el0", "trbbaser_el1", "trbidr_el1",
    "trblimitr_el1", "trbmar_el1", "trbptr_el1", "trbsr_el1",
    "trbtrg_el1", "trfcr_el1", "trfcr_el2", "ttbr0_el1", "ttbr0_el2",
    "ttbr0_el3", "ttbr1_el1", "ttbr1_el2", "uao", "vbar_el1", "vbar_el2",
    "vbar_el3", "vdisr_el2", "vmpidr_el2", "vpidr_el2", "vsesr_el2",
    "vtcr_el2", "vttbr_el2", "zcr_el1", "zcr_el2", "zcr_el3",
    // RISC-V CSR (71)
    "cycle", "fcsr", "fflags", "frm", "hcounteren", "hedeleg", "henvcfg",
    "hgatp", "hgeie", "hgeip", "hideleg", "hie", "hip", "hstatus",
    "htinst", "htval", "hvip", "instret", "marchid", "mcause",
    "mconfigptr", "mcounteren", "mcountinhibit", "medeleg", "menvcfg",
    "mepc", "mhartid", "mideleg", "mie", "mimpid", "mip", "misa",
    "mscratch", "mseccfg", "mstatus", "mtinst", "mtval", "mtval2",
    "mtvec", "mvendorid", "satp", "scause", "scontext", "scounteren",
    "seed", "senvcfg", "sepc", "sie", "sip", "sscratch", "sstatus",
    "stimecmp", "stval", "stvec", "time", "vcsr", "vl", "vlenb", "vsatp",
    "vscause", "vsepc", "vsie", "vsip", "vsscratch", "vsstatus", "vstart",
    "vstval", "vstvec", "vtype", "vxrm", "vxsat",
    // RISC-V rv32 高半计数器 CSR (3)
    "cycleh", "instreth", "timeh",
)

/**
 * Whether [word] names an assembly register (case-insensitive):
 * x0–x31 / w0–w30, r0–r31 (r8–r31 also take a d / w / b size
 * suffix), v0–v31 / q0–q31 / d0–d31 / s0–s31 / h0–h31 / b0–b31,
 * xmm0–xmm31 / ymm0–ymm31 / zmm0–zmm31, z0–z31 /
 * p0–p15 (SVE vectors and predicates, v0.1.162),
 * tmm0–tmm7 (AMX tile registers, v0.1.169),
 * bnd0–bnd3 (MPX bound registers, v0.1.183),
 * k0–k7 (AVX-512 mask registers, v0.1.217),
 * c0–c15 (A32 coprocessor registers, v0.1.223),
 * mm0–mm7 / cr0–cr15 / dr0–dr15 (x86 MMX, control and
 * debug registers, v0.1.223), the 647 system-register
 * names in [ASSEMBLY_SYSTEM_REGISTERS] (v0.1.224, second
 * batch v0.1.225), the RISC-V numbered CSR families
 * pmpcfg0-pmpcfg15 / pmpaddr0-pmpaddr63 /
 * hpmcounter3-hpmcounter31 / mhpmcounter3-mhpmcounter31 /
 * mhpmevent3-mhpmevent31 and the rv32 high halves
 * hpmcounter3h-hpmcounter31h / mhpmcounter3h-
 * mhpmcounter31h (v0.1.225),
 * za0–za3 / za0h / za0v / zt0 and the bare za
 * (SME tiles, slices and lookup table, v0.1.164),
 * the RISC-V float and
 * ABI registers f0–f31 / a0–a7 / t0–t6 / ft0–ft11 / fa0–fa7 /
 * fs0–fs11, the named registers sp / wsp / lr / pc / fp / ip /
 * sl / xzr / wzr / rip / gp / tp / ra / zero / st (the x87
 * stack top, v0.1.223 — the indexed spelling dyes its st
 * word and leaves the bracketed digit plain, like every
 * number), the x86 general
 * registers and the segment registers. Every range was checked
 * against clang 18.1.3 (probe-asm.py, probe-riscv.py): x31
 * dyes since v0.1.149 — in AArch64 it is an SP alias the
 * assembler accepts but real code never writes, in RISC-V
 * it is a real register (t6), and the shared scanner cannot
 * tell the arch apart; w31 stays plain (the same SP-alias
 * story with no RISC-V use); r16-r31 dye since v0.1.218
 * (APX extended registers, probe-x86recent218.py — in
 * AArch64 r16 was only a clang register-number wrap
 * quirk, but on x86 APX it is a real register, and the
 * shared scanner cannot tell the arch apart; r32 does
 * not assemble in AT&T form, r0d-r7d never take the
 * size suffix);
 * v32 / q32 / d32 / s32 / h32 / b32 / xmm32 / ymm32 /
 * zmm32 / eip do not assemble at all, and neither do the
 * RISC-V out-of-range names x32 / f32 / a8 / t7 / s12 /
 * ft12 / fa8 / fs12. z0–z31 are the SVE vector
 * registers and p0–p15 the SVE predicates
 * (v0.1.162, probe-sve.py): every SVE line uses
 * them, so leaving them plain would make the whole
 * feature look broken. The scanner splits z0.b
 * into the word z0 plus the dotted .b, which never
 * dyes, and p0 / z never dye either, so the new
 * prefixes cannot mis-dye a suffix. tmm0–tmm7 are the AMX
 * tile registers (v0.1.169, probe-tmm.py): every AMX line
 * uses them, so leaving them plain made the whole AMX block
 * look broken. tmm8 does not assemble, and neither does the
 * bare tmm or tmm00 / tmmx — the prefix range is 0..7, nailed
 * down by the probe. A leading zero in the digit tail is
 * rejected for every prefix by one shared guard above the
 * branches (v0.1.170, probe-leadzero.py): x00 / x01 / w00 /
 * z00 / p00 / v00 / q00 / d00 / b00 / r00 / za00 / zt00 /
 * xmm00 and friends do not assemble, while a lone 0
 * (x0 / z0 / p0 / tmm0) still dyes. The guard strips the
 * r size suffix (d / w / b) and the za slice suffix (h / v)
 * before looking at the digits, so r00d / za00h are rejected
 * and r8d / za0h still dye. A tile register takes no element suffix
 * (there is no tmm0.b), so there is no za0.q-style half-dye
 * problem here. za0–za3 are the SME
 * tiles and zt0 the SME2 lookup-table register
 * (v0.1.164, probe-za.py): za takes an optional
 * h / v slice suffix (za0h / za0v) and the
 * bare za is the whole array (zero {za});
 * zt0 takes no suffix at all. The scanner
 * splits za0.s into the word za0 plus the
 * dotted .s, which never dyes, and za0h.s
 * into za0h plus .s, so the new prefixes
 * cannot mis-dye a suffix. za0.q does not
 * assemble (no .q tile), and neither do
 * za4 / zt1 / zt0.s / za0d. The base name
 * used to dye anyway in za0.q / zt0.s —
 * the scanner splits on the dot and could
 * not see the suffix (v0.1.164, a known
 * limitation then). Since v0.1.171 the
 * register branch in [highlightAssembly]
 * asks [hasInvalidTileSuffix] first: a za /
 * zt word followed by a dot suffix that is
 * not a real element shape stays plain
 * (probe-zazt-suffix.py). The check lives
 * there, not here, because this function
 * only sees the word — the suffix lives in
 * the text past the dot. bnd0–bnd3 are the
 * MPX bound registers (v0.1.183,
 * probe-mpx183.py): every MPX line uses
 * them, so leaving them plain made the
 * whole MPX block look broken. bnd4 does
 * not exist, and neither do bnd00 / bnd01
 * (the shared leading-zero guard). The
 * bare bnd never reaches here — it has no
 * digit tail, and it is a mnemonic, dyed
 * through the table. k0–k7 are the
 * AVX-512 mask registers (v0.1.217,
 * probe-mask217.py): every masked line
 * uses them, so leaving them plain made
 * the whole AVX-512 block look broken
 * (they stayed plain through the nine
 * mnemonic slices, v0.1.208 to
 * v0.1.216). k8 and up do not assemble
 * in any position, and neither do
 * k00 / k01 (the shared leading-zero
 * guard) or the bare k. Capital K1
 * assembles and dyes, like every other
 * register. k0 is a real register
 * (kmovw k0, eax assembles) but the
 * assembler rejects it as a write-mask
 * decorator (zmm0{k0} — k0 there means
 * no masking), so that one spelling
 * dyes a register the assembler
 * refuses in that position: the
 * scanner does not see operand
 * positions, the same known flaw as a
 * mnemonic in a wrong-operand shape. The v0.1.223
 * register audit (probe-reg223.py, clang 21.0.0, NDK
 * r30) checked every arch list end to end: the four
 * numbered families above and the named wsp / st were
 * the only real gaps, and system-register names stayed
 * plain for one more version — an open set of hundreds
 * per arch, where dyeing a hand-picked few would be
 * arbitrary. Since v0.1.224 they dye as a whole class
 * through [ASSEMBLY_SYSTEM_REGISTERS] (210 names,
 * probe-sysreg224.py: A32 apsr / fpscr and the M-profile
 * primask family, A64 nzcv / fpcr / sp_el0 /
 * id_aa64pfr0_el1 and the other common ones, RISC-V
 * mstatus / satp / mhartid and the other CSR names), and
 * v0.1.225 filled in the remaining groups (437 more
 * names, probe-sysreg225.py: the A64 EL2/EL3, ID, debug,
 * PMU, timer, GIC, pointer-auth-key and MTE/SME/SVE
 * groups and the A32 banked registers) plus the RISC-V
 * numbered CSR families through the prefix branches
 * below (pmpcfg / pmpaddr / hpmcounter and friends,
 * ranges nailed down by the probe: past-the-top and
 * below-the-bottom numbers and leading zeros do not
 * assemble); the table KDoc records what was left out
 * and why (mvfr2, the elr bank, sp_el3, the icv family,
 * the ustatus family, and the x86 names that are not
 * operand registers). The
 * x86 tr family and xcr0 stay plain too: the AT&T
 * percent spellings never assemble, and the Intel
 * spellings only look like they do because an unknown
 * name falls back to a memory symbol (the Intel cr16
 * spelling assembles the same way). eip / eflags /
 * rflags / gdtr / idtr / ldtr are not operand registers
 * at all. The NASM st0-st7 spellings assemble in
 * neither GAS syntax, but since v0.1.229 (the NASM
 * audit, probe-nasm229.py) they dye through the st
 * prefix branch below, like every other numbered
 * family; st8 and st07 do not assemble in NASM
 * either and stay plain.
 * cr / dr reserved numbers dye with the rest of 0-15:
 * clang accepts the encoding, so the range follows the
 * assembler. c16 / mm8 / cr16 / dr16 do not assemble,
 * and a leading zero (c00 / mm07 / cr00) is rejected by
 * the shared guard above, like every other prefix.
 */
private fun isAssemblyRegister(word: String): Boolean {
    val w = word.lowercase()
    if (w in ASSEMBLY_SYSTEM_REGISTERS) return true
    when (w) {
        "sp", "wsp", "lr", "pc", "fp", "ip", "sl", "xzr", "wzr",
        "rip", "st",
        "gp", "tp", "ra", "zero", "za",
        "cs", "ds", "es", "fs", "gs", "ss",
        "eax", "ebx", "ecx", "edx", "esi", "edi", "esp", "ebp",
        "rax", "rbx", "rcx", "rdx", "rsi", "rdi", "rsp", "rbp",
        "ax", "bx", "cx", "dx", "si", "di", "bp",
        "al", "ah", "bl", "bh", "cl", "ch", "dl", "dh",
        "sil", "dil", "spl", "bpl" -> return true
    }
    var split = 0
    while (split < w.length && w[split].isLetter()) split++
    if (split == 0 || split == w.length) return false
    val prefix = w.substring(0, split)
    val tail = w.substring(split)
    // A leading zero is never a register number (v0.1.170,
    // probe-leadzero.py): x00 / w00 / z00 / p00 / v00 /
    // q00 / d00 / b00 / r00 / za00 / zt00 / xmm00 and
    // friends do not assemble, and neither do x01 / z01 /
    // p01 / r01 (a leading zero with a non-zero digit
    // after it). A lone 0 (x0 / z0 / p0 / tmm0) still
    // dyes. The digit tail may carry a size suffix (r8d /
    // za0h / za0v), so strip it first — the guard looks
    // at the digits, not at the raw tail. This one guard
    // covers every prefix, including the tmm branch
    // (v0.1.169 guarded tmm00 / tmm01 in the tmm branch
    // itself; that branch-local check is gone now).
    var digitTail = tail
    if (prefix == "r" && digitTail.isNotEmpty() && digitTail.last() in "dwb") {
        digitTail = digitTail.dropLast(1)
    }
    if (prefix == "za" && digitTail.isNotEmpty() && digitTail.last() in "hv") {
        digitTail = digitTail.dropLast(1)
    }
    if (digitTail.length > 1 && digitTail.startsWith("0")) return false
    if (prefix == "r") {
        var digits = tail
        var suffixed = false
        if (digits.isNotEmpty() && digits.last() in "dwb") {
            suffixed = true
            digits = digits.dropLast(1)
        }
        val num = digits.toIntOrNull() ?: return false
        // APX extended registers r16-r31 (v0.1.218,
        // probe-x86recent218.py): r32 does not assemble
        // (AT&T form; the Intel spelling is a memory
        // symbol), and the d / w / b suffix still starts
        // at r8 (r0d-r7d do not assemble).
        if (num !in 0..31) return false
        if (suffixed && num !in 8..31) return false
        return true
    }
    if (prefix == "za") {
        // SME tiles za0–za3, with an optional h / v slice suffix
        // (za0h / za0v): the scanner hands us the whole word
        // za0h, so the suffix is peeled off the digit tail.
        // za0.q does not assemble (no .q tile) and za4 does
        // not exist, so they never reach here as a number.
        var digits = tail
        if (digits.isNotEmpty() && digits.last() in "hv") {
            digits = digits.dropLast(1)
        }
        val num = digits.toIntOrNull() ?: return false
        return num in 0..3
    }
    if (prefix == "zt") {
        // SME2 lookup-table register: there is only zt0, and
        // it takes no element suffix (zt0.s does not assemble).
        val num = tail.toIntOrNull() ?: return false
        return num == 0
    }
    if (prefix == "tmm") {
        // AMX tile registers tmm0–tmm7 (v0.1.169,
        // probe-tmm.py): tilezero / tileloadd / tilestored /
        // tdpbssd forms verified for every number, tmm8 does
        // not assemble, and the bare tmm never reaches here
        // (no digit tail). No element suffix on a tile
        // register, so no za0.q-style half-dye problem.
        // A leading zero (tmm00 / tmm01) is rejected by
        // the shared guard above, not here.
        val num = tail.toIntOrNull() ?: return false
        return num in 0..7
    }
    if (prefix == "bnd") {
        // MPX bound registers bnd0–bnd3 (v0.1.183,
        // probe-mpx183.py): every MPX line uses
        // them, bnd4 does not exist, and the bare
        // bnd never reaches here (no digit tail)
        // — it is a mnemonic, dyed through the
        // table. A leading zero (bnd00 / bnd01)
        // is rejected by the shared guard above,
        // not here.
        val num = tail.toIntOrNull() ?: return false
        return num in 0..3
    }
    if (prefix == "pmpcfg" || prefix == "pmpaddr" ||
        prefix == "mhpmevent"
    ) {
        // RISC-V numbered CSR families (v0.1.225,
        // probe-sysreg225.py): pmpcfg0-pmpcfg15 (the odd
        // numbers are RV32-only names — RV64 has only the
        // even ones — but the shared scanner cannot tell
        // rv32 from rv64, so the whole range dyes, like
        // cycleh), pmpaddr0-pmpaddr63 and
        // mhpmevent3-mhpmevent31. Past the top (pmpcfg16 /
        // pmpaddr64 / mhpmevent32) and below the bottom
        // (mhpmevent0-mhpmevent2) do not assemble, and a
        // leading zero (pmpaddr00 / pmpcfg01) is rejected
        // by the shared guard above, not here.
        val num = tail.toIntOrNull() ?: return false
        return when (prefix) {
            "pmpcfg" -> num in 0..15
            "pmpaddr" -> num in 0..63
            else -> num in 3..31
        }
    }
    if (prefix == "hpmcounter" || prefix == "mhpmcounter") {
        // RISC-V numbered counter CSRs (v0.1.225,
        // probe-sysreg225.py): hpmcounter3-hpmcounter31 /
        // mhpmcounter3-mhpmcounter31 and the rv32 high
        // halves hpmcounter3h-hpmcounter31h /
        // mhpmcounter3h-mhpmcounter31h (number first, h
        // last — hpmcounterh3 does not assemble). Numbers
        // 0-2 are cycle / time / instret by name, already
        // in the table; hpmcounter0-hpmcounter2 and the
        // past-the-top hpmcounter32 / hpmcounter32h do not
        // assemble, and a leading zero (hpmcounter03 /
        // hpmcounter03h) is rejected by the shared guard
        // above, not here.
        var digits = tail
        if (digits.endsWith("h")) {
            digits = digits.dropLast(1)
        }
        val num = digits.toIntOrNull() ?: return false
        return num in 3..31
    }
    val max = when (prefix) {
        "x" -> 31
        "w" -> 30
        "v", "q", "d", "s", "h", "b" -> 31
        "z" -> 31
        "p" -> 15
        "xmm", "ymm", "zmm" -> 31
        "f" -> 31
        "a" -> 7
        "t" -> 6
        "ft" -> 11
        "fa" -> 7
        "fs" -> 11
        // AVX-512 mask registers k0-k7
        // (v0.1.217, probe-mask217.py):
        // k8 and up do not assemble, and
        // a leading zero (k00 / k01) is
        // rejected by the shared guard
        // above, not here.
        "k" -> 7
        // Register audit (v0.1.223, probe-reg223.py):
        // A32 coprocessor c0-c15, x86 MMX mm0-mm7,
        // control cr0-cr15 and debug dr0-dr15. The
        // number past the top (c16 / mm8 / cr16 /
        // dr16) does not assemble, and a leading
        // zero (c00 / mm07 / cr00) is rejected by
        // the shared guard above, not here.
        "c" -> 15
        "mm" -> 7
        "cr", "dr" -> 15
        // NASM x87 stack registers st0-st7 (v0.1.229,
        // probe-nasm229.py, NASM 2.16.03): the GAS
        // spellings are st and st(1), the NASM spelling
        // pastes the number on. st8 does not assemble,
        // and a leading zero (st07) is rejected by the
        // shared guard above, like every other prefix.
        "st" -> 7
        else -> return false
    }
    val num = tail.toIntOrNull() ?: return false
    return num in 0..max
}

/**
 * Whether the word starting at [at] opens a line: every character
 * back to the last line break (or the start of the file) is a
 * space or a tab. A label is only a label at the start of a line.
 */
private fun isAssemblyLineStart(text: String, at: Int): Boolean {
    var j = at - 1
    while (j >= 0 && text[j] != '\n') {
        if (text[j] != ' ' && text[j] != '\t') return false
        j--
    }
    return true
}

/**
 * Whether [lower] (already lowercased) is an A32 mnemonic with a
 * condition-code suffix pasted on the end, with no dot (moveq /
 * addne / ldreq / stmdbgt / pushne / bxge): peel the last two
 * letters and check both halves — the suffix in
 * [ASSEMBLY_COND_SUFFIXES] and the bare word in
 * [ASSEMBLY_COND_MNEMONICS], or the suffix is al and the bare
 * word is in [ASSEMBLY_AL_ONLY_MNEMONICS]. A word that is not
 * an A32 mnemonic never dyes this way: jaleq peels to jal (a
 * RISC-V word, not in the A32 set), fleq peels to fl, movnv
 * peels to mov but nv is not a suffix, iteq peels to it but it
 * only takes al, and sevlal peels to sevl which takes nothing.
 */
private fun isAssemblyCondMnemonic(lower: String): Boolean {
    if (lower.length <= 2) return false
    val suffix = lower.substring(lower.length - 2)
    val bare = lower.substring(0, lower.length - 2)
    if (suffix == "al" && bare in ASSEMBLY_AL_ONLY_MNEMONICS) return true
    if (suffix !in ASSEMBLY_COND_SUFFIXES) return false
    return bare in ASSEMBLY_COND_MNEMONICS
}

/**
 * Whether a za / zt word is followed by a dot suffix that is not
 * a real element shape, so the whole spelling stays plain
 * (v0.1.171, probe-zazt-suffix.py, verified-table-zazt-suffix.txt):
 * the scanner splits za0.q into the word za0 plus the dotted
 * .q, and [isAssemblyRegister] alone cannot see the suffix, so
 * this check runs in [highlightAssembly] on the register branch
 * only, where the text past the word is visible. Any word that
 * is not a za / zt register returns false at once, so every
 * other register (z0.b, p0, v0.16b, x0 and friends) never looks
 * at its suffix. The legal suffixes are per base, not per kind
 * (the probe's most surprising result): tiles za0 take b / d /
 * h / s, za1 take d / h / s, za2 and za3 take d / s; slices
 * za0h / za0v take b / d / h / q / s, za1h / za1v take d / h /
 * q / s, za2h / za2v / za3h / za3v take d / q / s; the bare za
 * takes d / h / s (multi-vector instructions only: fvdot za.s,
 * svdot za.d, bfadd za.h — zero {za} takes no suffix at all);
 * zt0 takes no suffix at all. Case-insensitive: za0.S and
 * ZA0H.Q dye, ZA0.Q and ZT0.S stay plain. A dot with nothing
 * after it (za0. at the end of a line) is not a suffix, so the
 * base still dyes; a suffix of more than one character
 * (za0.16b, za0.s2, za0.2) is read as one token and stays
 * plain unless it is one of the single letters above.
 * [word] is the word the scanner just read, [text] the whole
 * file, [after] the index right past the word.
 */
private fun hasInvalidTileSuffix(word: String, text: String, after: Int): Boolean {
    val w = word.lowercase()
    // Parse the word the same way isAssemblyRegister does for
    // za / zt: bare za, tile zaN, slice zaNh / zaNv, ztN.
    // Anything else is not a za / zt word and returns false at
    // once, so other registers never look at their suffix.
    val kind: Int
    val num: Int
    if (w == "za") {
        kind = 0
        num = -1
    } else if (w.startsWith("za")) {
        val tail = w.substring(2)
        val slice = tail.isNotEmpty() && tail.last() in "hv"
        val digits = if (slice) tail.dropLast(1) else tail
        val n = digits.toIntOrNull() ?: return false
        if (n !in 0..3) return false
        kind = if (slice) 2 else 1
        num = n
    } else if (w.startsWith("zt")) {
        val n = w.substring(2).toIntOrNull() ?: return false
        if (n != 0) return false
        kind = 3
        num = 0
    } else {
        return false
    }
    // No dot right after the word: no suffix, nothing to reject.
    if (after >= text.length || text[after] != '.') return false
    // A dot with nothing after it (za0. at the end of a line, or
    // a dot in front of a space / brace) is not a suffix: the
    // base still dyes.
    val first = after + 1
    if (first >= text.length) return false
    val c = text[first]
    if (!isIdentPartAt(text, first) && c != '_') return false
    // Read the whole suffix token (letters / digits / _), so a
    // multi-character suffix (za0.16b, za0.s2) is one token.
    var s = first
    while (s < text.length && (isIdentPartAt(text, s) || text[s] == '_')) s++
    val suffix = text.substring(first, s).lowercase()
    // The legal set is per base, not per kind (probe-zazt-suffix.py,
    // clang 21.0.0): b only ever on za0, h only on za0–za1,
    // s / d on every tile and slice, q only on slices, and zt0
    // takes nothing at all.
    return when (kind) {
        0 -> suffix != "d" && suffix != "h" && suffix != "s"
        1 -> when (suffix) {
            "b" -> num != 0
            "h" -> num > 1
            "s", "d" -> false
            else -> true
        }
        2 -> when (suffix) {
            "b" -> num != 0
            "h" -> num > 1
            "s", "d", "q" -> false
            else -> true
        }
        else -> true
    }
}

/**
 * Whether the bare word [word] at [at] in [text] is a condition
 * code, not a register (v0.1.184, probe-alcs184.py): only the
 * bare words al and cs can be both, so anything else returns
 * false at once. The line's mnemonic decides — walk back to the
 * line start, skip spaces and tabs, and read the first word; a
 * word followed by a colon is a label (foo: csel ... / .L1:
 * csel ...), so skip it and read the next word as the mnemonic
 * instead; a line that starts with a dot directive (.word al)
 * has no mnemonic, so it never counts. When the word itself is
 * the first word of the line there is no mnemonic before it, so
 * it stays a register (a bare al / cs leading a line, a
 * literal-pool symbol like =al, and a RISC-V symbol named cs
 * are the known leftovers — the shared scanner cannot tell the
 * arch apart, and no verified RISC-V sample contains a bare cs
 * or al at all). When the mnemonic, lowercased, is in
 * [ASSEMBLY_COND_CODE_MNEMONICS], the al / cs on that line is
 * the condition-code operand and stays plain — positional, not
 * "does it assemble": cinc x0, x1, al is rejected by the
 * assembler and still counts as a condition-code position.
 * Case-insensitive: CSEL X0, X1, X2, AL stays plain, MOV AL, 1
 * still dyes. The check runs in [highlightAssembly] on the
 * register branch only, like [hasInvalidTileSuffix], so the
 * mnemonic table, the dotted table, the b.cond branch and the
 * label branch never see it.
 */
private fun isAlCsConditionCode(word: String, text: String, at: Int): Boolean {
    val lower = word.lowercase()
    if (lower != "al" && lower != "cs") return false
    var lineStart = at - 1
    // Backward scan cap (v0.1.245 fuzz audit): every al / cs
    // on a line rescanned back to the line start, so a
    // long line full of them was quadratic. Past the cap
    // the mnemonic is out of reach and the word dyes as
    // the register it usually is.
    while (lineStart >= 0 && text[lineStart] != '\n') {
        if (at - lineStart > 2048) return false
        lineStart--
    }
    lineStart++
    var p = lineStart
    while (p < at && (text[p] == ' ' || text[p] == '\t')) p++
    if (p >= at) return false
    // A leading dot means a directive (.word) or a local label
    // (.L1:): read the word with its dot, then decide by the
    // colon after it.
    val wordStart = p
    if (text[p] == '.') p++
    if (p >= at || (!isIdentStartAt(text, p) && text[p] != '_')) return false
    while (p < at && (isIdentPartAt(text, p) || text[p] == '_')) p++
    val firstEnd = p
    if (firstEnd < text.length && text[firstEnd] == ':') {
        // A label: skip it and read the next word as the mnemonic.
        p = firstEnd + 1
        while (p < at && (text[p] == ' ' || text[p] == '\t')) p++
        if (p >= at) return false
        val mnemonicStart = p
        if (!isIdentStartAt(text, p) && text[p] != '_') return false
        while (p < at && (isIdentPartAt(text, p) || text[p] == '_')) p++
        if (mnemonicStart == at) return false
        return text.substring(mnemonicStart, p).lowercase() in ASSEMBLY_COND_CODE_MNEMONICS
    }
    // No colon: a dotted first word is a directive, not a mnemonic.
    if (text[wordStart] == '.') return false
    if (wordStart == at) return false
    return text.substring(wordStart, firstEnd).lowercase() in ASSEMBLY_COND_CODE_MNEMONICS
}

/**
 * Assembly directives: 180 words in this set
 * (v0.1.226, probe-directive226.py, plus the two
 * v0.1.227 stragglers .cfi_window_save and
 * .secrel32, probe-stragglers227.py, clang 21.0.0,
 * NDK r30) — the whole-class dye for the dot words
 * that used to stay plain (.text / .globl / .section /
 * .cfi_startproc and friends, denser in compiler
 * output than the mnemonics themselves). GAS generic
 * 86 (sections and symbols 29, data and alignment 35,
 * conditionals, macros and miscellany 22) + CFI 24 +
 * DWARF 3 (.file / .loc / .line) + ARM 32 (.syntax /
 * .thumb_func / .pool / .ltorg / .req / .unreq /
 * .fnstart and friends, .inst / .inst.n / .inst.w,
 * .variant_pcs) + RISC-V 4 (.option / .attribute /
 * .insn / .variant_cc) + x86 10 (.intel_syntax /
 * .att_syntax / .code64 / .code32 and friends) +
 * x86 Windows 19 (.seh_proc and the SEH family,
 * .cv_file and the CodeView family, .def / .endef /
 * .scl). Every name here assembled in a real use in
 * the probe, in its own arch gate; 211 candidates,
 * 178 in, plus 2 of the 33 rejected revived in
 * v0.1.227 under gates the first probe never tried
 * (.cfi_window_save on AArch64, .secrel32 on x86
 * Windows). Left out because the assembler rejects
 * them: .eq (not a directive at all — the condition
 * code in b.eq is a different thing, and b.eq dyes
 * through the branch check, never through this
 * table), .eqv, .bfloat16 / .hfloat, .string8 and
 * friends, .list / .nolist / .title / .sbttl, .struct
 * / .ends / .field / .offset, .cfi_val_encoded_addr /
 * .cfi_inline_lsda, .stabn / .stabd (.stabs is
 * recognised but unsupported), .implicit_it,
 * .allow_index_reg / .disallow_index_reg,
 * .seh_unwind, .val / .dim / .tag / .ln.
 * .cv_inline_linetable / .cv_def_range never
 * assembled in any form the probe tried. NASM
 * directives (section / global / %macro, no dot)
 * dye through [ASSEMBLY_NASM_WORDS] and
 * [ASSEMBLY_NASM_PREPROCESSOR] since v0.1.229;
 * MASM directives (proc / endp / invoke), Mach-O
 * directives (.private_extern and friends) and MIPS
 * directives (.ent / .frame) are not listed and
 * stay plain. The dot is part of
 * every name: the bare int / zero dye as mnemonics,
 * .int / .zero dye through this table. Case-
 * insensitive at the use site, like every word:
 * .TEXT / .GLOBL dye even though clang rejects the
 * capitals (GAS accepts them; .SYNTAX clang accepts
 * too). A label that collides (.text: at line start)
 * dyes as a label, a same-named symbol in operand
 * position (b .text) mis-dyes as a directive, and a
 * section name after .section (.section .rodata)
 * dyes with the same color — the shared scanner
 * cannot tell them apart, and it cannot tell the
 * arch apart either, so .syntax dyes in a RISC-V
 * file too. .rodata.str1.1 dyes only its .rodata
 * head; the tail segments are not directives.
 */
private val ASSEMBLY_DIRECTIVES = setOf(
    // GAS 通用：段与符号 (29)
    ".addrsig", ".addrsig_sym", ".bss", ".comm", ".common", ".data",
    ".equ", ".equiv", ".global", ".globl", ".hidden", ".ident",
    ".internal", ".lcomm", ".local", ".popsection", ".previous",
    ".protected", ".pushsection", ".rodata", ".section", ".set", ".size",
    ".subsection", ".symver", ".text", ".type", ".weak", ".weakref",
    // GAS 通用：数据与对齐 (35)
    ".2byte", ".4byte", ".8byte", ".align", ".ascii", ".asciz", ".balign",
    ".balignl", ".balignw", ".byte", ".double", ".dword", ".fill",
    ".float", ".hword", ".int", ".long", ".octa", ".org", ".p2align",
    ".p2alignl", ".p2alignw", ".quad", ".reloc", ".short", ".single",
    ".skip", ".sleb128", ".space", ".string", ".uleb128", ".value",
    ".word", ".xword", ".zero",
    // GAS 通用：条件、宏与杂项 (22)
    ".altmacro", ".else", ".elseif", ".endif", ".endm", ".endr", ".err",
    ".error", ".exitm", ".fail", ".if", ".ifdef", ".ifndef", ".incbin",
    ".include", ".irp", ".irpc", ".macro", ".noaltmacro", ".print",
    ".rept", ".warning",
    // CFI 家族 (24)
    ".cfi_adjust_cfa_offset", ".cfi_b_key_frame", ".cfi_def_cfa",
    ".cfi_def_cfa_offset", ".cfi_def_cfa_register", ".cfi_endproc",
    ".cfi_escape", ".cfi_label", ".cfi_lsda", ".cfi_negate_ra_state",
    ".cfi_negate_ra_state_with_pc", ".cfi_offset", ".cfi_personality",
    ".cfi_register", ".cfi_rel_offset", ".cfi_remember_state",
    ".cfi_restore", ".cfi_restore_state", ".cfi_return_column",
    ".cfi_same_value", ".cfi_sections", ".cfi_signal_frame",
    ".cfi_startproc", ".cfi_undefined",
    // DWARF 与调试 (3)
    ".file", ".line", ".loc",
    // ARM 专有 (32)
    ".arch", ".arch_extension", ".arm", ".cantunwind", ".code", ".cpu",
    ".eabi_attribute", ".fnend", ".fnstart", ".fpu", ".handlerdata",
    ".inst", ".inst.n", ".inst.w", ".ltorg", ".movsp", ".object_arch",
    ".pad", ".personality", ".personalityindex", ".pool", ".req", ".save",
    ".setfp", ".syntax", ".thumb", ".thumb_func", ".tlsdescseq", ".unreq",
    ".unwind_raw", ".variant_pcs", ".vsave",
    // RISC-V 专有 (4)
    ".attribute", ".insn", ".option", ".variant_cc",
    // x86 专有 (10)
    ".att_syntax", ".bundle_align_mode", ".bundle_lock", ".bundle_unlock",
    ".code16", ".code16gcc", ".code32", ".code64", ".intel_syntax",
    ".nops",
    // x86 Windows：SEH／CodeView／COFF (19)
    ".cv_file", ".cv_func_id", ".cv_inline_site_id", ".cv_loc",
    ".cv_stringtable", ".def", ".endef", ".scl", ".seh_endproc",
    ".seh_endprologue", ".seh_handler", ".seh_handlerdata", ".seh_proc",
    ".seh_pushframe", ".seh_pushreg", ".seh_savereg", ".seh_savexmm",
    ".seh_setframe", ".seh_stackalloc",
    // v0.1.227 straggler re-probe (probe-stragglers227.py)
    ".cfi_window_save", ".secrel32",
)


/**
 * NASM words: 64 bare words in this set (v0.1.229,
 * probe-nasm229.py, NASM 2.16.03) — the no-dot syntax
 * of the other big x86 assembler, whole-class dyed
 * like the GAS directives: directives and modes 23
 * (section / segment / global / extern / required /
 * common / static / bits / use16 / use32 / use64 /
 * default / cpu / float / org / align / alignb /
 * group / import / export / warning / list /
 * absolute), data and reservation 23 (db / dw / dd /
 * dq / dt / do / dy / dz, resb / resw / resd / resq /
 * rest / reso / resy / resz, equ / times / incbin,
 * struc / endstruc / istruc / iend) and size and
 * qualifier words 18 (byte / word / dword / qword /
 * tword / oword / yword / zword, near / far / short /
 * long / strict / nosplit / wrt / seg / rel / to).
 * Every name assembled in a real use in the probe
 * (import / export / group / static in the obj gate,
 * org / use16 / far in the bin gate, use32 / long in
 * the elf32 gate, the rest elf64); library / module
 * are not NASM directives at all, and require is
 * spelled required. The at of istruc and the abs of
 * default abs already dye as mnemonics and are not
 * repeated here. Fifteen of these also exist dotted
 * in [ASSEMBLY_DIRECTIVES] (.section / .global /
 * .byte and friends); the dot tells them apart, so
 * the bare NASM form and the dotted GAS form dye
 * through their own tables. Case-insensitive at the
 * use site, like every word. The shared scanner
 * cannot tell GAS from NASM, so a same-named symbol
 * in a GAS file (a variable called default, times
 * or byte in operand position) mis-dyes the same
 * way x0 and mstatus do; a label that collides
 * (byte: at line start) dyes as a label. Size words
 * dye only here, in the assembly scanner — a Python
 * or C variable called byte stays plain there.
 */
private val ASSEMBLY_NASM_WORDS = setOf(
    // NASM 伪指令与模式 (23)
    "absolute", "align", "alignb", "bits", "common", "cpu", "default",
    "export", "extern", "float", "global", "group", "import", "list",
    "org", "required", "section", "segment", "static", "use16", "use32",
    "use64", "warning",
    // NASM 数据与保留 (23)
    "db", "dd", "do", "dq", "dt", "dw", "dy", "dz", "endstruc", "equ",
    "iend", "incbin", "istruc", "resb", "resd", "reso", "resq", "rest",
    "resw", "resy", "resz", "struc", "times",
    // NASM 尺寸与限定 (18)
    "byte", "dword", "far", "long", "near", "nosplit", "oword", "qword",
    "rel", "seg", "short", "strict", "to", "tword", "word", "wrt", "yword",
    "zword",
)

/**
 * NASM preprocessor words: 52 words in this set
 * (v0.1.229, probe-nasm229.py, NASM 2.16.03), the
 * percent included in every name: macros and
 * definitions 17 (%define / %idefine / %xdefine /
 * %ixdefine / %undef / %assign / %macro / %imacro /
 * %endmacro / %rotate / %stacksize / %arg / %local
 * and the defalias family), conditionals 20 (the
 * %if and %elif families, %else, %endif) and loops,
 * context and miscellany 15 (%rep / %endrep /
 * %exitrep, %push / %pop / %repl, %include /
 * %depend / %pathsearch, %error / %warning /
 * %fatal, %pragma / %line / %use). Every name
 * assembled in a real use in the probe (%local in
 * the elf32 gate); %pushctx / %popctx / %replctx /
 * %comment / %endcomment are not NASM 2.16 words,
 * and %clear defalias hangs NASM 2.16.03 outright,
 * so %clear stays plain until a newer NASM can be
 * probed. A percent word that is not in the table
 * stays plain and only the percent is skipped, so
 * the AT&T register form (%rax) still dyes rax as a
 * register, a macro parameter (%1) stays plain, and
 * the modulo operator (a % b) is untouched.
 * Case-insensitive at the use site, like every word.
 */
private val ASSEMBLY_NASM_PREPROCESSOR = setOf(
    // NASM 预处理器：宏与定义 (17)
    "%arg", "%assign", "%defalias", "%define", "%endmacro", "%idefalias",
    "%idefine", "%ifdefalias", "%imacro", "%ixdefine", "%local", "%macro",
    "%rotate", "%stacksize", "%undef", "%undefalias", "%xdefine",
    // NASM 预处理器：条件 (20)
    "%elif", "%elifdef", "%elifempty", "%elifenv", "%elifidn", "%elifidni",
    "%elifndef", "%elifnum", "%elifstr", "%else", "%endif", "%if",
    "%ifdef", "%ifempty", "%ifenv", "%ifidn", "%ifidni", "%ifndef",
    "%ifnum", "%ifstr",
    // NASM 预处理器：循环／上下文／杂项 (15)
    "%depend", "%endrep", "%error", "%exitrep", "%fatal", "%include",
    "%line", "%pathsearch", "%pop", "%pragma", "%push", "%rep", "%repl",
    "%use", "%warning",
)

/**
 * Whether the bare word at [at] is a NASM label without
 * a colon: the word itself dyes by no other rule (not a
 * mnemonic, not a NASM word, not a register), and the
 * next word on the same line is a NASM word (msg db,
 * len equ, buf resb — all assemble in NASM 2.16.03,
 * probe-nasm229.py). A label before an instruction
 * without a colon (foo mov eax, 1) also assembles in
 * NASM, but dyeing that shape would dye every
 * near-miss mnemonic in front of a real one (bndx jmp
 * in the MPX near-miss list), so it stays plain, and
 * so do a label alone on its line and a macro call.
 */
private fun isNasmNoColonLabel(text: String, at: Int): Boolean {
    val n = text.length
    var j = at
    while (j < n && (isIdentPartAt(text, j) || text[j] == '_')) j++
    if (j == at) return false
    val word = text.substring(at, j)
    val lower = word.lowercase()
    if (lower in ASSEMBLY_MNEMONICS || lower in ASSEMBLY_NASM_WORDS ||
        isAssemblyRegister(word)
    ) {
        return false
    }
    var k = j
    while (k < n && (text[k] == ' ' || text[k] == '\t')) k++
    if (k == j || k >= n) return false
    if (!isIdentStartAt(text, k) && text[k] != '_') return false
    var m = k
    while (m < n && (isIdentPartAt(text, m) || text[m] == '_')) m++
    val next = text.substring(k, m).lowercase()
    return next in ASSEMBLY_NASM_WORDS
}

/**
 * Highlight assembly source (.s / .asm) in one linear pass:
 * instruction mnemonics, registers and label definitions dye
 * Keyword teal; strings and char literals dye green; //
 * comments, block comments and ; comments dye gray. Immediates
 * and numbers stay plain (no MT screenshot proves a color for
 * them). A # comment dyes gray (v0.1.228,
 * probe-numlabelcomment228.py): a # at the start of a line
 * is a comment in every arch probed, or a preprocessor line
 * in a .S file — a known preprocessor word after it dyes
 * through the C directive scanner, anything else grays the
 * whole line; a trailing # grays the rest of the line when
 * a letter follows it and the last non-blank before it is
 * not a comma, which keeps ARM immediates plain (mov x0,
 * #1 and mov w0, #foo after the comma) while RISC-V and
 * x86 trailing comments gray. The cost: an A32 shift symbol
 * (lsl #foo, no comma before the #) grays by mistake, and a
 * trailing comment starting with a digit stays plain. An @
 * comment grays the same way when the @ stands after a
 * blank, a colon or the start of a line (the A32 rule);
 * an @ glued to a symbol (foo@PAGE, foo@@GLIBC) stays
 * plain, and so does one glued to a number. A word
 * right after a digit never dyes (the x10 inside 0x10 is not
 * a register); a word right after a dot never dyes as a
 * mnemonic or a register (the int in .int 42 is a directive
 * name, and since v0.1.226 the whole .int dyes through
 * [ASSEMBLY_DIRECTIVES], dot included, like .text /
 * .globl / .section / .cfi_startproc; a dot word that
 * is not in the table — .L1, the .s in fadd.s, the .b
 * in z0.b, .textx — stays plain, and .inst.n dyes
 * whole by longest match while .inst.x dyes only its
 * .inst head; the digit-led .2byte / .4byte / .8byte
 * dye whole too, while .5 stays a plain number); a
 * label definition dyes whole — a plain name, a .L name, a
 * numeric local label (1:), a dotted or dollar symbol
 * (foo.bar:, foo$bar:, $foo:), several labels on one line
 * (foo: bar:) and blanks before the colon (foo :) all dye,
 * v0.1.228 — at the start of a line or right after another
 * label definition, and the span covers the label without
 * the colon or the blanks. A label used as an operand
 * (b .L1, b 1b) stays plain, and so does an assignment
 * symbol (foo = 42).
 * NASM syntax dyes through its own tables
 * (v0.1.229, probe-nasm229.py, NASM 2.16.03): the
 * bare directive, data and size words (section /
 * global / db / resb / equ / times / byte / qword)
 * through [ASSEMBLY_NASM_WORDS], the preprocessor
 * words (%define / %macro / %endif, percent
 * included) through [ASSEMBLY_NASM_PREPROCESSOR],
 * and the x87 stack registers st0-st7 through the
 * register branch. A NASM label without a colon
 * (msg db "hi", len equ $ - msg) dyes as a label
 * when the next word on the line is a NASM word; a
 * label before an instruction without a colon
 * (foo mov eax, 1) and a label alone on its line
 * stay plain. A macro-local label definition
 * (%%loop:) dyes whole, its uses stay plain like
 * every label use. A backtick string (the NASM
 * escape form) dyes green whole. Numbers in NASM
 * shapes (10h, 1010b) and the current-position
 * signs ($ and $$) stay plain, like every number.
 * A percent word outside the table keeps the AT&T
 * reading: %rax dyes rax, %1 and a % b stay plain.
 * b / bc followed by a dot and a condition code dye as one
 * span (b.eq / bc.eq, v0.1.184 for bc) — bl.eq does not, A64 has no conditional BL.
 * An A32 mnemonic with a condition-code suffix
 * pasted on the end, with no dot (moveq / addne), dyes as one
 * span too, through [isAssemblyCondMnemonic] — the suffix is
 * peeled off and both halves are checked, so moveq dyes but
 * movnv / iteq / sevlal / jaleq do not. Dotted RISC-V mnemonics (fence.i, c.addi,
 * vadd.vv, lr.w, fadd.s) dye as one span too, through the
 * dotted table — the word scanner never includes a dot, so
 * without that check c.addi would dye nothing at all (c is
 * not a mnemonic and the .addi half looks like a directive).
 * A za / zt tile word followed by a dot suffix that is not a
 * real element shape stays plain (za0.q, zt0.s, za1.b — v0.1.171,
 * probe-zazt-suffix.py): the register branch asks
 * [hasInvalidTileSuffix] before dyeing, so only the legal
 * suffixes dye (za0.s, za0h.q, za.s, zt0 bare). The check runs
 * on the register branch only, so other registers (z0.b,
 * v0.16b) are untouched. A bare al / cs on a line whose
 * mnemonic takes a condition-code operand stays plain
 * (csel ... al, ccmp ... cs, it al — v0.1.184,
 * probe-alcs184.py): the register branch asks
 * [isAlCsConditionCode] before dyeing, so only real register
 * uses dye (mov al, 1, setc %al, push cs). The check runs on
 * the register branch only, like the tile check above.
 * Block comments do NOT nest — the first closing mark ends
 * them, like C++. The ; comment is the ARM / NASM / MASM
 * rule; clang's integrated assembler and GNU as both treat ;
 * as a statement separator instead, so a real second
 * instruction after ; in a clang file dyes gray by mistake —
 * a known small flaw. The colors are provisional, copied
 * from the Python set, until a screenshot of MT opening a
 * .s file says otherwise. The mnemonic tables (3575 plain
 * words + 1211 dotted words) were verified word by word
 * against clang 18.1.3 and GNU as 2.42 (probe-asm.py,
 * probe-riscv.py, probe-riscv150.py, probe-riscv173.py,
 * probe-riscv174.py, probe-riscv175.py, probe-riscv176.py,
 * probe-riscv177.py, probe-a32vfp178.py, probe-a32armv8fp179.py,
 * probe-a32neon180.py, probe-a32neon181.py, probe-a32vfp182.py, probe-mpx183.py, probe-alcs184.py,
 * probe-zfa186.py, probe-zfh187.py, probe-zvbb188.py, probe-zvbc189.py, probe-zvkg190.py, probe-zvkn191.py, probe-zvks192.py, probe-zvknhb193.py, probe-zvkb194.py, probe-a32cond.py,
 * probe-a64condsel.py, probe-a64condcmp.py, probe-x86cond.py,
 * probe-x87.py, probe-x87rest.py, probe-simd.py,
 * probe-neon.py, probe-bmi.py, probe-fma.py,
 * probe-sysx.py, probe-sve.py, probe-sme.py,
 * probe-za.py, probe-a64gen.py, probe-sme2.py,
 * probe-leftovers.py) and clang 21.0.0 (NDK r30,
 * probe-newclang.py, probe-zimop197.py,
 * probe-zicache198.py, probe-zvfh200.py, probe-bf16201.py,
 * probe-svinval202.py, probe-h203.py, probe-cfi204.py,
 * probe-csr205.py, probe-pseudo206.py, probe-c207.py,
 * probe-avx512208.py, probe-avx512209.py, probe-avx512210.py, probe-avx512211.py, probe-avx512212.py, probe-avx512213.py, probe-avx512214.py, probe-avx512215.py, probe-avx512216.py, probe-mask217.py, probe-x86recent218.py, probe-riscvrecent219.py, probe-a64recent220.py, probe-amxavx10221.py, probe-a32rest222.py,
 * probe-reg223.py, probe-sysreg224.py,
 * probe-sysreg225.py, probe-directive226.py,
 * probe-stragglers227.py,
 * probe-numlabelcomment228.py, probe-nasm229.py) and
 * clang 23.0.1
 * (NDK r31 Beta 1, probe-r31.py).
 */
fun highlightAssembly(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    var i = 0
    val n = text.length
    // True where a label definition may stand: the start of
    // a line, or right after another label definition on
    // the same line (foo: bar:). Blanks and block comments
    // keep it; anything else clears it.
    var atLabelPos = true
    while (i < n) {
        val c = text[i]
        when {
            c == '/' && i + 1 < n && text[i + 1] == '/' -> {
                var j = i
                while (j < n && text[j] != '\n') j++
                out.add(PythonSpan(i, j, PythonSpanKind.Comment))
                i = j
                atLabelPos = false
            }
            c == '/' && i + 1 < n && text[i + 1] == '*' -> {
                i = scanJavaBlockComment(text, i, out)
            }
            c == ';' -> {
                var j = i
                while (j < n && text[j] != '\n') j++
                out.add(PythonSpan(i, j, PythonSpanKind.Comment))
                i = j
                atLabelPos = false
            }
            c == '#' -> {
                atLabelPos = false
                if (isAssemblyLineStart(text, i)) {
                    // A line-start # is a comment, or a .S
                    // preprocessor line when a known
                    // directive word follows it.
                    val after = scanCPlusPlusDirective(text, i, out)
                    if (after > i + 1) {
                        i = after
                    } else {
                        var j = i
                        while (j < n && text[j] != '\n') j++
                        out.add(PythonSpan(i, j, PythonSpanKind.Comment))
                        i = j
                    }
                } else {
                    // A trailing # comment (RISC-V, x86 GAS)
                    // has a letter after it and no comma
                    // before it; an ARM immediate after a
                    // comma (mov w0, #foo) stays plain, and
                    // so does a digit form (mov x0, #42).
                    var k = i + 1
                    while (k < n && (text[k] == ' ' || text[k] == '\t')) k++
                    var p = i - 1
                    while (p >= 0 && (text[p] == ' ' || text[p] == '\t')) p--
                    if (k < n && (isIdentStartAt(text, k) || text[k] == '_') &&
                        (p < 0 || text[p] != ',')
                    ) {
                        var j = i
                        while (j < n && text[j] != '\n') j++
                        out.add(PythonSpan(i, j, PythonSpanKind.Comment))
                        i = j
                    } else {
                        i++
                    }
                }
            }
            c == '@' && (i == 0 || text[i - 1] == ' ' ||
                text[i - 1] == '\t' || text[i - 1] == '\n' ||
                text[i - 1] == ':') -> {
                // An A32 @ comment. An @ glued to a symbol
                // (foo@PAGE) or a number never reaches here.
                // An @ after a comma is a GAS type word
                // (.type foo, @function), not a comment
                // (v0.1.235, same comma guard as # above).
                var p = i - 1
                while (p >= 0 && (text[p] == ' ' ||
                        text[p] == '\t')
                ) p--
                if (p >= 0 && text[p] == ',') {
                    i++
                } else {
                    var j = i
                    while (j < n && text[j] != '\n') j++
                    out.add(
                        PythonSpan(i, j, PythonSpanKind.Comment)
                    )
                    i = j
                    atLabelPos = false
                }
            }
            c == '%' -> {
                // A NASM preprocessor word (%define,
                // %macro, %endif) dyes whole, percent
                // included, when it is in the table; a
                // macro-local label definition (%%loop:)
                // dyes whole too. Anything else skips
                // only the percent, so %rax still dyes
                // rax as a register and %1 stays plain.
                var j = i + 1
                if (j < n && text[j] == '%' && atLabelPos) {
                    var k = j + 1
                    while (k < n && (isIdentPartAt(text, k) ||
                            text[k] == '_')
                    ) k++
                    var m = k
                    while (m < n && (text[m] == ' ' || text[m] == '\t')) m++
                    if (k > j + 1 && m < n && text[m] == ':' &&
                        (m + 1 >= n || text[m + 1] != ':')
                    ) {
                        out.add(PythonSpan(i, k, PythonSpanKind.Keyword))
                        i = k
                        atLabelPos = true
                    } else {
                        i++
                        atLabelPos = false
                    }
                } else {
                    while (j < n && (isIdentPartAt(text, j) ||
                            text[j] == '_')
                    ) j++
                    if (j > i + 1 &&
                        text.substring(i, j).lowercase() in
                        ASSEMBLY_NASM_PREPROCESSOR
                    ) {
                        out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                        i = j
                    } else {
                        i++
                    }
                    atLabelPos = false
                }
            }
            c == '`' -> {
                // A NASM backtick string (the escape form)
                // dyes green whole; a backslash skips the
                // next character, like the other strings.
                var j = i + 1
                var closed = false
                while (j < n && text[j] != '\n') {
                    if (text[j] == '\\') {
                        j += 2
                        continue
                    }
                    if (text[j] == '`') {
                        j++
                        closed = true
                        break
                    }
                    j++
                }
                if (closed) {
                    out.add(PythonSpan(i, j, PythonSpanKind.String))
                    i = j
                } else {
                    i++
                }
                atLabelPos = false
            }
            c.isDigit() && atLabelPos -> {
                // A numeric local label definition (1:,
                // 12 :, 1: 2:) dyes like a named one; a
                // reference (1f, 1b) stays plain.
                var j = i
                while (j < n && text[j].isDigit()) j++
                var k = j
                while (k < n && (text[k] == ' ' || text[k] == '\t')) k++
                if (k < n && text[k] == ':' &&
                    (k + 1 >= n || text[k + 1] != ':')
                ) {
                    out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                    atLabelPos = true
                } else {
                    atLabelPos = false
                }
                i = j
            }
            c == '"' -> {
                i = scanCPlusPlusString(text, i, out)
                atLabelPos = false
            }
            c == '\'' -> {
                i = scanJavaChar(text, i, out)
                atLabelPos = false
            }
            isIdentStartAt(text, i) || c == '_' || c == '.' ||
                (c == '$' && atLabelPos) -> {
                val wasLabelPos = atLabelPos
                atLabelPos = false
                // A label definition in label position: the
                // whole symbol name (dots and dollars
                // included, foo.bar: / foo$bar: / $foo:),
                // blanks allowed before the colon. A label
                // beats a mnemonic (ret: is a label, not an
                // instruction) and a directive tail
                // (foo.text: is one label, not foo plus
                // .text). No colon means no label: the
                // ordinary word rules below decide.
                var labelEnd = -1
                if (wasLabelPos) {
                    var j = i
                    while (j < n && (isIdentPartAt(text, j) ||
                            text[j] == '_' || text[j] == '.' ||
                            text[j] == '$')
                    ) j++
                    var k = j
                    while (k < n && (text[k] == ' ' || text[k] == '\t')) k++
                    if (j > i && k < n && text[k] == ':' &&
                        (k + 1 >= n || text[k + 1] != ':') &&
                        (i until j).any {
                            isIdentStartAt(text, it) ||
                                text[it] == '_' || text[it] == '$'
                        }
                    ) {
                        labelEnd = j
                    }
                }
                if (labelEnd != -1) {
                    out.add(PythonSpan(i, labelEnd, PythonSpanKind.Keyword))
                    i = labelEnd
                    atLabelPos = true
                } else if (wasLabelPos && c != '.' && c != '$' &&
                    isNasmNoColonLabel(text, i)
                ) {
                    // A NASM label without a colon (msg db,
                    // len equ) dyes as a label; the word
                    // after it dyes by the ordinary rules.
                    var j = i
                    while (j < n && (isIdentPartAt(text, j) ||
                            text[j] == '_')
                    ) j++
                    out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                    i = j
                } else if (c == '$') {
                    i++
                } else
                if (c == '.' && i + 1 < n && text[i + 1].isDigit()) {
                    // A digit-led directive (.2byte) dyes whole;
                    // a dot in front of a plain number (.5) does not.
                    var j = i + 1
                    while (j < n && text[j].isDigit()) j++
                    while (j < n && (isIdentPartAt(text, j) || text[j] == '_')) j++
                    if (text.substring(i, j).lowercase() in ASSEMBLY_DIRECTIVES) {
                        out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                        i = j
                    } else {
                        i++
                    }
                } else if (c == '.' && (i + 1 >= n || (!isIdentStartAt(text, i + 1) && text[i + 1] != '_'))) {
                    i++
                } else {
                    val dotted = c == '.'
                    var j = i
                    if (dotted) j++
                    while (j < n && (isIdentPartAt(text, j) || text[j] == '_')) j++
                    val word = text.substring(i, j)
                    if (dotted) {
                        // A directive (.text, .globl, .int) dyes
                        // whole, dot included, when it is in the
                        // table; .inst.n extends by longest
                        // match, .L1 and .textx stay plain.
                        var end = j
                        if (word.lowercase() in ASSEMBLY_DIRECTIVES) {
                            var k = j
                            while (k < n && text[k] == '.') {
                                var s = k + 1
                                while (s < n && (isIdentPartAt(text, s) || text[s] == '_')) s++
                                if (s == k + 1) break
                                if (text.substring(i, s).lowercase() in ASSEMBLY_DIRECTIVES) {
                                    end = s
                                }
                                k = s
                            }
                            out.add(PythonSpan(i, end, PythonSpanKind.Keyword))
                        }
                        i = end
                    } else if (i > 0 && text[i - 1].isDigit()) {
                        // A word right after a digit (the x10 in
                        // 0x10, the f in 1f) never dyes.
                        i = j
                    } else {
                        val lower = word.lowercase()
                        var end = j
                        // A dotted RISC-V mnemonic (fence.i, c.addi,
                        // vadd.vv, lr.w, fadd.s, fcvt.w.s): the word
                        // plus one or more dot-separated suffixes —
                        // the longest span that is in the dotted
                        // table dyes as one. This runs before the
                        // plain lookup and the b.eq check below, so
                        // fence.i dyes whole instead of just fence.
                        // A dotted form that is not in the table
                        // (fence.i2, c.addix) falls through to the
                        // plain lookup.
                        if (j < n && text[j] == '.') {
                            var k = j
                            var best = -1
                            while (k < n && text[k] == '.') {
                                var s = k + 1
                                while (s < n && (isIdentPartAt(text, s) || text[s] == '_')) s++
                                if (s == k + 1) break
                                if (text.substring(i, s).lowercase() in ASSEMBLY_DOTTED_MNEMONICS) {
                                    best = s
                                }
                                k = s
                            }
                            if (best != -1) end = best
                        }
                        if (end == j && (lower == "b" || lower == "bc") && j < n && text[j] == '.') {
                            var k = j + 1
                            while (k < n && (isIdentStartAt(text, k) ||
                                isIdentMarkAt(text, k))) k++
                            val cond = text.substring(j + 1, k).lowercase()
                            if (cond in ASSEMBLY_COND_CODES &&
                                (k >= n || (!isIdentPartAt(text, k) && text[k] != '_'))
                            ) {
                                end = k
                            }
                        }
                        if (end != j || lower in ASSEMBLY_MNEMONICS ||
                            lower in ASSEMBLY_NASM_WORDS ||
                            (isAssemblyRegister(word) && !hasInvalidTileSuffix(word, text, j) &&
                                !isAlCsConditionCode(word, text, i)) ||
                            isAssemblyCondMnemonic(lower)
                        ) {
                            out.add(PythonSpan(i, end, PythonSpanKind.Keyword))
                        }
                        i = end
                    }
                }
            }
            else -> {
                if (c == '\n') {
                    atLabelPos = true
                } else if (c != ' ' && c != '\t' && c != '\r' &&
                    !(c == ':' && atLabelPos)
                ) {
                    atLabelPos = false
                }
                i++
            }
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
 * otherwise. Plain JSON has no comments, but .jsonc maps
 * here too (v0.1.230), so '//' line comments and block
 * comments dye gray whole and nothing inside them dyes
 * (v0.1.244); a '//' inside a string stays in the string.
 * Strings reuse the C/C++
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
            isIdentStartAt(text, i) || c == '_' -> {
                var j = i
                while (j < n && (isIdentPartAt(text, j) || text[j] == '_')) j++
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
private fun isXmlNameStart(text: String, at: Int): Boolean =
    isIdentStartAt(text, at) || text[at] == '_' || text[at] == ':'

/** Later characters of an XML name: name-start plus digits, '-' and '.'. */
private fun isXmlNameChar(text: String, at: Int): Boolean =
    isIdentPartAt(text, at) || text[at] == '_' || text[at] == ':' ||
        text[at] == '-' || text[at] == '.'

/**
 * Scan one XML comment starting at the '<' at [ltAt]: from <!-- to
 * the first -->, or to the end of the file when it never closes.
 * With [html] set, the HTML-only closings count too (v0.1.232):
 * the abrupt forms right after the opener and the bang form
 * of the closer, all of which end the comment in a browser
 * but are not legal XML. Returns the offset just past the
 * comment.
 */
private fun scanXmlComment(
    text: String,
    ltAt: Int,
    out: MutableList<PythonSpan>,
    html: Boolean = false
): Int {
    val n = text.length
    if (html && ltAt + 4 < n && text[ltAt + 4] == '>') {
        out.add(PythonSpan(ltAt, ltAt + 5, PythonSpanKind.Comment))
        return ltAt + 5
    }
    if (html && ltAt + 5 < n && text[ltAt + 4] == '-' &&
        text[ltAt + 5] == '>'
    ) {
        out.add(PythonSpan(ltAt, ltAt + 6, PythonSpanKind.Comment))
        return ltAt + 6
    }
    var j = ltAt + 4
    while (j < n) {
        if (text[j] == '-' && j + 2 < n &&
            text[j + 1] == '-' && text[j + 2] == '>'
        ) {
            j += 3
            out.add(PythonSpan(ltAt, j, PythonSpanKind.Comment))
            return j
        }
        if (html && text[j] == '-' && j + 3 < n &&
            text[j + 1] == '-' && text[j + 2] == '!' &&
            text[j + 3] == '>'
        ) {
            j += 4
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
 * when it never closes. One Keyword span. A DOCTYPE internal
 * subset in brackets may hold whole declarations and quoted
 * '>' characters; those do not end it (v0.1.244). Any other
 * declaration still ends at the first '>'. Returns the offset
 * just past the declaration.
 */
private fun scanXmlMarkup(
    text: String,
    ltAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    val isDoctype = text.regionMatches(
        ltAt, "<!DOCTYPE", 0, 9, ignoreCase = true
    )
    var subsetDepth = 0
    var quote = '\u0000'
    var j = ltAt + 2
    while (j < n) {
        val c = text[j]
        if (isDoctype && quote != '\u0000') {
            if (c == quote) quote = '\u0000'
        } else if (isDoctype && (c == '"' || c == '\'')) {
            quote = c
        } else if (isDoctype && c == '[') {
            subsetDepth++
        } else if (isDoctype && c == ']' && subsetDepth > 0) {
            subsetDepth--
        } else if (c == '>' && subsetDepth == 0) {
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
                i + 2 < n && isXmlNameStart(text, i + 2) -> {
                var j = i + 2
                while (j < n && isXmlNameChar(text, j)) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                i = j
            }
            c == '<' && i + 1 < n && isXmlNameStart(text, i + 1) -> {
                var j = i + 1
                while (j < n && isXmlNameChar(text, j)) j++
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
            inTag && isXmlNameStart(text, i) -> {
                var j = i
                while (j < n && isXmlNameChar(text, j)) j++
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
 * until the matching closing tag; title and textarea are
 * RCDATA, so their contents are skipped the same way and a
 * tag-looking word inside never dyes (v0.1.244). A '<' that
 * does not start a
 * tag, a comment or a markup declaration is ordinary text.
 * CDATA and processing instructions are not split out the way
 * XML does — HTML has no CDATA in body text and no real
 * processing instructions, so <!... and <?... both run to the
 * first '>' as one Keyword span; the abrupt comment
 * closings a browser accepts end a comment here too, unlike
 * XML (v0.1.232). Numbers stay the default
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
                i = scanXmlComment(text, i, out, html = true)
            }
            c == '<' && i + 1 < n && text[i + 1] == '!' -> {
                i = scanXmlMarkup(text, i, out)
            }
            c == '<' && i + 1 < n && text[i + 1] == '?' -> {
                i = scanXmlMarkup(text, i, out)
            }
            c == '<' && i + 1 < n && text[i + 1] == '/' &&
                i + 2 < n && isXmlNameStart(text, i + 2) -> {
                var j = i + 2
                while (j < n && isXmlNameChar(text, j)) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                i = j
            }
            c == '<' && i + 1 < n && isXmlNameStart(text, i + 1) -> {
                var j = i + 1
                while (j < n && isXmlNameChar(text, j)) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                tagName = text.substring(i + 1, j)
                inTag = true
                i = j
            }
            inTag && c == '>' -> {
                inTag = false
                i++
                val rawName = tagName.lowercase()
                if (rawName == "script" || rawName == "style" ||
                    rawName == "title" || rawName == "textarea"
                ) {
                    i = scanHtmlRawText(text, i, rawName)
                }
                tagName = ""
            }
            inTag && c == '/' && i + 1 < n && text[i + 1] == '>' -> {
                inTag = false
                i += 2
                val rawName = tagName.lowercase()
                if (rawName == "script" || rawName == "style" ||
                    rawName == "title" || rawName == "textarea"
                ) {
                    i = scanHtmlRawText(text, i, rawName)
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
            inTag && isXmlNameStart(text, i) -> {
                var j = i
                while (j < n && isXmlNameChar(text, j)) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                i = j
            }
            else -> i++
        }
    }
    return out
}

/** First character of a CSS name: a letter, '_' or '-'. */
private fun isCssNameStart(text: String, at: Int): Boolean =
    isIdentStartAt(text, at) || text[at] == '_' || text[at] == '-'

/** Later characters of a CSS name: name-start plus digits. */
private fun isCssNameChar(text: String, at: Int): Boolean =
    isIdentPartAt(text, at) || text[at] == '_' || text[at] == '-'

/**
 * The offset just past the CSS escape starting at the
 * backslash at [at], or [at] when there is no escape there
 * (v0.1.246): a backslash plus one to six hex digits plus
 * one optional blank terminator, or a backslash plus any
 * one character except a newline. The class written with
 * an escaped colon and the class written with a hex escape
 * are single names, escapes and all.
 */
private fun cssEscapeEnd(text: String, at: Int): Int {
    val n = text.length
    if (at + 1 >= n) return at
    val c = text[at + 1]
    if (c == '\n' || c == '\r') return at
    if (c in '0'..'9' || c in 'a'..'f' || c in 'A'..'F') {
        var j = at + 1
        var digits = 0
        while (j < n && digits < 6 &&
            (text[j] in '0'..'9' || text[j] in 'a'..'f' ||
                text[j] in 'A'..'F')
        ) {
            j++
            digits++
        }
        if (j < n && (text[j] == ' ' || text[j] == '\t' ||
                text[j] == '\n' || text[j] == '\r' ||
                text[j] == '\u000C')
        ) {
            j++
            if (text[j - 1] == '\r' && j < n && text[j] == '\n') j++
        }
        return j
    }
    return at + 2
}

/**
 * Whether a CSS name can start at [at]: a name-start
 * character or an escape (v0.1.246), so a class or type
 * selector written wholly as an escape still counts.
 */
private fun isCssNameStartAt(text: String, at: Int): Boolean =
    at < text.length &&
        (isCssNameStart(text, at) ||
            (text[at] == '\\' && cssEscapeEnd(text, at) > at))

/**
 * The offset just past the CSS name starting at [start]:
 * name characters and escapes run together as one name
 * (v0.1.246), so an escaped colon inside a class name is
 * part of the name, never a pseudo-class colon.
 */
private fun cssNameEnd(text: String, start: Int): Int {
    val n = text.length
    var j = start
    while (j < n) {
        if (text[j] == '\\') {
            val end = cssEscapeEnd(text, j)
            if (end == j) break
            j = end
            continue
        }
        if (!isCssNameChar(text, j)) break
        j++
    }
    return j
}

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
    if (j > n) j = n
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
    while (k < n && text[k] != ')' && text[k] != '\n') {
        // An escaped close paren is part of the address
        // (v0.1.246), not the end of the url.
        if (text[k] == '\\' && k + 1 < n && text[k + 1] != '\n') {
            k += 2
            continue
        }
        k++
    }
    if (k > n) k = n
    var end = k
    while (end > j && (text[end - 1] == ' ' || text[end - 1] == '\t') &&
        (end - 2 < j || text[end - 2] != '\\')
    ) end--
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
    if (k >= n || !isCssNameStartAt(text, k)) return true
    k = cssNameEnd(text, k)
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
 * Numbers, named colors like #fff and red, and value function
 * names like calc stay the default color, except the CSS-wide
 * keywords none and initial and inherit and unset and revert
 * and revert-layer, which dye in values (v0.1.281), and the
 * colour functions rgb and rgba and hsl and hsla and hwb and
 * lab and lch and oklab and oklch and color-mix and
 * light-dark, which dye in values too (v0.1.299) — the colors are
 * provisional, copied from the Python set, until a screenshot
 * of MT opening a .css file says otherwise. A word glued to a
 * number is the tail of a dimension or an An+B step, never a
 * selector (v0.1.234): the n of nth-child(2n+1) and the px of
 * a top-level SCSS variable value stay plain, while h1 and
 * .box1 still dye whole. The .scss / .less forms map here
 * too (v0.1.230), so a '//' line comment dyes gray whole
 * (v0.1.244); the custom property name inside var and after
 * an @property rule dyes like its definition does. A name
 * may be written with escapes (v0.1.246): an escaped colon
 * inside a class name is part of the name, a hex escape
 * names the character it encodes, and an escaped close
 * paren inside an unquoted url is part of the address.
 */
fun highlightCss(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    var i = 0
    val n = text.length
    val blockStack = ArrayList<Boolean>()
    var inAtPrelude = false
    var inValue = false
    var atPropertyName = false
    while (i < n) {
        val c = text[i]
        val inDecl = blockStack.lastOrNull() ?: false
        when {
            c == '/' && i + 1 < n && text[i + 1] == '*' -> {
                i = scanJavaBlockComment(text, i, out)
            }
            c == '/' && i + 1 < n && text[i + 1] == '/' -> {
                var j = i
                while (j < n && text[j] != '\n') j++
                out.add(PythonSpan(i, j, PythonSpanKind.Comment))
                i = j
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
                atPropertyName = false
                i++
            }
            c == '}' -> {
                if (blockStack.isNotEmpty()) {
                    blockStack.removeAt(blockStack.lastIndex)
                }
                inAtPrelude = false
                inValue = false
                atPropertyName = false
                i++
            }
            c == ';' -> {
                inAtPrelude = false
                inValue = false
                atPropertyName = false
                i++
            }
            inValue -> {
                when {
                    c == '!' && i + 9 < n &&
                        text.regionMatches(i + 1, "important", 0, 9, ignoreCase = true) &&
                        (i + 10 >= n || !isCssNameChar(text, i + 10)) -> {
                        out.add(PythonSpan(i, i + 10, PythonSpanKind.Keyword))
                        i += 10
                    }
                    isIdentStartAt(text, i) || c == '_' || c == '-' ||
                        (c == '\\' && cssEscapeEnd(text, i) > i) -> {
                        val j = cssNameEnd(text, i)
                        // CSS-wide keywords dye in values
                        // (v0.1.281); ordinary values stay
                        // plain.
                        if (text.substring(i, j).lowercase() in
                            CSS_COL_WORDS
                        ) {
                            out.add(
                                PythonSpan(
                                    i, j,
                                    PythonSpanKind.Keyword
                                )
                            )
                            i = j
                            continue
                        }
                        // var reference: the custom property
                        // name dyes like its definition.
                        if (j - i == 3 && j < n && text[j] == '(' &&
                            text.regionMatches(
                                i, "var", 0, 3, ignoreCase = true
                            )
                        ) {
                            var k = j + 1
                            while (k < n && text[k].isWhitespace()) k++
                            if (k + 1 < n && text[k] == '-' &&
                                text[k + 1] == '-'
                            ) {
                                val nameEnd = cssNameEnd(text, k)
                                out.add(
                                    PythonSpan(
                                        k, nameEnd,
                                        PythonSpanKind.Keyword
                                    )
                                )
                                i = nameEnd
                                continue
                            }
                        }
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
            c == '@' && i + 1 < n && isCssNameStartAt(text, i + 1) -> {
                val j = cssNameEnd(text, i + 1)
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                inAtPrelude = true
                atPropertyName = text.regionMatches(
                    i + 1, "property", 0, 8, ignoreCase = true
                ) && j - i == 9
                i = j
            }
            c == '.' && i + 1 < n && isCssNameStartAt(text, i + 1) && !inAtPrelude -> {
                val j = cssNameEnd(text, i + 1)
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                i = j
            }
            c == '#' && i + 1 < n && isCssNameStartAt(text, i + 1) && !inAtPrelude -> {
                val j = cssNameEnd(text, i + 1)
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                i = j
            }
            c == ':' && !inAtPrelude -> {
                var j = i
                if (j + 1 < n && text[j + 1] == ':') j++
                j++
                if (j < n && isCssNameStartAt(text, j)) {
                    j = cssNameEnd(text, j)
                    out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                    i = j
                } else {
                    i++
                }
            }
            isIdentStartAt(text, i) || c == '_' || c == '-' ||
                (c == '\\' && cssEscapeEnd(text, i) > i) -> {
                val j = cssNameEnd(text, i)
                // A word glued to a digit is a number tail:
                // the n of 2n+1, the px of a SCSS variable
                // value 10px. Never a selector (v0.1.234).
                if (i > 0 && text[i - 1].isDigit()) {
                    i = j
                    continue
                }
                val scanned = tryScanCssUrl(text, i, j, out)
                if (scanned < 0) {
                    i = -scanned
                    inValue = false
                    inAtPrelude = false
                } else if (scanned != j) {
                    i = scanned
                } else if (inAtPrelude) {
                    // The name an @property rule registers
                    // dyes like a definition.
                    if (atPropertyName && j - i > 2 &&
                        text[i] == '-' && text[i + 1] == '-'
                    ) {
                        out.add(
                            PythonSpan(i, j, PythonSpanKind.Keyword)
                        )
                    }
                    atPropertyName = false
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

/**
 * YAML's only literal keywords: the three scalars in the
 * nine spellings the YAML 1.2 core schema allows — true /
 * True / TRUE, false / False / FALSE, null / Null / NULL
 * (v0.1.241 case audit). A mixed spelling like tRuE is a
 * plain string in YAML, not a boolean, so the match is
 * exact; the yes / on forms of YAML 1.1 stay plain too.
 */
private fun isYamlLiteral(word: String): Boolean =
    word == "true" || word == "True" || word == "TRUE" ||
        word == "false" || word == "False" || word == "FALSE" ||
        word == "null" || word == "Null" || word == "NULL"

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
    var suppressLiteral = false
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
                    val word = text.substring(i, j)
                    if (j < lineEnd && text[j] == ':' &&
                        (j + 1 >= lineEnd || text[j + 1] == ' ' ||
                            text[j + 1] == '\t' || text[j + 1] == ',' ||
                            text[j + 1] == '}' || text[j + 1] == ']')
                    ) {
                        out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                        suppressLiteral = false
                    } else if (word.startsWith("!")) {
                        // A tag: the scalar after it is not a
                        // plain literal unless the tag says
                        // bool or null (v0.1.244).
                        suppressLiteral = word != "!!bool" &&
                            word != "!!null"
                    } else if (word.startsWith("&")) {
                        // An anchor keeps the literal.
                    } else {
                        if (!suppressLiteral && isYamlLiteral(word)) {
                            out.add(
                                PythonSpan(i, j, PythonSpanKind.Keyword)
                            )
                        }
                        suppressLiteral = false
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
    out: MutableList<PythonSpan>,
    suppressLiteral: Boolean = false
): Pair<Int, Int> {
    var i = from
    var suppress = suppressLiteral
    // Anchor / alias / tag tokens are eaten in a loop, not
    // by recursion (v0.1.265 fuzz audit): one recursive
    // call per token overflowed the stack on a line with
    // thousands of anchors. The suppress flag accumulates
    // token by token exactly as the recursion passed it.
    while (true) {
        while (i < lineEnd && (text[i] == ' ' || text[i] == '\t')) i++
        if (i >= lineEnd) return Pair(depth, -1)
        if (text[i] == '#') {
            out.add(PythonSpan(i, lineEnd, PythonSpanKind.Comment))
            return Pair(depth, -1)
        }
        // Anchor / alias / tag: skip the token, then the
        // real value follows. A tag other than !!bool /
        // !!null makes the scalar a non-literal: !!str
        // true is a string, not a boolean (v0.1.244). An
        // anchor keeps the literal.
        if (text[i] == '&' || text[i] == '*' || text[i] == '!') {
            var k = i + 1
            while (k < lineEnd && !text[k].isWhitespace() &&
                text[k] != '#'
            ) k++
            val token = text.substring(i, k)
            if (text[i] == '!' && token != "!!bool" &&
                token != "!!null"
            ) {
                suppress = true
            }
            i = k
            continue
        }
        break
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
    // Plain scalar value: one word. It is a literal only when
    // nothing but blanks or a comment follows it — 'true false'
    // is one plain scalar, not a literal.
    var j = i
    while (j < lineEnd && !text[j].isWhitespace() && text[j] != '#') j++
    var k = j
    while (k < lineEnd && (text[k] == ' ' || text[k] == '\t')) k++
    if (!suppress && (k >= lineEnd || text[k] == '#') &&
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
private fun isShellWordChar(text: String, at: Int): Boolean =
    isIdentPartAt(text, at) || text[at] == '_' || text[at] == '-' ||
        text[at] == '.' || text[at] == '/' || text[at] == '=' ||
        text[at] == '+' || text[at] == ',' || text[at] == ':' ||
        text[at] == '%' || text[at] == '@' || text[at] == '~' ||
        text[at] == '^' || text[at] == '#' || text[at] == '{' ||
        text[at] == '}' || text[at] == '[' || text[at] == ']' ||
        text[at] == '*' || text[at] == '?' || text[at] == '!'

/**
 * Whether [word] is a shell assignment at the start of a command:
 * a name, optionally with an array subscript, then '=' or '+='.
 * "FOO=bar", "FOO+=bar" and "arr[0]=x" count; "a==b" counts too
 * (it assigns "=b" to "a"); "==", "=x" and "1=x" do not.
 */
private fun isShellAssignment(word: String): Boolean {
    if (word.isEmpty()) return false
    val first = word[0]
    if (!isIdentStartAt(word, 0) && first != '_') return false
    var i = 1
    while (i < word.length && (isIdentPartAt(word, i) || word[i] == '_')) i++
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
 * backslash escapes and expansions; single quotes take neither.
 * The whole thing is one string span.
 */
private fun scanShellQuoted(
    text: String,
    quoteAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val end = skipShellQuoted(text, quoteAt, 0)
    out.add(PythonSpan(quoteAt, end, PythonSpanKind.String))
    return end
}

/**
 * Skip one backquoted command starting at the backquote at
 * [backquoteAt] without adding a span: a backslash escapes
 * the next character, and an unclosed one runs to the end
 * of the file. Returns the offset just past it.
 */
private fun skipShellBackquote(text: String, backquoteAt: Int): Int {
    val n = text.length
    var j = backquoteAt + 1
    while (j < n) {
        if (text[j] == '\\') {
            j += 2
            continue
        }
        if (text[j] == '`') return j + 1
        j++
    }
    return n
}

/**
 * Skip one double-quoted run starting at the quote at
 * [quoteAt] without adding a span (v0.1.258): a backslash
 * escapes the next character, a command or parameter
 * expansion is skipped whole by [skipShellBalanced] and a
 * backquoted command by [skipShellBackquote], so a quote
 * inside an expansion never ends the outer string early.
 * [nest] is the expansion depth: past 64 levels expansions
 * stop recursing and only the quote ends the run, the same
 * cap as the other hole scanners (v0.1.240). Returns the
 * offset just past the closing quote, or the end of the
 * file when it never closes.
 */
private fun skipShellDoubleQuoted(
    text: String,
    quoteAt: Int,
    nest: Int
): Int {
    val n = text.length
    var j = quoteAt + 1
    while (j < n) {
        val c = text[j]
        if (c == '\\') {
            j += 2
            continue
        }
        if (c == '"') return j + 1
        if (nest <= 64 && c == '$' && j + 1 < n &&
            (text[j + 1] == '(' || text[j + 1] == '{')
        ) {
            val close = if (text[j + 1] == '(') ')' else '}'
            j = skipShellBalanced(text, j + 1, text[j + 1], close, nest + 1)
            continue
        }
        if (c == '`') {
            j = skipShellBackquote(text, j)
            continue
        }
        j++
    }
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
    val end = skipShellBackquote(text, backquoteAt)
    out.add(PythonSpan(backquoteAt, end, PythonSpanKind.String))
    return end
}

/**
 * Skip one quoted run starting at the quote at [quoteAt]: used
 * inside balanced scans, where a quote character must not count
 * as a bracket. Returns the offset just past the closing quote,
 * or the end of the file when it never closes.
 */
private fun skipShellQuoted(
    text: String,
    quoteAt: Int,
    nest: Int
): Int {
    val n = text.length
    val quote = text[quoteAt]
    if (quote == '"') return skipShellDoubleQuoted(text, quoteAt, nest)
    if (quote == '`') return skipShellBackquote(text, quoteAt)
    var j = quoteAt + 1
    while (j < n) {
        if (text[j] == quote) return j + 1
        j++
    }
    return n
}

/**
 * Skip one balanced bracketed run starting at the opening
 * bracket at [openAt] without adding a span: brackets nest,
 * quotes inside are skipped whole by [skipShellQuoted] so a
 * bracket inside a string does not count, and a backslash
 * outside quotes escapes the next character. Returns the
 * offset just past the closing bracket, or the end of the
 * file when it never closes.
 */
private fun skipShellBalanced(
    text: String,
    openAt: Int,
    open: Char,
    close: Char,
    nest: Int
): Int {
    val n = text.length
    var depth = 0
    var j = openAt
    while (j < n) {
        val c = text[j]
        when {
            c == '"' || c == '\'' || c == '`' ->
                j = skipShellQuoted(text, j, nest)
            c == '\\' -> j += 2
            c == open -> {
                depth++
                j++
            }
            c == close -> {
                depth--
                j++
                if (depth == 0) return j
            }
            else -> j++
        }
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
    val end = skipShellBalanced(text, openAt, open, close, 0)
    out.add(PythonSpan(spanStart, end, PythonSpanKind.String))
    return end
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
        c == '"' -> {
            // Locale translation quoting dyes whole with
            // its dollar, the ANSI-C form precedent
            // (v0.1.282 affix audit).
            val end = skipShellDoubleQuoted(text, dollarAt + 1, 0)
            out.add(PythonSpan(dollarAt, end, PythonSpanKind.String))
            return end
        }
        c == '\'' -> {
            // ANSI-C quoting (v0.1.231): unlike a plain
            // single-quoted string, backslash escapes here,
            // so an escaped quote does not end it.
            var j = dollarAt + 2
            while (j < n) {
                if (text[j] == '\\') {
                    j += 2
                    continue
                }
                if (text[j] == '\'') {
                    j++
                    break
                }
                j++
            }
            if (j > n) j = n
            out.add(PythonSpan(dollarAt, j, PythonSpanKind.String))
            return j
        }
        isIdentStartAt(text, dollarAt + 1) || c == '_' -> {
            var j = dollarAt + 1
            while (j < n && (isIdentPartAt(text, j) || text[j] == '_')) j++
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
 * ';', '&', '|', '&&', '||', '(', ')', 'then', 'do', 'else'
 * or 'elif'. A word holding '=' with a name in front of it is an
 * assignment, not a command, and stays plain — and the word after
 * it is still the command. An assignment glued to a bracket is
 * an array assignment (v0.1.234): the elements stay plain until
 * the matching close bracket, across lines too, and the word
 * after it is the command again. "in" is a keyword only while a
 * 'for' header or a 'case' header is open, so "grep in file"
 * stays plain. 'for' / 'select' headers keep their list words
 * plain until 'do', ';' or a newline; 'case' headers keep the
 * subject plain until 'in', then the pattern words stay plain
 * until the pattern close bracket. An escaped metacharacter
 * outside quotes is a literal word character (v0.1.246),
 * and a heredoc delimiter may quote or escape any of its
 * characters. — the terminators ';;', ';&'
 * and ';;&' go back to pattern position, and a '|' inside a
 * pattern is alternation, not a pipe (v0.1.234). A word followed by '(' on the same line is a function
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
    var inCasePattern = false
    var arrayDepth = 0
    var arrayPending = false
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
                if (!inCaseHeader && !inTest && arrayDepth == 0 &&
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
            c == '\\' && i + 1 < n &&
                !isIdentStartAt(text, i + 1) && text[i + 1] != '_' -> {
                // An escaped metacharacter outside quotes is a
                // literal word character (v0.1.246): the quote
                // of an escaped quote opens no string, the
                // dollar of an escaped dollar starts no
                // expansion, an escaped backquote runs no
                // command. The pair is one word, so what
                // follows it is an argument. An escaped letter
                // falls through instead, so the word itself
                // still dyes in command position.
                expectCommand = false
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
                if (arrayPending) {
                    // Assignment glued to the bracket: an array
                    // assignment, elements are arguments.
                    arrayPending = false
                    arrayDepth = 1
                    expectCommand = false
                    i++
                } else if (arrayDepth > 0) {
                    arrayDepth++
                    expectCommand = false
                    i++
                } else if (inCaseBody) {
                    // '(' before a case pattern: not a command start.
                    i++
                } else {
                    expectCommand = true
                    i++
                }
            }
            c == ')' -> {
                if (arrayDepth > 0) {
                    arrayDepth--
                    expectCommand = arrayDepth == 0
                } else if (inCasePattern) {
                    // The pattern close bracket: commands follow.
                    inCasePattern = false
                    expectCommand = true
                } else {
                    expectCommand = true
                }
                i++
            }
            c == ';' -> {
                if (arrayDepth > 0) {
                    i++
                } else if (inCaseBody && i + 1 < n &&
                    (text[i + 1] == ';' || text[i + 1] == '&')
                ) {
                    // Case terminator ';;' / ';&' / ';;&': back
                    // to pattern position, not command position.
                    var j = i + 2
                    if (j < n && text[j] == '&' &&
                        text[i + 1] == ';'
                    ) {
                        j++
                    }
                    inCasePattern = true
                    expectCommand = false
                    inForHeader = false
                    i = j
                } else {
                    expectCommand = true
                    inForHeader = false
                    i++
                }
            }
            c == '|' -> {
                if (arrayDepth > 0 || inCasePattern) {
                    // Alternation inside a case pattern or an
                    // extglob element, not a pipe.
                    expectCommand = false
                    i++
                } else {
                    expectCommand = true
                    i++
                }
            }
            c == '&' -> {
                if (arrayDepth > 0) {
                    i++
                } else {
                    expectCommand = true
                    i++
                }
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
                    // The delimiter word may quote or escape
                    // any of its characters (v0.1.246): the
                    // backslash form and the quoted form name
                    // the same literal delimiter, so the body
                    // still ends at the plain word.
                    val delimBuf = StringBuilder()
                    while (j < n) {
                        val d = text[j]
                        if (d == '\\' && j + 1 < n &&
                            text[j + 1] != '\n'
                        ) {
                            delimBuf.append(text[j + 1])
                            j += 2
                        } else if (d == '"' || d == '\'') {
                            var k = j + 1
                            while (k < n && text[k] != d) k++
                            delimBuf.append(text.substring(j + 1, k))
                            j = if (k < n) k + 1 else k
                        } else if (isIdentPartAt(text, j) ||
                            d == '_' || d == '-' || d == '.'
                        ) {
                            delimBuf.append(d)
                            j++
                        } else {
                            break
                        }
                    }
                    val delim = delimBuf.toString()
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
            isShellWordChar(text, i) &&
                (isIdentWordStartAt(text, i) ||
                    c.code < 0x300) -> {
                var j = i
                while (j < n) {
                    if (text[j] == '\\' && j + 1 < n) {
                        j += 2
                        continue
                    }
                    if (!isShellWordChar(text, j)) break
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
                        inCasePattern = true
                        expectCommand = false
                    }
                    word in SHELL_KEYWORDS && arrayDepth == 0 &&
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
                                inCasePattern = false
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
                        // word after it still is. Glued to a
                        // bracket it opens an array assignment:
                        // the elements are arguments (v0.1.234).
                        if (word.endsWith('=') && j < n &&
                            text[j] == '('
                        ) {
                            arrayPending = true
                        }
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
private fun isTomlBareKeyChar(text: String, at: Int): Boolean =
    isIdentPartAt(text, at) || text[at] == '_' || text[at] == '-'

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
        } else if (isTomlBareKeyChar(text, i) &&
            (isIdentWordStartAt(text, i) || c == '-')) {
            val start = i
            while (i < n && isTomlBareKeyChar(text, i)) i++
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
                var double = false
                if (j < n && text[j] == '[') {
                    double = true
                    j++
                }
                // A quoted segment may hold ']' itself:
                // ["a]b"] is one header (v0.1.244).
                var quote = '\u0000'
                while (j < n && text[j] != '\n') {
                    val ch = text[j]
                    if (quote == '"') {
                        if (ch == '\\') {
                            j++
                        } else if (ch == '"') {
                            quote = '\u0000'
                        }
                    } else if (quote == '\'') {
                        if (ch == '\'') quote = '\u0000'
                    } else if (ch == '"' || ch == '\'') {
                        quote = ch
                    } else if (ch == ']') {
                        break
                    }
                    j++
                }
                if (j < n && text[j] == ']') {
                    j++
                    if (double && j < n && text[j] == ']') j++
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
            isIdentWordStartAt(text, i) || c == '-' || c == '+' -> {
                var j = i
                while (j < n && (isIdentPartAt(text, j) ||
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
            while (j < end && text[j] != '"') {
                // Inside a double-quoted value a backslash
                // escapes the next character (v0.1.246), so
                // an escaped quote does not end the value.
                if (text[j] == '\\' && j + 1 < end) j++
                j++
            }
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
 * header. An escaped separator in a key (the .properties
 * key\=name form) is part of the key, and a value line
 * ending in a backslash continues onto the next line
 * whatever its indent (v0.1.244). Inside a double-quoted
 * value a backslash escapes the next character (v0.1.246),
 * so an escaped quote does not end the value. true / false
 * dye Keyword only when the whole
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
    var backslashContinuation = false
    while (lineStart < n) {
        val lineEnd = text.indexOf('\n', lineStart).let { if (it < 0) n else it }
        var contentEnd = lineEnd
        if (contentEnd > lineStart && text[contentEnd - 1] == '\r') contentEnd--
        var first = lineStart
        while (first < contentEnd && (text[first] == ' ' || text[first] == '\t')) first++
        val indent = first - lineStart
        // A trailing odd run of backslashes continues the
        // value onto the next line (.properties form).
        var trailingSlashes = 0
        var slashAt = contentEnd - 1
        while (slashAt >= lineStart && text[slashAt] == '\\') {
            trailingSlashes++
            slashAt--
        }
        val continues = trailingSlashes % 2 == 1
        if (first < contentEnd) {
            val c = text[first]
            if (backslashContinuation) {
                scanIniValueStrings(text, first, contentEnd, out)
                backslashContinuation = continues
            } else if (c == ';' || c == '#' || c == '!') {
                out.add(PythonSpan(first, contentEnd, PythonSpanKind.Comment))
                backslashContinuation = false
            } else if (hasOption && indent > optionIndent) {
                scanIniValueStrings(text, first, contentEnd, out)
                backslashContinuation = continues
            } else {
                optionIndent = indent
                var handled = false
                if (c == '[') {
                    val close = text.lastIndexOf(']', contentEnd - 1)
                    if (close >= first) {
                        out.add(PythonSpan(first, close + 1, PythonSpanKind.Keyword))
                        hasOption = false
                        backslashContinuation = false
                        handled = true
                    }
                }
                if (!handled) {
                    var d = first
                    while (d < contentEnd) {
                        if (text[d] == '=' || text[d] == ':') {
                            // An odd run of backslashes before
                            // it escapes the separator: it is
                            // part of the key, not the split.
                            var slashes = 0
                            var back = d - 1
                            while (back >= first &&
                                text[back] == '\\'
                            ) {
                                slashes++
                                back--
                            }
                            if (slashes % 2 == 0) break
                        }
                        d++
                    }
                    backslashContinuation = continues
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
        } else {
            backslashContinuation = false
        }
        if (lineEnd >= n) break
        lineStart = lineEnd + 1
    }
    return out
}

/** Whether [c] is one of CommonMark's ASCII punctuation characters. */
private fun isMarkdownPunct(c: Char): Boolean {
    return c == '!' || c == '"' || c == '#' || c == '$' || c == '%' ||
        c == '&' || c == '\'' || c == '(' || c == ')' || c == '*' ||
        c == '+' || c == ',' || c == '-' || c == '.' || c == '/' ||
        c == ':' || c == ';' || c == '<' || c == '=' || c == '>' ||
        c == '?' || c == '@' || c == '[' || c == '\\' || c == ']' ||
        c == '^' || c == '_' || c == '`' || c == '{' || c == '|' ||
        c == '}' || c == '~'
}

/** Whether the character at [at] can sit inside a word: a letter, a digit or '_'. */
private fun isMarkdownWordChar(text: String, at: Int): Boolean {
    return isIdentPartAt(text, at) || text[at] == '_'
}

/** How many [ch] in a row start at [from] (never past [to]). */
private fun countCharRun(text: String, from: Int, to: Int, ch: Char): Int {
    var n = 0
    while (from + n < to && text[from + n] == ch) n++
    return n
}

/** Whether [from]..[to] holds only spaces and tabs. */
private fun onlySpaces(text: String, from: Int, to: Int): Boolean {
    var j = from
    while (j < to) {
        if (text[j] != ' ' && text[j] != '\t') return false
        j++
    }
    return true
}

/**
 * Whether the line [first]..[contentEnd] is a thematic break
 * (three or more of the same '-', '*' or '_' with spaces
 * between) or a setext underline of '=' (one or more).
 * A '---' under a paragraph is a setext level-2 underline
 * in CommonMark, not a break — it dyes the same Keyword
 * either way, it is part of a heading.
 */
private fun isMarkdownBreakLine(text: String, first: Int, contentEnd: Int): Boolean {
    var last = contentEnd
    while (last > first && (text[last - 1] == ' ' || text[last - 1] == '\t')) last--
    if (last <= first) return false
    var ch = '\u0000'
    var count = 0
    var innerSpace = false
    var j = first
    while (j < last) {
        val c = text[j]
        if (c == ' ' || c == '\t') {
            innerSpace = true
            j++
            continue
        }
        if (ch == '\u0000') ch = c
        if (c != ch) return false
        count++
        j++
    }
    if (count == 0) return false
    // A setext underline is '=' with no spaces inside;
    // '= = =' is plain text. A thematic break may space
    // its marks out ('- - -', '* * *').
    if (ch == '=') return !innerSpace
    return (ch == '-' || ch == '*' || ch == '_') && count >= 3
}

/**
 * Whether the line [first]..[contentEnd] is a link reference
 * definition: '[' label ']:' then a destination. On success
 * the '[label]:' part is a String span and the rest of the
 * line (destination plus optional title) is a Comment span.
 */
private fun tryMarkdownDefinition(
    text: String,
    first: Int,
    contentEnd: Int,
    out: MutableList<PythonSpan>
): Boolean {
    if (text[first] != '[') return false
    var j = first + 1
    while (j < contentEnd) {
        if (text[j] == '\\' && j + 1 < contentEnd && isMarkdownPunct(text[j + 1])) {
            j += 2
            continue
        }
        if (text[j] == ']') break
        j++
    }
    if (j >= contentEnd || j == first + 1) return false
    if (text.substring(first + 1, j).isBlank()) return false
    if (j + 1 >= contentEnd || text[j + 1] != ':') return false
    var k = j + 2
    while (k < contentEnd && (text[k] == ' ' || text[k] == '\t')) k++
    if (k >= contentEnd) return false
    out.add(PythonSpan(first, j + 2, PythonSpanKind.String))
    out.add(PythonSpan(k, contentEnd, PythonSpanKind.Comment))
    return true
}

/**
 * The end of the list marker at [first] (a '-', '*' or '+'
 * followed by a space, or 1-9 digits followed by '.' or ')'
 * and a space), or -1 when this line is no list item.
 * A marker without a space after it ('*item') is not a
 * list; a line indented four or more spaces never reaches
 * here — it is an indented code block, not a list.
 */
private fun markdownListMarkerEnd(text: String, first: Int, contentEnd: Int): Int {
    val c = text[first]
    if (c == '-' || c == '*' || c == '+') {
        if (first + 1 >= contentEnd ||
            text[first + 1] == ' ' || text[first + 1] == '\t'
        ) return first + 1
        return -1
    }
    if (c in '0'..'9') {
        var j = first
        while (j < contentEnd && text[j] in '0'..'9' && j - first < 9) j++
        if (j > first && j < contentEnd && (text[j] == '.' || text[j] == ')') &&
            (j + 1 >= contentEnd ||
                text[j + 1] == ' ' || text[j + 1] == '\t')
        ) return j + 1
        return -1
    }
    return -1
}

/**
 * The end (just past the closing run) of the code span
 * opening at [openAt], or -1 when no closing run of the
 * same length sits on this line. A backtick string closes
 * only on a run of exactly the same length, so double
 * backticks can hold a single one inside.
 */
private fun scanMarkdownCodeSpan(text: String, openAt: Int, to: Int): Int {
    // Only the start of a backtick run opens a span: the
    // second backtick of a '```' fence-looking run is not
    // an opener of its own (it would dye a phantom span).
    if (openAt > 0 && text[openAt - 1] == '`') return -1
    var run = 0
    while (openAt + run < to && text[openAt + run] == '`') run++
    var j = openAt + run
    while (j < to) {
        if (text[j] == '`') {
            var m = 0
            while (j + m < to && text[j + m] == '`') m++
            if (m == run && j > openAt + run) return j + m
            j += m
        } else {
            j++
        }
    }
    return -1
}

/** Whether [inner] is a scheme autolink body: 'scheme:' plus more. */
private fun isMarkdownSchemeLink(inner: String): Boolean {
    if (inner.isEmpty() || !inner[0].isLetter()) return false
    var k = 1
    while (k < inner.length &&
        (inner[k].isLetterOrDigit() || inner[k] == '+' ||
            inner[k] == '-' || inner[k] == '.')
    ) k++
    return k < inner.length && inner[k] == ':' && k + 1 < inner.length
}

/** Whether [inner] is an email autolink body: 'local@domain.tld'. */
private fun isMarkdownEmailLink(inner: String): Boolean {
    val at = inner.indexOf('@')
    if (at <= 0) return false
    val domain = inner.substring(at + 1)
    return domain.contains('.') && !domain.startsWith(".") &&
        !domain.endsWith(".") && !inner.contains('<')
}

/**
 * The end (just past '>') of the autolink opening at [openAt],
 * or -1 when '<...>' here is a plain tag or plain text.
 */
private fun scanMarkdownAutolink(text: String, openAt: Int, to: Int): Int {
    // Scan cap (v0.1.240): a line of thousands of angle
    // brackets must not rescan the whole line per bracket.
    val cap = minOf(to, openAt + 1025)
    var j = openAt + 1
    while (j < cap && text[j] != '>' && text[j] != ' ' && text[j] != '\t') j++
    if (j >= cap || text[j] != '>' || j == openAt + 1) return -1
    val inner = text.substring(openAt + 1, j)
    if (inner.contains('<')) return -1
    if (isMarkdownSchemeLink(inner) || isMarkdownEmailLink(inner)) return j + 1
    return -1
}

/**
 * The end (just past the closing ')') of the link destination
 * starting at the '(' at [parenAt], or -1 when it does not
 * close on this line. A bare destination holds no spaces
 * and one level of balanced parens; an angle destination
 * holds anything up to '>'; an optional title in double
 * quotes, single quotes or parens may follow.
 */
private fun scanMarkdownLinkDestination(text: String, parenAt: Int, to: Int): Int {
    // Scan cap (v0.1.240): see scanMarkdownAutolink.
    val cap = minOf(to, parenAt + 1025)
    var k = parenAt + 1
    while (k < cap && (text[k] == ' ' || text[k] == '\t')) k++
    if (k >= cap) return -1
    if (text[k] == ')') return k + 1
    if (text[k] == '<') {
        var m = k + 1
        while (m < cap && text[m] != '>') m++
        if (m >= cap) return -1
        k = m + 1
    } else {
        var depth = 0
        var destEnd = -1
        var m = k
        while (m < cap) {
            val c = text[m]
            if (c == '\\' && m + 1 < cap && isMarkdownPunct(text[m + 1])) {
                m += 2
                continue
            }
            if (c == '(') {
                depth++
                m++
                continue
            }
            if (c == ')') {
                if (depth == 0) {
                    destEnd = m
                    break
                }
                depth--
                m++
                continue
            }
            if ((c == ' ' || c == '\t') && depth == 0) {
                destEnd = m
                break
            }
            m++
        }
        if (destEnd < 0) return -1
        if (text[destEnd] == ')') return destEnd + 1
        k = destEnd
    }
    while (k < cap && (text[k] == ' ' || text[k] == '\t')) k++
    if (k >= cap) return -1
    if (text[k] == ')') return k + 1
    if (text[k] == '"' || text[k] == '\'') {
        val q = text[k]
        var m = k + 1
        while (m < cap) {
            if (text[m] == '\\' && m + 1 < cap) {
                m += 2
                continue
            }
            if (text[m] == q) break
            m++
        }
        if (m >= cap) return -1
        k = m + 1
    } else if (text[k] == '(') {
        var depth = 1
        var m = k + 1
        while (m < cap && depth > 0) {
            if (text[m] == '(') depth++
            if (text[m] == ')') depth--
            m++
        }
        if (depth != 0) return -1
        k = m
    } else {
        return -1
    }
    while (k < cap && (text[k] == ' ' || text[k] == '\t')) k++
    if (k < cap && text[k] == ')') return k + 1
    return -1
}

/**
 * The end of the link starting at the '[' at [bracketAt]
 * (the caller passes the '[' itself, so an image '![...]'
 * lands here with the '!' left out), or -1 when there is
 * no link here. The '[text]' part becomes a String span
 * and the '(destination)' part a Comment span; a
 * '[text][label]' reference link dyes both bracket groups
 * String. A lone '[text]' with nothing after it is a
 * shortcut reference — this version does not dye it, the
 * definitions live nowhere it can check and a bare
 * '[text]' in prose is far too common to guess on.
 */
private fun scanMarkdownLink(
    text: String,
    bracketAt: Int,
    to: Int,
    out: MutableList<PythonSpan>
): Int {
    var j = bracketAt + 1
    var depth = 0
    var textEnd = -1
    while (j < to) {
        val c = text[j]
        if (c == '\\' && j + 1 < to && isMarkdownPunct(text[j + 1])) {
            j += 2
            continue
        }
        if (c == '`') {
            val end = scanMarkdownCodeSpan(text, j, to)
            if (end > j) {
                j = end
                continue
            }
            j++
            continue
        }
        if (c == '[') {
            depth++
            // Depth cap (v0.1.240): a line of thousands of
            // open brackets must not rescan per bracket.
            if (depth > 32) return -1
            j++
            continue
        }
        if (c == ']') {
            if (depth == 0) {
                textEnd = j
                break
            }
            depth--
            j++
            continue
        }
        j++
    }
    if (textEnd < 0) return -1
    if (textEnd + 1 < to && text[textEnd + 1] == '(') {
        val end = scanMarkdownLinkDestination(text, textEnd + 1, to)
        if (end > textEnd + 1) {
            out.add(PythonSpan(bracketAt, textEnd + 1, PythonSpanKind.String))
            out.add(PythonSpan(textEnd + 1, end, PythonSpanKind.Comment))
            return end
        }
        return -1
    }
    if (textEnd + 1 < to && text[textEnd + 1] == '[') {
        // Label scan cap (v0.1.265 fuzz audit): an
        // unclosed label rescanned to the line end per
        // bracket, so a long line of them was quadratic.
        // A label past the cap does not dye, like an
        // over-long destination (v0.1.240).
        val cap = minOf(to, textEnd + 2 + 1024)
        var m = textEnd + 2
        while (m < cap) {
            if (text[m] == '\\' && m + 1 < to && isMarkdownPunct(text[m + 1])) {
                m += 2
                continue
            }
            if (text[m] == ']') break
            m++
        }
        if (m < cap && text[m] == ']') {
            out.add(PythonSpan(bracketAt, textEnd + 1, PythonSpanKind.String))
            out.add(PythonSpan(textEnd + 1, m + 1, PythonSpanKind.String))
            return m + 1
        }
        return -1
    }
    return -1
}

/**
 * The end (just past the closing marker) of the emphasis
 * opening at [openAt], or -1 when there is none here.
 * '**' / '__' close on the same doubled marker; a single
 * '*' / '_' closes on the next single marker, skipping
 * doubled markers on the way so '*a **b** c*' dyes as
 * one outer span instead of stopping inside the bold.
 * Content must be non-empty and must not start or end
 * with a space. '_' and '__' never open or close inside
 * a word ('foo_bar_baz' stays plain); '*' and '**' may
 * ('a*b*c' is emphasis). A closing run whose first '*'
 * sits right against another '*' ('*a**') is skipped
 * with the pair, so that shape may stay undyed.
 */
private fun scanMarkdownEmphasis(text: String, openAt: Int, to: Int): Int {
    val marker = text[openAt]
    val double = openAt + 1 < to && text[openAt + 1] == marker
    val openLen = if (double) 2 else 1
    if (marker == '_' && openAt > 0 && isMarkdownWordChar(text, openAt - 1)) return -1
    val contentStart = openAt + openLen
    if (contentStart >= to ||
        text[contentStart] == ' ' || text[contentStart] == '\t'
    ) return -1
    if (double) {
        var j = contentStart
        while (j + 1 < to) {
            // An escaped marker is literal text, never the
            // closer (v0.1.246).
            if (text[j] == '\\' && isMarkdownPunct(text[j + 1])) {
                j += 2
                continue
            }
            if (text[j] == marker && text[j + 1] == marker) {
                if (text[j - 1] != ' ' && text[j - 1] != '\t' &&
                    !(marker == '_' && j + 2 < to && isMarkdownWordChar(text, j + 2))
                ) return j + 2
                j += 2
                continue
            }
            j++
        }
        // Scanned to the end with no closer (v0.1.240):
        // -2 tells the caller to memoize the failure for
        // this marker form on this line.
        return -2
    }
    var j = contentStart
    while (j < to) {
        // An escaped marker is literal text, never the
        // closer (v0.1.246).
        if (text[j] == '\\' && j + 1 < to &&
            isMarkdownPunct(text[j + 1])
        ) {
            j += 2
            continue
        }
        if (text[j] == marker) {
            if (j + 1 < to && text[j + 1] == marker) {
                j += 2
                continue
            }
            if (j > contentStart && text[j - 1] != ' ' && text[j - 1] != '\t' &&
                !(marker == '_' && j + 1 < to && isMarkdownWordChar(text, j + 1))
            ) return j + 1
        }
        j++
    }
    return -2
}

/**
 * Markdown spans for [text]: ATX headings, block quotes,
 * fenced code blocks, inline code, links, emphasis, list
 * markers, thematic breaks, setext underlines and HTML
 * comments. Two levels: line-level structures (heading,
 * quote, fence, thematic break, list marker, link
 * definition) are decided once per line; inline structures
 * (code spans, links, emphasis, autolinks, HTML comments)
 * are scanned left to right inside the remaining lines.
 * A fenced block or an HTML comment swallows whole lines
 * until it closes (or the file ends); a heading or quote
 * line is one span and its inner markup is not tokenized
 * twice. Colors are the Python set for now (provisional —
 * see the v0.1.129 design card): Keyword teal for headings,
 * emphasis, list markers and breaks; String green for
 * fenced content, inline code and link text; Comment gray
 * for quotes, fence lines, link destinations and HTML
 * comments. Tables, indented code blocks, setext heading
 * text lines and numbers stay plain: CommonMark has no
 * table syntax, and no screenshot proves what MT dyes
 * the rest.
 */
fun highlightMarkdown(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    val n = text.length
    var i = 0
    var fenceChar = '\u0000'
    var fenceLen = 0
    var inHtmlComment = false

    fun scanInline(from: Int, to: Int) {
        // Emphasis failure memo (v0.1.240): once one marker
        // form has scanned this line to the end without a
        // closer, no later opener of the same form on this
        // line can close either, so it is not retried — a
        // long line of stray markers stays linear.
        var emphFail = 0
        var p = from
        while (p < to) {
            val c = text[p]
            if (c == '\\' && p + 1 < to && isMarkdownPunct(text[p + 1])) {
                p += 2
                continue
            }
            if (c == '`') {
                val end = scanMarkdownCodeSpan(text, p, to)
                if (end > p) {
                    out.add(PythonSpan(p, end, PythonSpanKind.String))
                    p = end
                } else {
                    p++
                }
                continue
            }
            if (c == '<' && text.startsWith("<!--", p)) {
                val close = text.indexOf("-->", p + 4)
                if (close >= 0 && close + 3 <= to) {
                    out.add(PythonSpan(p, close + 3, PythonSpanKind.Comment))
                    p = close + 3
                } else {
                    out.add(PythonSpan(p, to, PythonSpanKind.Comment))
                    inHtmlComment = true
                    return
                }
                continue
            }
            if (c == '<') {
                val end = scanMarkdownAutolink(text, p, to)
                if (end > p) {
                    out.add(PythonSpan(p, end, PythonSpanKind.String))
                    p = end
                } else {
                    p++
                }
                continue
            }
            if (c == '[' || (c == '!' && p + 1 < to && text[p + 1] == '[')) {
                val bracketAt = if (c == '!') p + 1 else p
                val end = scanMarkdownLink(text, bracketAt, to, out)
                if (end > bracketAt) {
                    p = end
                } else {
                    p++
                }
                continue
            }
            if (c == '*' || c == '_') {
                val bit = (if (c == '*') 0 else 2) +
                    (if (p + 1 < to && text[p + 1] == c) 1 else 0)
                if (emphFail and (1 shl bit) != 0) {
                    p++
                    continue
                }
                val end = scanMarkdownEmphasis(text, p, to)
                if (end == -2) emphFail = emphFail or (1 shl bit)
                if (end > p) {
                    out.add(PythonSpan(p, end, PythonSpanKind.Keyword))
                    p = end
                } else {
                    p++
                }
                continue
            }
            p++
        }
    }

    while (i < n) {
        val lineEnd = text.indexOf('\n', i).let { if (it < 0) n else it }
        var contentEnd = lineEnd
        if (contentEnd > i && text[contentEnd - 1] == '\r') contentEnd--
        var first = i
        var indent = 0
        while (first < contentEnd && (text[first] == ' ' || text[first] == '\t')) {
            indent += if (text[first] == '\t') 4 - (indent % 4) else 1
            first++
        }
        if (fenceLen > 0) {
            val run = countCharRun(text, first, contentEnd, fenceChar)
            if (run >= fenceLen && onlySpaces(text, first + run, contentEnd)) {
                if (first < contentEnd) {
                    out.add(PythonSpan(first, contentEnd, PythonSpanKind.Comment))
                }
                fenceLen = 0
            } else if (first < contentEnd) {
                out.add(PythonSpan(first, contentEnd, PythonSpanKind.String))
            }
        } else if (inHtmlComment) {
            val close = text.indexOf("-->", first)
            if (close >= 0 && close + 3 <= contentEnd) {
                out.add(PythonSpan(first, close + 3, PythonSpanKind.Comment))
                inHtmlComment = false
                scanInline(close + 3, contentEnd)
            } else if (first < contentEnd) {
                out.add(PythonSpan(first, contentEnd, PythonSpanKind.Comment))
            }
        } else if (indent < 4 && first < contentEnd) {
            val c = text[first]
            if (c == '`' || c == '~') {
                val run = countCharRun(text, first, contentEnd, c)
                if (run >= 3 &&
                    (c == '~' ||
                        !text.substring(first + run, contentEnd).contains('`'))
                ) {
                    out.add(PythonSpan(first, contentEnd, PythonSpanKind.Comment))
                    fenceChar = c
                    fenceLen = run
                } else {
                    scanInline(first, contentEnd)
                }
            } else if (c == '#') {
                val run = countCharRun(text, first, contentEnd, '#')
                if (run in 1..6 &&
                    (first + run >= contentEnd ||
                        text[first + run] == ' ' || text[first + run] == '\t')
                ) {
                    out.add(PythonSpan(first, contentEnd, PythonSpanKind.Keyword))
                } else {
                    scanInline(first, contentEnd)
                }
            } else if (c == '>') {
                out.add(PythonSpan(first, contentEnd, PythonSpanKind.Comment))
            } else if (isMarkdownBreakLine(text, first, contentEnd)) {
                out.add(PythonSpan(first, contentEnd, PythonSpanKind.Keyword))
            } else if (tryMarkdownDefinition(text, first, contentEnd, out)) {
                // Spans are added inside; nothing more on this line.
            } else {
                val markerEnd = markdownListMarkerEnd(text, first, contentEnd)
                if (markerEnd > first) {
                    out.add(PythonSpan(first, markerEnd, PythonSpanKind.Keyword))
                    var inlineFrom = markerEnd
                    // A task checkbox right after the marker
                    // dyes with it (v0.1.244).
                    var k = markerEnd
                    while (k < contentEnd &&
                        (text[k] == ' ' || text[k] == '\t')
                    ) k++
                    if (k + 2 < contentEnd && text[k] == '[' &&
                        (text[k + 1] == 'x' || text[k + 1] == 'X' ||
                            text[k + 1] == ' ') &&
                        text[k + 2] == ']' &&
                        (k + 3 >= contentEnd || text[k + 3] == ' ' ||
                            text[k + 3] == '\t')
                    ) {
                        out.add(
                            PythonSpan(k, k + 3, PythonSpanKind.Keyword)
                        )
                        inlineFrom = k + 3
                    }
                    scanInline(inlineFrom, contentEnd)
                } else {
                    scanInline(first, contentEnd)
                }
            }
        }
        if (lineEnd >= n) break
        i = lineEnd + 1
    }
    return out
}

/**
 * Whether the line [lineStart]..[contentEnd] is a unified diff
 * file header: a line starting with '---' or '+++' followed by a
 * space, a tab, or the end of the line. The space matters: a
 * removed content line '-- x' shows up in a diff as '--- x' and
 * an added content line '++ y' as '+++ y', so a bare prefix
 * check would dye content lines as headers. This helper is only
 * called outside a hunk (see [highlightDiff]); inside a hunk the
 * same text is a removed or added line.
 */
private fun isDiffFileHeader(text: String, lineStart: Int, contentEnd: Int): Boolean {
    if (!text.startsWith("---", lineStart) && !text.startsWith("+++", lineStart)) return false
    val after = lineStart + 3
    if (after >= contentEnd) return true
    val c = text[after]
    return c == ' ' || c == '\t'
}

/**
 * Whether the line starting at [lineStart] is a git diff
 * metadata line: the index / mode / rename / copy / similarity
 * lines between the 'diff --git' line and the file headers, the
 * 'Binary files ... differ' notice, and the 'GIT binary patch'
 * block headers. All of them dye Comment gray.
 */
private fun isDiffMetaLine(text: String, lineStart: Int): Boolean {
    return text.startsWith("index ", lineStart) ||
        text.startsWith("new file mode ", lineStart) ||
        text.startsWith("deleted file mode ", lineStart) ||
        text.startsWith("old mode ", lineStart) ||
        text.startsWith("new mode ", lineStart) ||
        text.startsWith("similarity index ", lineStart) ||
        text.startsWith("dissimilarity index ", lineStart) ||
        text.startsWith("rename from ", lineStart) ||
        text.startsWith("rename to ", lineStart) ||
        text.startsWith("copy from ", lineStart) ||
        text.startsWith("copy to ", lineStart) ||
        text.startsWith("Binary files ", lineStart) ||
        text.startsWith("GIT binary patch", lineStart) ||
        text.startsWith("literal ", lineStart) ||
        text.startsWith("delta ", lineStart) ||
        text.startsWith("Index: ", lineStart)
}

/**
 * Diff spans for [text]: unified diff, one line at a time, with
 * one bit of state — whether the scan is inside a hunk.
 *
 * Outside a hunk (after a 'diff --git' line, before the first
 * '@@' header): a 'diff --git' / 'diff --cc' line dyes Keyword
 * whole, a '---' / '+++' file header dyes Keyword whole, a
 * metadata line (index / new file mode / rename from / Binary
 * files ... differ and friends) dyes Comment whole, and anything
 * else stays plain. An '@@' hunk header dyes Keyword whole and
 * moves the scan inside the hunk.
 *
 * Inside a hunk: a line starting with '+' dyes String whole, a
 * line starting with '-' dyes Removed whole, the backslash
 * 'No newline at end of file' marker dyes Comment whole, a
 * context line (leading space) and an empty line stay plain,
 * and a new '@@' header dyes Keyword whole. A new
 * 'diff --git' line dyes Keyword whole and moves the scan
 * back outside the hunk; so does a bare line with no hunk
 * prefix, and a '---' / '+++' / '@@' triple — the next file
 * of a plain unified diff with no 'diff --git' line
 * (v0.1.244).
 *
 * The state is the whole point: content lines can start with
 * the same markers as headers — a removed '-- x' shows up as
 * '--- x', an added '++ y' as '+++ y', an added '@@ x' as
 * '+@@ x' — and only the hunk state tells them apart from real
 * headers (verified against real git diff output, 2026-12-09).
 * A combined diff ('diff --cc') dyes its '@@@' header Keyword
 * whole; its '++' / '--' body markers fall through to the
 * ordinary added / removed rules, which is close but not exact.
 * The base85 data lines after 'GIT binary patch' stay plain.
 * Numbers stay plain: no screenshot proves what MT dyes them.
 */
fun highlightDiff(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    val n = text.length
    var lineStart = 0
    var inHunk = false
    while (lineStart < n) {
        val lineEnd = text.indexOf('\n', lineStart).let { if (it < 0) n else it }
        var contentEnd = lineEnd
        if (contentEnd > lineStart && text[contentEnd - 1] == '\r') contentEnd--
        if (lineStart < contentEnd) {
            val c = text[lineStart]
            // A '---' / '+++' / '@@' triple inside a hunk is
            // the next file header, not removed / added lines.
            var tripleHeader = false
            if (inHunk && text.startsWith("---", lineStart) &&
                isDiffFileHeader(text, lineStart, contentEnd) &&
                lineEnd < n
            ) {
                val nextStart = lineEnd + 1
                val nextEnd = text.indexOf('\n', nextStart)
                    .let { if (it < 0) n else it }
                var nextContent = nextEnd
                if (nextContent > nextStart &&
                    text[nextContent - 1] == '\r'
                ) nextContent--
                if (text.startsWith("+++", nextStart) &&
                    isDiffFileHeader(text, nextStart, nextContent) &&
                    nextEnd < n &&
                    text.startsWith("@@", nextEnd + 1)
                ) {
                    tripleHeader = true
                }
            }
            if (text.startsWith("diff --", lineStart)) {
                out.add(PythonSpan(lineStart, contentEnd, PythonSpanKind.Keyword))
                inHunk = false
            } else if (text.startsWith("@@", lineStart)) {
                out.add(PythonSpan(lineStart, contentEnd, PythonSpanKind.Keyword))
                inHunk = true
            } else if (text.startsWith("\\ No newline", lineStart)) {
                out.add(PythonSpan(lineStart, contentEnd, PythonSpanKind.Comment))
            } else if (tripleHeader) {
                out.add(PythonSpan(lineStart, contentEnd, PythonSpanKind.Keyword))
                inHunk = false
            } else if (inHunk && (c == '+' || c == '-' || c == ' ')) {
                if (c == '+') {
                    out.add(PythonSpan(lineStart, contentEnd, PythonSpanKind.String))
                } else if (c == '-') {
                    out.add(PythonSpan(lineStart, contentEnd, PythonSpanKind.Removed))
                }
            } else {
                // A bare line has no hunk prefix, so the hunk
                // is over; read it as an outside line.
                inHunk = false
                if (isDiffFileHeader(text, lineStart, contentEnd)) {
                    out.add(PythonSpan(lineStart, contentEnd, PythonSpanKind.Keyword))
                } else if (isDiffMetaLine(text, lineStart)) {
                    out.add(PythonSpan(lineStart, contentEnd, PythonSpanKind.Comment))
                }
            }
        }
        if (lineEnd >= n) break
        lineStart = lineEnd + 1
    }
    return out
}

/** SQL statement / clause / operator keywords, upper case; matching
 * is case-insensitive. The procedural jump and loop words joined in
 * v0.1.249 (the label and jump audit): GOTO, BREAK, CONTINUE, EXIT,
 * LEAVE, ITERATE, LOOP, WHILE and FOR were all plain, so a T-SQL,
 * PL/pgSQL or MySQL label jump dyed nothing but the label name when
 * it happened to collide with a join word. A column that shares one
 * of these names dyes too; that is the same accepted trade-off as
 * the other soft words in the table. */
private val SQL_KEYWORDS = SQL_COLLECTION_WORDS +
    SQL_REGEX_WORDS + setOf(
    "SELECT", "FROM", "WHERE", "AND", "OR", "NOT", "NULL",
    "INSERT", "INTO", "VALUES", "UPDATE", "SET", "DELETE",
    "CREATE", "TABLE", "DROP", "ALTER", "ADD", "COLUMN",
    "PRIMARY", "KEY", "FOREIGN", "REFERENCES", "UNIQUE", "CHECK",
    "DEFAULT", "INDEX", "VIEW", "TRIGGER",
    "JOIN", "LEFT", "RIGHT", "INNER", "OUTER", "FULL", "CROSS",
    "NATURAL", "ON", "USING",
    "GROUP", "BY", "HAVING", "ORDER", "ASC", "DESC", "LIMIT",
    "OFFSET", "DISTINCT", "ALL", "AS",
    "BETWEEN", "IN", "IS", "LIKE", "GLOB", "REGEXP", "MATCH",
    "CASE", "WHEN", "THEN", "ELSE", "END",
    "UNION", "EXCEPT", "INTERSECT", "EXISTS", "CAST",
    "BEGIN", "TRANSACTION", "COMMIT", "ROLLBACK", "SAVEPOINT",
    "RELEASE", "PRAGMA", "VACUUM", "ANALYZE", "REINDEX", "EXPLAIN",
    "WITH", "RECURSIVE", "IF", "TEMP", "TEMPORARY", "CONSTRAINT",
    "AUTOINCREMENT", "COLLATE", "ESCAPE", "TRUE", "FALSE",
    "CURRENT_DATE", "CURRENT_TIME", "CURRENT_TIMESTAMP",
    "GRANT", "REVOKE", "REPLACE", "IGNORE", "CONFLICT", "DO",
    "NOTHING", "EXCLUDED", "RETURNING", "DATABASE", "SCHEMA",
    "ATTACH", "DETACH",
    "OVER", "PARTITION", "WINDOW", "FILTER", "FETCH", "ROWS",
    "ONLY", "TRUNCATE", "MATERIALIZED", "LATERAL",
    // v0.1.249 label and jump audit: procedural jumps and loops
    "GOTO", "BREAK", "CONTINUE", "EXIT", "LEAVE", "ITERATE",
    "LOOP", "WHILE", "FOR",
    // v0.1.250 macro audit: stored procedure and function
    // definition, declaration, cursor and handler words
    "PROCEDURE", "FUNCTION", "DECLARE", "CALL", "RETURN",
    "RETURNS", "CURSOR", "HANDLER", "OPEN", "CLOSE",
    "SIGNAL", "RESIGNAL", "SQLSTATE", "FOUND",
    // v0.1.251 async audit: transaction start words, the
    // same class as BEGIN and COMMIT above
    "START", "WORK",
    // v0.1.252 error audit: diagnostics and handler
    // condition words, the same class as SIGNAL above
    "GET", "DIAGNOSTICS", "CONDITION", "SQLEXCEPTION",
    "SQLWARNING",
    // v0.1.253 class audit: CREATE TABLE, VIEW, INDEX and
    // TRIGGER skeleton words — trigger timing, referential
    // actions, generated columns and table options
    "BEFORE", "AFTER", "INSTEAD", "EACH", "ROW", "OF",
    "CASCADE", "RESTRICT", "ACTION", "DEFERRABLE",
    "INITIALLY", "DEFERRED", "IMMEDIATE", "GENERATED",
    "ALWAYS", "STORED", "VIRTUAL", "IDENTITY", "WITHOUT",
    "ROWID", "STRICT", "INCLUDE", "OPTION", "RAISE",
    "ABORT", "FAIL", "INHERITS",
    // v0.1.254 function audit: CREATE FUNCTION skeleton
    // words — language, volatility, security and
    // parallel attributes, the same class as RETURNS
    // and STRICT above
    "LANGUAGE", "SETOF", "IMMUTABLE", "STABLE",
    "VOLATILE", "SECURITY", "DEFINER", "INVOKER",
    "PARALLEL", "LEAKPROOF", "DETERMINISTIC",
    // v0.1.256 control audit: procedural control
    // skeleton words — the MySQL ELSEIF and
    // REPEAT UNTIL loop, the PL/pgSQL and Oracle
    // ELSIF and FOREACH, the same class as IF and
    // WHILE above
    "ELSEIF", "ELSIF", "REPEAT", "UNTIL",
    "FOREACH",
    // v0.1.257 import audit: the switch-database
    // statement, the same class as DATABASE,
    // SCHEMA and ATTACH above
    "USE"
)

/** SQL type names, dyed like keywords. */
private val SQL_TYPES = setOf(
    "INTEGER", "INT", "TEXT", "REAL", "BLOB", "VARCHAR", "CHAR",
    "DATE", "DATETIME", "BOOLEAN", "NUMERIC", "DECIMAL", "FLOAT",
    "DOUBLE", "SMALLINT", "BIGINT", "CLOB", "TIMESTAMP", "TIME",
    "JSON", "JSONB", "UUID", "SERIAL", "INTERVAL",
    "TINYINT", "MEDIUMINT", "BIT", "BINARY", "VARBINARY"
)

/**
 * Common SQL aggregate / scalar functions, dyed like keywords —
 * the Python built-ins precedent (print, int, input dye teal).
 * A column that happens to share a function name dyes too;
 * that is the same accepted trade-off as the Python list.
 */
private val SQL_FUNCTIONS = SQL_COLLECTION_FUNCTIONS +
    SQL_REGEX_FUNCTIONS + SQL_GEO_FUNCTIONS + setOf(
    "COUNT", "SUM", "AVG", "MIN", "MAX", "TOTAL", "COALESCE",
    "IFNULL", "NULLIF", "LENGTH", "UPPER", "LOWER", "TRIM",
    "SUBSTR", "SUBSTRING", "ROUND", "ABS", "RANDOM",
    "TYPEOF", "HEX", "JULIANDAY", "STRFTIME", "GROUP_CONCAT"
,
    // v0.1.238 built-in functions
    "INSTR", "IIF", "PRINTF",
    "QUOTE", "SIGN", "SOUNDEX", "UNHEX", "UNICODE", "ZEROBLOB",
    "RANDOMBLOB", "LAST_INSERT_ROWID", "SQLITE_VERSION", "LIKELY",
    "UNLIKELY", "LTRIM", "RTRIM", "CONCAT", "NOW", "CURDATE", "YEAR",
    "MONTH", "DAY"
)

/** SQL keywords, types and functions in one lookup set. */
private val SQL_WORDS = SQL_KEYWORDS + SQL_TYPES + SQL_FUNCTIONS

/**
 * Whether the character at [at] can sit inside a SQL identifier: letters, digits,
 * underscore. A keyword only counts whole — 'selected' must not
 * dye 'select', 'select1' must not dye 'select' — so the word
 * reader and the boundary check share this one definition.
 */
private fun isSqlIdentifierChar(text: String, at: Int): Boolean =
    isIdentPartAt(text, at) || text[at] == '_'

/**
 * Scan one SQL string starting at the quote at [quoteAt]:
 * single quotes, a doubled quote is an escaped quote inside
 * the string, and a string may span lines, so an unclosed one
 * runs to the end of the file. With [escapes] (the E'…'
 * form, v0.1.231) a backslash escapes the next char too,
 * and the span starts at [spanStart] so the E dyes with
 * the string. Returns the offset just past the string.
 */
private fun scanSqlString(
    text: String,
    quoteAt: Int,
    out: MutableList<PythonSpan>,
    spanStart: Int = quoteAt,
    escapes: Boolean = false
): Int {
    val n = text.length
    var j = quoteAt + 1
    while (j < n) {
        if (escapes && text[j] == '\\') {
            j += 2
            continue
        }
        if (text[j] == '\'') {
            if (j + 1 < n && text[j + 1] == '\'') {
                j += 2
                continue
            }
            j++
            out.add(PythonSpan(spanStart, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    out.add(PythonSpan(spanStart, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one SQL block comment starting at the '/' at [slashAt]:
 * like Java, SQL block comments do NOT nest, so the first
 * closing mark ends it, and an unclosed comment runs to the
 * end of the file. Returns the offset just past the comment.
 * The MySQL conditional form and the MariaDB form (v0.1.280
 * comment audit) are executable code, not a plain comment:
 * the whole span still dyes Comment gray, but a closing mark
 * inside a string or a nested block comment inside one does
 * not end it early and swallow the code after it, so strings
 * and nested blocks are skipped while the end is searched.
 */
private fun scanSqlBlockComment(
    text: String,
    slashAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    val conditional = slashAt + 2 < n &&
        (text[slashAt + 2] == '!' ||
            (text[slashAt + 2] == 'M' &&
                slashAt + 3 < n && text[slashAt + 3] == '!'))
    var depth = 1
    var j = slashAt + 2
    while (j < n) {
        val c = text[j]
        if (conditional && depth == 1 &&
            (c == '\'' || c == '"' || c == '`')
        ) {
            j++
            while (j < n) {
                if (c != '`' && text[j] == '\\' &&
                    j + 1 < n
                ) {
                    j += 2
                    continue
                }
                if (text[j] == c) {
                    if (j + 1 < n && text[j + 1] == c) {
                        j += 2
                        continue
                    }
                    j++
                    break
                }
                j++
            }
            continue
        }
        if (conditional && c == '/' && j + 1 < n &&
            text[j + 1] == '*'
        ) {
            depth++
            j += 2
            continue
        }
        if (c == '*' && j + 1 < n && text[j + 1] == '/') {
            depth--
            j += 2
            if (depth == 0) {
                out.add(
                    PythonSpan(slashAt, j, PythonSpanKind.Comment)
                )
                return j
            }
            continue
        }
        j++
    }
    out.add(PythonSpan(slashAt, n, PythonSpanKind.Comment))
    return n
}

/**
 * Skip one SQL quoted identifier starting at [openAt]: a
 * backtick, double-quoted or bracket identifier. The doubled
 * closer is an escape, so it does not end the identifier.
 * Quoted identifiers are identifiers, not strings — they get
 * no span and stay the default color. Returns the offset just
 * past the identifier, or the end of the file when unclosed.
 */
private fun scanSqlQuotedIdentifier(text: String, openAt: Int): Int {
    val n = text.length
    val close = when (text[openAt]) {
        '`' -> '`'
        '"' -> '"'
        else -> ']'
    }
    var j = openAt + 1
    while (j < n) {
        if (text[j] == close) {
            if (j + 1 < n && text[j + 1] == close) {
                j += 2
                continue
            }
            return j + 1
        }
        j++
    }
    return n
}

/**
 * Scan one Oracle q-quoted string whose prefix starts at
 * [spanStart] and whose opening quote sits at [quoteAt]
 * (v0.1.282 affix audit): q'[…]' with a bracket pair, or
 * q'!…!' with any other single delimiter char closing
 * itself, then a closing quote. A quote inside is just
 * text, so it never ends the string early and swallows
 * the code after it. Returns the offset just past the
 * string, or [spanStart] unchanged when no delimiter
 * follows the quote, so the caller falls back to ordinary
 * code. An unclosed q string runs to the end of the file.
 */
private fun scanSqlQQuote(
    text: String,
    spanStart: Int,
    quoteAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    if (quoteAt + 1 >= n) return spanStart
    val open = text[quoteAt + 1]
    if (open.isLetterOrDigit() || open == ' ' ||
        open == '\t' || open == '\n' || open == '\r'
    ) return spanStart
    val close = when (open) {
        '[' -> ']'
        '{' -> '}'
        '<' -> '>'
        else -> if (open == '(') ')' else open
    }
    var j = quoteAt + 2
    while (j + 1 < n) {
        if (text[j] == close && text[j + 1] == '\'') {
            val end = j + 2
            out.add(PythonSpan(spanStart, end, PythonSpanKind.String))
            return end
        }
        j++
    }
    out.add(PythonSpan(spanStart, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one PostgreSQL dollar-quoted string starting at
 * the '$' at [dollarAt] (v0.1.231): a tag between dollars
 * opens it and the same tag closes it — $$…$$, $body$…$body$
 * — and quotes inside are just text. The tag follows
 * identifier rules without digits first, so a $1 parameter
 * is not a string. Returns the offset just past the
 * string, or [dollarAt] unchanged when no tag opens here.
 * An unclosed dollar string runs to the end of the file.
 */
private fun scanSqlDollarString(
    text: String,
    dollarAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var j = dollarAt + 1
    if (j < n && (isIdentStartAt(text, j) || text[j] == '_')) {
        j++
        while (j < n && isSqlIdentifierChar(text, j)) j++
    }
    if (j >= n || text[j] != '$') return dollarAt
    val tag = text.substring(dollarAt, j + 1)
    val at = text.indexOf(tag, j + 1)
    val end = if (at < 0) n else at + tag.length
    out.add(PythonSpan(dollarAt, end, PythonSpanKind.String))
    return end
}

/**
 * Highlight SQL source in one linear pass: strings and comments
 * first, then quoted identifiers (skipped, no span), then words
 * looked up case-insensitively in the keyword / type / function
 * tables. A '--' or a block-comment opener inside a string is not a comment; a
 * quote inside a comment does not start a string; a keyword
 * inside a string or a comment is never dyed; a keyword inside
 * a longer identifier ('selected', 'select1') is never dyed.
 * Numbers stay plain — the colors are provisional, copied from
 * the Python set, until a screenshot of MT opening a .sql file
 * says otherwise.
 */
fun highlightSql(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    var i = 0
    val n = text.length
    while (i < n) {
        val c = text[i]
        when {
            c == '-' && i + 1 < n && text[i + 1] == '-' -> {
                var j = i
                while (j < n && text[j] != '\n') j++
                out.add(PythonSpan(i, j, PythonSpanKind.Comment))
                i = j
            }
            c == '/' && i + 1 < n && text[i + 1] == '*' -> {
                i = scanSqlBlockComment(text, i, out)
            }
            c == '\'' -> {
                i = scanSqlString(text, i, out)
            }
            c == '$' -> {
                val next = scanSqlDollarString(text, i, out)
                i = if (next == i) i + 1 else next
            }
            c == '`' || c == '"' || c == '[' -> {
                i = scanSqlQuotedIdentifier(text, i)
            }
            isIdentWordStartAt(text, i) -> {
                var j = i
                while (j < n && isSqlIdentifierChar(text, j)) j++
                val word = text.substring(i, j)
                val upper = word.uppercase()
                if (upper == "E" && j < n && text[j] == '\'') {
                    i = scanSqlString(text, j, out, i, true)
                } else if ((upper == "N" || upper == "B" ||
                        upper == "X" || word.startsWith("_")) &&
                    j < n && text[j] == '\''
                ) {
                    // National / bit / hex / charset-introducer
                    // prefixes dye with the string, the E form
                    // precedent (v0.1.282 affix audit).
                    i = scanSqlString(text, j, out, i)
                } else if (upper == "U" && j + 1 < n &&
                    text[j] == '&' && text[j + 1] == '\''
                ) {
                    i = scanSqlString(text, j + 1, out, i)
                } else if ((upper == "Q" || upper == "NQ") &&
                    j < n && text[j] == '\''
                ) {
                    val next = scanSqlQQuote(text, i, j, out)
                    i = if (next == i) j else next
                } else {
                    // v0.1.255 variable audit: a word glued
                    // to an at sign, a dollar or a single
                    // colon is a variable or parameter name
                    // and stays plain even when it spells a
                    // keyword; a double colon is a cast, so
                    // the type after it still dyes.
                    val glued = i > 0 && (text[i - 1] == '@' ||
                        text[i - 1] == '$' ||
                        (text[i - 1] == ':' &&
                            (i < 2 || text[i - 2] != ':')))
                    if (!glued && word.uppercase() in SQL_WORDS) {
                        out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                    }
                    i = j
                }
            }
            else -> i++
        }
    }
    return out
}

/** Rust keywords, lower case; matching is case-sensitive. */
private val RUST_KEYWORDS = setOf(
    "as", "break", "const", "continue", "crate", "else",
    "enum", "extern", "false", "fn", "for", "if", "impl",
    "in", "let", "loop", "match", "mod", "move", "mut",
    "pub", "ref", "return", "self", "Self", "static",
    "struct", "super", "trait", "true", "type", "unsafe",
    "use", "where", "while", "async", "await", "dyn",
    "abstract", "become", "box", "do", "final", "macro",
    "override", "priv", "typeof", "unsized", "virtual",
    "yield", "try", "gen", "union", "macro_rules"
)

/** Rust type names, dyed like keywords. */
private val RUST_TYPES = setOf(
    "i8", "i16", "i32", "i64", "i128", "isize",
    "u8", "u16", "u32", "u64", "u128", "usize",
    "f32", "f64", "bool", "char", "str",
    "String", "Vec", "Option", "Result", "Box", "Rc",
    "Arc", "Cell", "RefCell", "HashMap", "HashSet",
    "BTreeMap", "BTreeSet", "VecDeque", "LinkedList",
    "Cow", "Path", "PathBuf",
    "Some", "None", "Ok", "Err",
    // v0.1.251 async audit: marker traits and concurrency
    // types, the same class as Arc and RefCell above
    "Send", "Sync", "Future", "Pin", "Mutex", "RwLock",
    // v0.1.254 function audit: closure traits, the same
    // prelude class as Send and Sync above
    "Fn", "FnMut", "FnOnce"
)

/** Rust keywords and type names in one lookup set. */
private val RUST_WORDS = RUST_KEYWORDS + RUST_TYPES +
    RUST_CHR_WORDS

/**
 * Whether the character at [at] can sit inside a Rust identifier: letters, digits,
 * underscore. A keyword only counts whole — 'letter' must not
 * dye 'let', 'fn1' must not dye 'fn' — so the word reader and
 * the boundary check share this one definition.
 */
private fun isRustIdentifierChar(text: String, at: Int): Boolean =
    isIdentPartAt(text, at) || text[at] == '_'

/**
 * The offset of the opening quote of the Rust string starting
 * at [i], or -1 when [i] does not start one: a bare quote, a
 * byte string, a C string, a raw string with any number of
 * hashes, or the raw byte and raw C forms (v0.1.246). A lone
 * r or b that is not glued to a quote is an ordinary
 * identifier, and r followed by a hash and a letter is a raw
 * identifier, not a string.
 */
private fun rustStringQuoteAt(text: String, i: Int): Int {
    val n = text.length
    if (text[i] == '"') return i
    var p = i
    if (text[p] == 'b' || text[p] == 'c') {
        p++
        if (p >= n) return -1
    }
    if (p < n && text[p] == 'r') {
        p++
        while (p < n && text[p] == '#') p++
        if (p < n && text[p] == '"') return p
        return -1
    }
    if (p < n && text[p] == '"' && p == i + 1) return p
    return -1
}

/**
 * Scan one Rust string starting at [spanStart], whose opening
 * quote sits at [quoteAt] (the span starts at [spanStart],
 * which is [quoteAt] unless a b / r / br prefix sits right
 * before it). A raw string (an r prefix) ends at the first
 * quote followed by the same number of hashes and never treats
 * a backslash as an escape; any other string ends at the first
 * unescaped quote and may span lines. Returns the offset just
 * past the string; an unclosed string runs to the end of the
 * file.
 */
private fun scanRustString(
    text: String,
    spanStart: Int,
    quoteAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var hashes = 0
    var q = quoteAt - 1
    while (q > spanStart && text[q] == '#') {
        hashes++
        q--
    }
    val raw = q >= spanStart && text[q] == 'r'
    if (!raw) {
        var j = quoteAt + 1
        while (j < n) {
            if (text[j] == '\\') {
                j += 2
                continue
            }
            if (text[j] == '"') {
                j++
                out.add(PythonSpan(spanStart, j, PythonSpanKind.String))
                return j
            }
            j++
        }
        out.add(PythonSpan(spanStart, n, PythonSpanKind.String))
        return n
    }
    var j = quoteAt + 1
    while (j < n) {
        if (text[j] == '"') {
            var k = j + 1
            var seen = 0
            while (seen < hashes && k < n && text[k] == '#') {
                seen++
                k++
            }
            if (seen == hashes) {
                out.add(PythonSpan(spanStart, k, PythonSpanKind.String))
                return k
            }
        }
        j++
    }
    out.add(PythonSpan(spanStart, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one Rust block comment starting at the slash at
 * [slashAt]: unlike Java and SQL, Rust block comments NEST,
 * so the first closing mark only ends the innermost level —
 * the scan keeps a depth count and ends when the outermost
 * level closes. An unclosed comment runs to the end of the
 * file. Returns the offset just past the comment.
 */
private fun scanRustBlockComment(
    text: String,
    slashAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var depth = 1
    var j = slashAt + 2
    while (j < n) {
        if (text[j] == '/' && j + 1 < n && text[j + 1] == '*') {
            depth++
            j += 2
            continue
        }
        if (text[j] == '*' && j + 1 < n && text[j + 1] == '/') {
            depth--
            j += 2
            if (depth == 0) {
                out.add(PythonSpan(slashAt, j, PythonSpanKind.Comment))
                return j
            }
            continue
        }
        j++
    }
    out.add(PythonSpan(slashAt, n, PythonSpanKind.Comment))
    return n
}

/**
 * Scan one Rust attribute starting at the '#' at [hashAt]:
 * a bracketed attribute or an inner bracketed attribute,
 * dyed Keyword whole, brackets and all. Brackets nest, so
 * the scan keeps a depth count, and a double-quoted string,
 * a char literal or a comment inside is skipped whole so a
 * bracket inside one does not end the attribute early or
 * swallow the code after it (v0.1.235). Returns the offset
 * just past the attribute, or [hashAt] + 1 when the '#'
 * does not start an attribute.
 */
private fun scanRustAttribute(
    text: String,
    hashAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var p = hashAt + 1
    if (p < n && text[p] == '!') p++
    if (p >= n || text[p] != '[') return hashAt + 1
    var depth = 1
    var j = p + 1
    while (j < n) {
        if (text[j] == '"') {
            j++
            while (j < n) {
                if (text[j] == '\\') {
                    j += 2
                    continue
                }
                if (text[j] == '"') {
                    j++
                    break
                }
                j++
            }
            continue
        }
        if (text[j] == '/' && j + 1 < n &&
            text[j + 1] == '/'
        ) {
            while (j < n && text[j] != '\n') j++
            continue
        }
        if (text[j] == '/' && j + 1 < n &&
            text[j + 1] == '*'
        ) {
            var commentDepth = 1
            j += 2
            while (j < n && commentDepth > 0) {
                if (text[j] == '/' && j + 1 < n &&
                    text[j + 1] == '*'
                ) {
                    commentDepth++
                    j += 2
                } else if (text[j] == '*' && j + 1 < n &&
                    text[j + 1] == '/'
                ) {
                    commentDepth--
                    j += 2
                } else {
                    j++
                }
            }
            continue
        }
        if (text[j] == '\'') {
            // A char literal is skipped whole, so a
            // bracket char inside it does not move the
            // depth; a lifetime quote skips one char.
            if (j + 1 < n && text[j + 1] == '\\') {
                var k = j + 3
                if (k > n) k = n
                while (k < n && text[k] != '\n' &&
                    text[k] != '\''
                ) k++
                if (k < n && text[k] == '\'') k++
                j = k
            } else if (j + 2 < n && text[j + 2] == '\'') {
                j += 3
            } else {
                j++
            }
            continue
        }
        if (text[j] == '[') {
            depth++
            j++
            continue
        }
        if (text[j] == ']') {
            depth--
            j++
            if (depth == 0) {
                out.add(PythonSpan(hashAt, j, PythonSpanKind.Keyword))
                return j
            }
            continue
        }
        j++
    }
    out.add(PythonSpan(hashAt, n, PythonSpanKind.Keyword))
    return n
}

/**
 * Scan one Rust char literal or lifetime starting at the quote
 * at [quoteAt]: a backslash after the quote is a char escape,
 * an identifier followed by another quote is a char literal,
 * and an identifier NOT followed by a quote is a lifetime.
 * Char literals dye String, lifetimes dye Keyword. Returns
 * the offset just past the literal or the lifetime.
 */
private fun scanRustCharOrLifetime(
    text: String,
    quoteAt: Int,
    out: MutableList<PythonSpan>,
    spanStart: Int = quoteAt
): Int {
    val n = text.length
    if (quoteAt + 1 < n && text[quoteAt + 1] == '\\') {
        // Skip the escaped char itself first (v0.1.231), or
        // the quote of an escaped-quote char ends the scan
        // one char early and the closing quote stays plain.
        var j = quoteAt + 3
        if (j > n) j = n
        while (j < n && text[j] != '\n' && text[j] != '\'') j++
        if (j < n && text[j] == '\'') j++
        out.add(PythonSpan(spanStart, j, PythonSpanKind.String))
        return j
    }
    if (quoteAt + 1 < n && isIdentWordStartAt(text, quoteAt + 1)) {
        var j = quoteAt + 1
        while (j < n && isRustIdentifierChar(text, j)) j++
        if (j < n && text[j] == '\'') {
            j++
            out.add(PythonSpan(spanStart, j, PythonSpanKind.String))
            return j
        }
        out.add(PythonSpan(quoteAt, j, PythonSpanKind.Keyword))
        return j
    }
    if (spanStart < quoteAt && quoteAt + 2 < n &&
        text[quoteAt + 2] == '\'' && text[quoteAt + 1] != '\n'
    ) {
        // A byte char with a punctuation body: the b form
        // is always a char literal, never a lifetime
        // (v0.1.282 affix audit).
        out.add(
            PythonSpan(spanStart, quoteAt + 3, PythonSpanKind.String)
        )
        return quoteAt + 3
    }
    return quoteAt + 1
}

/**
 * Highlight Rust source in one linear pass: strings (plain,
 * raw and byte) and char literals / lifetimes first, then
 * comments (line comments to the end of the line, block
 * comments nested), then attributes, then words looked up
 * case-sensitively in the keyword / type tables — a word
 * glued to a following '!' is a macro and dyes whole,
 * including the '!'. A keyword inside a string or a comment
 * is never dyed; a keyword inside a longer identifier
 * ('letter', 'fn1') is never dyed; 'Fn' is not a keyword.
 * Numbers stay plain — the colors are provisional, copied
 * from the Python set, until a screenshot of MT opening a .rs
 * file says otherwise.
 */
fun highlightRust(text: String): List<PythonSpan> {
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
                i = scanRustBlockComment(text, i, out)
            }
            c == '#' -> {
                i = scanRustAttribute(text, i, out)
            }
            c == '"' -> {
                i = scanRustString(text, i, i, out)
            }
            (c == 'r' || c == 'b' || c == 'c') &&
                rustStringQuoteAt(text, i) >= 0 -> {
                i = scanRustString(text, i, rustStringQuoteAt(text, i), out)
            }
            c == 'r' && i + 1 < n && text[i + 1] == '#' &&
                i + 2 < n && isIdentWordStartAt(text, i + 2) -> {
                var j = i + 2
                while (j < n && isRustIdentifierChar(text, j)) j++
                i = j
            }
            c == 'b' && i + 1 < n && text[i + 1] == '\'' -> {
                // A byte char dyes whole with its b, the byte
                // string precedent (v0.1.282 affix audit).
                i = scanRustCharOrLifetime(text, i + 1, out, i)
            }
            c == '\'' -> {
                i = scanRustCharOrLifetime(text, i, out)
            }
            isIdentWordStartAt(text, i) -> {
                var j = i
                while (j < n && isRustIdentifierChar(text, j)) j++
                val word = text.substring(i, j)
                if (j < n && text[j] == '!' &&
                    (j + 1 >= n || text[j + 1] != '=')
                ) {
                    out.add(PythonSpan(i, j + 1, PythonSpanKind.Keyword))
                    i = j + 1
                } else {
                    if (word in RUST_WORDS) {
                        out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                    }
                    i = j
                }
            }
            else -> i++
        }
    }
    return out
}

/** Go keywords, lower case; matching is case-sensitive. */
private val GO_KEYWORDS = setOf(
    "break", "case", "chan", "const", "continue",
    "default", "defer", "else", "fallthrough", "for",
    "func", "go", "goto", "if", "import",
    "interface", "map", "package", "range", "return",
    "select", "struct", "switch", "type", "var"
)

/** Go predeclared type names, dyed like keywords. */
private val GO_TYPES = setOf(
    "bool", "byte", "complex64", "complex128", "error",
    "float32", "float64", "int", "int8", "int16",
    "int32", "int64", "rune", "string", "uint",
    "uint8", "uint16", "uint32", "uint64", "uintptr",
    "any", "comparable"
)

/**
 * Go builtin functions and predeclared constants, dyed like
 * keywords. min / max / clear are builtins since Go 1.21;
 * true / false / iota / nil are predeclared identifiers, not
 * keywords, but they dye with the builtins the way SQL dyed
 * its TRUE / FALSE.
 */
private val GO_BUILTINS = setOf(
    "append", "cap", "clear", "close", "complex",
    "copy", "delete", "imag", "len", "make", "max",
    "min", "new", "panic", "print", "println",
    "real", "recover", "true", "false", "iota", "nil"
)

/** Go keywords, type names and builtins in one lookup set. */
private val GO_WORDS = GO_KEYWORDS + GO_TYPES + GO_BUILTINS +
    GO_FONT_WORDS

/**
 * Whether the character at [at] can sit inside a Go identifier: letters, digits,
 * underscore. A keyword only counts whole — 'package1' must not
 * dye 'package', 'go1' must not dye 'go' — so the word reader
 * and the boundary check share this one definition.
 */
private fun isGoIdentifierChar(text: String, at: Int): Boolean =
    isIdentPartAt(text, at) || text[at] == '_'

/**
 * Scan one Go interpreted string starting at [start]: a double
 * quoted string whose backslash escapes the next char. Unlike
 * Rust, a Go interpreted string cannot span lines — an unclosed
 * string ends at the end of the line, so the rest of the file
 * keeps its own colors. Returns the offset just past the string,
 * or the offset of the newline when it ends unclosed.
 */
private fun scanGoString(
    text: String,
    start: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var j = start + 1
    while (j < n) {
        val c = text[j]
        if (c == '\n') {
            out.add(PythonSpan(start, j, PythonSpanKind.String))
            return j
        }
        if (c == '\\') {
            j += if (j + 1 < n && text[j + 1] != '\n') 2 else 1
            continue
        }
        if (c == '"') {
            j++
            out.add(PythonSpan(start, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    out.add(PythonSpan(start, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one Go raw string starting at the backtick at [start]:
 * backticks may span lines, a backslash inside is just a
 * backslash, and a quote inside is just a quote. An unclosed
 * raw string runs to the end of the file. Returns the offset
 * just past the closing backtick.
 */
private fun scanGoRawString(
    text: String,
    start: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var j = start + 1
    while (j < n) {
        if (text[j] == '`') {
            j++
            out.add(PythonSpan(start, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    out.add(PythonSpan(start, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one Go block comment starting at the slash at [slashAt]:
 * unlike Rust, Go block comments do NOT nest, so the first
 * closing mark ends the whole comment and whatever follows is
 * code again. An unclosed comment runs to the end of the file.
 * Returns the offset just past the comment.
 */
private fun scanGoBlockComment(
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
 * Scan one Go rune literal starting at the quote at [quoteAt]:
 * a backslash after the quote is a char escape, and one char
 * or one escape followed by another quote is a rune literal.
 * A rune literal dyes String. A quote with no closing quote
 * on the same line is not a rune at all — only the quote
 * itself is skipped, so a stray quote never swallows the rest
 * of the line. Returns the offset just past the literal, or
 * [quoteAt] + 1 when there is no rune here.
 */
private fun scanGoRune(
    text: String,
    quoteAt: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var j = quoteAt + 1
    if (j < n && text[j] == '\\') {
        // Skip the escaped char itself first (v0.1.231), or
        // an escaped-quote rune ends one char early.
        j += 2
        if (j > n) j = n
        while (j < n && text[j] != '\n' && text[j] != '\'') j++
        if (j < n && text[j] == '\'') {
            j++
            out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
            return j
        }
        return quoteAt + 1
    }
    while (j < n && text[j] != '\n' && text[j] != '\'') j++
    if (j < n && text[j] == '\'') {
        j++
        out.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
        return j
    }
    return quoteAt + 1
}

/**
 * Highlight Go source in one linear pass: interpreted strings
 * and raw strings and rune literals first, then comments (line
 * comments to the end of the line, block comments NOT nested),
 * then words looked up case-sensitively in the keyword / type /
 * builtin tables. A keyword inside a string or a comment is
 * never dyed; a keyword inside a longer identifier
 * ('package1', 'go1') is never dyed; 'Func' is not a keyword.
 * Struct tags are raw strings, so they dye green whole.
 * Numbers stay plain — the colors are provisional, copied
 * from the Python set, until a screenshot of MT opening a .go
 * file says otherwise.
 */
fun highlightGo(text: String): List<PythonSpan> {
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
                i = scanGoBlockComment(text, i, out)
            }
            c == '"' -> {
                i = scanGoString(text, i, out)
            }
            c == '`' -> {
                i = scanGoRawString(text, i, out)
            }
            c == '\'' -> {
                i = scanGoRune(text, i, out)
            }
            isIdentWordStartAt(text, i) -> {
                var j = i
                while (j < n && isGoIdentifierChar(text, j)) j++
                val word = text.substring(i, j)
                if (word in GO_WORDS) {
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
 * PHP keywords, lower case; matching is case-insensitive, so
 * the lookup lowercases the word first — PHP keywords do not
 * care about case, unlike Go and Rust. 'and' / 'or' / 'xor'
 * are operators, 'true' / 'false' / 'null' are predeclared
 * constants, but they dye with the keywords the way SQL dyed
 * its TRUE / FALSE.
 */
private val PHP_KEYWORDS = PHP_REGEX_WORDS + PHP_FONT_WORDS + setOf(
    "echo", "print", "function", "class", "interface",
    "trait", "extends", "implements", "public", "private",
    "protected", "static", "final", "abstract", "const",
    "var", "if", "else", "elseif", "endif", "while",
    "endwhile", "do", "for", "endforeach", "foreach",
    "as", "switch", "endswitch", "case", "default",
    "break", "continue", "return", "try", "catch",
    "finally", "throw", "new", "clone", "instanceof",
    "namespace", "use", "global", "isset", "empty",
    "unset", "list", "array", "require", "require_once",
    "include", "include_once", "die", "exit", "eval",
    "declare", "enddeclare", "goto", "match", "fn",
    "readonly", "enum", "yield", "and", "or", "xor",
    "true", "false", "null", "endfor", "insteadof", "callable",
    "iterable", "mixed", "never", "void", "parent", "self", "from",
    "bool", "float", "int", "object", "string"
,
    // v0.1.238 built-in functions
    "count", "strlen", "strpos",
    "strrpos", "substr", "str_replace", "explode", "implode",
    "sprintf", "printf", "trim", "ltrim", "rtrim", "strtolower",
    "strtoupper", "ucfirst", "lcfirst", "in_array", "array_keys",
    "array_values", "array_merge", "array_push", "array_pop",
    "array_shift", "array_unshift", "array_map", "array_filter",
    "array_reduce", "array_sum", "sort", "rsort", "asort", "arsort",
    "ksort", "usort", "is_array", "is_string", "is_int", "is_bool",
    "is_numeric", "is_null", "intval", "strval", "floatval",
    "json_encode", "json_decode", "preg_match", "preg_replace",
    "preg_split", "date", "time", "strtotime", "mktime",
    "file_get_contents", "file_put_contents", "file_exists", "is_dir",
    "is_file", "fopen", "fclose", "fread", "fwrite", "var_dump",
    "print_r"
)

/**
 * Whether the character at [at] can sit inside a PHP identifier: letters, digits,
 * underscore. A keyword only counts whole — 'echoing' must not
 * dye 'echo', 'format' must not dye 'for' — so the word reader
 * and the boundary check share this one definition. A variable
 * name uses the same characters after its '$'.
 */
private fun isPhpIdentifierChar(text: String, at: Int): Boolean =
    isIdentPartAt(text, at) || text[at] == '_'

/**
 * The end offset of the PHP open tag at [at], or -1 when there
 * is no open tag here: '<?php' in any case, or the short echo
 * tag '<?='. A bare '<?' is not an open tag — short tags are
 * off by default, and '<?xml' must not switch the file into
 * code mode. Returns the offset just past the tag.
 */
private fun phpOpenTagEnd(text: String, at: Int): Int {
    if (at + 1 >= text.length || text[at + 1] != '?') return -1
    if (text.regionMatches(at, "<?php", 0, 5, ignoreCase = true)) return at + 5
    if (at + 2 < text.length && text[at + 2] == '=') return at + 3
    return -1
}

/**
 * Scan one PHP double-quoted string starting at [start]: a
 * backslash escapes the next char, and the string may span
 * lines — a bare newline inside is just a newline, unlike Go.
 * The complex interpolation forms — a brace glued to a dollar
 * on either side — open a hole that is skipped whole by
 * [skipPhpHole] (v0.1.258), so a double-quoted key or call
 * argument inside the hole never ends the string early; the
 * simple dollar-name form needs no hole. An unclosed string
 * runs to the end of the file. Returns the offset just past
 * the string. [out] is null when the caller only wants to
 * skip past the string, for example inside a hole.
 */
private fun scanPhpDoubleString(
    text: String,
    start: Int,
    out: MutableList<PythonSpan>?,
    nest: Int,
    spanStart: Int = start
): Int {
    val n = text.length
    var j = start + 1
    while (j < n) {
        val c = text[j]
        if (c == '\\') {
            j += if (j + 1 < n) 2 else 1
            continue
        }
        if (c == '{' && j + 1 < n && text[j + 1] == '$') {
            j = skipPhpHole(text, j, nest + 1)
            continue
        }
        if (c == '$' && j + 1 < n && text[j + 1] == '{') {
            j = skipPhpHole(text, j + 1, nest + 1)
            continue
        }
        if (c == '"') {
            j++
            out?.add(PythonSpan(spanStart, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    out?.add(PythonSpan(spanStart, n, PythonSpanKind.String))
    return n
}

/**
 * Skip one PHP interpolation hole starting at the brace at
 * [braceAt] (v0.1.258): braces nest, and a string or a
 * comment inside is skipped whole, so a quote or a brace
 * inside one never ends the outer string early. No span is
 * added here: the outer string span covers the hole whole.
 * Returns the offset just past the closing brace, or the
 * end of the file when it never closes.
 */
private fun skipPhpHole(text: String, braceAt: Int, nest: Int): Int {
    val n = text.length
    var depth = 1
    var j = braceAt + 1
    while (j < n && depth > 0) {
        val c = text[j]
        when {
            // Past 64 levels the hole stops recursing into
            // nested strings and only counts braces, the
            // same cap as the other hole scanners
            // (v0.1.265 fuzz audit: PHP had no cap and a
            // deeply nested interpolation overflowed).
            c == '"' && nest <= 64 ->
                j = scanPhpDoubleString(text, j, null, nest)
            c == '\'' -> j = scanPhpSingleString(text, j, null)
            c == '/' && j + 1 < n && text[j + 1] == '*' ->
                j = scanPhpBlockComment(text, j, null)
            c == '/' && j + 1 < n && text[j + 1] == '/' -> {
                while (j < n && text[j] != '\n') j++
            }
            c == '#' && !(j + 1 < n && text[j + 1] == '[') -> {
                while (j < n && text[j] != '\n') j++
            }
            c == '{' -> {
                depth++
                j++
            }
            c == '}' -> {
                depth--
                j++
            }
            else -> j++
        }
    }
    return j
}

/**
 * Scan one PHP single-quoted string starting at [start]: only
 * a backslash-backslash and a backslash-quote are escapes —
 * a backslash before any other char is just a backslash, so
 * 'C:\temp' stays one string and never ends early. Like a
 * double-quoted string it may span lines. An unclosed string
 * runs to the end of the file. Returns the offset just past
 * the string.
 */
private fun scanPhpSingleString(
    text: String,
    start: Int,
    out: MutableList<PythonSpan>?,
    spanStart: Int = start
): Int {
    val n = text.length
    var j = start + 1
    while (j < n) {
        val c = text[j]
        if (c == '\\' && j + 1 < n &&
            (text[j + 1] == '\\' || text[j + 1] == '\'')
        ) {
            j += 2
            continue
        }
        if (c == '\'') {
            j++
            out?.add(PythonSpan(spanStart, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    out?.add(PythonSpan(spanStart, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one PHP block comment starting at the slash at [slashAt]:
 * unlike Rust, PHP block comments do NOT nest, so the first
 * closing mark ends the whole comment and whatever follows is
 * code again. An unclosed comment runs to the end of the file.
 * Returns the offset just past the comment.
 */
private fun scanPhpBlockComment(
    text: String,
    slashAt: Int,
    out: MutableList<PythonSpan>?
): Int {
    val n = text.length
    var j = slashAt + 2
    while (j < n) {
        if (text[j] == '*' && j + 1 < n && text[j + 1] == '/') {
            j += 2
            out?.add(PythonSpan(slashAt, j, PythonSpanKind.Comment))
            return j
        }
        j++
    }
    out?.add(PythonSpan(slashAt, n, PythonSpanKind.Comment))
    return n
}

/**
 * Scan one PHP heredoc starting at the first '<' of the opener
 * at [start]: an optional quote around the label, the label
 * itself, then a newline, then the body up to a line that
 * starts — after optional spaces — with the same label. The
 * closing label is the end of the span; a ';' after it is code
 * again, not string. A quoted label is a nowdoc, which dyes
 * the same green. An unclosed heredoc runs to the end of the
 * file. When the text after the opener is not a label followed
 * by a newline, this is not a heredoc at all: nothing is added
 * and [start] + 3 is returned, so a shift stays a shift.
 * Returns the offset just past the span, or [start] + 3 when
 * there is no heredoc here.
 */
private fun scanPhpHeredoc(
    text: String,
    start: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var j = start + 3
    var quote: Char? = null
    if (j < n && (text[j] == '\'' || text[j] == '"')) {
        quote = text[j]
        j++
    }
    if (j >= n || !(isIdentStartAt(text, j) || text[j] == '_')) return start + 3
    val labelStart = j
    while (j < n && isPhpIdentifierChar(text, j)) j++
    val label = text.substring(labelStart, j)
    if (quote != null) {
        if (j >= n || text[j] != quote) return start + 3
        j++
    }
    if (j >= n) {
        out.add(PythonSpan(start, n, PythonSpanKind.String))
        return n
    }
    if (text[j] == '\r') j++
    if (j >= n) {
        out.add(PythonSpan(start, n, PythonSpanKind.String))
        return n
    }
    if (text[j] != '\n') return start + 3
    var lineStart = j + 1
    while (lineStart < n) {
        var k = lineStart
        while (k < n && (text[k] == ' ' || text[k] == '\t')) k++
        if (k + label.length <= n &&
            text.regionMatches(k, label, 0, label.length) &&
            (k + label.length >= n || !isPhpIdentifierChar(text, k + label.length))
        ) {
            val end = k + label.length
            out.add(PythonSpan(start, end, PythonSpanKind.String))
            return end
        }
        var nl = k
        while (nl < n && text[nl] != '\n') nl++
        if (nl >= n) break
        lineStart = nl + 1
    }
    out.add(PythonSpan(start, n, PythonSpanKind.String))
    return n
}

/**
 * Highlight PHP source in one linear pass. A file starts in
 * HTML mode — plain text until an open tag — and an open tag
 * switches to code mode until the close tag switches back.
 * In code mode: strings and heredocs and comments first, then
 * '$' variables, then the close tag, then words looked up
 * case-insensitively in the keyword table. A keyword inside a
 * string or a comment is never dyed; a keyword inside a longer
 * identifier ('echoing', 'format') is never dyed; '$echo' is a
 * variable, not a keyword. Numbers stay plain — the colors are
 * provisional, copied from the Python set, until a screenshot
 * of MT opening a .php file says otherwise. A line comment
 * ends at the close tag as well as at the line break, and a
 * hash tight against a bracket is an attribute, not a
 * comment (v0.1.232).
 */
fun highlightPhp(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    var i = 0
    val n = text.length
    var inPhp = false
    while (i < n) {
        if (!inPhp) {
            val tagEnd = phpOpenTagEnd(text, i)
            if (tagEnd > 0) {
                out.add(PythonSpan(i, tagEnd, PythonSpanKind.Keyword))
                i = tagEnd
                inPhp = true
            } else {
                i++
            }
            continue
        }
        val c = text[i]
        when {
            c == '/' && i + 1 < n && text[i + 1] == '/' -> {
                // A line comment ends at the close tag too:
                // what follows it is HTML again (v0.1.232).
                var j = i
                while (j < n && text[j] != '\n' &&
                    !(text[j] == '?' && j + 1 < n && text[j + 1] == '>')
                ) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Comment))
                i = j
            }
            c == '#' && !(i + 1 < n && text[i + 1] == '[') -> {
                // A hash tight against a bracket opens an
                // attribute, not a comment (v0.1.232); the
                // close tag ends a hash comment like a slash
                // one.
                var j = i
                while (j < n && text[j] != '\n' &&
                    !(text[j] == '?' && j + 1 < n && text[j + 1] == '>')
                ) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Comment))
                i = j
            }
            c == '/' && i + 1 < n && text[i + 1] == '*' -> {
                i = scanPhpBlockComment(text, i, out)
            }
            c == '"' -> {
                i = scanPhpDoubleString(text, i, out, 0)
            }
            c == '\'' -> {
                i = scanPhpSingleString(text, i, out)
            }
            c == '<' && i + 2 < n && text[i + 1] == '<' && text[i + 2] == '<' -> {
                i = scanPhpHeredoc(text, i, out)
            }
            c == '$' && i + 1 < n &&
                (isIdentStartAt(text, i + 1) || text[i + 1] == '_') -> {
                var j = i + 1
                while (j < n && isPhpIdentifierChar(text, j)) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                i = j
            }
            c == '?' && i + 1 < n && text[i + 1] == '>' -> {
                out.add(PythonSpan(i, i + 2, PythonSpanKind.Keyword))
                i += 2
                inPhp = false
            }
            isIdentWordStartAt(text, i) -> {
                var j = i
                while (j < n && isPhpIdentifierChar(text, j)) j++
                val word = text.substring(i, j)
                if ((word == "b" || word == "B") && j < n &&
                    (text[j] == '"' || text[j] == '\'')
                ) {
                    // A binary string prefix dyes with the
                    // string (v0.1.282 affix audit).
                    i = if (text[j] == '"') {
                        scanPhpDoubleString(text, j, out, 0, i)
                    } else {
                        scanPhpSingleString(text, j, out, i)
                    }
                } else {
                    if (word.lowercase() in PHP_KEYWORDS) {
                        out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                    }
                    i = j
                }
            }
            else -> i++
        }
    }
    return out
}

/**
 * Swift keywords, as written — matching is case-sensitive,
 * unlike PHP, whose keywords do not care about case: 'Func'
 * and 'Let' are not keywords. Declaration keywords first,
 * then statements, then expressions and values, then the
 * contextual keywords that only mean something in their
 * position, and the common built-in types (Int, String,
 * Bool, Array, Dictionary, Set, Optional, Result and
 * friends, v0.1.237) on the Scala / Dart built-ins
 * precedent. A user type name stays black.
 */
private val SWIFT_KEYWORDS = SWIFT_REGEX_WORDS + SWIFT_MEDIASESSION_WORDS + setOf(
    "associatedtype", "class", "deinit", "enum", "extension",
    "fileprivate", "func", "import", "init", "inout",
    "internal", "let", "open", "operator", "private",
    "precedencegroup", "protocol", "public", "rethrows",
    "static", "struct", "subscript", "typealias", "var",
    "break", "case", "catch", "continue", "default",
    "defer", "do", "else", "fallthrough", "for", "guard",
    "if", "in", "repeat", "return", "throw", "switch",
    "where", "while", "as", "Any", "false", "is", "nil",
    "self", "Self", "super", "throws", "true", "try",
    "actor", "async", "await", "some", "any", "nonisolated",
    "each",
    "final", "lazy", "weak", "unowned", "override",
    "required", "convenience", "dynamic", "indirect",
    "mutating", "nonmutating", "optional", "get", "set",
    "willSet", "didSet", "infix", "postfix", "prefix",
    "macro", "package", "isolated", "distributed", "sending",
    "Array", "Bool", "Character", "Data", "Date",
    "Dictionary", "Double", "Error", "Float", "Int",
    "Int8", "Int16", "Int32", "Int64", "Never", "Optional",
    "Result", "Set", "String", "UInt", "UInt8", "UInt16",
    "UInt32", "UInt64", "URL", "Void"
,
    // v0.1.238 built-in functions
    "print", "debugPrint",
    "fatalError", "precondition", "preconditionFailure",
    "assertionFailure", "assert", "readLine", "stride", "zip",
    "repeatElement", "swap", "abs", "min", "max",
    // v0.1.251 async audit: concurrency types, the same
    // class as Result and Date above
    "Task", "MainActor", "AsyncStream"
)

/**
 * Whether the character at [at] can sit inside a Swift identifier: letters, digits,
 * underscore. A keyword only counts whole — 'functional' must not
 * dye 'func', 'variable' must not dye 'var' — so the word reader
 * and the boundary check share this one definition.
 */
private fun isSwiftIdentifierChar(text: String, at: Int): Boolean =
    isIdentPartAt(text, at) || text[at] == '_'

/**
 * The offset just past the interpolation opened by the '(' at
 * [openAt], or the end of the file when it never closes: parens
 * are counted, so nested calls stay inside, and a string inside
 * the interpolation is skipped whole — a paren inside that
 * string is not a paren at all. A comment inside is skipped
 * whole too (v0.1.248): a line comment runs to its line end
 * and a block comment nests, so a paren or a quote inside
 * either never ends the hole or the string early. No span is
 * added here: the outer string span covers the interpolation
 * whole.
 */
private fun scanSwiftInterpolation(text: String, openAt: Int, nest: Int): Int {
    val n = text.length
    var depth = 1
    var j = openAt + 1
    while (j < n) {
        val c = text[j]
        when {
            c == '/' && j + 1 < n && text[j + 1] == '/' -> {
                while (j < n && text[j] != '\n') j++
            }
            c == '/' && j + 1 < n && text[j + 1] == '*' -> {
                j = scanSwiftBlockComment(text, j, null)
            }
            c == '\\' -> j += if (j + 1 < n) 2 else 1
            c == '(' -> {
                depth++
                j++
            }
            c == ')' -> {
                depth--
                j++
                if (depth == 0) return j
            }
            c == '"' && nest <= 64 -> j = scanSwiftNestedString(text, j, nest)
            c == '#' && nest <= 64 -> {
                // A raw string or an extended regex inside
                // the hole (v0.1.258) is skipped whole, so
                // a quote inside one never ends the outer
                // string early; a bare hash is walked past.
                // A hash run that opens neither a raw
                // string nor an extended regex is jumped
                // whole (v0.1.265 fuzz audit): counting
                // the run again per hash was quadratic.
                var runEnd = j
                while (runEnd < n && text[runEnd] == '#') runEnd++
                val next = if (runEnd < n && text[runEnd] == '"') {
                    scanSwiftRawString(text, j, null, nest)
                } else {
                    j
                }
                j = when {
                    next != j -> next
                    runEnd < n && text[runEnd] == '/' ->
                        skipSwiftExtendedRegex(text, j)
                    else -> runEnd
                }
            }
            c == '/' && slashStartsLiteral(text, j, setOf("return")) ->
                j = skipSlashLiteral(text, j, false)
            else -> j++
        }
    }
    return n
}

/**
 * Skip one extended regex literal starting at the hash at
 * [start] (v0.1.258): hashes, a slash, the pattern, then a
 * slash and the same number of hashes. A backslash escapes
 * the next character. No span is added — a regex inside an
 * interpolation hole stays inside the outer string span,
 * and a regex in plain code is not dyed either. Returns
 * the offset just past the literal, or the end of the
 * file when it never closes.
 */
private fun skipSwiftExtendedRegex(text: String, start: Int): Int {
    val n = text.length
    var hashes = 0
    var j = start
    while (j < n && text[j] == '#') {
        hashes++
        j++
    }
    j++
    while (j < n) {
        if (text[j] == '\\') {
            j += 2
            continue
        }
        if (text[j] == '/') {
            var seen = 0
            var m = j + 1
            while (seen < hashes && m < n && text[m] == '#') {
                seen++
                m++
            }
            if (seen == hashes) return m
        }
        j++
    }
    return n
}

/**
 * Skip a string starting at the quote at [start] without adding
 * a span — the outer string span covers it whole. A triple-quoted
 * string is skipped by [scanSwiftNestedMultiline]; a single-line
 * one ends at its closing quote or at the end of its line, and
 * an interpolation inside it is skipped by
 * [scanSwiftInterpolation]. Returns the offset just past the
 * string, or the end of the file.
 */
private fun scanSwiftNestedString(text: String, start: Int, nest: Int): Int {
    val n = text.length
    if (text.startsWith("\"\"\"", start)) return scanSwiftNestedMultiline(text, start, nest)
    var j = start + 1
    while (j < n) {
        val c = text[j]
        if (c == '\n' || c == '\r') return j
        if (c == '\\' && j + 1 < n && text[j + 1] == '(') {
            j = scanSwiftInterpolation(text, j + 1, nest + 1)
            continue
        }
        if (c == '\\') {
            j += if (j + 1 < n) 2 else 1
            continue
        }
        if (c == '"') return j + 1
        j++
    }
    return n
}

/**
 * Skip a triple-quoted string starting at [start] without adding
 * a span — the outer string span covers it whole. It may span
 * lines, and an interpolation inside it is skipped by
 * [scanSwiftInterpolation]. Returns the offset just past the
 * closing triple quote, or the end of the file.
 */
private fun scanSwiftNestedMultiline(text: String, start: Int, nest: Int): Int {
    val n = text.length
    var j = start + 3
    while (j < n) {
        val c = text[j]
        if (c == '\\' && j + 1 < n && text[j + 1] == '(') {
            j = scanSwiftInterpolation(text, j + 1, nest + 1)
            continue
        }
        if (c == '\\') {
            j += if (j + 1 < n) 2 else 1
            continue
        }
        if (text.startsWith("\"\"\"", j)) return j + 3
        j++
    }
    return n
}

/**
 * Scan one Swift single-line string starting at [start]: a
 * backslash escapes the next char, and a backslash-paren opens
 * an interpolation that stays inside the green span — see
 * [scanSwiftInterpolation]. A single-line string may not hold a
 * bare newline, so an unclosed string ends at the end of its
 * line, unlike PHP; the next line dyes as code again. An
 * unclosed string at the end of the file runs to the end of
 * the file. Returns the offset just past the string.
 */
private fun scanSwiftString(
    text: String,
    start: Int,
    out: MutableList<PythonSpan>,
    nest: Int
): Int {
    val n = text.length
    var j = start + 1
    while (j < n) {
        val c = text[j]
        if (c == '\n' || c == '\r') {
            out.add(PythonSpan(start, j, PythonSpanKind.String))
            return j
        }
        if (c == '\\' && j + 1 < n && text[j + 1] == '(') {
            j = scanSwiftInterpolation(text, j + 1, nest + 1)
            continue
        }
        if (c == '\\') {
            j += if (j + 1 < n) 2 else 1
            continue
        }
        if (c == '"') {
            j++
            out.add(PythonSpan(start, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    out.add(PythonSpan(start, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one Swift triple-quoted string starting at [start]: it
 * may span lines, and an interpolation inside it stays inside
 * the green span — see [scanSwiftInterpolation]. An unclosed
 * string runs to the end of the file. Returns the offset just
 * past the string.
 */
private fun scanSwiftMultilineString(
    text: String,
    start: Int,
    out: MutableList<PythonSpan>,
    nest: Int
): Int {
    val n = text.length
    var j = start + 3
    while (j < n) {
        val c = text[j]
        if (c == '\\' && j + 1 < n && text[j + 1] == '(') {
            j = scanSwiftInterpolation(text, j + 1, nest + 1)
            continue
        }
        if (c == '\\') {
            j += if (j + 1 < n) 2 else 1
            continue
        }
        if (text.startsWith("\"\"\"", j)) {
            j += 3
            out.add(PythonSpan(start, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    out.add(PythonSpan(start, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one Swift block comment starting at the slash at
 * [slashAt]: unlike Java, Go and PHP, Swift block comments DO
 * nest, like Rust — the nesting depth is counted, and only the
 * closing mark that brings the depth back to zero ends the
 * comment. An unclosed comment runs to the end of the file.
 * Returns the offset just past the comment. [out] is null when
 * the caller only wants to skip past the comment, for example
 * inside an interpolation hole (v0.1.248).
 */
private fun scanSwiftBlockComment(
    text: String,
    slashAt: Int,
    out: MutableList<PythonSpan>?
): Int {
    val n = text.length
    var depth = 1
    var j = slashAt + 2
    while (j < n) {
        if (text[j] == '/' && j + 1 < n && text[j + 1] == '*') {
            depth++
            j += 2
            continue
        }
        if (text[j] == '*' && j + 1 < n && text[j + 1] == '/') {
            depth--
            j += 2
            if (depth == 0) {
                out?.add(PythonSpan(slashAt, j, PythonSpanKind.Comment))
                return j
            }
            continue
        }
        j++
    }
    out?.add(PythonSpan(slashAt, n, PythonSpanKind.Comment))
    return n
}

/**
 * Scan one Swift raw string starting at the first '#' at
 * [start] (v0.1.231): one or more hashes, then a quote —
 * or three quotes for the multiline form — and the same
 * number of hashes after the closing quote ends it, so a
 * bare quote inside is just text. Interpolation in a raw
 * string takes the hashes too — a backslash, the same number
 * of hashes and a paren — and the whole hole is skipped
 * (v0.1.248), so a closing mark inside a comment in the hole
 * never ends the string early; it stays inside the one span
 * either way. Returns the offset just past the
 * string, or [start] unchanged when no quote follows the
 * hashes. An unclosed raw string runs to the end of its
 * line (single-line form) or the end of the file.
 */
private fun scanSwiftRawString(
    text: String,
    start: Int,
    out: MutableList<PythonSpan>?,
    nest: Int
): Int {
    val n = text.length
    var hashes = 0
    var j = start
    while (j < n && text[j] == '#') {
        hashes++
        j++
    }
    if (j >= n || text[j] != '"') return start
    val multiline = text.startsWith("\"\"\"", j)
    j += if (multiline) 3 else 1
    while (j < n) {
        val c = text[j]
        if (!multiline && (c == '\n' || c == '\r')) {
            out?.add(PythonSpan(start, j, PythonSpanKind.String))
            return j
        }
        if (c == '\\') {
            var seen = 0
            var m = j + 1
            while (seen < hashes && m < n && text[m] == '#') {
                seen++
                m++
            }
            if (seen == hashes && m < n && text[m] == '(') {
                j = scanSwiftInterpolation(text, m, nest + 1)
                continue
            }
        }
        if (c == '"') {
            var k = j
            while (k < n && text[k] == '"') k++
            val quotes = k - j
            if (multiline && quotes < 3) {
                j = k
                continue
            }
            val quoteEnd = if (multiline) j + 3 else j + 1
            var seen = 0
            var m = quoteEnd
            while (seen < hashes && m < n && text[m] == '#') {
                seen++
                m++
            }
            if (seen == hashes) {
                out?.add(PythonSpan(start, m, PythonSpanKind.String))
                return m
            }
            j = k
            continue
        }
        j++
    }
    out?.add(PythonSpan(start, n, PythonSpanKind.String))
    return n
}

/** Words after which a '/' starts a Swift regex. */
private val SWIFT_SLASH_WORDS = setOf("return", "case")

/**
 * Whether an extended regex literal starts at the hash
 * at [start] (v0.1.260): one or more hashes, then a
 * slash. The plain form needs no such check — the slash
 * branch in the main scan takes it.
 */
private fun swiftExtendedRegexAt(text: String, start: Int): Boolean {
    var j = start
    while (j < text.length && text[j] == '#') j++
    return j > start && j < text.length && text[j] == '/'
}

/**
 * Highlight Swift source in one linear pass: comments and
 * strings first, then '@' attributes and '#' directives, then
 * words looked up case-sensitively in the keyword table. A
 * keyword inside a string or a comment is never dyed; a
 * keyword inside a longer identifier ('functional',
 * 'variable') is never dyed. A '?' or '!' is punctuation and
 * stays plain — an optional type or a forced unwrap never
 * breaks the word next to it. Numbers stay plain — the colors
 * are provisional, copied from the Python set, until a
 * screenshot of MT opening a .swift file says otherwise.
 * Regex literals are skipped whole but not dyed, the
 * same ruling as JavaScript (v0.1.260 regex audit: the
 * plain and extended forms used to leak keyword dye and
 * a quote inside one swallowed the rest of the line);
 * a slash after a value is still division.
 */
fun highlightSwift(text: String): List<PythonSpan> {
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
                i = scanSwiftBlockComment(text, i, out)
            }
            c == '/' && slashStartsLiteral(
                text, i, SWIFT_SLASH_WORDS
            ) -> {
                i = skipSlashLiteral(text, i, false)
            }
            c == '"' && text.startsWith("\"\"\"", i) -> {
                i = scanSwiftMultilineString(text, i, out, 0)
            }
            c == '"' -> {
                i = scanSwiftString(text, i, out, 0)
            }
            c == '@' && i + 1 < n &&
                (isIdentStartAt(text, i + 1) || text[i + 1] == '_') -> {
                var j = i + 1
                while (j < n && isSwiftIdentifierChar(text, j)) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                i = j
            }
            c == '#' -> {
                // The whole hash run is read once
                // (v0.1.265 fuzz audit): recounting it
                // per hash made a long run of hashes
                // quadratic. A run before a quote is a
                // raw string, before a slash an extended
                // regex, before a word the last hash
                // dyes with the directive word, and any
                // other run is jumped whole.
                var runEnd = i
                while (runEnd < n && text[runEnd] == '#') runEnd++
                if (runEnd < n && text[runEnd] == '"') {
                    i = scanSwiftRawString(text, i, out, 0)
                } else if (runEnd < n && text[runEnd] == '/') {
                    i = skipSwiftExtendedRegex(text, i)
                } else if (runEnd < n &&
                    (isIdentStartAt(text, runEnd) ||
                        text[runEnd] == '_')
                ) {
                    var j = runEnd
                    while (j < n && isSwiftIdentifierChar(text, j)) j++
                    out.add(
                        PythonSpan(runEnd - 1, j, PythonSpanKind.Keyword)
                    )
                    i = j
                } else {
                    i = runEnd
                }
            }
            isIdentWordStartAt(text, i) -> {
                var j = i
                while (j < n && isSwiftIdentifierChar(text, j)) j++
                val word = text.substring(i, j)
                if (word in SWIFT_KEYWORDS) {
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
 * Ruby reserved words, as written — matching is case-sensitive,
 * unlike PHP, whose keywords do not care about case: 'Def'
 * and 'Class' are constants, not keywords. 'defined' is the
 * word the reader sees for 'defined?' — the '?' is punctuation
 * and stays plain.
 */
private val RUBY_KEYWORDS = setOf(
    "alias", "and", "begin", "BEGIN", "break", "case", "class",
    "def", "defined", "do", "else", "elsif", "end", "END",
    "ensure", "false", "for", "if", "in", "module", "next",
    "nil", "not", "or", "redo", "rescue", "retry", "return",
    "self", "super", "then", "true", "undef", "unless",
    "until", "when", "while", "yield",
    "__FILE__", "__LINE__", "__ENCODING__"
)

/**
 * Common Kernel / Module methods MT would dye with the keywords
 * (require is named in the brief; the rest follow the Go
 * built-ins precedent — a missing name just stays black, it
 * never dyes wrong). These are not reserved words: user code
 * may define its own 'puts', but the stock ones dye teal.
 */
private val RUBY_BUILTINS = RUBY_REGEX_TYPE_WORDS +
    RUBY_CHR_WORDS + setOf(
    "require", "require_relative", "include", "extend",
    "attr_reader", "attr_writer", "attr_accessor",
    "puts", "print", "p", "raise", "lambda", "proc",
    "Array", "Class", "Float", "Hash", "Integer", "Module",
    "Numeric", "Object", "String", "Symbol"
,
    // v0.1.238 built-in functions
    "at_exit", "autoload",
    "binding", "block_given", "caller", "chomp", "chop", "eval",
    "exec", "exit", "fork", "gets", "load", "loop", "printf", "putc",
    "rand", "readline", "readlines", "sleep", "spawn", "sprintf",
    "srand", "system", "warn",
    // v0.1.250 macro audit: metaprogramming methods, the
    // same class as include and extend above
    "prepend", "refine", "using", "define_method",
    "define_singleton_method", "alias_method",
    "instance_eval", "class_eval", "module_eval",
    "instance_exec", "class_exec", "module_exec",
    // v0.1.251 async audit: concurrency core classes, the
    // same class as Array and Hash above
    "Fiber", "Thread", "Mutex", "Queue",
    // v0.1.252 error audit: core exception classes, the
    // same class as Array and Hash above
    "StandardError", "Exception", "RuntimeError",
    "ArgumentError", "TypeError", "KeyError", "IndexError",
    "IOError", "NameError", "NoMethodError",
    "ZeroDivisionError",
    // v0.1.253 class audit: visibility declaration
    // methods, the same class as attr_accessor above
    "private", "protected", "public", "module_function",
    "private_class_method", "public_class_method",
    "private_constant", "public_constant", "attr",
    // v0.1.256 control audit: the non-local jump
    // pair, the same Kernel class as loop and
    // raise above
    "throw", "catch"
)

/**
 * Whether the character at [at] can sit inside a Ruby identifier: letters, digits,
 * underscore. A keyword only counts whole — 'define' must not
 * dye 'def', 'endif' must not dye 'end' — so the word reader
 * and the boundary check share this one definition. A trailing
 * '?' / '!' / '=' belongs to a method name ('empty?', 'save!'),
 * not to the word, so it is not an identifier char here.
 */
private fun isRubyIdentifierChar(text: String, at: Int): Boolean =
    isIdentPartAt(text, at) || text[at] == '_'

/**
 * The offset just past the interpolation opened by the '{' at
 * [openAt], or the end of the file when it never closes: braces
 * are counted, so nested calls stay inside, and a string inside
 * the interpolation is skipped whole — a brace inside that
 * string is not a brace at all. A hash comment inside is
 * skipped whole too (v0.1.248), so a brace or a quote inside
 * it never ends the hole or the string early; the hash only
 * counts as a comment when a blank or a separator stands
 * before it or a blank or a line end after it, so a hash
 * glued between letters inside a regex stays regex text.
 * No span is added here: the outer string span covers the
 * interpolation whole.
 */
private fun scanRubyInterpolation(text: String, openAt: Int, nest: Int): Int {
    val n = text.length
    var depth = 1
    var j = openAt + 1
    while (j < n) {
        val c = text[j]
        when {
            c == '#' && (j == openAt + 1 ||
                text[j - 1] == ' ' || text[j - 1] == '\t' ||
                text[j - 1] == '\n' || text[j - 1] == '{' ||
                text[j - 1] == '(' || text[j - 1] == ',' ||
                j + 1 >= n || text[j + 1] == ' ' ||
                text[j + 1] == '\t' || text[j + 1] == '\n' ||
                text[j + 1] == '\r') -> {
                while (j < n && text[j] != '\n') j++
            }
            c == '\\' -> j += if (j + 1 < n) 2 else 1
            c == '{' -> {
                depth++
                j++
            }
            c == '}' -> {
                depth--
                j++
                if (depth == 0) return j
            }
            c == '"' && nest <= 64 -> j = scanRubyNestedString(text, j, nest)
            c == '\'' -> j = scanRubyNestedSingleString(text, j)
            c == '`' && nest <= 64 -> j = scanRubyNestedBacktick(text, j, nest)
            c == '/' && nest <= 64 &&
                slashStartsLiteral(text, j, RUBY_REGEX_WORDS) ->
                j = skipRubyRegex(text, j, nest)
            c == '%' && nest <= 64 -> {
                // A percent literal inside the hole
                // (v0.1.258) is skipped whole, so a quote
                // or a brace inside one never ends the
                // outer string early; a modulo percent is
                // walked past one char at a time. The
                // nest depth carries through (v0.1.265
                // fuzz audit: resetting it let percent
                // literals nest past the 64 cap and
                // overflow the stack).
                val sink = ArrayList<PythonSpan>()
                val next = scanRubyPercentLiteral(text, j, sink, nest)
                j = if (next == j) j + 1 else next
            }
            else -> j++
        }
    }
    return n
}

/**
 * Skip a double-quoted string starting at the quote at [start]
 * without adding a span — the outer string span covers it whole.
 * It may span lines, and an interpolation inside it is skipped
 * by [scanRubyInterpolation]. Returns the offset just past the
 * string, or the end of the file.
 */
private fun scanRubyNestedString(text: String, start: Int, nest: Int): Int {
    val sink = ArrayList<PythonSpan>()
    return scanRubyDoubleString(text, start, sink, nest)
}

/**
 * Skip a single-quoted string starting at the quote at [start]
 * without adding a span — the outer string span covers it whole.
 * It may span lines, and it never interpolates, so '#{' inside
 * it is just text. Returns the offset just past the string, or
 * the end of the file.
 */
private fun scanRubyNestedSingleString(text: String, start: Int): Int {
    val sink = ArrayList<PythonSpan>()
    return scanRubySingleString(text, start, sink)
}

/**
 * Skip a backtick command string starting at the backtick at
 * [start] without adding a span — the outer string span covers
 * it whole. It may span lines, and an interpolation inside it
 * is skipped by [scanRubyInterpolation]. Returns the offset
 * just past the string, or the end of the file.
 */
private fun scanRubyNestedBacktick(text: String, start: Int, nest: Int): Int {
    val sink = ArrayList<PythonSpan>()
    return scanRubyBacktick(text, start, sink, nest)
}

/**
 * Scan one Ruby double-quoted string starting at [start]: a
 * backslash escapes the next char, and a hash-brace opens an
 * interpolation that stays inside the green span — see
 * [scanRubyInterpolation]. Unlike Swift and Go, a Ruby string
 * may hold a bare newline, so an unclosed string runs to the
 * end of the file, like PHP. Returns the offset just past the
 * string.
 */
private fun scanRubyDoubleString(
    text: String,
    start: Int,
    out: MutableList<PythonSpan>,
    nest: Int
): Int {
    val n = text.length
    var j = start + 1
    while (j < n) {
        val c = text[j]
        if (c == '\\') {
            j += if (j + 1 < n) 2 else 1
            continue
        }
        if (c == '#' && j + 1 < n && text[j + 1] == '{') {
            j = scanRubyInterpolation(text, j + 1, nest + 1)
            continue
        }
        if (c == '"') {
            j++
            out.add(PythonSpan(start, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    out.add(PythonSpan(start, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one Ruby single-quoted string starting at [start]: only
 * backslash-backslash and backslash-quote are real escapes, but
 * skipping backslash-plus-next-char gives the same span either
 * way. It never interpolates, so '#{' inside it is just text.
 * It may span lines, like the double-quoted one. An unclosed
 * string runs to the end of the file. Returns the offset just
 * past the string.
 */
private fun scanRubySingleString(
    text: String,
    start: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var j = start + 1
    while (j < n) {
        val c = text[j]
        if (c == '\\') {
            j += if (j + 1 < n) 2 else 1
            continue
        }
        if (c == '\'') {
            j++
            out.add(PythonSpan(start, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    out.add(PythonSpan(start, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one Ruby backtick command string starting at [start]: it
 * behaves like a double-quoted string — escapes and
 * interpolations stay inside the green span — and it may span
 * lines. An unclosed string runs to the end of the file.
 * Returns the offset just past the string.
 */
private fun scanRubyBacktick(
    text: String,
    start: Int,
    out: MutableList<PythonSpan>,
    nest: Int
): Int {
    val n = text.length
    var j = start + 1
    while (j < n) {
        val c = text[j]
        if (c == '\\') {
            j += if (j + 1 < n) 2 else 1
            continue
        }
        if (c == '#' && j + 1 < n && text[j + 1] == '{') {
            j = scanRubyInterpolation(text, j + 1, nest + 1)
            continue
        }
        if (c == '`') {
            j++
            out.add(PythonSpan(start, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    out.add(PythonSpan(start, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one Ruby percent literal starting at the '%' at [start]:
 * '%w' / '%W' / '%q' / '%Q' / '%i' / '%I' / '%s' / '%x' /
 * '%r', or a bare '%' which is '%Q'. Bracket delimiters nest
 * ('%w[a [b] c]' is one span); other delimiters pair with
 * themselves. '%Q', '%W', '%I', '%x' and '%r' interpolate —
 * an interpolation inside them is skipped by
 * [scanRubyInterpolation], so a delimiter inside it does not
 * end the literal early. '%i' / '%I' / '%s' dye keyword teal
 * (they are symbols); '%r' is a regex and is skipped whole
 * with no span, the same ruling as the slash form (v0.1.239
 * operator audit: the percent form used to leak keyword
 * dye from inside, and '%I' was not recognized at all);
 * the rest dye string green. Returns [start] unchanged when
 * this is not a literal at all: '%' followed by a space or
 * an operator is modulo, '%=' is modulo-assign, and a '%'
 * glued to an identifier on its left ('a%w[x]') is modulo
 * too — a literal only stands where a value may start. An
 * unclosed literal runs to the end of the file.
 */
private fun scanRubyPercentLiteral(
    text: String,
    start: Int,
    out: MutableList<PythonSpan>,
    nest: Int
): Int {
    val n = text.length
    // A literal only stands where a value may start: glued to
    // an identifier, a closing bracket or a '?' / '!' on its
    // left, '%' is the modulo operator ('a%w[x]', 'x % y').
    if (start > 0) {
        val prev = text[start - 1]
        if (isIdentPartAt(text, start - 1) || prev == '_' ||
            prev == '?' ||
            prev == '!' || prev == ')' || prev == ']' || prev == '}') {
            return start
        }
    }
    var j = start + 1
    var letter = 'Q'
    if (j < n) {
        val c = text[j]
        if (c == 'w' || c == 'W' || c == 'q' || c == 'Q' ||
            c == 'i' || c == 'I' || c == 's' || c == 'x' ||
            c == 'r') {
            letter = c
            j++
        }
    }
    if (j >= n) return start
    val open = text[j]
    // The delimiter is a non-alphanumeric, non-underscore char
    // that is not '=' (modulo-assign) and not whitespace.
    if (isIdentPartAt(text, j) || open == '_' || open == '=' ||
        open.isWhitespace()) {
        return start
    }
    val close: Char = when (open) {
        '(' -> ')'
        '[' -> ']'
        '{' -> '}'
        '<' -> '>'
        else -> open
    }
    val paired = close != open
    val interpolates = letter == 'Q' || letter == 'W' ||
        letter == 'I' || letter == 'x' || letter == 'r'
    val dyes = letter != 'r'
    val kind = if (letter == 'i' || letter == 'I' ||
        letter == 's') {
        PythonSpanKind.Keyword
    } else {
        PythonSpanKind.String
    }
    var depth = 1
    var k = j + 1
    while (k < n) {
        val c = text[k]
        if (c == '\\') {
            k += if (k + 1 < n) 2 else 1
            continue
        }
        if (interpolates && c == '#' && k + 1 < n && text[k + 1] == '{') {
            k = scanRubyInterpolation(text, k + 1, nest + 1)
            continue
        }
        if (paired) {
            if (c == open) {
                depth++
                k++
                continue
            }
            if (c == close) {
                depth--
                k++
                if (depth == 0) {
                    if (dyes) out.add(PythonSpan(start, k, kind))
                    return k
                }
                continue
            }
        } else if (c == close) {
            k++
            if (dyes) out.add(PythonSpan(start, k, kind))
            return k
        }
        k++
    }
    if (dyes) out.add(PythonSpan(start, n, kind))
    return n
}

/**
 * Scan one Ruby heredoc starting at the first '<' at [start]:
 * '<<IDENT', '<<-IDENT', '<<~IDENT' or a quoted delimiter.
 * The opener dyes as a string span of its own, so code after it
 * on the same line ('foo(<<~EOS, bar)') still dyes as code;
 * the content and the terminator line dye as a second string
 * span starting on the next line. A '<<' terminator must stand
 * at column zero; '<<-' and '<<~' allow an indented terminator.
 * Returns [start] unchanged when this is not a heredoc at all:
 * glued to an identifier on its left ('arr<<item') or followed
 * by a space, '<<' is the left shift operator. An unterminated
 * heredoc runs to the end of the file.
 */
private fun scanRubyHeredoc(
    text: String,
    start: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    // Glued to an identifier, a closing bracket or a '?' / '!'
    // on its left, '<<' is the left shift operator ('arr<<item',
    // '1 << 2'), not a heredoc.
    if (start > 0) {
        val prev = text[start - 1]
        if (isIdentPartAt(text, start - 1) || prev == '_' ||
            prev == '?' ||
            prev == '!' || prev == ')' || prev == ']' || prev == '}') {
            return start
        }
    }
    var j = start + 2
    var indented = false
    if (j < n && (text[j] == '-' || text[j] == '~')) {
        indented = true
        j++
    }
    if (j >= n) return start
    val delimiter: String
    val delimiterEnd: Int
    if (text[j] == '"' || text[j] == '\'') {
        val quote = text[j]
        var k = j + 1
        while (k < n && text[k] != quote) k++
        if (k >= n) return start
        delimiter = text.substring(j + 1, k)
        delimiterEnd = k + 1
    } else {
        if (!isIdentWordStartAt(text, j)) return start
        var k = j
        while (k < n && isRubyIdentifierChar(text, k)) k++
        delimiter = text.substring(j, k)
        delimiterEnd = k
    }
    if (delimiter.isEmpty()) return start
    out.add(PythonSpan(start, delimiterEnd, PythonSpanKind.String))
    // Content starts on the next line.
    var lineStart = delimiterEnd
    while (lineStart < n && text[lineStart] != '\n') lineStart++
    if (lineStart >= n) return n
    lineStart++
    var lineEnd = lineStart
    while (lineEnd < n) {
        var e = lineEnd
        while (e < n && text[e] != '\n') e++
        val line = text.substring(lineEnd, e)
        val isTerminator = if (indented) {
            line.trim() == delimiter
        } else {
            line.trimEnd('\r') == delimiter
        }
        if (isTerminator) {
            out.add(PythonSpan(lineStart, e, PythonSpanKind.String))
            return e
        }
        lineEnd = e + 1
    }
    // An opener whose line is the last line of the file
    // has no content at all: no empty span (v0.1.245).
    if (lineStart < n) {
        out.add(PythonSpan(lineStart, n, PythonSpanKind.String))
    }
    return n
}

/**
 * Scan one Ruby embedded-document comment starting at the '='
 * at [start]: '=begin' at the start of a line, through the
 * line starting with '=end'. Both markers only count at column
 * zero — an indented '=begin' is a syntax error in real Ruby.
 * An unclosed block runs to the end of the file. Returns the
 * offset just past the comment.
 */
private fun scanRubyBeginEndComment(
    text: String,
    start: Int,
    out: MutableList<PythonSpan>
): Int {
    val n = text.length
    var lineEnd = start
    while (lineEnd < n) {
        var e = lineEnd
        while (e < n && text[e] != '\n') e++
        val line = text.substring(lineEnd, e)
        if (line.startsWith("=end") &&
            (line.length == 4 || !isRubyIdentifierChar(line, 4))) {
            out.add(PythonSpan(start, e, PythonSpanKind.Comment))
            return e
        }
        lineEnd = e + 1
    }
    out.add(PythonSpan(start, n, PythonSpanKind.Comment))
    return n
}

/**
 * Whether the line starting at [start] is Ruby's data-section
 * marker (v0.1.232): the marker word alone on its line, with
 * only blanks after it. Everything from the marker to the
 * end of the file is data, not code.
 */
private fun isRubyEndMarker(text: String, start: Int): Boolean {
    if (!text.startsWith("__END__", start)) return false
    var k = start + 7
    while (k < text.length && text[k] != '\n') {
        if (text[k] != ' ' && text[k] != '\t' && text[k] != '\r') {
            return false
        }
        k++
    }
    return true
}

/**
 * Whether the ':' at [at] starts a Ruby symbol: the next char
 * is a letter, an underscore or a quote — a digit cannot start
 * a symbol (':2' is a syntax error, and 'cond ? 1 :2' is a
 * ternary, not a symbol) — and the char before it is
 * not an identifier char (a hash label 'name:' has the colon
 * after the name), not a second ':' (the '::' scope operator),
 * and not '?' / '$' / '@'. A ':' followed by a space is the
 * ternary colon, not a symbol.
 */
private fun isRubySymbolColon(text: String, at: Int): Boolean {
    if (at + 1 >= text.length) return false
    val next = text[at + 1]
    if ((!isIdentStartAt(text, at + 1) && next != '_') &&
        next != '"' && next != '\'') {
        return false
    }
    if (at == 0) return true
    val prev = text[at - 1]
    return !isIdentPartAt(text, at - 1) && prev != '_' &&
        prev != ':' &&
        prev != '?' && prev != '$' && prev != '@'
}

/**
 * Highlight Ruby source in one linear pass: comments and
 * strings first, then symbols and '@' / '$' variables, then
 * words looked up case-sensitively in the keyword and built-in
 * tables. A keyword inside a string or a comment is never
 * dyed; a keyword inside a longer identifier ('define',
 * 'endif') is never dyed. A symbol, an instance variable, a
 * class variable and a global variable dye keyword teal — the
 * colors are provisional, copied from the Python set, until a
 * screenshot of MT opening a .rb file says otherwise. Numbers
 * stay plain, and a regex stays plain too — it cannot be told
 * apart from division. The data section after the end marker
 * dyes Comment whole to the end of the file (v0.1.232).
 */
/**
 * Skip one Ruby regex literal starting at the '/' at
 * [slashAt] (v0.1.231): skipped whole so a quote inside it
 * never starts a string that swallows the rest of the
 * line, but not dyed — its color waits for an MT
 * screenshot, the same ruling as JavaScript. A backslash
 * escapes the next char, a bracket class runs to its own
 * closing bracket, an interpolation hole is skipped by
 * [scanRubyInterpolation], and the modifiers after the
 * closer are part of the literal. It may span lines —
 * a Ruby regex can hold a newline, and the x modifier
 * form is written across lines on purpose (v0.1.260
 * regex audit: the second line used to leak keyword
 * dye, and a quote there swallowed the rest of the
 * file). Character classes nest, so their depth is
 * counted. When it never closes, this was a division
 * and [slashAt] + 1 comes back. The scan caps at 2048
 * chars (v0.1.240), like the JavaScript slash literal;
 * past the cap the literal is taken to run at least to
 * the cap position and that position comes back, never
 * [slashAt] + 1 — a failure return there made the caller
 * retry at every slash, each retry recursing into the
 * next hole, and a line of nested regex holes froze
 * the editor (v0.1.265 fuzz audit).
 */
private fun skipRubyRegex(text: String, slashAt: Int, nest: Int): Int {
    val n = text.length
    var j = slashAt + 1
    var depth = 0
    while (j < n && j - slashAt <= 2048) {
        val c = text[j]
        if (c == '\\') {
            j += 2
            continue
        }
        if (c == '#' && j + 1 < n && text[j + 1] == '{') {
            j = scanRubyInterpolation(text, j + 1, nest + 1)
            continue
        }
        if (c == '[') depth++
        if (c == ']' && depth > 0) depth--
        if (c == '/' && depth == 0) {
            j++
            while (j < n && text[j] in 'a'..'z') j++
            return j
        }
        j++
    }
    // Cap exceeded (or a hole jumped past it): the literal
    // runs at least this far; returning slashAt + 1 here
    // would make every nested retry rescan (v0.1.265).
    return if (j - slashAt > 2048) minOf(j, n) else slashAt + 1
}

/** Words after which a '/' starts a Ruby regex. */
private val RUBY_REGEX_WORDS = setOf(
    "return", "when", "if", "unless", "while", "until",
    "and", "or", "not", "then", "do",
    // v0.1.260 regex audit: a regex handed to one of
    // these without parentheses is an argument, not a
    // division — the keyword inside it leaked dye
    "puts", "print", "p", "gsub", "sub", "match",
    "scan", "split"
)

fun highlightRuby(text: String): List<PythonSpan> {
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
            c == '=' && (i == 0 || text[i - 1] == '\n') &&
                text.startsWith("=begin", i) &&
                (i + 6 >= n || !isRubyIdentifierChar(text, i + 6)) -> {
                i = scanRubyBeginEndComment(text, i, out)
            }
            c == '_' && (i == 0 || text[i - 1] == '\n') &&
                isRubyEndMarker(text, i) -> {
                out.add(PythonSpan(i, n, PythonSpanKind.Comment))
                i = n
            }
            c == '"' -> {
                i = scanRubyDoubleString(text, i, out, 0)
            }
            c == '\'' -> {
                i = scanRubySingleString(text, i, out)
            }
            c == '`' -> {
                i = scanRubyBacktick(text, i, out, 0)
            }
            c == '/' &&
                slashStartsLiteral(text, i, RUBY_REGEX_WORDS) -> {
                i = skipRubyRegex(text, i, 0)
            }
            c == '%' -> {
                val next = scanRubyPercentLiteral(text, i, out, 0)
                i = if (next == i) i + 1 else next
            }
            c == '<' && i + 1 < n && text[i + 1] == '<' -> {
                val next = scanRubyHeredoc(text, i, out)
                i = if (next == i) i + 1 else next
            }
            c == ':' && isRubySymbolColon(text, i) -> {
                var j = i + 1
                if (text[j] == '"' || text[j] == '\'') {
                    val quote = text[j]
                    j++
                    while (j < n) {
                        if (text[j] == '\\') {
                            j += if (j + 1 < n) 2 else 1
                            continue
                        }
                        if (text[j] == quote) {
                            j++
                            break
                        }
                        j++
                    }
                } else {
                    while (j < n && isRubyIdentifierChar(text, j)) j++
                }
                if (j < n && (text[j] == '?' || text[j] == '!' || text[j] == '=')) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                i = j
            }
            c == '@' && i + 1 < n &&
                ((isIdentStartAt(text, i + 1) || text[i + 1] == '_') ||
                    (text[i + 1] == '@' && i + 2 < n &&
                        (isIdentStartAt(text, i + 2) || text[i + 2] == '_'))) -> {
                // '@@var' is a class variable — check the double
                // '@' first, or it would split into '@' + '@var'.
                var j = i + 1
                if (text[j] == '@') j++
                j++
                while (j < n && isRubyIdentifierChar(text, j)) j++
                out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                i = j
            }
            c == '$' -> {
                var j = i + 1
                if (j < n && (isIdentStartAt(text, j) || text[j] == '_')) {
                    j++
                    while (j < n && isRubyIdentifierChar(text, j)) j++
                } else if (j < n && text[j].isDigit()) {
                    while (j < n && text[j].isDigit()) j++
                } else if (j + 1 < n && text[j] == '-' &&
                    (isIdentPartAt(text, j + 1))) {
                    // '$-w' and friends: a dash plus one letter.
                    j += 2
                } else if (j < n && (text[j] == '!' || text[j] == '@' ||
                    text[j] == '&' || text[j] == '`' || text[j] == '\'' ||
                    text[j] == '~' || text[j] == '=' || text[j] == '/' ||
                    text[j] == '\\' || text[j] == ',' || text[j] == ';' ||
                    text[j] == '.' || text[j] == '<' || text[j] == '>' ||
                    text[j] == '_' || text[j] == '*' || text[j] == '+' ||
                    text[j] == '?' || text[j] == ':' || text[j] == '"' ||
                    text[j] == '$')) {
                    // A one-char punctuation global: '$!', '$@',
                    // '$?', '$~', '$&', '$`', "$'", '$=', '$/',
                    // '$\', '$,', '$;', '$.', '$<', '$>', '$_',
                    // '$*', '$+', '$:', '$"', '$$'.
                    j++
                } else {
                    j = i
                }
                if (j > i) {
                    out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                    i = j
                } else {
                    i++
                }
            }
            isIdentWordStartAt(text, i) -> {
                var j = i
                while (j < n && isRubyIdentifierChar(text, j)) j++
                val word = text.substring(i, j)
                if (word in RUBY_KEYWORDS || word in RUBY_BUILTINS) {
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
 * Lua reserved words, as written — matching is case-sensitive:
 * 'Local', 'Function' and 'True' are plain variable names, not
 * keywords. 'goto' is a keyword in Lua 5.2 and later.
 */
private val LUA_KEYWORDS = setOf(
    "and", "break", "do", "else", "elseif", "end", "false",
    "for", "function", "goto", "if", "in", "local", "nil",
    "not", "or", "repeat", "return", "then", "true",
    "until", "while"
)

/**
 * Common Lua built-ins MT would dye with the keywords (require is
 * named in the brief; the rest follow the Go built-ins precedent
 * — a missing name just stays black, it never dyes wrong). These
 * are not reserved words: user code may define its own 'print',
 * but the stock ones dye teal.
 */
private val LUA_BUILTINS = LUA_COLLECTION_WORDS +
    LUA_CHR_WORDS + setOf(
    "require", "print", "pairs", "ipairs", "tostring",
    "tonumber", "type", "pcall", "xpcall", "error", "assert",
    "select", "next", "rawget", "rawset", "rawequal", "rawlen",
    "setmetatable", "getmetatable", "load", "loadfile", "dofile",
    "collectgarbage", "_G", "_VERSION"
,
    // v0.1.238 built-in functions
    "warn",
    // v0.1.251 async audit: the coroutine library head;
    // its fields stay plain like math.floor
    "coroutine"
)

/**
 * Whether the character at [at] can sit inside a Lua identifier: letters, digits,
 * underscore. A keyword only counts whole — 'localize' must not
 * dye 'local', 'endif' must not dye 'end' — so the word reader
 * and the boundary check share this one definition.
 */
private fun isLuaIdentifierChar(text: String, at: Int): Boolean =
    isIdentPartAt(text, at) || text[at] == '_'

/**
 * The level of the long bracket opening at [openAt], or -1 when
 * there is no long bracket there: '[' followed by zero or more
 * '=' and then '['. The level is the whole point: a level-2
 * opener only closes at a level-2 closer, so a level-1 closer
 * inside it is just text.
 */
private fun luaLongBracketLevel(text: String, openAt: Int): Int {
    if (openAt >= text.length || text[openAt] != '[') return -1
    var j = openAt + 1
    var level = 0
    while (j < text.length && text[j] == '=') {
        level++
        j++
    }
    if (j < text.length && text[j] == '[') return level
    return -1
}

/**
 * The offset just past the long-bracket closer of [level]
 * starting the search at [from], or -1 when it never closes:
 * ']' followed by exactly [level] '=' and then ']'. A closer
 * with the wrong number of '=' does not count, so the search
 * steps one char at a time and re-checks every ']'.
 */
private fun luaLongBracketClose(text: String, from: Int, level: Int): Int {
    val n = text.length
    var j = from
    while (j < n) {
        if (text[j] == ']') {
            var k = j + 1
            var eq = 0
            while (k < n && text[k] == '=') {
                eq++
                k++
            }
            if (eq == level && k < n && text[k] == ']') return k + 1
        }
        j++
    }
    return -1
}

/**
 * Scan one Lua long string starting at the '[' at [start]: the
 * opener is '[' plus '=' times the level plus '['. It may span
 * lines, and a keyword or a comment opener inside it is just
 * text. A long string never nests — the first closer of the
 * right level ends it. An unclosed one runs to the end of the
 * file. Returns [start] unchanged when this is not a long
 * string at all.
 */
private fun scanLuaLongString(
    text: String,
    start: Int,
    out: MutableList<PythonSpan>
): Int {
    val level = luaLongBracketLevel(text, start)
    if (level < 0) return start
    val n = text.length
    val close = luaLongBracketClose(text, start + 2 + level, level)
    if (close < 0) {
        out.add(PythonSpan(start, n, PythonSpanKind.String))
        return n
    }
    out.add(PythonSpan(start, close, PythonSpanKind.String))
    return close
}

/**
 * Scan one Lua long comment starting at the first '-' at
 * [start]: '--' followed by a long bracket. It may span lines,
 * and a quote or a keyword inside it is just text. Only the
 * closer of the same level ends it. An unclosed one runs to the
 * end of the file. Returns [start] unchanged when this is not
 * a long comment at all — '--' followed by anything else is a
 * line comment, and '---' followed by a bracket is one too,
 * because the third '-' is not part of the opener.
 */
private fun scanLuaLongComment(
    text: String,
    start: Int,
    out: MutableList<PythonSpan>
): Int {
    val level = luaLongBracketLevel(text, start + 2)
    if (level < 0) return start
    val n = text.length
    val close = luaLongBracketClose(text, start + 4 + level, level)
    if (close < 0) {
        out.add(PythonSpan(start, n, PythonSpanKind.Comment))
        return n
    }
    out.add(PythonSpan(start, close, PythonSpanKind.Comment))
    return close
}

/**
 * Scan one Lua short string starting at the quote at [start]:
 * a backslash escapes the next char, so an escaped quote does
 * not end it early. Unlike Ruby and PHP, a Lua short string
 * cannot hold a bare newline — an unclosed one ends at the
 * line end, like Swift and Go, and the next line dyes as code
 * again. Returns the offset just past the string, or the end
 * of the line when it never closes on this line.
 */
private fun scanLuaShortString(
    text: String,
    start: Int,
    out: MutableList<PythonSpan>
): Int {
    val quote = text[start]
    val n = text.length
    var j = start + 1
    while (j < n) {
        val c = text[j]
        if (c == '\n' || c == '\r') {
            out.add(PythonSpan(start, j, PythonSpanKind.String))
            return j
        }
        if (c == '\\') {
            // The z escape skips every following blank,
            // newlines included (v0.1.246): the string
            // continues on the next line, it does not end
            // at the line break the escape jumped over.
            if (j + 1 < n && text[j + 1] == 'z') {
                j += 2
                while (j < n && text[j].isWhitespace()) j++
            } else {
                j += if (j + 1 < n) 2 else 1
            }
            continue
        }
        if (c == quote) {
            j++
            out.add(PythonSpan(start, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    out.add(PythonSpan(start, n, PythonSpanKind.String))
    return n
}

/**
 * Highlight Lua source in one linear pass: long strings and
 * long comments first, then short strings, then line comments,
 * then words looked up case-sensitively in the keyword and
 * built-in tables. A keyword inside a string or a comment is
 * never dyed; a keyword inside a longer identifier ('localize',
 * 'endif') is never dyed. Numbers stay plain, and the '..'
 * concat, the '...' vararg, '//', '~=' and '::' labels stay
 * plain punctuation. The z escape in a short string skips
 * every following blank, newlines included (v0.1.246), so
 * the string continues on the next line. The colors are
 * provisional, copied from the Python set, until a
 * screenshot of MT opening a .lua file says otherwise.
 */
fun highlightLua(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    var i = 0
    val n = text.length
    while (i < n) {
        val c = text[i]
        when {
            c == '-' && i + 1 < n && text[i + 1] == '-' -> {
                val long = scanLuaLongComment(text, i, out)
                if (long == i) {
                    var j = i
                    while (j < n && text[j] != '\n') j++
                    out.add(PythonSpan(i, j, PythonSpanKind.Comment))
                    i = j
                } else {
                    i = long
                }
            }
            c == '"' || c == '\'' -> {
                i = scanLuaShortString(text, i, out)
            }
            c == '[' -> {
                val next = scanLuaLongString(text, i, out)
                i = if (next == i) i + 1 else next
            }
            isIdentWordStartAt(text, i) -> {
                var j = i
                while (j < n && isLuaIdentifierChar(text, j)) j++
                val word = text.substring(i, j)
                // v0.1.255 variable audit: the declaration
                // attributes dye only inside their angle
                // brackets; as plain variable names the
                // same words stay plain, they are not
                // reserved words in Lua.
                var attr = false
                if (word == "const" || word == "close") {
                    var b = i - 1
                    while (b >= 0 && (text[b] == ' ' ||
                            text[b] == '\t')) b--
                    var f = j
                    while (f < n && (text[f] == ' ' ||
                            text[f] == '\t')) f++
                    attr = b >= 0 && text[b] == '<' &&
                        f < n && text[f] == '>'
                }
                if (attr || word in LUA_KEYWORDS ||
                    word in LUA_BUILTINS
                ) {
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
 * C# reserved words, as written — matching is case-sensitive:
 * 'using1', 'format', 'className' are plain identifiers, not
 * keywords. 'var', 'async', 'await', 'get', 'set' and 'value'
 * are contextual keywords, dyed with the reserved words on
 * the Go built-ins precedent, and so are the
 * pattern combinators 'and', 'or', 'not' and the guard
 * 'when' (v0.1.247), and the common
 * PascalCase type names (String, Object, List, Dictionary,
 * Task and friends, v0.1.237) — a missing name just stays
 * black, it never dyes wrong.
 */
private val CSHARP_KEYWORDS = CSHARP_COLLECTION_WORDS +
    CSHARP_REGEX_WORDS + CSHARP_MEDIASESSION_WORDS + setOf(
    "abstract", "as", "base", "bool", "break", "byte",
    "case", "catch", "char", "checked", "class", "const",
    "continue", "decimal", "default", "delegate", "do",
    "double", "else", "enum", "event", "explicit", "extern",
    "false", "finally", "fixed", "float", "for", "foreach",
    "goto", "if", "implicit", "in", "int", "interface",
    "internal", "is", "lock", "long", "namespace", "new",
    "null", "object", "operator", "out", "override", "params",
    "private", "protected", "public", "readonly", "ref",
    "return", "sbyte", "sealed", "short", "sizeof",
    "stackalloc", "static", "string", "struct", "switch",
    "this", "throw", "true", "try", "typeof", "uint",
    "ulong", "unchecked", "unsafe", "ushort", "using",
    "virtual", "void", "volatile", "while",
    "var", "async", "await", "get", "set", "value",
    "record", "init", "required", "file", "scoped", "partial",
    "yield", "where", "dynamic", "nameof", "global",
    "unmanaged", "notnull", "allows",
    "when", "and", "or", "not",
    "Action", "Boolean", "Byte", "Char", "DateTime",
    "Decimal", "Dictionary", "Double", "Exception", "Func",
    "Guid", "HashSet", "IEnumerable", "Int32", "Int64",
    "List", "Object", "String", "Task", "Type",
    // v0.1.251 async audit: async stream and value task
    // types, the same class as Task and IEnumerable above
    "IAsyncEnumerable", "IAsyncEnumerator", "ValueTask",
    // v0.1.252 error audit: common exception types, the
    // same class as Exception above
    "ArgumentException", "ArgumentNullException",
    "InvalidOperationException", "NullReferenceException",
    "IOException", "NotImplementedException",
    "FormatException",
    // v0.1.257 import audit: the extern alias
    // contextual word, the same class as file,
    // scoped and global above
    "alias"
)

/**
 * Whether the character at [at] can sit inside a C# identifier: letters, digits,
 * underscore. A keyword only counts whole — 'using1' must not
 * dye 'using', 'className' must not dye 'class' — so the word
 * reader and the boundary check share this one definition.
 */
private fun isCSharpIdentifierChar(text: String, at: Int): Boolean =
    isIdentPartAt(text, at) || text[at] == '_'

/** Whether [c] is a hex digit, for the backslash-u and backslash-x escapes. */
private fun isCSharpHexDigit(c: Char): Boolean =
    c in '0'..'9' || c in 'a'..'f' || c in 'A'..'F'

/**
 * Scan one C# character literal starting at the quote at
 * [start]: one char, or one escape — backslash-n and friends
 * are two chars, backslash-u takes four hex digits,
 * backslash-U takes eight, backslash-x takes one to four.
 * A literal with more than one char in it, like two letters
 * in a row, is not a character literal at all: no span is
 * added and [start] comes back unchanged, so the caller just
 * steps past the quote. [out] is null when the caller only
 * wants to skip past the literal, for example inside an
 * interpolation hole.
 */
private fun scanCSharpChar(
    text: String,
    start: Int,
    out: MutableList<PythonSpan>?
): Int {
    val n = text.length
    var j = start + 1
    if (j >= n) return start
    if (text[j] == '\\') {
        if (j + 1 >= n) return start
        when (text[j + 1]) {
            'u' -> {
                if (j + 6 >= n) return start
                j += 6
            }
            'U' -> {
                if (j + 10 >= n) return start
                j += 10
            }
            'x' -> {
                var k = j + 2
                var digits = 0
                while (k < n && digits < 4 && isCSharpHexDigit(text[k])) {
                    k++
                    digits++
                }
                if (digits == 0) return start
                j = k
            }
            else -> j += 2
        }
    } else {
        if (text[j] == '\n' || text[j] == '\r') return start
        j++
    }
    if (j < n && text[j] == '\'') {
        out?.add(PythonSpan(start, j + 1, PythonSpanKind.String))
        return j + 1
    }
    return start
}

/**
 * Scan one C# block comment starting at the slash at
 * [slashAt]: unlike Rust and Swift, C# block comments do NOT
 * nest — the first closer ends it, and the code after it dyes
 * as code again. An unclosed comment runs to the end of the
 * file. Returns the offset just past the comment. [out] is
 * null when the caller only wants to skip past the comment,
 * for example inside an interpolation hole.
 */
private fun scanCSharpBlockComment(
    text: String,
    slashAt: Int,
    out: MutableList<PythonSpan>?
): Int {
    val n = text.length
    var j = slashAt + 2
    while (j + 1 < n) {
        if (text[j] == '*' && text[j + 1] == '/') {
            out?.add(PythonSpan(slashAt, j + 2, PythonSpanKind.Comment))
            return j + 2
        }
        j++
    }
    out?.add(PythonSpan(slashAt, n, PythonSpanKind.Comment))
    return n
}

/**
 * The offset just past the interpolation hole opened by the
 * run of [dollars] braces at [openAt], or the end of the file
 * when it never closes: plain braces are counted one by one,
 * so an object initializer or an array initializer inside the
 * hole stays inside, and a string or a character literal or a
 * comment inside the hole is skipped whole — a brace inside
 * one of those is not a brace at all. No span is added here:
 * the outer string span covers the hole whole. The hole opens
 * with [dollars] braces but closes on the first single brace
 * that brings the depth back to zero, which is exactly right
 * whenever the braces inside are balanced — the leftover
 * braces of a multi-brace closer are plain string text after
 * the hole.
 */
private fun skipCSharpHole(text: String, openAt: Int, dollars: Int, nest: Int): Int {
    val n = text.length
    var depth = 1
    var j = openAt + dollars
    while (j < n) {
        val c = text[j]
        when {
            c == '/' && j + 1 < n && text[j + 1] == '/' -> {
                while (j < n && text[j] != '\n') j++
            }
            c == '/' && j + 1 < n && text[j + 1] == '*' -> {
                j = scanCSharpBlockComment(text, j, null)
            }
            nest <= 64 &&
                (c == '"' || c == '$' || c == '@') -> {
                val next = scanCSharpStringAt(text, j, null, nest)
                j = when {
                    next != j -> next
                    // A dollar run that opens no string
                    // is jumped whole (v0.1.265 fuzz
                    // audit): recounting it per dollar
                    // was quadratic.
                    c == '$' -> {
                        var k = j
                        while (k < n && text[k] == '$') k++
                        k
                    }
                    else -> j + 1
                }
            }
            c == '\'' -> {
                val next = scanCSharpChar(text, j, null)
                j = if (next == j) j + 1 else next
            }
            c == '{' -> {
                depth++
                j++
            }
            c == '}' -> {
                depth--
                j++
                if (depth == 0) return j
            }
            else -> j++
        }
    }
    return n
}

/**
 * Scan one C# quoted string starting at the quote at
 * [quoteAt]: a plain string, a verbatim string, or an
 * interpolated one, decided by [dollars] and [verbatim].
 * A backslash escapes the next char, except in a verbatim
 * string where it is plain text and a doubled quote is the
 * escape instead. A plain or interpolated string may not hold
 * a bare newline, so an unclosed one ends at the end of its
 * line, like Swift and Go; a verbatim string may span lines.
 * In an interpolated string a hole opens where the braces
 * say so — with one dollar, a doubled brace is a literal
 * brace and a single brace opens a hole; with more dollars
 * a run shorter than the dollar count is literal text and a
 * run of exactly that many opens a hole — and the hole is
 * skipped by [skipCSharpHole], so a quote inside it never
 * ends the string early. An unclosed string runs to the end
 * of the file, or to the end of its line when it may not span
 * lines. Returns the offset just past the string. [out] is
 * null when the caller only wants to skip past the string,
 * for example inside an interpolation hole.
 */
private fun scanCSharpQuotedString(
    text: String,
    prefixStart: Int,
    quoteAt: Int,
    dollars: Int,
    verbatim: Boolean,
    out: MutableList<PythonSpan>?,
    nest: Int
): Int {
    val n = text.length
    var j = quoteAt + 1
    while (j < n) {
        val c = text[j]
        if ((c == '\n' || c == '\r') && !verbatim) {
            out?.add(PythonSpan(prefixStart, j, PythonSpanKind.String))
            return j
        }
        if (c == '\\' && !verbatim) {
            j += if (j + 1 < n) 2 else 1
            continue
        }
        if (c == '"' && verbatim) {
            if (j + 1 < n && text[j + 1] == '"') {
                j += 2
                continue
            }
            j++
            out?.add(PythonSpan(prefixStart, j, PythonSpanKind.String))
            return j
        }
        if (c == '"') {
            j++
            out?.add(PythonSpan(prefixStart, j, PythonSpanKind.String))
            return j
        }
        if (c == '{' && dollars > 0) {
            var k = j
            while (k < n && text[k] == '{') k++
            val run = k - j
            if (dollars == 1) {
                if (run >= 2) {
                    j += 2
                    continue
                }
                j = skipCSharpHole(text, j, dollars, nest + 1)
                continue
            }
            if (run < dollars) {
                j = k
                continue
            }
            if (run == dollars) {
                j = skipCSharpHole(text, j, dollars, nest + 1)
                continue
            }
            j = k
            continue
        }
        j++
    }
    out?.add(PythonSpan(prefixStart, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one C# raw string starting at the first quote at
 * [quoteAt]: three or more quotes open it, and the same
 * number closes it — a shorter run of quotes inside is just
 * content, so a three-quote string can hold a double quote
 * and a four-quote string can hold a triple quote. Backslashes
 * are plain text here, there is no escape. A raw string may
 * span lines. In an interpolated raw string a hole opens
 * where the braces say so — a run shorter than [dollars] is
 * literal text, a run of exactly that many opens a hole, and
 * a longer run is invalid code that the compiler rejects, so
 * it is just skipped to stay in sync. An unclosed raw string
 * runs to the end of the file. Returns the offset just past
 * the string. [out] is null when the caller only wants to
 * skip past the string, for example inside an interpolation
 * hole.
 */
private fun scanCSharpRawString(
    text: String,
    prefixStart: Int,
    quoteAt: Int,
    dollars: Int,
    out: MutableList<PythonSpan>?,
    nest: Int
): Int {
    val n = text.length
    var quotes = 0
    var j = quoteAt
    while (j < n && text[j] == '"') {
        quotes++
        j++
    }
    while (j < n) {
        val c = text[j]
        if (c == '{' && dollars > 0) {
            var k = j
            while (k < n && text[k] == '{') k++
            val run = k - j
            if (run < dollars) {
                j = k
                continue
            }
            if (run == dollars) {
                j = skipCSharpHole(text, j, dollars, nest + 1)
                continue
            }
            j = k
            continue
        }
        if (c == '"') {
            var k = j
            while (k < n && text[k] == '"') k++
            if (k - j >= quotes) {
                val end = j + quotes
                out?.add(PythonSpan(prefixStart, end, PythonSpanKind.String))
                return end
            }
            j = k
            continue
        }
        j++
    }
    out?.add(PythonSpan(prefixStart, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one C# string starting at [start]: the prefix decides
 * the kind — no prefix is a plain string, a dollar prefix
 * (one or more) makes it interpolated, an at-sign makes it
 * verbatim, and either order of the two works. A run of
 * three or more quotes is a raw string, anything else is a
 * quoted string. Returns [start] unchanged when there is no
 * string at [start] at all — a lone dollar or at-sign, or an
 * at-sign followed by a word instead of a quote. [out] is
 * null when the caller only wants to skip past the string,
 * for example inside an interpolation hole.
 */
private fun scanCSharpStringAt(
    text: String,
    start: Int,
    out: MutableList<PythonSpan>?,
    nest: Int
): Int {
    val n = text.length
    var j = start
    var dollars = 0
    var verbatim = false
    when (text[j]) {
        '$' -> {
            while (j < n && text[j] == '$') {
                dollars++
                j++
            }
            if (j < n && text[j] == '@') {
                verbatim = true
                j++
            }
        }
        '@' -> {
            verbatim = true
            j++
            while (j < n && text[j] == '$') {
                dollars++
                j++
            }
        }
        '"' -> {
        }
        else -> return start
    }
    if (j >= n || text[j] != '"') return start
    if (text.startsWith("\"\"\"", j)) {
        return scanCSharpRawString(text, start, j, dollars, out, nest)
    }
    return scanCSharpQuotedString(text, start, j, dollars, verbatim, out, nest)
}

/**
 * Highlight C# source in one linear pass: strings first
 * (plain, verbatim, interpolated, raw — see
 * [scanCSharpStringAt]), then character literals, then line
 * and block comments (block comments do not nest), then
 * at-sign identifiers, which are skipped whole so the keyword
 * after the at-sign never dyes, then words looked up
 * case-sensitively in the keyword table. A keyword inside a
 * string or a comment is never dyed; a keyword inside a
 * longer identifier ('using1', 'className') is never dyed.
 * Numbers stay plain, and the '=>' , '?.' , '??' , '==' ,
 * '!=' , '&&' , '||' , '++' , '--' operators stay plain
 * punctuation — the colors are provisional, copied from the
 * Python set, until a screenshot of MT opening a .cs file
 * says otherwise.
 */
fun highlightCSharp(text: String): List<PythonSpan> {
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
                i = scanCSharpBlockComment(text, i, out)
            }
            c == '"' || c == '$' || c == '@' -> {
                val next = scanCSharpStringAt(text, i, out, 0)
                if (next == i) {
                    if (c == '@' && i + 1 < n && isIdentWordStartAt(text, i + 1)) {
                        var j = i + 1
                        while (j < n && isCSharpIdentifierChar(text, j)) j++
                        i = j
                    } else if (c == '$') {
                        // A dollar run that opens no
                        // string is jumped whole
                        // (v0.1.265 fuzz audit):
                        // recounting it per dollar was
                        // quadratic.
                        var j = i
                        while (j < n && text[j] == '$') j++
                        i = j
                    } else {
                        i++
                    }
                } else {
                    i = next
                }
            }
            c == '\'' -> {
                val next = scanCSharpChar(text, i, out)
                i = if (next == i) i + 1 else next
            }
            isIdentWordStartAt(text, i) -> {
                var j = i
                while (j < n && isCSharpIdentifierChar(text, j)) j++
                val word = text.substring(i, j)
                if (word in CSHARP_KEYWORDS) {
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
 * Dart keywords: the reserved words, the contextual keywords
 * that only mean something in their own position (async, await,
 * get, set, late, required, covariant, sealed, base, interface,
 * deferred, show, hide, on, sync, when, of is NOT one — there
 * is no 'of' in Dart), and the built-in types (int, double,
 * num, bool, String, List, Map, Set, Object, Future, Iterable,
 * dynamic, Function), dyed with the reserved words on the Go
 * built-ins precedent. 'type' is NOT a Dart word at all — it
 * is a common variable name — so it stays out of this table
 * and stays black. A missing name just stays black, it never
 * dyes wrong.
 */
private val DART_KEYWORDS = DART_REGEX_WORDS + DART_MEDIASESSION_WORDS + setOf(
    "abstract", "as", "assert", "async", "await",
    "base", "break", "case", "catch", "class",
    "const", "continue", "covariant", "default",
    "deferred", "do", "dynamic", "else", "enum",
    "export", "extends", "extension", "external",
    "factory", "false", "final", "finally", "for",
    "Function", "get", "hide", "if", "implements",
    "import", "in", "interface", "is", "late",
    "library", "mixin", "new", "null", "on",
    "operator", "part", "required", "rethrow",
    "return", "sealed", "set", "show", "static",
    "super", "switch", "sync", "this", "throw",
    "true", "try", "typedef", "var", "void",
    "when", "while", "with", "yield",
    "int", "double", "num", "bool", "String",
    "List", "Map", "Set", "Object", "Future", "Iterable",
    "Never", "BigInt", "DateTime", "Duration", "FutureOr",
    "Null", "Record", "Stream", "Symbol", "Type", "Uri"
,
    // v0.1.238 built-in functions
    "print", "identical",
    // v0.1.251 async audit: async types, the same class
    // as Future and Stream above
    "Completer", "StreamController",
    // v0.1.252 error audit: exception types, the same
    // class as Future and Stream above
    "Exception", "Error", "FormatException", "StateError",
    "ArgumentError", "RangeError"
)

/**
 * Whether the character at [at] can sit inside a Dart identifier: letters,
 * digits, underscore, and the dollar sign — a dollar is a
 * legal identifier character in Dart ('$foo' compiles), so
 * the word reader must take it as part of the word, or the
 * keyword after it ('$class') would dye on its own. A
 * keyword only counts whole — 'classic' must not dye
 * 'class', 'variable' must not dye 'var' — so the word
 * reader and the boundary check share this one definition.
 */
private fun isDartIdentifierChar(text: String, at: Int): Boolean =
    isIdentPartAt(text, at) || text[at] == '_' ||
        text[at] == '$'

/**
 * Scan one Dart block comment starting at the slash at
 * [slashAt]: unlike C#, Go and Java, Dart block comments DO
 * nest — the first closer only ends the innermost comment,
 * like Rust and Swift — so the depth is counted, and the
 * comment only ends when the depth comes back to zero. An
 * unclosed comment runs to the end of the file. Returns the
 * offset just past the comment. [out] is null when the
 * caller only wants to skip past the comment, for example
 * inside an interpolation hole.
 */
private fun scanDartBlockComment(
    text: String,
    slashAt: Int,
    out: MutableList<PythonSpan>?
): Int {
    val n = text.length
    var depth = 1
    var j = slashAt + 2
    while (j + 1 < n) {
        if (text[j] == '/' && text[j + 1] == '*') {
            depth++
            j += 2
            continue
        }
        if (text[j] == '*' && text[j + 1] == '/') {
            depth--
            j += 2
            if (depth == 0) {
                out?.add(PythonSpan(slashAt, j, PythonSpanKind.Comment))
                return j
            }
            continue
        }
        j++
    }
    out?.add(PythonSpan(slashAt, n, PythonSpanKind.Comment))
    return n
}

/**
 * The offset just past the interpolation hole opened by the
 * brace at [openAt], or the end of the file when it never
 * closes: plain braces are counted one by one, so an object
 * literal or a map literal inside the hole stays inside,
 * and a string or a comment inside the hole is skipped
 * whole — a quote or a brace inside one of those is not a
 * brace at all. No span is added here: the outer string
 * span covers the hole whole. A bare dollar is never a hole:
 * only a dollar followed by a brace opens one, and a dollar
 * followed by anything else is either a variable
 * interpolation ('$name', plain string text as far as the
 * scanner cares) or invalid code — either way the string
 * scanner just walks past it.
 */
private fun skipDartHole(text: String, openAt: Int, nest: Int): Int {
    val n = text.length
    var depth = 1
    var j = openAt + 1
    while (j < n) {
        val c = text[j]
        when {
            c == '/' && j + 1 < n && text[j + 1] == '/' -> {
                while (j < n && text[j] != '\n') j++
            }
            c == '/' && j + 1 < n && text[j + 1] == '*' -> {
                j = scanDartBlockComment(text, j, null)
            }
            nest <= 64 &&
                (c == '"' || c == '\'' || c == 'r') -> {
                val next = scanDartStringAt(text, j, null, nest)
                j = if (next == j) j + 1 else next
            }
            c == '{' -> {
                depth++
                j++
            }
            c == '}' -> {
                depth--
                j++
                if (depth == 0) return j
            }
            else -> j++
        }
    }
    return n
}

/**
 * Scan one Dart single-line string starting at the quote at
 * [quoteAt]: a plain string, or a raw one when [raw] is
 * true. A backslash escapes the next char, except in a raw
 * string where it is plain text and a dollar is plain text
 * too — a raw string never interpolates. A plain string
 * interpolates: a dollar followed by a brace opens a hole,
 * skipped by [skipDartHole], so a quote inside it never
 * ends the string early; a dollar followed by an identifier
 * is a variable interpolation and needs no special handling
 * here, the string just runs on to its closing quote. A
 * single-line string may not hold a bare newline, so an
 * unclosed one ends at the end of its line, like C#, Swift
 * and Go. An unclosed string runs to the end of the file,
 * or to the end of its line. Returns the offset just past
 * the string. [out] is null when the caller only wants to
 * skip past the string, for example inside an interpolation
 * hole.
 */
private fun scanDartQuotedString(
    text: String,
    prefixStart: Int,
    quoteAt: Int,
    quote: Char,
    raw: Boolean,
    out: MutableList<PythonSpan>?,
    nest: Int
): Int {
    val n = text.length
    var j = quoteAt + 1
    while (j < n) {
        val c = text[j]
        if (c == '\n' || c == '\r') {
            out?.add(PythonSpan(prefixStart, j, PythonSpanKind.String))
            return j
        }
        if (c == '\\' && !raw) {
            j += if (j + 1 < n) 2 else 1
            continue
        }
        if (c == quote) {
            j++
            out?.add(PythonSpan(prefixStart, j, PythonSpanKind.String))
            return j
        }
        if (c == '$' && !raw && j + 1 < n && text[j + 1] == '{') {
            j = skipDartHole(text, j + 1, nest + 1)
            continue
        }
        j++
    }
    out?.add(PythonSpan(prefixStart, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one Dart triple-quoted string starting at the first
 * quote at [quoteAt]: three quotes open it, and the same
 * three close it — a shorter run of quotes inside is just
 * content, so a triple-quoted string can hold a single or a
 * double quote. Backslashes escape the next char, except in
 * a raw string where they are plain text. A triple-quoted
 * string may span lines, and it interpolates the same way
 * a single-line string does when it is not raw — a dollar
 * followed by a brace opens a hole, skipped by
 * [skipDartHole]. An unclosed triple-quoted string runs to
 * the end of the file. Returns the offset just past the
 * string. [out] is null when the caller only wants to skip
 * past the string, for example inside an interpolation hole.
 */
private fun scanDartTripleString(
    text: String,
    prefixStart: Int,
    quoteAt: Int,
    quote: Char,
    raw: Boolean,
    out: MutableList<PythonSpan>?,
    nest: Int
): Int {
    val n = text.length
    var j = quoteAt + 3
    while (j < n) {
        val c = text[j]
        if (c == '\\' && !raw) {
            j += if (j + 1 < n) 2 else 1
            continue
        }
        if (c == quote) {
            var k = j
            while (k < n && text[k] == quote) k++
            if (k - j >= 3) {
                val end = j + 3
                out?.add(PythonSpan(prefixStart, end, PythonSpanKind.String))
                return end
            }
            j = k
            continue
        }
        if (c == '$' && !raw && j + 1 < n && text[j + 1] == '{') {
            j = skipDartHole(text, j + 1, nest + 1)
            continue
        }
        j++
    }
    out?.add(PythonSpan(prefixStart, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one Dart string starting at [start]: the prefix
 * decides the kind — an 'r' right against the quote makes
 * it raw, and a run of three quotes makes it triple-quoted,
 * anything else is a plain single-line string. Returns
 * [start] unchanged when there is no string at [start] at
 * all — a lone 'r', or an 'r' followed by something other
 * than a quote. [out] is null when the caller only wants to
 * skip past the string, for example inside an interpolation
 * hole.
 */
private fun scanDartStringAt(
    text: String,
    start: Int,
    out: MutableList<PythonSpan>?,
    nest: Int
): Int {
    val n = text.length
    var j = start
    var raw = false
    if (text[j] == 'r' && j + 1 < n &&
        (text[j + 1] == '\'' || text[j + 1] == '"')
    ) {
        raw = true
        j++
    } else if (text[j] != '\'' && text[j] != '"') {
        return start
    }
    val quote = text[j]
    if (j + 2 < n && text[j + 1] == quote && text[j + 2] == quote) {
        return scanDartTripleString(text, start, j, quote, raw, out, nest)
    }
    return scanDartQuotedString(text, start, j, quote, raw, out, nest)
}

/**
 * Highlight Dart source in one linear pass: strings first
 * (plain, raw, triple-quoted — see [scanDartStringAt], with
 * interpolation holes skipped whole so a quote inside one
 * never ends the string early), then line and block comments
 * (block comments nest — the depth is counted, see
 * [scanDartBlockComment]), then at-sign annotations, which
 * dye as keywords whole, then words looked up
 * case-sensitively in the keyword table. Dart has no
 * character literals — a single-quoted word is a string,
 * even more than one char long. A keyword inside a string
 * or a comment is never dyed; a keyword inside a longer
 * identifier ('classic', 'variable') is never dyed; a
 * keyword after a dollar ('$class') is never dyed, because
 * the dollar is part of the identifier. Numbers stay plain,
 * and the '=>' , '?.' , '??' , '..' , '...' operators stay
 * plain punctuation — the colors are provisional, copied
 * from the Python set, until a screenshot of MT opening a
 * .dart file says otherwise.
 */
fun highlightDart(text: String): List<PythonSpan> {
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
                i = scanDartBlockComment(text, i, out)
            }
            c == '"' || c == '\'' ||
                (c == 'r' && i + 1 < n && (text[i + 1] == '\'' || text[i + 1] == '"')) -> {
                val next = scanDartStringAt(text, i, out, 0)
                i = if (next == i) i + 1 else next
            }
            c == '@' -> {
                if (i + 1 < n && (isIdentStartAt(text, i + 1) || text[i + 1] == '_')) {
                    var j = i + 1
                    while (j < n && isDartIdentifierChar(text, j)) j++
                    out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                    i = j
                } else {
                    i++
                }
            }
            isIdentWordStartAt(text, i) || c == '$' -> {
                var j = i
                while (j < n && isDartIdentifierChar(text, j)) j++
                val word = text.substring(i, j)
                if (word in DART_KEYWORDS) {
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
 * Groovy keywords: the reserved words (the Java set plus
 * Groovy's own def, trait, in and as), and the built-in
 * types (String, Object, List, Map, Set), dyed with the
 * reserved words on the Dart built-ins precedent. 'it' is
 * NOT a Groovy word at all — it is just the implicit
 * closure parameter name, a legal variable — so it stays
 * out of this table and stays black. 'var' is NOT a
 * Groovy word either — Groovy has def instead — so it
 * stays out too, unlike Dart and Kotlin. 'record',
 * 'sealed' and 'permits' are contextual words (a legal
 * variable name and a record or sealed declaration at the
 * same time), so they stay out as well. A missing name
 * just stays black, it never dyes wrong.
 */
private val GROOVY_KEYWORDS = GROOVY_REGEX_WORDS +
    GROOVY_MEDIASESSION_WORDS + setOf(
    "abstract", "as", "assert", "boolean", "break",
    "byte", "case", "catch", "char", "class",
    "const", "continue", "def", "default", "do",
    "double", "else", "enum", "extends", "false",
    "final", "finally", "float", "for", "goto",
    "if", "implements", "import", "in", "instanceof",
    "int", "interface", "long", "native", "new",
    "null", "package", "private", "protected", "public",
    "return", "short", "static", "super", "switch",
    "synchronized", "this", "throw", "throws", "trait",
    "transient", "true", "try", "void", "volatile",
    "while",
    "String", "Object", "List", "Map", "Set",
    "BigDecimal", "BigInteger", "Boolean", "Byte",
    "Character", "Collection", "Date", "Double", "Float",
    "Integer", "Iterable", "Long", "Number", "Short"
,
    // v0.1.238 built-in functions
    "println", "print", "printf",
    // v0.1.252 error audit: exception types, the same
    // class as the Java table; Groovy imports java.lang
    // and java.io by default
    "Throwable", "Exception", "RuntimeException", "Error",
    "IllegalArgumentException", "IllegalStateException",
    "NullPointerException", "IOException"
)

/**
 * Whether the character at [at] can sit inside a Groovy identifier: letters,
 * digits, underscore, and the dollar sign — a dollar is a
 * legal identifier character in Groovy ('$foo' compiles), so
 * the word reader must take it as part of the word, or the
 * keyword after it ('$class') would dye on its own. A
 * keyword only counts whole — 'default' must not dye
 * 'def', 'format' must not dye 'for' — so the word
 * reader and the boundary check share this one definition.
 */
private fun isGroovyIdentifierChar(text: String, at: Int): Boolean =
    isIdentPartAt(text, at) || text[at] == '_' ||
        text[at] == '$'

/**
 * Scan one Groovy block comment starting at the slash at
 * [slashAt]: unlike Dart, Rust and Swift, Groovy block
 * comments do NOT nest — the first closer ends the comment,
 * like Java, C# and Go — so there is no depth to count.
 * An unclosed comment runs to the end of the file. Returns
 * the offset just past the comment. [out] is null when the
 * caller only wants to skip past the comment, for example
 * inside an interpolation hole.
 */
private fun scanGroovyBlockComment(
    text: String,
    slashAt: Int,
    out: MutableList<PythonSpan>?
): Int {
    val n = text.length
    var j = slashAt + 2
    while (j + 1 < n) {
        if (text[j] == '*' && text[j + 1] == '/') {
            j += 2
            out?.add(PythonSpan(slashAt, j, PythonSpanKind.Comment))
            return j
        }
        j++
    }
    out?.add(PythonSpan(slashAt, n, PythonSpanKind.Comment))
    return n
}

/**
 * The offset just past the interpolation hole opened by the
 * brace at [openAt], or the end of the file when it never
 * closes: plain braces are counted one by one, so an object
 * literal or a map literal inside the hole stays inside,
 * and a string or a comment inside the hole is skipped
 * whole — a quote or a brace inside one of those is not a
 * brace at all. No span is added here: the outer string
 * span covers the hole whole. A bare dollar is never a hole:
 * only a dollar followed by a brace opens one, and a dollar
 * followed by anything else is either a variable
 * interpolation ('$name', plain string text as far as the
 * scanner cares) or invalid code — either way the string
 * scanner just walks past it.
 */
private fun skipGroovyHole(text: String, openAt: Int, nest: Int): Int {
    val n = text.length
    var depth = 1
    var j = openAt + 1
    while (j < n) {
        val c = text[j]
        when {
            c == '/' && j + 1 < n && text[j + 1] == '/' -> {
                while (j < n && text[j] != '\n') j++
            }
            c == '/' && j + 1 < n && text[j + 1] == '*' -> {
                j = scanGroovyBlockComment(text, j, null)
            }
            nest <= 64 && (c == '"' || c == '\'') -> {
                val next = scanGroovyStringAt(text, j, null, nest)
                j = if (next == j) j + 1 else next
            }
            nest <= 64 && c == '$' && j + 1 < n && text[j + 1] == '/' ->
                j = scanGroovyDollarSlashyString(text, j, null, nest)
            nest <= 64 && c == '/' &&
                slashStartsLiteral(text, j, GROOVY_SLASHY_WORDS) ->
                j = scanGroovySlashyString(text, j, null, nest)
            c == '{' -> {
                depth++
                j++
            }
            c == '}' -> {
                depth--
                j++
                if (depth == 0) return j
            }
            else -> j++
        }
    }
    return n
}

/**
 * Scan one Groovy single-line string starting at the quote at
 * [quoteAt]: a plain string when [interp] is false, a GString
 * when it is true. A backslash escapes the next char. A
 * plain single-quoted string never interpolates — a dollar
 * inside it is plain text, so [interp] is false for it and
 * the dollar is just walked past. A GString interpolates:
 * a dollar followed by a brace opens a hole, skipped by
 * [skipGroovyHole], so a quote inside it never ends the
 * string early; a dollar followed by an identifier is a
 * variable interpolation and needs no special handling
 * here, the string just runs on to its closing quote. A
 * single-line string may not hold a bare newline, so an
 * unclosed one ends at the end of its line, like Dart, C#
 * and Go. An unclosed string runs to the end of the file,
 * or to the end of its line. Returns the offset just past
 * the string. [out] is null when the caller only wants to
 * skip past the string, for example inside an interpolation
 * hole.
 */
private fun scanGroovyQuotedString(
    text: String,
    prefixStart: Int,
    quoteAt: Int,
    quote: Char,
    interp: Boolean,
    out: MutableList<PythonSpan>?,
    nest: Int
): Int {
    val n = text.length
    var j = quoteAt + 1
    while (j < n) {
        val c = text[j]
        if (c == '\n' || c == '\r') {
            out?.add(PythonSpan(prefixStart, j, PythonSpanKind.String))
            return j
        }
        if (c == '\\') {
            j += if (j + 1 < n) 2 else 1
            continue
        }
        if (c == quote) {
            j++
            out?.add(PythonSpan(prefixStart, j, PythonSpanKind.String))
            return j
        }
        if (c == '$' && interp && j + 1 < n && text[j + 1] == '{') {
            j = skipGroovyHole(text, j + 1, nest + 1)
            continue
        }
        j++
    }
    out?.add(PythonSpan(prefixStart, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one Groovy triple-quoted string starting at the first
 * quote at [quoteAt]: three quotes open it, and the same
 * three close it — a shorter run of quotes inside is just
 * content, so a triple-quoted string can hold a single or a
 * double quote. Backslashes escape the next char. A
 * triple-quoted string may span lines, and it interpolates
 * the same way a single-line GString does when [interp] is
 * true — a dollar followed by a brace opens a hole, skipped
 * by [skipGroovyHole] — while a triple-single-quoted string
 * never interpolates. An unclosed triple-quoted string runs
 * to the end of the file. Returns the offset just past the
 * string. [out] is null when the caller only wants to skip
 * past the string, for example inside an interpolation hole.
 */
private fun scanGroovyTripleString(
    text: String,
    prefixStart: Int,
    quoteAt: Int,
    quote: Char,
    interp: Boolean,
    out: MutableList<PythonSpan>?,
    nest: Int
): Int {
    val n = text.length
    var j = quoteAt + 3
    while (j < n) {
        val c = text[j]
        if (c == '\\') {
            j += if (j + 1 < n) 2 else 1
            continue
        }
        if (c == quote) {
            var k = j
            while (k < n && text[k] == quote) k++
            if (k - j >= 3) {
                val end = j + 3
                out?.add(PythonSpan(prefixStart, end, PythonSpanKind.String))
                return end
            }
            j = k
            continue
        }
        if (c == '$' && interp && j + 1 < n && text[j + 1] == '{') {
            j = skipGroovyHole(text, j + 1, nest + 1)
            continue
        }
        j++
    }
    out?.add(PythonSpan(prefixStart, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one Groovy string starting at [start]: a run of three
 * quotes makes it triple-quoted, anything else is a plain
 * single-line string. Only double-quoted strings
 * interpolate — a single-quoted string never does. Returns
 * [start] unchanged when there is no string at [start] at
 * all. [out] is null when the caller only wants to skip past
 * the string, for example inside an interpolation hole.
 */
private fun scanGroovyStringAt(
    text: String,
    start: Int,
    out: MutableList<PythonSpan>?,
    nest: Int
): Int {
    val n = text.length
    if (text[start] != '\'' && text[start] != '"') {
        return start
    }
    val quote = text[start]
    val interp = quote == '"'
    if (start + 2 < n && text[start + 1] == quote && text[start + 2] == quote) {
        return scanGroovyTripleString(text, start, start, quote, interp, out, nest)
    }
    return scanGroovyQuotedString(text, start, start, quote, interp, out, nest)
}

/**
 * Highlight Groovy source in one linear pass: strings first
 * (single-quoted plain, double-quoted GString with
 * interpolation holes skipped whole so a quote inside one
 * never ends the string early, triple-quoted either way —
 * see [scanGroovyStringAt]), then line and block comments
 * (block comments do NOT nest — the first closer ends the
 * comment, see [scanGroovyBlockComment]), then at-sign
 * annotations, which dye as keywords whole, then words
 * looked up case-sensitively in the keyword table. Groovy
 * has no character literals — a single-quoted word is a
 * string, even more than one char long. A keyword inside a
 * string or a comment is never dyed; a keyword inside a
 * longer identifier ('default', 'format') is never dyed; a
 * keyword after a dollar ('$class') is never dyed, because
 * the dollar is part of the identifier; 'it', 'var' and
 * 'record' are not Groovy keywords and stay black. Numbers
 * stay plain, and the '?.' , '*.' , '?:' , '==~' , '..'
 * operators stay plain punctuation — the colors are
 * provisional, copied from the Python set, until a
 * screenshot of MT opening a .gradle file says otherwise.
 * Slashy strings are not handled in this version: a slash
 * is read as division, so a keyword inside a slashy regex
 * may dye — that is a known gap, not a crash.
 */
/**
 * Scan one Groovy slashy string starting at the '/' at
 * [slashAt] (v0.1.231): a slashy string is a string, so it
 * dyes whole; a backslash escapes the next char and a
 * dollar-brace hole is skipped by [skipGroovyHole]. It may
 * span lines. Returns the offset just past the string; an
 * unclosed one dyes to the end of the file (v0.1.240),
 * like the dollar-slashy form.
 */
private fun scanGroovySlashyString(
    text: String,
    slashAt: Int,
    out: MutableList<PythonSpan>?,
    nest: Int
): Int {
    val n = text.length
    var j = slashAt + 1
    while (j < n) {
        val c = text[j]
        if (c == '\\') {
            j += 2
            continue
        }
        if (c == '$' && j + 1 < n && text[j + 1] == '{') {
            j = skipGroovyHole(text, j + 1, nest + 1)
            continue
        }
        if (c == '/') {
            j++
            out?.add(PythonSpan(slashAt, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    // Unclosed to the end of the file (v0.1.240): dye it
    // as a string like the dollar-slashy form, instead of
    // returning slashAt + 1 and letting every later slash
    // rescan the same tail.
    out?.add(PythonSpan(slashAt, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one Groovy dollar-slashy string starting at the '$'
 * at [dollarAt] (v0.1.231): dollar-slash opens it and
 * slash-dollar closes it, a doubled dollar is a literal
 * dollar, and a dollar-brace hole is skipped by
 * [skipGroovyHole]. Returns the offset just past the
 * string, or [dollarAt] unchanged when no slash follows.
 * An unclosed one runs to the end of the file.
 */
private fun scanGroovyDollarSlashyString(
    text: String,
    dollarAt: Int,
    out: MutableList<PythonSpan>?,
    nest: Int
): Int {
    val n = text.length
    if (dollarAt + 1 >= n || text[dollarAt + 1] != '/') return dollarAt
    var j = dollarAt + 2
    while (j < n) {
        if (text[j] == '/' && j + 1 < n && text[j + 1] == '$') {
            j += 2
            out?.add(PythonSpan(dollarAt, j, PythonSpanKind.String))
            return j
        }
        if (text[j] == '$' && j + 1 < n && text[j + 1] == '{') {
            j = skipGroovyHole(text, j + 1, nest + 1)
            continue
        }
        if (text[j] == '$' && j + 1 < n && text[j + 1] == '$') {
            j += 2
            continue
        }
        j++
    }
    out?.add(PythonSpan(dollarAt, n, PythonSpanKind.String))
    return n
}

/** Words after which a '/' starts a Groovy slashy string. */
private val GROOVY_SLASHY_WORDS = setOf(
    "return", "case", "assert", "throw",
    // v0.1.260 regex audit: a slashy string handed to
    // one of these without parentheses is an argument
    "println", "print", "printf"
)

fun highlightGroovy(text: String): List<PythonSpan> {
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
                i = scanGroovyBlockComment(text, i, out)
            }
            c == '"' || c == '\'' -> {
                val next = scanGroovyStringAt(text, i, out, 0)
                i = if (next == i) i + 1 else next
            }
            c == '$' && i + 1 < n && text[i + 1] == '/' -> {
                i = scanGroovyDollarSlashyString(text, i, out, 0)
            }
            c == '/' &&
                slashStartsLiteral(text, i, GROOVY_SLASHY_WORDS) -> {
                i = scanGroovySlashyString(text, i, out, 0)
            }
            c == '@' -> {
                if (i + 1 < n && (isIdentStartAt(text, i + 1) || text[i + 1] == '_')) {
                    var j = i + 1
                    while (j < n && isGroovyIdentifierChar(text, j)) j++
                    out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                    i = j
                } else {
                    i++
                }
            }
            isIdentWordStartAt(text, i) || c == '$' -> {
                var j = i
                while (j < n && isGroovyIdentifierChar(text, j)) j++
                val word = text.substring(i, j)
                if (word in GROOVY_KEYWORDS) {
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
 * Scala 3 hard keywords and built-in types. The hard words
 * are the ones Scala 3 itself refuses as plain names — a
 * variable called 'given', 'then', 'enum' or 'export' does
 * not compile, so they dye. The soft words stay out: 'end',
 * 'extension', 'inline', 'opaque', 'open', 'transparent',
 * 'using', 'as', 'infix' and 'derives' are all legal
 * variable names ('val end = 1' compiles), so dyeing them
 * would dye ordinary code — the same rule Groovy follows
 * for 'record' and 'sealed'. 'var' IS a Scala keyword, so
 * it dyes, unlike Groovy where only def exists. The
 * built-in types dye the same teal as keywords, the way
 * Groovy dyes String, List and Map. A missing name just
 * stays black, it never dyes wrong.
 */
private val SCALA_KEYWORDS = SCALA_REGEX_WORDS +
    SCALA_MEDIASESSION_WORDS + setOf(
    "abstract", "case", "catch", "class", "def",
    "do", "else", "enum", "export", "extends",
    "false", "final", "finally", "for", "given",
    "if", "implicit", "import", "lazy", "match",
    "new", "null", "object", "override", "package",
    "private", "protected", "return", "sealed", "super",
    "then", "this", "throw", "trait", "true",
    "try", "type", "val", "var", "while",
    "with", "yield",
    "String", "Int", "Long", "Double", "Float",
    "Boolean", "Char", "Byte", "Short", "Unit",
    "Any", "AnyRef", "AnyVal", "Nothing", "List",
    "Map", "Set", "Seq", "Option", "Array", "Object",
    "BigDecimal", "BigInt", "Either", "Future",
    "IndexedSeq", "Iterable", "None", "Some", "Try", "Vector"
,
    // v0.1.238 built-in functions
    "println", "printf", "print",
    "assert", "require", "assume", "identity", "implicitly",
    "readLine", "readInt", "readDouble", "readFloat", "readLong",
    "readBoolean", "readChar", "readByte",
    // v0.1.251 async audit: concurrency types, the same
    // class as Future above
    "ExecutionContext", "Promise", "Await",
    // v0.1.252 error audit: Try and Either constructors
    // join Some and None above; exception types join
    // the built-in types
    "Success", "Failure", "Left", "Right", "Throwable",
    "Exception", "RuntimeException"
)

/**
 * Whether the character at [at] can sit inside a Scala identifier: letters,
 * digits, underscore, and the dollar sign — a dollar is a
 * legal identifier character in Scala ('$foo' compiles,
 * with only a warning that it is reserved for internal
 * compiler use), so the word reader must take it as part
 * of the word, or the keyword after it ('$class') would
 * dye on its own. A keyword only counts whole — 'default'
 * must not dye 'def', 'format' must not dye 'for' — so
 * the word reader and the boundary check share this one
 * definition.
 */
private fun isScalaIdentifierChar(text: String, at: Int): Boolean =
    isIdentPartAt(text, at) || text[at] == '_' ||
        text[at] == '$'

/**
 * Scan one Scala block comment starting at the slash at
 * [slashAt]: unlike Java, C#, Go and Groovy, Scala block
 * comments DO nest — the first closer does not end the
 * comment, like Dart, Rust and Swift — so the depth is
 * counted and only the closer that brings it back to zero
 * ends the comment. An unclosed comment runs to the end
 * of the file. Returns the offset just past the comment.
 * [out] is null when the caller only wants to skip past
 * the comment, for example inside an interpolation hole.
 */
private fun scanScalaBlockComment(
    text: String,
    slashAt: Int,
    out: MutableList<PythonSpan>?
): Int {
    val n = text.length
    var depth = 1
    var j = slashAt + 2
    while (j + 1 < n) {
        if (text[j] == '/' && text[j + 1] == '*') {
            depth++
            j += 2
            continue
        }
        if (text[j] == '*' && text[j + 1] == '/') {
            depth--
            j += 2
            if (depth == 0) {
                out?.add(PythonSpan(slashAt, j, PythonSpanKind.Comment))
                return j
            }
            continue
        }
        j++
    }
    out?.add(PythonSpan(slashAt, n, PythonSpanKind.Comment))
    return n
}

/**
 * The offset just past the interpolation hole opened by the
 * brace at [openAt], or the end of the file when it never
 * closes: plain braces are counted one by one, so an object
 * literal or a map literal inside the hole stays inside,
 * and a string, a character literal or a comment inside the
 * hole is skipped whole — a quote or a brace inside one of
 * those is not a brace at all. No span is added here: the
 * outer string span covers the hole whole. A bare dollar is
 * never a hole: only a dollar followed by a brace opens one,
 * and a dollar followed by anything else is either a
 * variable interpolation ('$name', plain string text as far
 * as the scanner cares) or invalid code — either way the
 * string scanner just walks past it.
 */
private fun skipScalaHole(text: String, openAt: Int, nest: Int): Int {
    val n = text.length
    var depth = 1
    var j = openAt + 1
    while (j < n) {
        val c = text[j]
        when {
            c == '/' && j + 1 < n && text[j + 1] == '/' -> {
                while (j < n && text[j] != '\n') j++
            }
            c == '/' && j + 1 < n && text[j + 1] == '*' -> {
                j = scanScalaBlockComment(text, j, null)
            }
            c == '"' && nest <= 64 -> {
                val next = scanScalaStringAt(text, j, j, null, nest)
                j = if (next == j) j + 1 else next
            }
            c == '\'' -> {
                val next = scanScalaChar(text, j, null)
                j = if (next == j) j + 1 else next
            }
            c == '`' -> {
                // A backtick-quoted identifier inside the
                // hole (v0.1.258) may hold a quote, so it
                // is skipped whole like in plain code.
                var k = j + 1
                while (k < n && text[k] != '`' && text[k] != '\n') k++
                j = if (k < n && text[k] == '`') k + 1 else k
            }
            (isIdentStartAt(text, j) || c == '_') && nest <= 64 -> {
                // An interpolator prefix glued to a quote
                // inside the hole (v0.1.258) — s, f, raw or
                // a custom name — opens a nested
                // interpolated string, skipped whole so a
                // quote in its own hole never ends the
                // outer string early.
                var k = j
                while (k < n && isScalaIdentifierChar(text, k)) k++
                j = if (k < n && text[k] == '"') {
                    scanScalaStringAt(text, j, k, null, nest)
                } else {
                    k
                }
            }
            c == '{' -> {
                depth++
                j++
            }
            c == '}' -> {
                depth--
                j++
                if (depth == 0) return j
            }
            else -> j++
        }
    }
    return n
}

/**
 * Scan one Scala character literal starting at the quote at
 * [quoteAt]: a single character, or a backslash escape
 * ('\n', '\\', '\''), or a unicode escape ('\u0041',
 * backslash plus 'u' plus four hex digits). Scala has no
 * single-quoted strings — a quote always means a character
 * literal — so a multi-char word like 'ab' does not compile,
 * and the scanner just dyes the run from the opening quote
 * to the next quote or the end of the line instead of
 * crashing. An unclosed character literal runs to the end
 * of its line. Returns the offset just past the literal.
 * [out] is null when the caller only wants to skip past the
 * literal, for example inside an interpolation hole.
 */
private fun scanScalaChar(
    text: String,
    quoteAt: Int,
    out: MutableList<PythonSpan>?
): Int {
    val n = text.length
    var j = quoteAt + 1
    // A Scala 3 quoted macro opens with a quote glued to a
    // brace or a bracket, and a prime identifier ends in a
    // quote glued to the name (v0.1.236): neither is a
    // character literal, and eating to the next quote would
    // swallow the rest of the line (or, for a prime at the
    // line end, the whole next line). The brace / bracket
    // character literals keep dyeing because a closing
    // quote follows them at once.
    if (j < n && (text[j] == '{' || text[j] == '[') &&
        (j + 1 >= n || text[j + 1] != '\'')
    ) return quoteAt + 1
    if (quoteAt > 0 &&
        (isScalaIdentifierChar(text, quoteAt - 1) ||
            text[quoteAt - 1] == '\'')
    ) return quoteAt + 1
    if (j < n && (text[j] == '\n' || text[j] == '\r')) {
        return quoteAt + 1
    }
    if (j < n && text[j] == '\\') {
        if (j + 1 < n && text[j + 1] == 'u') j += 6 else j += 2
        if (j > n) j = n
    } else if (j < n) {
        j++
    }
    if (j < n && text[j] == '\'') {
        j++
        out?.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
        return j
    }
    // Not a one-char literal: a Scala 2 symbol literal
    // ('sym) is the quote plus one identifier and nothing
    // more (v0.1.231) — eating to the next quote would
    // swallow the rest of the line.
    var k = quoteAt + 1
    if (k < n && (isIdentStartAt(text, k) || text[k] == '_')) {
        while (k < n && isScalaIdentifierChar(text, k)) k++
        // A closing quote right after the run makes it a
        // (multi-char) character literal run, dyed whole;
        // without one it is a symbol and stops here.
        if (k < n && text[k] == '\'') k++
        out?.add(PythonSpan(quoteAt, k, PythonSpanKind.String))
        return k
    }
    while (j < n && text[j] != '\'' && text[j] != '\n' && text[j] != '\r') j++
    if (j < n && text[j] == '\'') j++
    out?.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
    return j
}

/**
 * Scan one Scala single-line string starting at the quote at
 * [quoteAt]: a plain string when [interp] is false, an
 * interpolated string when it is true. A backslash escapes
 * the next char — in a raw string too, the lexer still
 * treats a backslash-quote as an escaped quote even though
 * the value keeps the backslash, so raw strings need no
 * separate branch here. An interpolated string interpolates:
 * a dollar followed by a brace opens a hole, skipped by
 * [skipScalaHole], so a quote inside it never ends the
 * string early; a dollar followed by an identifier is a
 * variable interpolation and needs no special handling here,
 * the string just runs on to its closing quote; a doubled
 * dollar is a literal dollar and is walked past like any
 * other text. A single-line string may not hold a bare
 * newline, so an unclosed one ends at the end of its line,
 * like Dart, C# and Groovy. An unclosed string runs to the
 * end of the file, or to the end of its line. Returns the
 * offset just past the string. [out] is null when the caller
 * only wants to skip past the string, for example inside an
 * interpolation hole.
 */
private fun scanScalaQuotedString(
    text: String,
    prefixStart: Int,
    quoteAt: Int,
    interp: Boolean,
    out: MutableList<PythonSpan>?,
    nest: Int
): Int {
    val n = text.length
    var j = quoteAt + 1
    while (j < n) {
        val c = text[j]
        if (c == '\n' || c == '\r') {
            out?.add(PythonSpan(prefixStart, j, PythonSpanKind.String))
            return j
        }
        if (c == '\\') {
            j += if (j + 1 < n) 2 else 1
            continue
        }
        if (c == '"') {
            j++
            out?.add(PythonSpan(prefixStart, j, PythonSpanKind.String))
            return j
        }
        if (c == '$' && interp && j + 1 < n && text[j + 1] == '{') {
            j = skipScalaHole(text, j + 1, nest + 1)
            continue
        }
        j++
    }
    out?.add(PythonSpan(prefixStart, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one Scala triple-quoted string starting at the first
 * quote at [quoteAt]: three quotes open it, and the same
 * three close it — a shorter run of quotes inside is just
 * content, so a triple-quoted string can hold a single or a
 * double quote. Backslashes escape the next char. A
 * triple-quoted string may span lines, and it interpolates
 * the same way a single-line interpolated string does when
 * [interp] is true — a dollar followed by a brace opens a
 * hole, skipped by [skipScalaHole] — while a plain
 * triple-quoted string never interpolates. An unclosed
 * triple-quoted string runs to the end of the file. Returns
 * the offset just past the string. [out] is null when the
 * caller only wants to skip past the string, for example
 * inside an interpolation hole.
 */
private fun scanScalaTripleString(
    text: String,
    prefixStart: Int,
    quoteAt: Int,
    interp: Boolean,
    out: MutableList<PythonSpan>?,
    nest: Int
): Int {
    val n = text.length
    var j = quoteAt + 3
    while (j < n) {
        val c = text[j]
        if (c == '\\') {
            j += if (j + 1 < n) 2 else 1
            continue
        }
        if (c == '"') {
            var k = j
            while (k < n && text[k] == '"') k++
            if (k - j >= 3) {
                val end = j + 3
                out?.add(PythonSpan(prefixStart, end, PythonSpanKind.String))
                return end
            }
            j = k
            continue
        }
        if (c == '$' && interp && j + 1 < n && text[j + 1] == '{') {
            j = skipScalaHole(text, j + 1, nest + 1)
            continue
        }
        j++
    }
    out?.add(PythonSpan(prefixStart, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one Scala string starting at the quote at [quoteAt],
 * with an optional interpolator prefix starting at
 * [prefixStart]: any identifier glued to the quote is an
 * interpolator ('s', 'f', 'raw', or a custom one like
 * 'json'), and only a string with a prefix interpolates —
 * a plain string never does. A run of three quotes makes it
 * triple-quoted, anything else is a plain single-line
 * string. Returns [quoteAt] unchanged when there is no
 * string at [quoteAt] at all. [out] is null when the caller
 * only wants to skip past the string, for example inside an
 * interpolation hole.
 */
private fun scanScalaStringAt(
    text: String,
    prefixStart: Int,
    quoteAt: Int,
    out: MutableList<PythonSpan>?,
    nest: Int
): Int {
    val n = text.length
    if (text[quoteAt] != '"') {
        return quoteAt
    }
    val interp = prefixStart != quoteAt
    if (quoteAt + 2 < n && text[quoteAt + 1] == '"' && text[quoteAt + 2] == '"') {
        return scanScalaTripleString(
            text, prefixStart, quoteAt, interp, out, nest
        )
    }
    return scanScalaQuotedString(
        text, prefixStart, quoteAt, interp, out, nest
    )
}

/**
 * Highlight Scala source in one linear pass: strings first
 * (a plain double-quoted string never interpolates, an
 * interpolated string with any identifier prefix does,
 * triple-quoted either way, a character literal is one
 * char — see [scanScalaStringAt] and [scanScalaChar]),
 * then line and block comments (block comments DO nest —
 * the depth is counted, see [scanScalaBlockComment]),
 * then backtick-quoted identifiers, which are skipped whole
 * so a keyword inside them never dyes, then at-sign
 * annotations, which dye as keywords whole, then words
 * looked up case-sensitively in the keyword table. A
 * keyword inside a string or a comment is never dyed; a
 * keyword inside a longer identifier ('default', 'format')
 * is never dyed; a keyword after a dollar ('$class') is
 * never dyed, because the dollar is part of the identifier;
 * the soft words 'end', 'using', 'extension', 'inline',
 * 'opaque', 'open', 'transparent', 'as', 'infix' and
 * 'derives' are not Scala keywords and stay black. Numbers
 * stay plain, and the '=>', '<-' and '::' operators stay
 * plain punctuation — the colors are provisional, copied
 * from the Python set, until a screenshot of MT opening a
 * .scala file says otherwise.
 */
fun highlightScala(text: String): List<PythonSpan> {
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
                i = scanScalaBlockComment(text, i, out)
            }
            c == '"' -> {
                val next = scanScalaStringAt(text, i, i, out, 0)
                i = if (next == i) i + 1 else next
            }
            c == '\'' -> {
                val next = scanScalaChar(text, i, out)
                i = if (next == i) i + 1 else next
            }
            c == '`' -> {
                var j = i + 1
                while (j < n && text[j] != '`' && text[j] != '\n') j++
                if (j < n && text[j] == '`') j++
                i = j
            }
            c == '@' -> {
                if (i + 1 < n && (isIdentStartAt(text, i + 1) || text[i + 1] == '_')) {
                    var j = i + 1
                    while (j < n && isScalaIdentifierChar(text, j)) j++
                    out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                    i = j
                } else {
                    i++
                }
            }
            isIdentWordStartAt(text, i) || c == '$' -> {
                var j = i
                while (j < n && isScalaIdentifierChar(text, j)) j++
                if (j < n && text[j] == '"') {
                    val next = scanScalaStringAt(text, i, j, out, 0)
                    i = if (next == j) j + 1 else next
                } else {
                    val word = text.substring(i, j)
                    if (word in SCALA_KEYWORDS) {
                        out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                    }
                    i = j
                }
            }
            else -> i++
        }
    }
    return out
}

/**
 * Haskell reserved words plus the Prelude types and
 * boolean literals MT dyes the same teal (the Scala /
 * Groovy / Dart precedent: only the common built-in
 * types go in the table, other type names stay black).
 * The reserved words are the Haskell 2010 list — every
 * one of them fails as a variable name under GHC 9.8.2
 * (probes p14) — while 'as', 'qualified', 'hiding',
 * 'forall', 'mdo', 'proc' and 'rec' all compile as
 * plain variable names (probes p11–p13) and stay out.
 * The guard otherwise Prelude function joined the
 * built-in functions in v0.1.247.
 */
private val HASKELL_KEYWORDS = HASKELL_CHR_WORDS + setOf(
    "case", "class", "data", "default", "deriving",
    "do", "else", "foreign", "if", "import",
    "in", "infix", "infixl", "infixr", "instance",
    "let", "module", "newtype", "of", "then",
    "type", "where",
    "Int", "Integer", "String", "Bool", "Char",
    "Double", "Float", "Maybe", "Either", "IO",
    "Ordering", "True", "False",
    "pattern", "family", "via",
    "FilePath", "IOError", "Just", "Left", "Nothing",
    "Rational", "Right", "Word"
,
    // v0.1.238 built-in functions
    "map", "filter", "foldr",
    "foldl", "foldl1", "foldr1", "zip", "unzip", "zipWith", "take",
    "drop", "takeWhile", "dropWhile", "head", "tail", "init", "last",
    "length", "reverse", "concat", "concatMap", "any", "all", "sum",
    "product", "maximum", "minimum", "elem", "notElem", "lookup",
    "maybe", "either", "fst", "snd", "curry", "uncurry", "until",
    "error", "undefined", "otherwise", "show", "read", "print", "putStr",
    "putStrLn", "getLine", "getContents", "words", "lines", "unwords",
    "unlines", "replicate", "repeat", "iterate", "scanl", "scanr",
    // v0.1.251 async audit: concurrency functions, the
    // same class as print and map above
    "forkIO", "forkOS", "atomically", "threadDelay",
    // v0.1.252 error audit: Control.Exception functions,
    // the same class as error and undefined above
    "catch", "throwIO", "throw", "try", "finally",
    "bracket", "onException", "SomeException",
    // v0.1.256 control audit: monad control
    // functions — return in do blocks and the
    // Control.Monad when, unless, guard and
    // forever, the same class as map and error
    // above
    "return", "when", "unless", "guard",
    "forever"
)

/**
 * Whether the character at [at] can start a Haskell identifier: a letter
 * (lowercase for values, uppercase for constructors and
 * types) or an underscore. A digit or a quote never starts
 * one — a digit starts a number, a quote starts a
 * character literal.
 */
private fun isHaskellIdentifierStart(text: String, at: Int): Boolean =
    isIdentStartAt(text, at) || text[at] == '_'

/**
 * Whether the character at [at] can sit inside a Haskell identifier: letters,
 * digits, underscore, and the prime — 'foo'' and 'don't'
 * are each one name under GHC (probe p15), so the word
 * reader must take the prime as part of the word, or the
 * keyword inside it ('where'') would dye on its own. The
 * dollar is NOT an identifier character in Haskell, the
 * opposite of Scala: 'let $foo = 1' does not compile
 * (probe p16), so '$class' is the operator '$' followed
 * by the keyword 'class', and 'class' dyes. A keyword
 * only counts whole — 'wherever' must not dye 'where',
 * 'letter' must not dye 'let' — so the word reader and
 * the boundary check share this one definition.
 */
private fun isHaskellIdentifierChar(text: String, at: Int): Boolean =
    isIdentPartAt(text, at) || text[at] == '_' || text[at] == '\''

/**
 * Whether [c] is a Haskell symbol character (an operator
 * character that is not a dash): the dash-run rule in
 * [scanHaskellDashRun] needs exactly this set — a dash run
 * followed by one of these is an operator, followed by
 * anything else it is a line comment. The dash itself is
 * left out on purpose: the caller has already eaten the
 * whole run of dashes.
 */
private fun isHaskellSymbolChar(c: Char): Boolean =
    c in "!#\$%&*+./<=>?@\\^|~:"

/**
 * Scan one Haskell block comment starting at the brace at
 * [braceAt]: like Scala, Dart, Rust and Swift, Haskell
 * block comments DO nest — the first closer does not end
 * the comment — so the depth is counted and only the
 * closer that brings it back to zero ends the comment. A
 * language pragma is a block comment too, so the same scan
 * covers it whole. An unclosed comment runs to the end
 * of the file. Returns the offset just past the comment.
 */
private fun scanHaskellBlockComment(
    text: String,
    braceAt: Int,
    out: MutableList<PythonSpan>?
): Int {
    val n = text.length
    var depth = 1
    var j = braceAt + 2
    while (j + 1 < n) {
        if (text[j] == '{' && text[j + 1] == '-') {
            depth++
            j += 2
            continue
        }
        if (text[j] == '-' && text[j + 1] == '}') {
            depth--
            j += 2
            if (depth == 0) {
                out?.add(PythonSpan(braceAt, j, PythonSpanKind.Comment))
                return j
            }
            continue
        }
        j++
    }
    out?.add(PythonSpan(braceAt, n, PythonSpanKind.Comment))
    return n
}

/**
 * Whether the quote at [quoteAt] opens a Template Haskell
 * name quote instead of a character literal (v0.1.250
 * macro audit): a single quote before a name is a value
 * name, a double quote before a name is a type name, and
 * a quote before a parenthesised operator is an operator
 * name. The name may be qualified with dots. A closing
 * quote right after the name means it is a character
 * literal after all, so that form stays a string span.
 */
private fun isHaskellNameQuote(text: String, quoteAt: Int): Boolean {
    val n = text.length
    var j = quoteAt + 1
    if (j < n && text[j] == '\'') j++
    if (j < n && text[j] == '(') {
        var k = j + 1
        while (k < n && text[k] != ')' && text[k] != '\n') k++
        return k < n && text[k] == ')' &&
            (k + 1 >= n || text[k + 1] != '\'')
    }
    if (j >= n || !isHaskellIdentifierStart(text, j)) return false
    while (j < n) {
        val c = text[j]
        when {
            isIdentPartAt(text, j) || c == '_' -> j++
            c == '\'' && j + 1 < n &&
                (isIdentPartAt(text, j + 1) ||
                    text[j + 1] == '_') -> j++
            c == '.' && j + 1 < n &&
                isHaskellIdentifierStart(text, j + 1) -> j++
            else -> return c != '\''
        }
    }
    return true
}

/**
 * Scan one Haskell character literal starting at the quote
 * at [quoteAt]: a single character, or a backslash escape
 * ('\n', '\\', '\'', '\x41', '\65', '\o101'). A backslash
 * always escapes the next char, so a quote after one never
 * closes the literal early. Haskell has no unicode escape,
 * so '\u0041' does not compile — but the scanner does not
 * need to know that: it just walks past the backslash pair
 * and looks for the closing quote. A multi-char word like
 * 'ab' does not compile either, and the scanner just dyes
 * the run from the opening quote to the next quote or the
 * end of the line instead of crashing. An unclosed
 * character literal runs to the end of its line. A
 * Template Haskell name quote is not a character literal
 * at all (see [isHaskellNameQuote]): only the quote is
 * skipped and the name is scanned as an ordinary word.
 * Returns the offset just past the literal.
 */
private fun scanHaskellChar(
    text: String,
    quoteAt: Int,
    out: MutableList<PythonSpan>?
): Int {
    if (isHaskellNameQuote(text, quoteAt)) return quoteAt + 1
    val n = text.length
    var j = quoteAt + 1
    while (j < n && text[j] != '\'' && text[j] != '\n' && text[j] != '\r') {
        if (text[j] == '\\') {
            j += if (j + 1 < n) 2 else 1
        } else {
            j++
        }
    }
    if (j < n && text[j] == '\'') j++
    out?.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
    return j
}

/**
 * Scan one Haskell double-quoted string starting at the
 * quote at [quoteAt]: a backslash escapes the next char —
 * including a newline, which is how a string gap spans
 * lines ('"first \' + newline + '\second"' compiles and
 * runs to "first second", probe p08) — so the gap needs
 * no separate branch here, the string just runs on past
 * the escaped newline. Haskell strings never interpolate:
 * a dollar inside is literal text, '$name' stays green
 * whole. A single-line string may not hold a bare newline,
 * so an unclosed one ends at the end of its line, like
 * Dart, C# and Groovy. An unclosed string runs to the end
 * of the file, or to the end of its line. Returns the
 * offset just past the string.
 */
private fun scanHaskellString(
    text: String,
    quoteAt: Int,
    out: MutableList<PythonSpan>?
): Int {
    val n = text.length
    var j = quoteAt + 1
    while (j < n) {
        val c = text[j]
        if (c == '\n' || c == '\r') {
            out?.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
            return j
        }
        if (c == '\\') {
            j += if (j + 1 < n) 2 else 1
            continue
        }
        if (c == '"') {
            j++
            out?.add(PythonSpan(quoteAt, j, PythonSpanKind.String))
            return j
        }
        j++
    }
    out?.add(PythonSpan(quoteAt, n, PythonSpanKind.String))
    return n
}

/**
 * Scan the dash run starting at the dash at [dashAt]: a
 * run of only dashes ('--', '---', '----', …) is a line
 * comment, but the moment the maximal symbol run holds a
 * character that is not a dash ('-->', '--+', '--=',
 * '--$', '--:', '--.', '--->', …) the whole run is an
 * operator and no span is added — GHC 9.8.2 proves both
 * halves (probes p02, p03, p33–p40: the operator form
 * compiles when defined, the all-dash form does not, and
 * 'a---b' leaves 'b' inside the comment while 'a--->b'
 * reports the operator out of scope). A comment runs to
 * the end of its line. Returns the offset just past the
 * comment or the operator.
 */
private fun scanHaskellDashRun(
    text: String,
    dashAt: Int,
    out: MutableList<PythonSpan>?
): Int {
    val n = text.length
    var j = dashAt
    while (j < n && text[j] == '-') j++
    if (j < n && isHaskellSymbolChar(text[j])) {
        while (j < n && (isHaskellSymbolChar(text[j]) || text[j] == '-')) j++
        return j
    }
    while (j < n && text[j] != '\n') j++
    out?.add(PythonSpan(dashAt, j, PythonSpanKind.Comment))
    return j
}

/**
 * Highlight Haskell source in one linear pass: a dash run
 * first (a run of only dashes is a line comment, a run
 * holding another symbol is an operator — see
 * [scanHaskellDashRun]), then block comments (they DO
 * nest — the depth is counted, see
 * [scanHaskellBlockComment]), then double-quoted strings
 * (no interpolation, a backslash gap spans lines — see
 * [scanHaskellString]) and character literals (one char —
 * see [scanHaskellChar]), then words looked up
 * case-sensitively in the keyword table. A keyword inside
 * a string or a comment is never dyed; a keyword inside a
 * longer identifier ('wherever', 'letter') is never dyed;
 * a prime is part of the identifier, so 'where'' never
 * dyes; a dollar is not, so '$class' dyes 'class' — the
 * opposite of Scala, and the right answer in Haskell. The
 * words 'as', 'qualified', 'hiding', 'forall', 'mdo',
 * 'proc' and 'rec' are not Haskell keywords and stay
 * black; the backtick is plain punctuation, so a word in
 * backticks dyes exactly as it would outside them; '@'
 * is the as-pattern operator and is skipped as punctuation.
 * Numbers stay plain, and the '->', '=>', '<-' and '::'
 * operators stay plain punctuation — the colors are
 * provisional, copied from the Python set, until a
 * screenshot of MT opening a .hs file says otherwise.
 */
fun highlightHaskell(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    var i = 0
    val n = text.length
    while (i < n) {
        val c = text[i]
        when {
            c == '-' && i + 1 < n && text[i + 1] == '-' -> {
                i = scanHaskellDashRun(text, i, out)
            }
            c == '{' && i + 1 < n && text[i + 1] == '-' -> {
                i = scanHaskellBlockComment(text, i, out)
            }
            c == '"' -> {
                val next = scanHaskellString(text, i, out)
                i = if (next == i) i + 1 else next
            }
            c == '\'' -> {
                val next = scanHaskellChar(text, i, out)
                i = if (next == i) i + 1 else next
            }
            c == '[' -> {
                // A quasiquote dyes whole as a string, so a
                // quote inside never dyes on its own
                // (v0.1.282 affix audit); with no closing
                // mark it is ordinary code and stays plain.
                var j = i + 1
                while (j < n && (isHaskellIdentifierChar(text, j) ||
                    text[j] == '.')) j++
                // Only the named form is a quasiquote: the
                // bare quote and typed quote forms dye the
                // code inside, the standing ruling.
                if (j > i + 1 && j < n && text[j] == '|' &&
                    (j + 1 >= n || text[j + 1] != '|')
                ) {
                    val closer = "|]"
                    val at = text.indexOf(closer, j + 1)
                    if (at >= 0) {
                        val end = at + closer.length
                        out.add(
                            PythonSpan(i, end, PythonSpanKind.String)
                        )
                        i = end
                    } else {
                        i++
                    }
                } else {
                    i++
                }
            }
            isHaskellIdentifierStart(text, i) -> {
                var j = i
                while (j < n && isHaskellIdentifierChar(text, j)) j++
                val word = text.substring(i, j)
                if (word in HASKELL_KEYWORDS) {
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
 * Elixir keywords, in two halves. The first half is the true
 * reserved words — a variable with one of these names does not
 * compile (probe p-reserved-*, Elixir 1.14.0). The second half
 * is Kernel macro names: `defmodule = 1`, `def = 1`, `if = 1`
 * and `case = 1` all compile, so they are not reserved words,
 * but the dispatch names them and every Elixir highlighter
 * dyes them, so they are in the table too — the same
 * precedent as Ruby's `require`, a method name that dyes.
 */
private val ELIXIR_KEYWORDS = ELIXIR_COLLECTION_WORDS +
    ELIXIR_REGEX_WORDS + ELIXIR_CHR_WORDS + setOf(
    "after", "and", "catch", "do", "else", "end", "false", "fn",
    "in", "nil", "not", "or", "rescue", "true", "when",
    "__MODULE__", "__DIR__", "__ENV__", "__CALLER__",
    "alias", "case", "cond", "def", "defcallback", "defdelegate",
    "defexception", "defguard", "defguardp", "defimpl", "defmacro",
    "defmacrop", "defmodule", "defoverridable", "defp", "defprotocol",
    "defrecord", "defstruct", "for", "if", "import", "quote", "raise",
    "receive", "require", "super", "throw", "try", "unless", "unquote",
    "use", "with", "__STACKTRACE__", "unquote_splicing"
,
    // v0.1.238 built-in functions
    "abs", "bit_size", "byte_size",
    "ceil", "div", "elem", "floor", "hd", "is_atom", "is_binary",
    "is_boolean", "is_float", "is_function", "is_integer", "is_list",
    "is_map", "is_nil", "is_number", "is_pid", "is_port",
    "is_reference", "is_tuple", "length", "map_size", "max", "min",
    "pop_in", "put_in", "get_in", "get_and_update_in", "update_in",
    "rem", "round", "self", "send", "spawn", "spawn_link",
    "spawn_monitor", "struct", "tl", "trunc", "tuple_size",
    // v0.1.252 error audit: reraise joins raise and throw
    // above
    "reraise"
)

/**
 * Whether the character at [at] can start an Elixir identifier: a letter
 * (lowercase for values and variables, uppercase for module
 * names) or an underscore. A digit never starts one, a
 * question mark never starts one — `?a` is a character
 * literal, not an identifier — and a dollar never starts
 * one either.
 */
private fun isElixirIdentifierStart(text: String, at: Int): Boolean =
    isIdentStartAt(text, at) || text[at] == '_'

/**
 * Whether the character at [at] can sit inside an Elixir identifier: letters,
 * digits, underscore, and a trailing `?` or `!` — `empty?`
 * and `save!` are each one name (probe p-ident-*), so the
 * word reader must take them as part of the word. A dollar
 * is NOT an identifier character in Elixir, the opposite of
 * Scala: `let $foo = 1` does not compile in Haskell and
 * `x = $foo` does not compile in Elixir either, so `$` is
 * left out on purpose. A keyword only counts whole —
 * `endless` must not dye `end`, `inform` must not dye `in`,
 * `format` must not dye `for` — so the word reader and the
 * boundary check share this one definition.
 */
private fun isElixirIdentifierChar(text: String, at: Int): Boolean =
    isIdentPartAt(text, at) || text[at] == '_' ||
        text[at] == '?' || text[at] == '!'

/**
 * Scan one Elixir double-quoted string or single-quoted
 * charlist starting at the quote at [start]: unlike Dart,
 * C#, Groovy and Haskell, an Elixir string CAN span lines
 * — a bare newline inside is just a newline in the value
 * (probe p-string-spans-lines), so there is no line-end
 * cutoff here, the string only ends at its closing quote.
 * A backslash escapes the next char. A `#` followed by a
 * brace opens an interpolation hole, skipped by
 * [skipElixirHole], so a quote inside it never ends the
 * string early; a `#` on its own is literal text, and a
 * dollar is literal text too — Elixir has no `$` style
 * interpolation, `"cost $5"` stays green whole. An unclosed
 * string runs to the end of the file. Returns the offset
 * just past the string.
 */
private fun scanElixirQuotedString(
    text: String,
    start: Int,
    quote: Char,
    out: MutableList<PythonSpan>?,
    nest: Int
): Int {
    val n = text.length
    var j = start + 1
    while (j < n) {
        val c = text[j]
        if (c == '\\') {
            j += if (j + 1 < n) 2 else 1
            continue
        }
        if (c == quote) {
            j++
            out?.add(PythonSpan(start, j, PythonSpanKind.String))
            return j
        }
        if (c == '#' && j + 1 < n && text[j + 1] == '{') {
            j = skipElixirHole(text, j + 1, nest + 1)
            continue
        }
        j++
    }
    out?.add(PythonSpan(start, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one Elixir triple-quoted heredoc starting at the
 * first quote at [start]: three quotes open it, and the same
 * three close it — a shorter run of quotes inside is just
 * content, so a heredoc can hold a single or a double quote.
 * Backslashes escape the next char, and a `#` followed by a
 * brace opens an interpolation hole, skipped by
 * [skipElixirHole], the same as a single-line string. A
 * heredoc may span lines. An unclosed heredoc runs to the
 * end of the file. Returns the offset just past the heredoc.
 */
private fun scanElixirTripleString(
    text: String,
    start: Int,
    quote: Char,
    out: MutableList<PythonSpan>?,
    nest: Int
): Int {
    val n = text.length
    var j = start + 3
    while (j < n) {
        val c = text[j]
        if (c == '\\') {
            j += if (j + 1 < n) 2 else 1
            continue
        }
        if (c == quote) {
            var k = j
            while (k < n && text[k] == quote) k++
            if (k - j >= 3) {
                val end = j + 3
                out?.add(PythonSpan(start, end, PythonSpanKind.String))
                return end
            }
            j = k
            continue
        }
        if (c == '#' && j + 1 < n && text[j + 1] == '{') {
            j = skipElixirHole(text, j + 1, nest + 1)
            continue
        }
        j++
    }
    out?.add(PythonSpan(start, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one Elixir string starting at [start]: a run of
 * three quotes makes it a heredoc, anything else is a plain
 * double-quoted string or a single-quoted charlist — both
 * span lines and both interpolate. Returns [start]
 * unchanged when there is no string at [start] at all.
 * [out] is null when the caller only wants to skip past the
 * string, for example inside an interpolation hole.
 */
private fun scanElixirStringAt(
    text: String,
    start: Int,
    out: MutableList<PythonSpan>?,
    nest: Int
): Int {
    val n = text.length
    val quote = text[start]
    if (quote != '"' && quote != '\'') return start
    if (start + 2 < n && text[start + 1] == quote && text[start + 2] == quote) {
        return scanElixirTripleString(text, start, quote, out, nest)
    }
    return scanElixirQuotedString(text, start, quote, out, nest)
}

/**
 * Scan one Elixir triple-quoted sigil starting at the tilde
 * at [start]: the delimiter is three quotes, and the same
 * three close it. Escapes follow the single-delimiter sigil
 * rule in [scanElixirSigil] — a backslash escapes the next
 * char when the sigil interpolates, and only the delimiter
 * or another backslash when it does not — and a `#`
 * followed by a brace opens an interpolation hole, skipped
 * by [skipElixirHole], only when [interp] is true. An
 * unclosed sigil runs to the end of the file. Returns the
 * offset just past the sigil.
 */
private fun scanElixirTripleSigil(
    text: String,
    start: Int,
    quote: Char,
    interp: Boolean,
    out: MutableList<PythonSpan>?,
    nest: Int
): Int {
    val n = text.length
    var j = start + 5
    while (j < n) {
        val c = text[j]
        if (c == '\\') {
            if (interp) {
                j += if (j + 1 < n) 2 else 1
            } else if (j + 1 < n && (text[j + 1] == quote || text[j + 1] == '\\')) {
                j += 2
            } else {
                j++
            }
            continue
        }
        if (c == quote) {
            var k = j
            while (k < n && text[k] == quote) k++
            if (k - j >= 3) {
                var end = j + 3
                // Modifiers follow the closer and are part of
                // the sigil: ~s"""x"""a.
                while (end < n && text[end] in 'a'..'z') end++
                out?.add(PythonSpan(start, end, PythonSpanKind.String))
                return end
            }
            j = k
            continue
        }
        if (interp && c == '#' && j + 1 < n && text[j + 1] == '{') {
            j = skipElixirHole(text, j + 1, nest + 1)
            continue
        }
        j++
    }
    out?.add(PythonSpan(start, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one Elixir sigil starting at the tilde at [start]:
 * a tilde, one letter, then a delimiter — a paired one
 * `(`, `[`, `{`, `<` with its matching closer, or a
 * same-char one `|`, `/`, `"`, `'`. The delimiters do NOT
 * nest — `~s(a (b) c)` does not compile, the first closer
 * ends the sigil (probe p-sigil-nest-*), so there is no
 * depth counting here, unlike Dart's block comments. A
 * lowercase sigil letter interpolates (`~s`, `~w`, `~r`,
 * `~c`) and a backslash escapes the next char; an uppercase
 * one does not (`~S`, `~W`, `~R`, `~C`) and a backslash
 * only escapes the delimiter itself or another backslash —
 * `~S/a\/b/` is `a/b`, but `~S/a\nb/` keeps the backslash
 * (probe p-sigil-S-*). A `#` followed by a brace opens an
 * interpolation hole, skipped by [skipElixirHole], only in
 * a lowercase sigil. A triple-quoted delimiter goes to
 * [scanElixirTripleSigil]. The modifiers after the closer
 * (`~w[...]a`, `~r/.../i`) are part of the sigil and are
 * dyed with it. An unclosed sigil runs to the end of
 * the file. Returns [start] unchanged when there is no
 * sigil at [start] at all — a lone tilde, or a tilde
 * followed by something other than a letter plus a
 * delimiter.
 */
private fun scanElixirSigil(
    text: String,
    start: Int,
    out: MutableList<PythonSpan>?,
    nest: Int
): Int {
    val n = text.length
    if (start + 2 >= n) return start
    val letter = text[start + 1]
    if (!letter.isLetter()) return start
    val delim = text[start + 2]
    val closer = when (delim) {
        '(' -> ')'
        '[' -> ']'
        '{' -> '}'
        '<' -> '>'
        '|' -> '|'
        '/' -> '/'
        '"' -> '"'
        '\'' -> '\''
        else -> return start
    }
    val interp = letter.isLowerCase()
    if ((delim == '"' || delim == '\'') &&
        start + 4 < n && text[start + 3] == delim && text[start + 4] == delim
    ) {
        return scanElixirTripleSigil(text, start, delim, interp, out, nest)
    }
    var j = start + 3
    while (j < n) {
        val c = text[j]
        if (c == '\\') {
            if (interp) {
                j += if (j + 1 < n) 2 else 1
            } else if (j + 1 < n && (text[j + 1] == closer || text[j + 1] == '\\')) {
                j += 2
            } else {
                j++
            }
            continue
        }
        if (c == closer) {
            j++
            // Modifiers follow the closer and are part of the
            // sigil: ~w[foo bar]a, ~r/x/i. They are lowercase
            // letters only.
            while (j < n && text[j] in 'a'..'z') j++
            out?.add(PythonSpan(start, j, PythonSpanKind.String))
            return j
        }
        if (interp && c == '#' && j + 1 < n && text[j + 1] == '{') {
            j = skipElixirHole(text, j + 1, nest + 1)
            continue
        }
        j++
    }
    out?.add(PythonSpan(start, n, PythonSpanKind.String))
    return n
}

/**
 * Scan one Elixir character literal starting at the
 * question mark at [questionAt]: `?a`, `?\n`, `?\\`,
 * `?\"`, and even `? ` (a space is a character too) and
 * `?` followed by a newline (a newline is a character
 * too) — the literal is the question mark plus the one
 * character after it, or plus a backslash pair. A lone
 * question mark at the end of the file is not a literal.
 * Returns the offset just past the literal.
 */
private fun scanElixirChar(
    text: String,
    questionAt: Int,
    out: MutableList<PythonSpan>?
): Int {
    val n = text.length
    if (questionAt + 1 >= n) return questionAt + 1
    val end = if (text[questionAt + 1] == '\\') {
        if (questionAt + 2 < n) questionAt + 3 else n
    } else {
        questionAt + 2
    }
    out?.add(PythonSpan(questionAt, end, PythonSpanKind.String))
    return end
}

/**
 * Scan one Elixir quoted atom starting at the colon at
 * [colonAt]: `:"foo bar"` or `:'foo bar'`. A quoted atom
 * interpolates, like a string (`:"a#{1}b"` is `:a1b`,
 * probe p-atom-quoted-interp), so the string scanner does
 * the work with no span of its own and the keyword span
 * is added here, covering the colon and the quotes whole.
 * There is no triple-quoted atom — `:"""x"""` does not
 * compile (probe p-atom-triple) — so this never takes the
 * heredoc branch, only the single-line scan. Returns the
 * offset just past the atom.
 */
private fun scanElixirQuotedAtom(
    text: String,
    colonAt: Int,
    out: MutableList<PythonSpan>?
): Int {
    val quote = text[colonAt + 1]
    val j = scanElixirQuotedString(text, colonAt + 1, quote, null, 0)
    out?.add(PythonSpan(colonAt, j, PythonSpanKind.Keyword))
    return j
}

/**
 * Skip one Elixir interpolation hole starting at the brace
 * at [openAt]: braces count, so a hole inside a hole and a
 * map literal inside a hole both close at the right place.
 * A `#` followed by a brace opens a nested hole; a `#` on
 * its own starts a line comment, skipped to the end of its
 * line — Elixir has no block comments, so a `#` inside a
 * hole is always a line comment. Strings, charlists,
 * heredocs and sigils inside the hole are skipped whole by
 * [scanElixirStringAt] and [scanElixirSigil], so a quote or
 * a brace inside them never counts. A `?` is a character
 * literal only when the character before it is not an
 * identifier character — inside `#{empty?}` the `?` is
 * part of the name `empty?`, and skipping it plus the
 * closing brace would swallow the hole whole. An unclosed
 * hole runs to the end of the file. Returns the offset just
 * past the hole.
 */
private fun skipElixirHole(text: String, openAt: Int, nest: Int): Int {
    val n = text.length
    var depth = 1
    var j = openAt + 1
    while (j < n) {
        val c = text[j]
        when {
            c == '#' && j + 1 < n && text[j + 1] == '{' -> {
                depth++
                j += 2
            }
            c == '#' -> {
                while (j < n && text[j] != '\n') j++
            }
            nest <= 64 && (c == '"' || c == '\'') -> {
                val next = scanElixirStringAt(text, j, null, nest)
                j = if (next == j) j + 1 else next
            }
            c == '~' && nest <= 64 -> {
                val next = scanElixirSigil(text, j, null, nest)
                j = if (next == j) j + 1 else next
            }
            c == '?' && (j == 0 || !isElixirIdentifierChar(text, j - 1)) -> {
                j += if (j + 1 < n && text[j + 1] == '\\') {
                    if (j + 2 < n) 3 else 2
                } else if (j + 1 < n) 2 else 1
            }
            c == '{' -> {
                depth++
                j++
            }
            c == '}' -> {
                depth--
                j++
                if (depth == 0) return j
            }
            else -> j++
        }
    }
    return n
}

/**
 * Highlight Elixir source in one linear pass: strings
 * first (double-quoted strings and single-quoted charlists
 * both span lines and both interpolate, heredocs are
 * triple-quoted — see [scanElixirStringAt]), then sigils
 * (their delimiters do NOT nest, lowercase interpolates
 * and uppercase does not — see [scanElixirSigil]), then
 * character literals (`?a` — see [scanElixirChar]), then
 * `#` line comments (Elixir has no block comments), then
 * atoms (`:foo`, `:"foo bar"` — see [scanElixirQuotedAtom])
 * and module attributes (`@doc`, `@spec` — a space between
 * the `@` and the name still reads the attribute), then
 * words looked up case-sensitively in the keyword table. A
 * word followed by a single colon (`foo:` in a keyword list
 * or a map) is an atom too and dyes whole, colon included;
 * a word followed by two colons is not (`<<1::8>>` keeps
 * its `::` plain). A keyword inside a string, a sigil, a
 * comment or an interpolation hole is never dyed; a keyword
 * inside a longer identifier (`endless`, `inform`,
 * `format`) is never dyed; a `?` or `!` is part of the
 * identifier, so `empty?` never dyes; a dollar is not, so
 * `$foo` is a compile error and dyes nothing. The words
 * `module`, `data`, `type`, `class`, `let`, `where`,
 * `send` and `is_atom` are not Elixir keywords and stay
 * black. Numbers stay plain, and the `|>`, `=>`, `->`,
 * `::`, `..`, `&&`, `||`, `++`, `--`, `<>` and `=~`
 * operators stay plain punctuation — the colors are
 * provisional, copied from the Python set, until a
 * screenshot of MT opening a .ex file says otherwise.
 */
fun highlightElixir(text: String): List<PythonSpan> {
    val out = ArrayList<PythonSpan>()
    var i = 0
    val n = text.length
    while (i < n) {
        val c = text[i]
        when {
            c == '"' || c == '\'' -> {
                val next = scanElixirStringAt(text, i, out, 0)
                i = if (next == i) i + 1 else next
            }
            c == '~' -> {
                val next = scanElixirSigil(text, i, out, 0)
                i = if (next == i) i + 1 else next
            }
            c == '#' -> {
                var j = i
                while (j < n && text[j] != '\n') j++
                out.add(PythonSpan(i, j, PythonSpanKind.Comment))
                i = j
            }
            c == '?' -> {
                val next = scanElixirChar(text, i, out)
                i = if (next == i) i + 1 else next
            }
            c == ':' -> {
                when {
                    i + 1 < n && text[i + 1] == ':' -> i += 2
                    i + 1 < n && isElixirIdentifierStart(text, i + 1) -> {
                        var j = i + 1
                        while (j < n && isElixirIdentifierChar(text, j)) j++
                        out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                        i = j
                    }
                    i + 1 < n && (text[i + 1] == '"' || text[i + 1] == '\'') -> {
                        val next = scanElixirQuotedAtom(text, i, out)
                        i = if (next == i) i + 1 else next
                    }
                    else -> i++
                }
            }
            c == '@' -> {
                var j = i + 1
                while (j < n && (text[j] == ' ' || text[j] == '\t')) j++
                if (j < n && isElixirIdentifierStart(text, j)) {
                    while (j < n && isElixirIdentifierChar(text, j)) j++
                    out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                    i = j
                } else {
                    i++
                }
            }
            isElixirIdentifierStart(text, i) -> {
                var j = i
                while (j < n && isElixirIdentifierChar(text, j)) j++
                val word = text.substring(i, j)
                if (word in ELIXIR_KEYWORDS) {
                    out.add(PythonSpan(i, j, PythonSpanKind.Keyword))
                } else if (j < n && text[j] == ':' &&
                    (j + 1 >= n || text[j + 1] != ':')
                ) {
                    out.add(PythonSpan(i, j + 1, PythonSpanKind.Keyword))
                    j++
                }
                i = j
            }
            else -> i++
        }
    }
    return out
}
