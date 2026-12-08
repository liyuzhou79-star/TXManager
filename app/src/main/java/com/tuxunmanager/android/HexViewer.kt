package com.tuxunmanager.android

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

/** One page of hex is 78 chars wide at 12sp monospace; fix the list width
 *  so the whole list scrolls sideways as one unit. */
private val HEX_LIST_WIDTH = 580.dp

private sealed interface HexPageState {
    data object Loading : HexPageState
    data object Empty : HexPageState
    data class Ready(val bytes: ByteArray) : HexPageState
    data object Failed : HexPageState
}

private sealed interface HexSearchState {
    data object Idle : HexSearchState
    data object Searching : HexSearchState
    data class Found(val offset: Long) : HexSearchState
    data object NotFound : HexSearchState
}

/** A formatted row with the matched bytes highlighted (hex + ASCII parts). */
private fun hexRowText(
    rowOffset: Long,
    bytes: ByteArray,
    length: Int,
    match: Pair<Long, Int>?,
    highlight: SpanStyle,
    addrWidth: Int
): AnnotatedString {
    val plain = formatHexRow(rowOffset, bytes, length, addrWidth)
    val m = match ?: return AnnotatedString(plain)
    val mStart = maxOf(m.first, rowOffset)
    val mEnd = minOf(m.first + m.second, rowOffset + length)
    if (mStart >= mEnd) return AnnotatedString(plain)
    return buildAnnotatedString {
        append(plain)
        for (j in (mStart - rowOffset).toInt() until (mEnd - rowOffset).toInt()) {
            addStyle(highlight, hexCharStart(j, addrWidth), hexCharStart(j, addrWidth) + 2)
            addStyle(highlight, asciiCharStart(j, addrWidth), asciiCharStart(j, addrWidth) + 1)
        }
    }
}

@Composable
fun HexViewer(file: File, onBack: () -> Unit) {
    val scope = rememberCoroutineScope()
    val reader = remember(file) { HexFileReader(file) }
    DisposableEffect(reader) { onDispose { reader.close() } }
    val pageCount = reader.pageCount

    var page by remember { mutableStateOf(0) }
    var query by remember { mutableStateOf("") }
    var searchState by remember { mutableStateOf<HexSearchState>(HexSearchState.Idle) }
    var match by remember { mutableStateOf<Pair<Long, Int>?>(null) }
    var lastNeedle by remember { mutableStateOf<ByteArray?>(null) }
    val listState = rememberLazyListState()
    val hScroll = rememberScrollState()
    val highlightStyle = SpanStyle(background = MaterialTheme.colorScheme.primaryContainer)

    val pageState by produceState<HexPageState>(
        initialValue = HexPageState.Loading,
        key1 = file,
        key2 = page
    ) {
        value = withContext(Dispatchers.IO) {
            if (reader.length == 0L) {
                HexPageState.Empty
            } else {
                runCatching { HexPageState.Ready(reader.readPage(page)) }
                    .getOrElse { HexPageState.Failed }
            }
        }
    }

    // The matched bytes may sit on this page: scroll the row into view.
    val matchRow = match?.let { (offset, _) ->
        if (offset / HEX_PAGE_BYTES == page.toLong()) {
            ((offset % HEX_PAGE_BYTES) / HEX_BYTES_PER_ROW).toInt()
        } else {
            null
        }
    }
    LaunchedEffect(matchRow) {
        if (matchRow != null) listState.scrollToItem(matchRow)
    }

    fun runSearch(needle: ByteArray, fromOffset: Long) {
        searchState = HexSearchState.Searching
        scope.launch {
            val found = withContext(Dispatchers.IO) {
                runCatching { reader.find(needle, fromOffset) }.getOrNull()
            }
            if (found == null) {
                searchState = HexSearchState.NotFound
            } else {
                match = found to needle.size
                lastNeedle = needle
                searchState = HexSearchState.Found(found)
                page = (found / HEX_PAGE_BYTES).toInt()
            }
        }
    }

    fun searchFromStart() {
        val needle = parseSearchQuery(query) ?: return
        runSearch(needle, 0L)
    }

    fun searchNext() {
        val needle = lastNeedle ?: return
        val from = (match?.first ?: 0L) + 1
        runSearch(needle, from)
    }

    Column(Modifier.fillMaxSize()) {
        MtTopBarTwoLine(
            title = file.name,
            subtitle = formatSize(reader.length),
            onBack = onBack
        )
        Column(Modifier.fillMaxSize()) {
            MtSearchField(
                value = query,
                onValueChange = {
                    query = it
                    match = null
                    searchState = HexSearchState.Idle
                },
                hint = stringResource(R.string.hex_search_hint),
                modifier = Modifier.fillMaxWidth(),
                onSearch = { searchFromStart() }
            )
            val state = searchState
            if (state != HexSearchState.Idle) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    when (state) {
                        HexSearchState.Searching -> {
                            Text(
                                text = stringResource(R.string.hex_searching),
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(start = 8.dp)
                            )
                        }
                        is HexSearchState.Found -> {
                            Text(
                                text = stringResource(
                                    R.string.hex_found_at,
                                    "%08X".format(state.offset)
                                ),
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(Modifier.weight(1f))
                            MtTextButton(stringResource(R.string.hex_next_match)) {
                                searchNext()
                            }
                        }
                        HexSearchState.NotFound -> {
                            Text(
                                text = stringResource(R.string.hex_not_found),
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                        HexSearchState.Idle -> Unit
                    }
                }
                if (state == HexSearchState.Searching) {
                    MtSquareProgress(null, Modifier.padding(horizontal = 12.dp))
                }
            }
            // v0.1.81: no pages, no pager — an empty file used to
            // show "page 1 of 0" here.
            if (pageCount > 0) {
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp, vertical = 2.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    MtTextButton(
                        stringResource(R.string.hex_prev_page),
                        enabled = page > 0
                    ) { page-- }
                    Spacer(Modifier.weight(1f))
                    Text(
                        text = stringResource(R.string.hex_page, page + 1, pageCount) +
                            " · " + formatSize(reader.length),
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.weight(1f))
                    MtTextButton(
                        stringResource(R.string.hex_next_page),
                        enabled = page < pageCount - 1
                    ) { page++ }
                }
            }
            when (val ps = pageState) {
                HexPageState.Loading -> MtSquareProgress(
                    null,
                    Modifier.padding(top = 8.dp)
                )
                HexPageState.Empty -> Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.hex_empty),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
                HexPageState.Failed -> Box(
                    Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.cannot_open),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
                is HexPageState.Ready -> {
                    val bytes = ps.bytes
                    val pageOffset = page.toLong() * HEX_PAGE_BYTES
                    // v0.1.99: past 4 GiB the row address is 9 digits
                    // wide, so the row and the highlight both need
                    // the file's address width — one width for the
                    // whole file, computed once here.
                    val addrWidth = hexAddressWidth(reader.length)
                    val rowCount = (bytes.size + HEX_BYTES_PER_ROW - 1) / HEX_BYTES_PER_ROW
                    Box(
                        Modifier
                            .fillMaxSize()
                            .horizontalScroll(hScroll)
                    ) {
                        LazyColumn(
                            state = listState,
                            modifier = Modifier.width(HEX_LIST_WIDTH)
                        ) {
                            items(rowCount) { row ->
                                val start = row * HEX_BYTES_PER_ROW
                                val len = minOf(HEX_BYTES_PER_ROW, bytes.size - start)
                                val rowBytes = bytes.copyOfRange(start, start + len)
                                Text(
                                    text = hexRowText(
                                        pageOffset + start,
                                        rowBytes,
                                        len,
                                        match,
                                        highlightStyle,
                                        addrWidth
                                    ),
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = 12.sp,
                                    softWrap = false,
                                    modifier = Modifier.padding(
                                        horizontal = 8.dp,
                                        vertical = 1.dp
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
