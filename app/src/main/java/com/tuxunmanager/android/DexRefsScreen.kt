package com.tuxunmanager.android

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.io.File
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/** What the refs page is about (v0.1.48). Mirrors
 *  DexDeleteTarget's three shapes: a class (by descriptor), a
 *  method (by method_ids index) or a field (by field_ids index).
 *  v0.1.50: a string (by string_ids index) joins them. */
sealed interface DexRefsTarget {
    data class Class(val descriptor: String) : DexRefsTarget
    data class Method(
        val classDescriptor: String,
        val methodIndex: Int,
        val name: String,
        val sig: String
    ) : DexRefsTarget
    data class Field(
        val classDescriptor: String,
        val fieldIndex: Int,
        val name: String,
        val render: String
    ) : DexRefsTarget
    data class StringRef(
        val stringIndex: Int,
        val value: String
    ) : DexRefsTarget
}

/** The refs for one target, loaded on IO (v0.1.48). */
private sealed interface DexRefsState {
    data object Loading : DexRefsState
    data class Ready(val refs: List<DexRef>) : DexRefsState
    data object Failed : DexRefsState
}

/** The reference list page (v0.1.48): who uses this class /
 *  method / field (v0.1.50: or loads this string), grouped by
 *  kind (code / types / annotations / handles). A row jumps to
 *  the smali of the owning method when the reference sits in
 *  code the method actually has; an annotation row on a class, a
 *  field or a static value jumps back to the dex viewer instead
 *  (v0.1.52: [onOpenDex]); a call-site row jumps to the
 *  call_site group there (v0.1.53). Rows with nowhere to land
 *  are not tappable. */
@Composable
fun DexRefsScreen(
    dex: DexFile,
    dexFile: File,
    target: DexRefsTarget,
    dexCount: Int,
    onBack: () -> Unit,
    onOpenSmali: (DexMethodEntry, Int) -> Unit,
    onOpenDex: (DexJumpTarget) -> Unit
) {
    // The string target is shown in quotes (so it reads as a
    // string value, not a signature), truncated like the string
    // rows in the dex viewer. v0.1.50.
    val targetText = when (target) {
        is DexRefsTarget.Class -> target.descriptor
        is DexRefsTarget.Method -> target.sig
        is DexRefsTarget.Field -> target.render
        is DexRefsTarget.StringRef -> {
            val shown = if (target.value.length > 120) {
                target.value.take(120) + "…"
            } else {
                target.value
            }
            "\"$shown\""
        }
    }
    val loadState by produceState<DexRefsState>(
        initialValue = DexRefsState.Loading,
        key1 = target
    ) {
        value = withContext(Dispatchers.IO) {
            runCatching {
                when (target) {
                    is DexRefsTarget.Class ->
                        dexFindClassRefs(dexFile, target.descriptor)
                    is DexRefsTarget.Method ->
                        dexFindMethodRefs(dexFile, target.methodIndex)
                    is DexRefsTarget.Field ->
                        dexFindFieldRefs(dexFile, target.fieldIndex)
                    is DexRefsTarget.StringRef ->
                        dexFindStringRefs(dexFile, target.stringIndex)
                }
            }.fold(
                onSuccess = { DexRefsState.Ready(it) },
                onFailure = { DexRefsState.Failed }
            )
        }
    }
    Column(Modifier.fillMaxSize()) {
        MtTopBarOneLine(
            title = stringResource(R.string.dex_refs_title),
            onBack = onBack
        )
        when (val state = loadState) {
            DexRefsState.Loading -> MtSquareProgress(
                null,
                Modifier.padding(top = 8.dp)
            )
            DexRefsState.Failed -> Box(
                Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.dex_refs_failed),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            is DexRefsState.Ready -> {
                val refs = state.refs
                if (refs.isEmpty()) {
                    Box(
                        Modifier
                            .fillMaxSize()
                            .padding(12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = stringResource(R.string.dex_refs_empty),
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                } else {
                    DexRefsList(
                        dex = dex,
                        refs = refs,
                        targetText = targetText,
                        dexCount = dexCount,
                        isClassTarget = target is DexRefsTarget.Class,
                        onOpenSmali = onOpenSmali,
                        onOpenDex = onOpenDex
                    )
                }
            }
        }
    }
}

@Composable
private fun DexRefsList(
    dex: DexFile,
    refs: List<DexRef>,
    targetText: String,
    dexCount: Int,
    isClassTarget: Boolean,
    onOpenSmali: (DexMethodEntry, Int) -> Unit,
    onOpenDex: (DexJumpTarget) -> Unit
) {
    // The finder returns the list in group order already; split
    // it into the non-empty groups for the section headers.
    val groups = refs.groupBy { ref ->
        when (ref.kind) {
            DexRefKind.CODE_CALL, DexRefKind.CODE_FIELD_READ,
            DexRefKind.CODE_FIELD_WRITE, DexRefKind.CODE_TYPE,
            DexRefKind.CODE_STRING ->
                R.string.dex_refs_group_code
            DexRefKind.TYPE_DECL -> R.string.dex_refs_group_type
            DexRefKind.ANNOTATION -> R.string.dex_refs_group_annotation
            DexRefKind.HANDLE -> R.string.dex_refs_group_handle
        }
    }
    val groupOrder = listOf(
        R.string.dex_refs_group_code,
        R.string.dex_refs_group_type,
        R.string.dex_refs_group_annotation,
        R.string.dex_refs_group_handle
    )
    LazyColumn(Modifier.fillMaxSize()) {
        item {
            Text(
                text = targetText,
                fontFamily = FontFamily.Monospace,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(
                    start = 12.dp, end = 12.dp, top = 12.dp
                )
            )
        }
        item {
            Text(
                text = stringResource(R.string.dex_refs_count, refs.size),
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(
                    start = 12.dp, end = 12.dp, top = 4.dp
                )
            )
        }
        if (dexCount > 1) {
            item {
                Text(
                    text = stringResource(R.string.dex_delete_multidex_note),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(
                        start = 12.dp, end = 12.dp, top = 4.dp
                    )
                )
            }
        }
        for (groupRes in groupOrder) {
            val rows = groups[groupRes] ?: continue
            item(key = "group-$groupRes") {
                Text(
                    text = stringResource(
                        R.string.dex_refs_group_title,
                        stringResource(groupRes), rows.size
                    ),
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(
                        start = 12.dp, end = 12.dp, top = 12.dp
                    )
                )
            }
            itemsIndexed(
                rows,
                key = { index, ref -> "$groupRes-$index-${ref.pc}-${ref.detail}" }
            ) { _, ref ->
                DexRefRow(
                    dex = dex,
                    ref = ref,
                    onOpenSmali = onOpenSmali,
                    onOpenDex = onOpenDex
                )
            }
        }
        if (isClassTarget) {
            item {
                Text(
                    text = stringResource(R.string.dex_refs_own_members_note),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    }
}

@Composable
private fun DexRefRow(
    dex: DexFile,
    ref: DexRef,
    onOpenSmali: (DexMethodEntry, Int) -> Unit,
    onOpenDex: (DexJumpTarget) -> Unit
) {
    // First line: the owning method (full smali reference form),
    // or the owning class when the reference has no method.
    val ownerText = if (ref.ownerMethod >= 0) {
        runCatching { dex.methodAt(ref.ownerMethod) }
            .getOrElse { ref.ownerClass }
    } else {
        ref.ownerClass
    }
    // Second line: code rows name the instruction and its number;
    // every other kind already carries its own human text.
    val detailText = when (ref.kind) {
        DexRefKind.CODE_CALL, DexRefKind.CODE_FIELD_READ,
        DexRefKind.CODE_FIELD_WRITE, DexRefKind.CODE_TYPE,
        DexRefKind.CODE_STRING ->
            stringResource(
                R.string.dex_refs_code_line, ref.opName, ref.ordinal
            )
        else -> ref.detail
    }
    // Only a reference inside a method that has code can jump to
    // smali: code refs highlight their instruction, annotation
    // refs on such a method open the method without a highlight.
    // v0.1.52: an annotation on a class, on a field, or in the
    // class's static values jumps back to the dex viewer instead.
    // v0.1.53: a call-site row jumps there too, to the call_site
    // group. The two jumps never overlap (a dex jump needs
    // ownerMethod == -1, a smali jump needs ownerMethod >= 0),
    // so the dex jump goes first and costs no priority decision.
    val dexJump = remember(ref) { dexJumpTargetForRef(ref) }
    val jumpableSmali = ref.codeOff != 0L && ref.ownerMethod >= 0
    val jumpable = jumpableSmali || dexJump != null
    Column(
        Modifier
            .fillMaxWidth()
            .padding(start = 12.dp, end = 12.dp, top = 6.dp, bottom = 6.dp)
            // v0.1.86: padding before clickable — the 12dp sides
            // and 6dp top/bottom were outside the tap area.
            .clickable(enabled = jumpable) {
                if (!jumpable) return@clickable
                val target = dexJump
                if (target != null) {
                    onOpenDex(target)
                    return@clickable
                }
                runCatching {
                    dex.methodsWithCode(ref.ownerClass)
                        .first { it.methodIndex == ref.ownerMethod }
                }.onSuccess { entry ->
                    onOpenSmali(entry, if (ref.pc >= 0) ref.pc else -1)
                }
            }
    ) {
        if (ownerText.isNotEmpty()) {
            Text(
                text = ownerText,
                fontFamily = FontFamily.Monospace,
                fontSize = 13.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        if (detailText.isNotEmpty()) {
            Text(
                text = detailText,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 2.dp)
            )
        }
    }
}
