package com.tuxunmanager.android

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

private sealed interface SmaliLoadState {
    data object Loading : SmaliLoadState
    data class Ready(val result: SmaliDecodeResult) : SmaliLoadState
    data object Failed : SmaliLoadState
}

private val smaliMatchYellow = Color(0xFFFFF9C4)

@Composable
fun SmaliViewer(
    dex: DexFile,
    method: DexMethodEntry,
    annotations: List<DexAnnotation> = emptyList(),
    paramAnnotations: Map<Int, List<DexAnnotation>> = emptyMap(),
    // v0.1.48: when >= 0, scroll to the line of this instruction
    // pc and highlight it (a reference jump); -1 is the old
    // behaviour (open at the top).
    highlightPc: Int = -1,
    onBack: () -> Unit
) {
    val title = remember(method) { method.sig.name }
    val loadState by produceState<SmaliLoadState>(
        initialValue = SmaliLoadState.Loading,
        key1 = method
    ) {
        value = withContext(Dispatchers.IO) {
            try {
                if (method.codeOff == 0L) {
                    SmaliLoadState.Failed
                } else {
                    val code = dex.readCode(method.codeOff)
                    val decoded = SmaliDecoder.decode(
                        code.registers, code.insns, code.tries, dex, code.lineByPc
                    )
                    SmaliLoadState.Ready(decoded)
                }
            } catch (_: Exception) {
                SmaliLoadState.Failed
            }
        }
    }
    Column(Modifier.fillMaxSize()) {
        MtTopBarOneLine(title = title, onBack = onBack)
        when (val state = loadState) {
            SmaliLoadState.Loading -> MtSquareProgress(
                null,
                Modifier.padding(top = 8.dp)
            )
            SmaliLoadState.Failed -> Box(
                Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.smali_decode_failed),
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            is SmaliLoadState.Ready -> SmaliText(
                result = state.result,
                methodSig = method.sig.render(),
                annotations = annotations,
                paramAnnotations = paramAnnotations,
                highlightPc = highlightPc
            )
        }
    }
}

@Composable
private fun SmaliText(
    result: SmaliDecodeResult,
    methodSig: String,
    annotations: List<DexAnnotation> = emptyList(),
    paramAnnotations: Map<Int, List<DexAnnotation>> = emptyMap(),
    highlightPc: Int = -1,
    modifier: Modifier = Modifier
) {
    var query by remember { mutableStateOf("") }
    var currentMatch by remember { mutableStateOf(0) }
    val lines = result.lines
    val matches = remember(query, lines) {
        if (query.isBlank()) emptyList()
        else lines.indices.filter { lines[it].contains(query.trim(), ignoreCase = true) }
    }
    val listState = rememberLazyListState()
    // A new query starts from the first match.
    LaunchedEffect(query) { currentMatch = 0 }
    LaunchedEffect(currentMatch, matches) {
        if (matches.isNotEmpty()) {
            listState.scrollToItem(matches[currentMatch.coerceIn(0, matches.size - 1)])
        }
    }
    // v0.1.48: a reference jump lands on the target instruction's
    // line and highlights it like a search match. Searching takes
    // over from here.
    val highlightLine = remember(result, highlightPc) {
        smaliLineForPc(result, highlightPc)
    }
    LaunchedEffect(highlightLine) {
        if (highlightLine >= 0) listState.scrollToItem(highlightLine)
    }
    Column(modifier.fillMaxSize()) {
        Text(
            text = methodSig,
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
        )
        if (annotations.isNotEmpty()) {
            Text(
                text = stringResource(
                    R.string.dex_annotations_title,
                    annotations.size
                ),
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(start = 12.dp, end = 12.dp, top = 4.dp)
            )
            for (annotation in annotations) {
                Text(
                    text = annotation.render(),
                    fontFamily = FontFamily.Monospace,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(start = 12.dp, end = 12.dp, top = 2.dp)
                )
            }
        }
        // Parameter annotations, grouped by parameter number in
        // order. A method with none shows nothing here.
        if (paramAnnotations.isNotEmpty()) {
            for ((paramIndex, paramAnns) in paramAnnotations.entries.sortedBy { it.key }) {
                Text(
                    text = stringResource(R.string.dex_param_title, paramIndex),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = 12.dp, end = 12.dp, top = 4.dp)
                )
                for (annotation in paramAnns) {
                    Text(
                        text = annotation.render(),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(start = 12.dp, end = 12.dp, top = 2.dp)
                    )
                }
            }
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            MtSearchField(
                value = query,
                onValueChange = { query = it },
                hint = stringResource(R.string.smali_search_hint),
                modifier = Modifier.weight(1f)
            )
            if (query.isNotBlank()) {
                val countText = if (matches.isEmpty()) {
                    stringResource(R.string.smali_not_found)
                } else {
                    stringResource(
                        R.string.smali_match_count,
                        currentMatch + 1, matches.size
                    )
                }
                Text(
                    text = countText,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = 8.dp)
                )
                IconButton(
                    enabled = matches.size > 1,
                    onClick = {
                        if (matches.isNotEmpty()) {
                            currentMatch =
                                (currentMatch - 1 + matches.size) % matches.size
                        }
                    }
                ) {
                    Icon(Icons.Filled.KeyboardArrowUp, stringResource(R.string.smali_prev_match))
                }
                IconButton(
                    enabled = matches.size > 1,
                    onClick = {
                        if (matches.isNotEmpty()) {
                            currentMatch = (currentMatch + 1) % matches.size
                        }
                    }
                ) {
                    Icon(Icons.Filled.KeyboardArrowDown, stringResource(R.string.smali_next_match))
                }
            }
        }
        Text(
            text = stringResource(R.string.smali_instructions, result.instructionCount),
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
        )
        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize()
        ) {
            itemsIndexed(lines, key = { index, _ -> index }) { index, line ->
                val isCurrentMatch = query.isNotBlank() &&
                    matches.isNotEmpty() &&
                    matches[currentMatch.coerceIn(0, matches.size - 1)] == index
                // v0.1.48: the jumped-to instruction line, same
                // yellow as a search match.
                val isHighlightLine = index == highlightLine
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            if (isCurrentMatch || isHighlightLine) smaliMatchYellow
                            else Color.Transparent
                        )
                        .padding(horizontal = 8.dp, vertical = 1.dp)
                ) {
                    Text(
                        text = (index + 1).toString(),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier
                            .width(40.dp)
                            .padding(end = 8.dp)
                    )
                    Text(
                        text = line,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 13.sp,
                        lineHeight = 18.sp,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}
