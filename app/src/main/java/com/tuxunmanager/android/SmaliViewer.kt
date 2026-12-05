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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SmaliViewer(dex: DexFile, method: DexMethodEntry, onBack: () -> Unit) {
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
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.back_history))
                    }
                }
            )
        }
    ) { padding ->
        when (val state = loadState) {
            SmaliLoadState.Loading -> Box(
                Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
            SmaliLoadState.Failed -> Box(
                Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.smali_decode_failed),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            is SmaliLoadState.Ready -> SmaliText(
                result = state.result,
                methodSig = method.sig.render(),
                modifier = Modifier.padding(padding)
            )
        }
    }
}

@Composable
private fun SmaliText(
    result: SmaliDecodeResult,
    methodSig: String,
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
    Column(modifier.fillMaxSize()) {
        Text(
            text = methodSig,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text(stringResource(R.string.smali_search_hint)) },
                leadingIcon = { Icon(Icons.Filled.Search, null) },
                singleLine = true,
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
                    style = MaterialTheme.typography.bodySmall,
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
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
        )
        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize()
        ) {
            itemsIndexed(lines, key = { index, _ -> index }) { index, line ->
                val isCurrentMatch = query.isNotBlank() &&
                    matches.isNotEmpty() &&
                    matches[currentMatch.coerceIn(0, matches.size - 1)] == index
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            if (isCurrentMatch) smaliMatchYellow else Color.Transparent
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
