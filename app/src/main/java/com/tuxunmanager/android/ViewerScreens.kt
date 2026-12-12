package com.tuxunmanager.android

import android.content.Intent
import android.graphics.BitmapFactory
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Redo
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Search
import androidx.compose.foundation.BorderStroke
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.Popup
import androidx.compose.ui.window.PopupProperties
import androidx.core.content.FileProvider
import androidx.core.graphics.drawable.toBitmap
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

sealed class DexSource {
    // Fully qualified: a nested class named File would shadow
    // java.io.File inside this class body and break the types.
    data class File(val file: java.io.File) : DexSource()
    data class ZipEntry(val zipFile: java.io.File, val entryName: String) : DexSource()
}

sealed class ViewerTarget {
    data class Text(val file: File) : ViewerTarget()
    data class Image(val file: File) : ViewerTarget()
    data class Apk(val file: File) : ViewerTarget()
    data class Zip(val file: File) : ViewerTarget()
    data class Dex(val source: DexSource) : ViewerTarget()
    data class Hex(val file: File) : ViewerTarget()
    data class Arsc(val file: File) : ViewerTarget()
    data class Manifest(val file: File) : ViewerTarget()
    data class Repack(val file: File) : ViewerTarget()
    data class BatchRepack(val files: List<File>) : ViewerTarget()
    data class FileDetails(val file: File) : ViewerTarget()
}

/** Hand an APK to the system installer: without the
 *  install-unknown-apps permission, open the settings page for it
 *  first; the user confirms the install themselves, the app never
 *  installs silently. */
fun launchApkInstall(context: android.content.Context, file: File) {
    if (!context.packageManager.canRequestPackageInstalls()) {
        val intent = Intent(
            Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
            Uri.parse("package:" + context.packageName)
        )
        context.startActivity(intent)
    } else {
        val uri = FileProvider.getUriForFile(
            context, context.packageName + ".fileprovider", file
        )
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/vnd.android.package-archive")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    }
}

@Composable
fun ViewerScreen(target: ViewerTarget, onBack: () -> Unit) {
    // A dex opened from inside the APK / zip viewer is a sub-page:
    // back returns to the APK / zip page, not to the file browser.
    var dexTarget by remember { mutableStateOf<ViewerTarget.Dex?>(null) }
    var arscTarget by remember { mutableStateOf<ViewerTarget.Arsc?>(null) }
    var manifestTarget by remember { mutableStateOf<ViewerTarget.Manifest?>(null) }
    var repackTarget by remember { mutableStateOf<ViewerTarget.Repack?>(null) }
    val subDex = dexTarget
    val subArsc = arscTarget
    val subManifest = manifestTarget
    val subRepack = repackTarget
    // v0.1.90: system back from a sub-page steps back one level
    // (to the APK / zip page), the same as the top-bar arrow.
    // Without this, MainActivity's viewer handler fires and the
    // back key skips a level straight to the file browser.
    BackHandler(
        enabled = subDex != null || subArsc != null ||
            subManifest != null || subRepack != null
    ) {
        dexTarget = null
        arscTarget = null
        manifestTarget = null
        repackTarget = null
    }
    if (subDex != null) {
        DexViewer(source = subDex.source, onBack = { dexTarget = null })
    } else if (subArsc != null) {
        ArscViewer(apkFile = subArsc.file, onBack = { arscTarget = null })
    } else if (subManifest != null) {
        ManifestViewer(apkFile = subManifest.file, onBack = { manifestTarget = null })
    } else if (subRepack != null) {
        RepackScreen(apkFile = subRepack.file, onBack = { repackTarget = null })
    } else {
        when (target) {
            is ViewerTarget.Text -> TextViewer(target.file, onBack)
            is ViewerTarget.Image -> ImageViewer(target.file, onBack)
            is ViewerTarget.Apk -> ApkViewer(
                target.file, onBack,
                onOpenDex = { dexTarget = it },
                onOpenArsc = { arscTarget = it },
                onOpenManifest = { manifestTarget = it },
                onOpenRepack = { repackTarget = it }
            )
            is ViewerTarget.Zip -> ZipViewer(
                target.file, onBack,
                onOpenDex = { dexTarget = it }
            )
            is ViewerTarget.Dex -> DexViewer(source = target.source, onBack = onBack)
            is ViewerTarget.Hex -> HexViewer(file = target.file, onBack = onBack)
            is ViewerTarget.Arsc -> ArscViewer(apkFile = target.file, onBack = onBack)
            is ViewerTarget.Manifest -> ManifestViewer(apkFile = target.file, onBack = onBack)
            is ViewerTarget.Repack -> RepackScreen(apkFile = target.file, onBack = onBack)
            is ViewerTarget.BatchRepack -> BatchRepackScreen(
                apkFiles = target.files, onBack = onBack
            )
            is ViewerTarget.FileDetails -> FileDetailsScreen(file = target.file, onBack = onBack)
        }
    }
}

private const val MAX_TEXT_BYTES = 1_000_000L

// MT text editor, measured from frame_080 (not guessed): dark bar
// #2F312E, file strip 28dp, monospace 15sp with 21sp line height,
// bottom symbol bar 48dp white. v0.1.113 corrects the body: MT's
// body is white, not the pale yellow #FFFB E8 v0.1.13 used — only
// the cursor line is pale yellow (#FFFAE4, measured from the user's
// 2026-12-08 screenshot of 测试.py).
private val editorBarDark = Color(0xFF2F312E)
private val editorBodyWhite = Color.White
// Syntax colors, measured from the same screenshot (not guessed):
// comments gray, keywords / built-ins teal, strings green.
private val editorCommentGray = Color(0xFF808080)
private val editorKeywordTeal = Color(0xFF0097A7)
private val editorStringGreen = Color(0xFF558B2F)
// Removed diff lines: new in v0.1.130, Material Red 800 —
// provisional like the rest of the Diff colors, until a
// screenshot of MT opening a .diff shows the real red.
private val editorRemovedRed = Color(0xFFC62828)
private val editorCursorLine = Color(0xFFFFFAE4)
// Line-number gutter, measured from the same screenshot (not
// guessed): gray numbers on a near-white gutter.
private val editorLineNumberGray = Color(0xFF9E9E9E)
private val editorLineNumberGutter = Color(0xFFF8F8F8)
private val editorStripGray = Color(0xFFBDBDBD)
private val editorEditingTint = Color(0xFF90CAF9)

/** One icon in the dark editor top bar: 24dp glyph, white, dimmed when off. */
@Composable
private fun EditorBarIcon(
    icon: ImageVector,
    description: String,
    enabled: Boolean,
    onClick: () -> Unit,
    tintOverride: Color? = null
) {
    val tint = tintOverride ?: if (enabled) Color.White else Color.White.copy(alpha = 0.38f)
    IconButton(onClick = onClick, enabled = enabled) {
        Icon(icon, description, tint = tint, modifier = Modifier.size(24.dp))
    }
}

/** Same as [EditorBarIcon], but for a self-drawn drawable (the pin:
 *  the Material icon library has no Pushpin, so it lives in
 *  res/drawable as ic_pushpin / ic_pushpin_outline). */
@Composable
private fun EditorBarIconPainter(
    painter: Painter,
    description: String,
    enabled: Boolean,
    onClick: () -> Unit,
    tintOverride: Color? = null
) {
    val tint = tintOverride ?: if (enabled) Color.White else Color.White.copy(alpha = 0.38f)
    IconButton(onClick = onClick, enabled = enabled) {
        Icon(painter, description, tint = tint, modifier = Modifier.size(24.dp))
    }
}

/**
 * The editor text with its colors: the Python spans from
 * [highlightPython] plus a pale-yellow band over the cursor line.
 * The band is a SpanStyle background, so it only covers the text
 * width — a full-width band drawn behind the field would drift when
 * the field scrolls, and this BasicTextField overload exposes no
 * scroll offset to correct it with (probe113). An empty cursor line
 * has no text, so no band shows there. The plain [text] is kept as
 * the AnnotatedString's text, so saving / find / undo only ever see
 * the characters, never the colors.
 */
private fun buildHighlightedText(
    text: String,
    spans: List<PythonSpan>,
    cursorOffset: Int
): AnnotatedString {
    if (text.isEmpty()) return AnnotatedString("")
    val builder = AnnotatedString.Builder(text)
    for (span in spans) {
        val color = when (span.kind) {
            PythonSpanKind.Comment -> editorCommentGray
            PythonSpanKind.Keyword -> editorKeywordTeal
            PythonSpanKind.String -> editorStringGreen
            PythonSpanKind.Removed -> editorRemovedRed
        }
        builder.addStyle(SpanStyle(color = color), span.start, span.end)
    }
    val line = cursorLineRange(text, cursorOffset)
    if (line.first < line.last) {
        builder.addStyle(
            SpanStyle(background = editorCursorLine), line.first, line.last
        )
    }
    return builder.toAnnotatedString()
}

/**
 * Line numbers (v0.1.114): a VisualTransformation that shows the
 * gutter prefixes from [LineNumberMapping] in front of every line.
 * Thin glue only — the mapping math lives in LineNumbers.kt and is
 * unit-tested there. The mapping itself is Compose-free, so the
 * OffsetMapping here is a small anonymous object delegating to it.
 * The gutter spans are added last so they win over any highlight
 * span that crosses a line boundary (a multi-line string would
 * otherwise dye the gutter green).
 */
private class LineNumberVisualTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val mapping = LineNumberMapping(text.text)
        val builder = AnnotatedString.Builder(mapping.transformedText)
        for (span in text.spanStyles) {
            builder.addStyle(
                span.item,
                mapping.originalToTransformed(span.start),
                mapping.originalToTransformed(span.end)
            )
        }
        for (line in 0 until mapping.lineCount) {
            val start = mapping.transformedLineStart(line)
            builder.addStyle(
                SpanStyle(
                    color = editorLineNumberGray,
                    background = editorLineNumberGutter
                ),
                start, start + mapping.gutterWidth
            )
        }
        val offsetMapping = object : OffsetMapping {
            override fun originalToTransformed(offset: Int): Int =
                mapping.originalToTransformed(offset)

            override fun transformedToOriginal(offset: Int): Int =
                mapping.transformedToOriginal(offset)
        }
        return TransformedText(builder.toAnnotatedString(), offsetMapping)
    }
}

@Composable
private fun TextViewer(file: File, onBack: () -> Unit) {
    val saveScope = rememberCoroutineScope()
    val clipboard = LocalClipboardManager.current
    val keyboard = LocalSoftwareKeyboardController.current
    val view = LocalView.current
    var loaded by remember { mutableStateOf<String?>(null) }
    // Read failed (not an empty file): show a failure page instead of
    // a blank editor — saving from a blank editor would wipe the file.
    var loadFailed by remember { mutableStateOf(false) }
    var truncated by remember { mutableStateOf(false) }
    var fieldValue by remember { mutableStateOf(TextFieldValue("")) }
    var editing by remember { mutableStateOf(false) }
    var pinned by remember { mutableStateOf(false) }
    var savedMessage by remember { mutableStateOf<Int?>(null) }
    var infoMessage by remember { mutableStateOf<Int?>(null) }
    var saveError by remember { mutableStateOf<Int?>(null) }
    var showDiscard by remember { mutableStateOf(false) }
    // Saving runs in saveScope (the page's own coroutine scope): while
    // it is in flight, leaving the page would cancel the write
    // coroutine, so requestBack and the discard button both bail out
    // while this is true (v0.1.107; same shape as the other edit
    // pages' saving guards, v0.1.105/106).
    var saving by remember { mutableStateOf(false) }
    var menuOpen by remember { mutableStateOf(false) }
    // Manual language override (v0.1.115): AUTO means follow the
    // extension; PYTHON / PLAIN are picked in the 语法 dialog and
    // only cover the file that is open right now. Reset on file
    // change, never saved anywhere.
    var syntaxChoice by remember { mutableStateOf(SyntaxLanguage.AUTO) }
    var syntaxDialogOpen by remember { mutableStateOf(false) }
    var pendingSyntax by remember { mutableStateOf(SyntaxLanguage.AUTO) }
    var findOpen by remember { mutableStateOf(false) }
    var findQuery by remember { mutableStateOf("") }
    var findIndex by remember { mutableStateOf(-1) }
    val history = remember { TextEditHistory() }
    var undoCount by remember { mutableStateOf(0) }
    var redoCount by remember { mutableStateOf(0) }
    val focusRequester = remember { FocusRequester() }
    val findFocusRequester = remember { FocusRequester() }
    val dirty = loaded != null && fieldValue.text != loaded
    val canEdit = loaded != null && !truncated
    val findMatches = remember(fieldValue.text, findQuery) {
        findAllMatches(fieldValue.text, findQuery)
    }
    // Syntax highlight (v0.1.113, manual switch v0.1.115): AUTO
    // follows the extension (.py gets Python colors, anything else
    // stays plain black); the ⋮ menu's 语法 item overrides it for
    // this file only. The white body and the cursor-line band are
    // the MT editor look and apply to every file.
    // Line numbers (v0.1.114): every file gets them, any extension.
    // The transformation is stateless — filter() recomputes the
    // mapping from the text it is given — so one remembered instance
    // serves the whole page.
    val lineNumbers = remember { LineNumberVisualTransformation() }

    // Local helpers are declared before every lambda that calls them.
    fun currentState() = EditorState(
        fieldValue.text, fieldValue.selection.start, fieldValue.selection.end
    )

    fun refreshHistoryCounts() {
        undoCount = history.undoSize
        redoCount = history.redoSize
    }

    // Rebuild the field value with fresh highlight spans: colors come
    // from the text, the selection and the composition pass through
    // untouched (dropping the composition would break the Chinese
    // pinyin candidate box while typing). Called on every value
    // change — typing, cursor moves, undo / redo, symbol insert,
    // find jumps and load — so the colors and the cursor line never
    // go stale. Saving, find and the undo stacks only ever see
    // .text: color never gets into the file. The language is resolved
    // at call time from the current choice, so a file change that
    // resets the choice to AUTO is honored by the load right after
    // it — a val captured at composition time would still carry the
    // old file's manual choice.
    fun applyHighlight(value: TextFieldValue): TextFieldValue {
        val spans = spansForLanguage(
            value.text,
            resolveSyntaxLanguage(
                file.name, syntaxChoice,
                value.text.substringBefore('\n')
            ),
            file.name.endsWith(".mm", ignoreCase = true)
        )
        return TextFieldValue(
            buildHighlightedText(value.text, spans, value.selection.end),
            value.selection,
            value.composition
        )
    }

    // The note under the file strip ("已保存" / "已复制" / save error)
    // describes the text as it was: once the text changes again it is
    // stale, so every edit clears it.
    fun clearNotes() {
        savedMessage = null
        infoMessage = null
        saveError = null
    }

    fun saveText() {
        if (saving) return
        saving = true
        val toSave = fieldValue.text
        saveScope.launch(Dispatchers.IO) {
            val ok = try {
                file.writeText(toSave, Charsets.UTF_8)
                true
            } catch (_: Exception) {
                false
            }
            withContext(Dispatchers.Main) {
                if (ok) {
                    // Mark the saved text as the loaded text, or the save
                    // button would stay enabled and back would still think
                    // the file is dirty after a successful save.
                    loaded = toSave
                    history.clear()
                    refreshHistoryCounts()
                    savedMessage = R.string.saved
                    infoMessage = null
                    saveError = null
                } else {
                    // Saving failed (read-only file, file deleted): say so
                    // in red, right where "已保存" would go — before, the
                    // tap did nothing at all and the save button stayed
                    // enabled with no explanation.
                    savedMessage = null
                    saveError = R.string.text_editor_save_failed
                }
                saving = false
            }
        }
    }

    fun requestBack() {
        if (saving) return
        if (dirty) showDiscard = true else onBack()
    }

    fun toggleEditing() {
        if (!canEdit) return
        editing = !editing
        if (editing) {
            focusRequester.requestFocus()
            keyboard?.show()
        } else {
            keyboard?.hide()
        }
    }

    fun doUndo() {
        if (saving) return
        val prev = history.undo(currentState()) ?: return
        fieldValue = applyHighlight(
            TextFieldValue(prev.text, TextRange(prev.selectionStart, prev.selectionEnd))
        )
        clearNotes()
        refreshHistoryCounts()
    }

    fun doRedo() {
        if (saving) return
        val next = history.redo(currentState()) ?: return
        fieldValue = applyHighlight(
            TextFieldValue(next.text, TextRange(next.selectionStart, next.selectionEnd))
        )
        clearNotes()
        refreshHistoryCounts()
    }

    fun insertSymbol(symbol: String) {
        if (!editing) return
        if (saving) return
        val current = currentState()
        history.push(current)
        val next = insertAtCursor(current, symbol)
        fieldValue = applyHighlight(
            TextFieldValue(next.text, TextRange(next.selectionStart, next.selectionEnd))
        )
        clearNotes()
        refreshHistoryCounts()
    }

    fun copyAll() {
        clipboard.setText(AnnotatedString(fieldValue.text))
        savedMessage = null
        infoMessage = R.string.text_editor_copied
    }

    fun jumpToMatch(index: Int) {
        if (findMatches.isEmpty() || index < 0) return
        findIndex = index
        val range = findMatches[index]
        fieldValue = applyHighlight(
            fieldValue.copy(selection = TextRange(range.first, range.last + 1))
        )
    }

    fun jumpNextMatch() {
        jumpToMatch(nextMatchIndex(findMatches, findIndex))
    }

    fun jumpPrevMatch() {
        jumpToMatch(prevMatchIndex(findMatches, findIndex))
    }

    LaunchedEffect(file) {
        // A new file starts on AUTO: the manual choice only ever
        // covers the file it was picked for.
        syntaxChoice = SyntaxLanguage.AUTO
        val content = withContext(Dispatchers.IO) {
            try {
                val bytes = file.readBytes()
                truncated = bytes.size > MAX_TEXT_BYTES
                val shown = if (truncated) bytes.copyOf(MAX_TEXT_BYTES.toInt()) else bytes
                String(shown, Charsets.UTF_8)
            } catch (_: Exception) {
                null
            }
        }
        if (content == null) {
            loadFailed = true
        } else {
            loaded = content
            fieldValue = applyHighlight(TextFieldValue(content))
            history.clear()
            refreshHistoryCounts()
        }
    }

    LaunchedEffect(findOpen) {
        if (findOpen) {
            findFocusRequester.requestFocus()
            keyboard?.show()
        }
    }

    BackHandler { requestBack() }

    // Pin = keep the screen on while this file is open; cleared on exit.
    DisposableEffect(pinned) {
        view.keepScreenOn = pinned
        onDispose { view.keepScreenOn = false }
    }

    Column(Modifier.fillMaxSize()) {
        // Dark top bar, MT style: 56dp, seven icons in a row.
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(editorBarDark)
                .height(56.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            EditorBarIcon(
                Icons.Filled.Menu,
                stringResource(R.string.text_editor_menu),
                true,
                onClick = { requestBack() }
            )
            EditorBarIconPainter(
                painterResource(if (pinned) R.drawable.ic_pushpin else R.drawable.ic_pushpin_outline),
                stringResource(
                    if (pinned) R.string.text_editor_unpin else R.string.text_editor_pin
                ),
                true,
                onClick = { pinned = !pinned }
            )
            EditorBarIcon(
                Icons.AutoMirrored.Filled.Undo,
                stringResource(R.string.text_editor_undo),
                editing && !saving && undoCount > 0,
                onClick = { doUndo() }
            )
            EditorBarIcon(
                Icons.AutoMirrored.Filled.Redo,
                stringResource(R.string.text_editor_redo),
                editing && !saving && redoCount > 0,
                onClick = { doRedo() }
            )
            EditorBarIcon(
                Icons.Filled.Save,
                stringResource(R.string.save),
                dirty && !saving,
                onClick = { saveText() }
            )
            EditorBarIcon(
                Icons.Filled.Edit,
                stringResource(
                    if (editing) R.string.text_editor_done_editing else R.string.text_editor_edit
                ),
                canEdit,
                onClick = { toggleEditing() },
                tintOverride = if (editing) editorEditingTint else null
            )
            Box {
                EditorBarIcon(
                    Icons.Filled.MoreVert,
                    stringResource(R.string.text_editor_more),
                    true,
                    onClick = { menuOpen = true }
                )
                // Plain Popup, same as the browser top-bar menu: no M3
                // dropdown expand animation, square card, thin border.
                if (menuOpen) {
                    val density = LocalDensity.current
                    Popup(
                        alignment = Alignment.TopEnd,
                        offset = with(density) {
                            IntOffset(0, 52.dp.roundToPx())
                        },
                        onDismissRequest = { menuOpen = false },
                        properties = PopupProperties(focusable = true)
                    ) {
                        Surface(
                            shape = RectangleShape,
                            border = BorderStroke(
                                1.dp,
                                MaterialTheme.colorScheme.outlineVariant
                            ),
                            color = MaterialTheme.colorScheme.surface
                        ) {
                            Column(Modifier.padding(vertical = 4.dp)) {
                                // MT menu rows all carry an icon on the
                                // left (screenshot 6604): search for
                                // 查找, <> for 语法, copy for 复制全文.
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp, vertical = 12.dp)
                                        .clickable { menuOpen = false; findOpen = true }
                                ) {
                                    Icon(
                                        Icons.Filled.Search, null,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Text(
                                        text = stringResource(R.string.text_editor_find),
                                        fontSize = 15.sp
                                    )
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp, vertical = 12.dp)
                                        .clickable {
                                            menuOpen = false
                                            pendingSyntax = syntaxChoice
                                            syntaxDialogOpen = true
                                        }
                                ) {
                                    Icon(
                                        Icons.Filled.Code, null,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Text(
                                        text = stringResource(R.string.text_editor_syntax),
                                        fontSize = 15.sp
                                    )
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp, vertical = 12.dp)
                                        .clickable { menuOpen = false; copyAll() }
                                ) {
                                    Icon(
                                        Icons.Filled.ContentCopy, null,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Text(
                                        text = stringResource(R.string.text_editor_copy_all),
                                        fontSize = 15.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
        // Language picker (v0.1.115): MtDialog, white square card,
        // cancel on the left, confirm on the right. Confirm applies
        // the choice and re-colors the text at once; cancel or an
        // outside tap leaves the current language alone.
        if (syntaxDialogOpen) {
            MtDialog(
                onDismiss = { syntaxDialogOpen = false },
                title = stringResource(R.string.text_editor_syntax),
                leftButton = {
                    MtTextButton(
                        text = stringResource(R.string.cancel),
                        onClick = { syntaxDialogOpen = false }
                    )
                },
                rightButtons = {
                    MtTextButton(
                        text = stringResource(R.string.confirm),
                        onClick = {
                            syntaxChoice = pendingSyntax
                            fieldValue = applyHighlight(fieldValue)
                            syntaxDialogOpen = false
                        }
                    )
                }
            ) {
                Column {
                    for (option in listOf(
                        SyntaxLanguage.AUTO,
                        SyntaxLanguage.PYTHON,
                        SyntaxLanguage.KOTLIN,
                        SyntaxLanguage.JAVA,
                        SyntaxLanguage.JAVASCRIPT,
                        SyntaxLanguage.TYPESCRIPT,
                        SyntaxLanguage.CPLUSPLUS,
                        SyntaxLanguage.JSON,
                        SyntaxLanguage.XML,
                        SyntaxLanguage.HTML,
                        SyntaxLanguage.CSS,
                        SyntaxLanguage.YAML,
                        SyntaxLanguage.SHELL,
                        SyntaxLanguage.TOML,
                        SyntaxLanguage.INI,
                        SyntaxLanguage.MARKDOWN,
                        SyntaxLanguage.DIFF,
                        SyntaxLanguage.SQL,
                        SyntaxLanguage.RUST,
                        SyntaxLanguage.GO,
                        SyntaxLanguage.PHP,
                        SyntaxLanguage.SWIFT,
                        SyntaxLanguage.RUBY,
                        SyntaxLanguage.LUA,
                        SyntaxLanguage.CSHARP,
                        SyntaxLanguage.DART,
                        SyntaxLanguage.GROOVY,
                        SyntaxLanguage.SCALA,
                        SyntaxLanguage.HASKELL,
                        SyntaxLanguage.ELIXIR,
                        SyntaxLanguage.C,
                        SyntaxLanguage.OBJECTIVE_C,
                        SyntaxLanguage.ASSEMBLY,
                        SyntaxLanguage.PLAIN
                    )) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                                .clickable { pendingSyntax = option }
                        ) {
                            RadioButton(
                                selected = pendingSyntax == option,
                                onClick = { pendingSyntax = option }
                            )
                            Text(
                                text = stringResource(
                                    when (option) {
                                        SyntaxLanguage.AUTO ->
                                            R.string.text_editor_syntax_auto
                                        SyntaxLanguage.PYTHON ->
                                            R.string.text_editor_syntax_python
                                        SyntaxLanguage.KOTLIN ->
                                            R.string.text_editor_syntax_kotlin
                                        SyntaxLanguage.JAVA ->
                                            R.string.text_editor_syntax_java
                                        SyntaxLanguage.JAVASCRIPT ->
                                            R.string.text_editor_syntax_javascript
                                        SyntaxLanguage.TYPESCRIPT ->
                                            R.string.text_editor_syntax_typescript
                                        SyntaxLanguage.CPLUSPLUS ->
                                            R.string.text_editor_syntax_cplusplus
                                        SyntaxLanguage.JSON ->
                                            R.string.text_editor_syntax_json
                                        SyntaxLanguage.XML ->
                                            R.string.text_editor_syntax_xml
                                        SyntaxLanguage.HTML ->
                                            R.string.text_editor_syntax_html
                                        SyntaxLanguage.CSS ->
                                            R.string.text_editor_syntax_css
                                        SyntaxLanguage.YAML ->
                                            R.string.text_editor_syntax_yaml
                                        SyntaxLanguage.SHELL ->
                                            R.string.text_editor_syntax_shell
                                        SyntaxLanguage.TOML ->
                                            R.string.text_editor_syntax_toml
                                        SyntaxLanguage.INI ->
                                            R.string.text_editor_syntax_ini
                                        SyntaxLanguage.MARKDOWN ->
                                            R.string.text_editor_syntax_markdown
                                        SyntaxLanguage.DIFF ->
                                            R.string.text_editor_syntax_diff
                                        SyntaxLanguage.SQL ->
                                            R.string.text_editor_syntax_sql
                                        SyntaxLanguage.RUST ->
                                            R.string.text_editor_syntax_rust
                                        SyntaxLanguage.GO ->
                                            R.string.text_editor_syntax_go
                                        SyntaxLanguage.PHP ->
                                            R.string.text_editor_syntax_php
                                        SyntaxLanguage.SWIFT ->
                                            R.string.text_editor_syntax_swift
                                        SyntaxLanguage.RUBY ->
                                            R.string.text_editor_syntax_ruby
                                        SyntaxLanguage.LUA ->
                                            R.string.text_editor_syntax_lua
                                        SyntaxLanguage.CSHARP ->
                                            R.string.text_editor_syntax_csharp
                                        SyntaxLanguage.DART ->
                                            R.string.text_editor_syntax_dart
                                        SyntaxLanguage.GROOVY ->
                                            R.string.text_editor_syntax_groovy
                                        SyntaxLanguage.SCALA ->
                                            R.string.text_editor_syntax_scala
                                        SyntaxLanguage.HASKELL ->
                                            R.string.text_editor_syntax_haskell
                                        SyntaxLanguage.ELIXIR ->
                                            R.string.text_editor_syntax_elixir
                                        SyntaxLanguage.C ->
                                            R.string.text_editor_syntax_c
                                        SyntaxLanguage.OBJECTIVE_C ->
                                            R.string.text_editor_syntax_objective_c
                                        SyntaxLanguage.ASSEMBLY ->
                                            R.string.text_editor_syntax_assembly
                                        SyntaxLanguage.PLAIN ->
                                            R.string.text_editor_syntax_plain
                                    }
                                ),
                                fontSize = 15.sp
                            )
                        }
                    }
                }
            }
        }
        // File strip: name on the left, "1:1 UTF-8" on the right.
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(editorBarDark)
                .height(28.dp)
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = file.name,
                color = Color.White,
                fontSize = 13.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            Text(text = "1:1 UTF-8", color = editorStripGray, fontSize = 13.sp)
        }
        // Find bar, only while searching.
        if (findOpen) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                BasicTextField(
                    value = findQuery,
                    onValueChange = { findQuery = it; findIndex = -1 },
                    singleLine = true,
                    textStyle = MaterialTheme.typography.bodyMedium.copy(
                        color = MaterialTheme.colorScheme.onSurface
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .focusRequester(findFocusRequester),
                    decorationBox = { inner ->
                        Box {
                            if (findQuery.isEmpty()) {
                                Text(
                                    stringResource(R.string.text_editor_find_hint),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            inner()
                        }
                    }
                )
                Text(
                    text = when {
                        findQuery.isEmpty() -> ""
                        findMatches.isEmpty() -> stringResource(R.string.text_editor_no_match)
                        findIndex < 0 -> "0/${findMatches.size}"
                        else -> "${findIndex + 1}/${findMatches.size}"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
                IconButton(
                    onClick = { jumpPrevMatch() },
                    enabled = findMatches.isNotEmpty()
                ) {
                    Icon(
                        Icons.Filled.KeyboardArrowUp,
                        stringResource(R.string.text_editor_prev_match)
                    )
                }
                IconButton(
                    onClick = { jumpNextMatch() },
                    enabled = findMatches.isNotEmpty()
                ) {
                    Icon(
                        Icons.Filled.KeyboardArrowDown,
                        stringResource(R.string.text_editor_next_match)
                    )
                }
                IconButton(onClick = { findOpen = false; findQuery = ""; findIndex = -1 }) {
                    Icon(Icons.Filled.Close, stringResource(R.string.cancel))
                }
            }
        }
        // Body: white (v0.1.113 corrects v0.1.13's pale yellow), monospace,
        // wraps; the field scrolls itself so a find jump can bring the
        // cursor into view.
        Box(
            Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(editorBodyWhite)
        ) {
            if (loaded == null) {
                if (loadFailed) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(
                            text = stringResource(R.string.cannot_open),
                            fontSize = 14.sp,
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )
                    }
                } else {
                    MtSquareProgress(null, Modifier.padding(top = 8.dp))
                }
            } else {
                Column(Modifier.fillMaxSize()) {
                    if (saving) {
                        MtSquareProgress(null, Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                    }
                    if (truncated) {
                        Text(
                            text = stringResource(R.string.text_too_big),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    val note = savedMessage ?: infoMessage
                    if (note != null) {
                        Text(
                            text = stringResource(note),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    val error = saveError
                    if (error != null) {
                        Text(
                            text = stringResource(error),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    BasicTextField(
                        value = fieldValue,
                        onValueChange = { new ->
                            if (saving) {
                                // Saving: only cursor moves are allowed,
                                // like read-only — the text being written
                                // is the snapshot saveText already took.
                                if (new.text == fieldValue.text) fieldValue = applyHighlight(new)
                            } else if (!editing) {
                                // Read-only: only cursor moves are allowed.
                                if (new.text == fieldValue.text) fieldValue = applyHighlight(new)
                            } else if (new.text != fieldValue.text) {
                                history.push(currentState())
                                fieldValue = applyHighlight(new)
                                clearNotes()
                                refreshHistoryCounts()
                            } else {
                                fieldValue = applyHighlight(new)
                            }
                        },
                        readOnly = !editing,
                        visualTransformation = lineNumbers,
                        textStyle = TextStyle(
                            fontFamily = FontFamily.Monospace,
                            fontSize = 15.sp,
                            lineHeight = 21.sp,
                            color = Color(0xFF0D0700)
                        ),
                        modifier = Modifier
                            .fillMaxSize()
                            .focusRequester(focusRequester)
                            .padding(horizontal = 8.dp, vertical = 8.dp)
                    )
                }
            }
        }
        // Bottom symbol bar, MT style: white, 48dp, seven keys.
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .height(48.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            for ((label, symbol) in listOf(
                "→" to "\t", "/" to "/", "+" to "+",
                "-" to "-", "*" to "*", "=" to "=", "<" to "<"
            )) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clickable(enabled = editing && !saving) { insertSymbol(symbol) },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = label,
                        fontSize = 18.sp,
                        color = if (editing && !saving) Color(0xFF212121) else Color(0xFFBDBDBD)
                    )
                }
            }
        }
    }
    if (showDiscard) {
        Dialog(onDismissRequest = { showDiscard = false }) {
            Surface(
                shape = RectangleShape,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                color = MaterialTheme.colorScheme.surface
            ) {
                Column(Modifier.padding(20.dp)) {
                    Text(
                        stringResource(R.string.arsc_edit_discard_title),
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(
                        stringResource(R.string.arsc_edit_discard_text),
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        MtTextButton(stringResource(R.string.cancel)) { showDiscard = false }
                        MtTextButton(stringResource(R.string.arsc_edit_discard)) { if (!saving) { showDiscard = false; onBack() } }
                    }
                }
            }
        }
    }
}

@Composable
private fun ImageViewer(file: File, onBack: () -> Unit) {
    // Downsample to at most 2048px on the long side: a full-resolution
    // phone photo would otherwise blow the heap (NDPlayer lesson).
    // decodeFailed is separate from bitmap == null: null alone cannot
    // tell "still loading" from "decode failed", and a failed decode
    // used to spin forever.
    var decodeFailed by remember { mutableStateOf(false) }
    val bitmap by produceState<android.graphics.Bitmap?>(initialValue = null, key1 = file) {
        value = withContext(Dispatchers.IO) {
            try {
                val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
                BitmapFactory.decodeFile(file.absolutePath, bounds)
                var sample = 1
                val longest = maxOf(bounds.outWidth, bounds.outHeight)
                while (longest / sample > 2048) sample *= 2
                val opts = BitmapFactory.Options().apply { inSampleSize = sample }
                val decoded = BitmapFactory.decodeFile(file.absolutePath, opts)
                if (decoded == null) decodeFailed = true
                decoded
            } catch (_: Exception) {
                decodeFailed = true
                null
            }
        }
    }
    Column(Modifier.fillMaxSize()) {
        MtTopBarOneLine(title = file.name, onBack = onBack)
        val scroll = rememberScrollState()
        Box(
            Modifier
                .fillMaxSize()
                .verticalScroll(scroll),
            contentAlignment = Alignment.TopCenter
        ) {
            if (bitmap != null) {
                Image(
                    bitmap = bitmap!!.asImageBitmap(),
                    contentDescription = file.name,
                    modifier = Modifier.fillMaxWidth()
                )
            } else if (decodeFailed) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(
                        text = stringResource(R.string.cannot_open),
                        fontSize = 14.sp,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            } else {
                MtSquareProgress(null, Modifier.padding(top = 8.dp))
            }
        }
    }
}

@Composable
private fun ApkViewer(
    file: File,
    onBack: () -> Unit,
    onOpenDex: (ViewerTarget.Dex) -> Unit,
    onOpenArsc: (ViewerTarget.Arsc) -> Unit,
    onOpenManifest: (ViewerTarget.Manifest) -> Unit,
    onOpenRepack: (ViewerTarget.Repack) -> Unit
) {
    val context = LocalContext.current
    // v0.1.81: three states — null is still loading, failure is a
    // failed parse. Before, both shared one null and every APK
    // flashed "parse failed" for a frame while it was loading.
    // Result is stdlib, so no new data class and the ")" baseline
    // does not move.
    val info by produceState<Result<ApkInfo>?>(initialValue = null, key1 = file) {
        value = withContext(Dispatchers.IO) {
            runCatching {
                loadApkInfo(context.packageManager, file)
                    ?: throw IllegalStateException("apk info is null")
            }
        }
    }
    val dexEntries by produceState<List<String>>(initialValue = emptyList(), key1 = file) {
        value = withContext(Dispatchers.IO) {
            try {
                listDexEntries(file)
            } catch (_: Exception) {
                emptyList()
            }
        }
    }
    val hasArsc by produceState(initialValue = false, key1 = file) {
        value = withContext(Dispatchers.IO) {
            try {
                zipHasEntry(file, "resources.arsc")
            } catch (_: Exception) {
                false
            }
        }
    }
    val hasManifest by produceState(initialValue = false, key1 = file) {
        value = withContext(Dispatchers.IO) {
            try {
                zipHasEntry(file, "AndroidManifest.xml")
            } catch (_: Exception) {
                false
            }
        }
    }
    // Re-read on every return to this page: the repack entry only
    // shows once an edit has been recorded (v0.1.11).
    val showRepack by produceState(initialValue = false, key1 = file) {
        value = withContext(Dispatchers.IO) {
            try {
                hasRepackChanges(context.cacheDir, file)
            } catch (_: Exception) {
                false
            }
        }
    }
    val apk = info?.getOrNull()
    Column(Modifier.fillMaxSize()) {
        MtTopBarTwoLine(
            title = apk?.label ?: file.name,
            subtitle = apk?.let {
                it.packageName + "  " + it.versionName + " (" + it.versionCode + ")"
            } ?: "",
            onBack = onBack
        )
        if (info == null) {
            MtSquareProgress(null, Modifier.padding(top = 8.dp))
            return@Column
        }
        if (apk == null) {
            Box(
                Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.apk_parse_failed),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            return@Column
        }
        LazyColumn(
            Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp)
        ) {
            item {
                val iconBitmap = remember(apk) {
                    try {
                        apk.icon?.toBitmap(64, 64)
                    } catch (_: Exception) {
                        null
                    }
                }
                if (iconBitmap != null) {
                    Image(
                        bitmap = iconBitmap.asImageBitmap(),
                        contentDescription = null,
                        modifier = Modifier
                            .size(64.dp)
                            .padding(top = 12.dp)
                    )
                    Spacer(Modifier.height(8.dp))
                }
                Text(apk.label, fontSize = 15.sp)
                Spacer(Modifier.height(8.dp))
                Text(
                    text = stringResource(R.string.apk_package) + ": " + apk.packageName,
                    fontSize = 14.sp
                )
                Text(
                    text = stringResource(R.string.apk_version) + ": " + apk.versionName +
                        " (" + apk.versionCode + ")",
                    fontSize = 14.sp
                )
                Text(
                    text = stringResource(R.string.file_size) + ": " + formatSize(apk.fileSize),
                    fontSize = 14.sp
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = stringResource(R.string.apk_install),
                    fontSize = 15.sp,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier
                        .fillMaxWidth()
                        // v0.1.81: padding BEFORE clickable, so the
                        // whole row takes taps — before, the 12dp
                        // strips above and below were dead.
                        .padding(vertical = 12.dp)
                        .clickable { launchApkInstall(context, file) }
                )
                Text(
                    text = stringResource(R.string.apk_install_hint),
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    text = stringResource(R.string.apk_permissions),
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (apk.permissions.isEmpty()) {
                item {
                    Text(
                        text = stringResource(R.string.apk_no_permissions),
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                }
            } else {
                items(apk.permissions) { permission ->
                    Text(
                        text = permission,
                        fontSize = 13.sp,
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                }
            }
            if (dexEntries.isNotEmpty()) {
                item {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = stringResource(R.string.dex_files),
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                items(dexEntries) { entryName ->
                    Text(
                        text = entryName,
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier
                            .fillMaxWidth()
                            // v0.1.81: padding BEFORE clickable, so
                            // the whole row takes taps — before, the
                            // 10dp strips above and below were dead.
                            .padding(vertical = 10.dp)
                            .clickable {
                                onOpenDex(
                                    ViewerTarget.Dex(
                                        DexSource.ZipEntry(file, entryName)
                                    )
                                )
                            }
                    )
                }
            }
            if (hasArsc) {
                item {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = stringResource(R.string.arsc_resources),
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                item {
                    Text(
                        text = "resources.arsc",
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier
                            .fillMaxWidth()
                            // v0.1.81: padding BEFORE clickable, so
                            // the whole row takes taps — before, the
                            // 10dp strips above and below were dead.
                            .padding(vertical = 10.dp)
                            .clickable { onOpenArsc(ViewerTarget.Arsc(file)) }
                    )
                }
            }
            if (hasManifest) {
                item {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = stringResource(R.string.manifest_title),
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                item {
                    Text(
                        text = "AndroidManifest.xml",
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier
                            .fillMaxWidth()
                            // v0.1.81: padding BEFORE clickable, so
                            // the whole row takes taps — before, the
                            // 10dp strips above and below were dead.
                            .padding(vertical = 10.dp)
                            .clickable { onOpenManifest(ViewerTarget.Manifest(file)) }
                    )
                }
            }
            if (showRepack) {
                item {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = stringResource(R.string.repack_title),
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                item {
                    Text(
                        text = stringResource(R.string.repack_entry_hint),
                        fontSize = 11.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                    Text(
                        text = stringResource(R.string.repack_title),
                        fontSize = 15.sp,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier
                            .fillMaxWidth()
                            // v0.1.81: padding BEFORE clickable, so
                            // the whole row takes taps — before, the
                            // 12dp strips above and below were dead.
                            .padding(vertical = 12.dp)
                            .clickable { onOpenRepack(ViewerTarget.Repack(file)) }
                    )
                }
            }
        }
    }
}

@Composable
private fun ZipViewer(
    file: File,
    onBack: () -> Unit,
    onOpenDex: (ViewerTarget.Dex) -> Unit
) {
    // Null = still loading; failure = the file is not a readable zip;
    // empty = a genuinely empty archive. Before, a broken zip was
    // caught into an empty list and shown "这个压缩包里没有文件" —
    // the file is not empty, it cannot be opened at all.
    // Result is stdlib, so no new data class and the ")" baseline
    // does not move (same shape ApkViewer has used since v0.1.81).
    val entries by produceState<Result<List<ZipEntryInfo>>?>(initialValue = null, key1 = file) {
        value = withContext(Dispatchers.IO) {
            runCatching { listZipEntries(file) }
        }
    }
    var openEntry by remember { mutableStateOf<ZipEntryInfo?>(null) }
    var entryText by remember { mutableStateOf<String?>(null) }
    // Loading a text entry takes a moment: without this flag the
    // dialog shows "点一下看里面的文字" for a frame first, because
    // entryText == null means both "still reading" and "not text".
    var entryTextLoading by remember { mutableStateOf(false) }

    LaunchedEffect(openEntry) {
        val entry = openEntry
        entryText = null
        entryTextLoading = false
        // Only try to read it as text when the name looks like text;
        // binary entries would only show mojibake.
        if (entry != null && !entry.isDirectory &&
            fileTypeOf(File(entry.name)) == FileType.TEXT
        ) {
            entryTextLoading = true
            entryText = withContext(Dispatchers.IO) {
                try {
                    readZipTextEntry(file, entry.name)
                } catch (_: Exception) {
                    null
                }
            }
            entryTextLoading = false
        }
    }

    val entryList = entries?.getOrNull()
    Column(Modifier.fillMaxSize()) {
        MtTopBarTwoLine(
            title = file.name,
            subtitle = stringResource(R.string.zip_entries, entryList?.size ?: 0),
            onBack = onBack
        )
        if (entries == null) {
            MtSquareProgress(null, Modifier.padding(top = 8.dp))
        } else if (entryList == null) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = stringResource(R.string.cannot_open),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        } else if (entryList.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = stringResource(R.string.zip_empty),
                    fontSize = 14.sp,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        } else {
            LazyColumn(Modifier.fillMaxSize()) {
                // Key is index + name: a zip may hold two entries with
                // the same name, and a duplicate LazyColumn key crashes.
                itemsIndexed(entryList, key = { index, entry -> "$index:${entry.name}" }) { _, entry ->
                    Column(
                        Modifier
                            .fillMaxWidth()
                            // v0.1.81: padding BEFORE clickable, so
                            // the whole row takes taps — before, the
                            // 5dp strips above and below were dead.
                            .padding(horizontal = 12.dp, vertical = 5.dp)
                            .clickable {
                                if (entry.name.lowercase().endsWith(".dex")) {
                                    onOpenDex(
                                        ViewerTarget.Dex(
                                            DexSource.ZipEntry(file, entry.name)
                                        )
                                    )
                                } else {
                                    openEntry = entry
                                }
                            }
                    ) {
                        Text(
                            text = entry.name,
                            fontSize = 14.sp,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Text(
                            text = formatSize(entry.size),
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }

    if (openEntry != null) {
        val entry = openEntry!!
        MtDialog(
            onDismiss = { openEntry = null },
            title = entry.name,
            leftButton = {
                MtTextButton(stringResource(R.string.cancel)) { openEntry = null }
            },
            rightButtons = {
                MtTextButton(stringResource(R.string.confirm)) { openEntry = null }
            }
        ) {
            val scroll = rememberScrollState()
            Column(Modifier.verticalScroll(scroll)) {
                Text(
                    text = stringResource(R.string.file_size) + ": " + formatSize(entry.size),
                    fontSize = 14.sp
                )
                val content = entryText
                if (content != null) {
                    Spacer(Modifier.height(8.dp))
                    Text(content, fontSize = 13.sp)
                } else if (entryTextLoading) {
                    Spacer(Modifier.height(8.dp))
                    MtSquareProgress(null)
                } else if (!entry.isDirectory) {
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.zip_entry_text),
                        fontSize = 13.sp
                    )
                }
            }
        }
    }
}
