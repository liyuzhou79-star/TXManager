package com.tuxunmanager.android

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

@Composable
fun FileDetailsScreen(file: File, onBack: () -> Unit) {
    val type = fileTypeOf(file)
    val linkTarget = symlinkTarget(file)
    val childCount = produceState(initialValue = -1, key1 = file.absolutePath) {
        value = withContext(Dispatchers.IO) {
            if (type == FileType.FOLDER) countChildren(file) else -1
        }
    }.value
    Column(Modifier.fillMaxSize()) {
        MtTopBarOneLine(
            title = stringResource(R.string.details_title),
            onBack = onBack
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 12.dp, vertical = 12.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                FileTypeIcon(type)
                Spacer(Modifier.width(12.dp))
                Text(
                    text = file.name,
                    fontSize = 14.sp,
                    modifier = Modifier.weight(1f)
                )
            }
            Spacer(Modifier.height(16.dp))
            DetailRow(
                stringResource(R.string.details_type),
                stringResource(
                    if (type == FileType.FOLDER) R.string.is_folder else R.string.is_file
                )
            )
            DetailRow(stringResource(R.string.file_path), file.absolutePath)
            if (type == FileType.FOLDER) {
                DetailRow(
                    stringResource(R.string.file_size),
                    if (childCount < 0) stringResource(R.string.details_unknown)
                    else stringResource(R.string.details_items, childCount)
                )
            } else {
                DetailRow(stringResource(R.string.file_size), formatSize(file.length()))
            }
            DetailRow(
                stringResource(R.string.file_date),
                formatDateTime(file.lastModified())
            )
            DetailRow(
                stringResource(R.string.details_permissions),
                permissionString(file)
            )
            if (linkTarget != null) {
                DetailRow(stringResource(R.string.details_target), linkTarget)
            }
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Text(
            text = label,
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            fontSize = 14.sp
        )
    }
}
