package com.tuxunmanager.android

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp

@Composable
private fun OptionRow(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 10.dp)
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(selected = selected, onClick = onClick)
        Text(
            text = text,
            fontSize = 15.sp,
            modifier = Modifier.padding(start = 8.dp)
        )
    }
}

@Composable
fun SettingsScreen(
    prefs: Prefs,
    onLanguageChanged: () -> Unit,
    onThemeChanged: (String) -> Unit,
    onBack: () -> Unit
) {
    var language by remember { mutableStateOf(prefs.language) }
    var theme by remember { mutableStateOf(prefs.theme) }
    val context = LocalContext.current
    // Read once: the log only changes when the app crashes, and a
    // crash always restarts the app, so it cannot change under us.
    val crashLog = remember { CrashLog.read(context) }
    var crashDetail by remember { mutableStateOf<String?>(null) }
    Column(Modifier.fillMaxSize()) {
        MtTopBarOneLine(
            title = stringResource(R.string.settings),
            onBack = onBack
        )
        LazyColumn(Modifier.fillMaxSize()) {
            item {
                Text(
                    text = stringResource(R.string.language),
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(12.dp, 12.dp, 12.dp, 4.dp)
                )
            }
            item {
                OptionRow(stringResource(R.string.language_system), language == Prefs.LANGUAGE_SYSTEM) {
                    language = Prefs.LANGUAGE_SYSTEM
                    prefs.language = Prefs.LANGUAGE_SYSTEM
                    onLanguageChanged()
                }
            }
            item {
                OptionRow(stringResource(R.string.language_zh), language == Prefs.LANGUAGE_ZH) {
                    language = Prefs.LANGUAGE_ZH
                    prefs.language = Prefs.LANGUAGE_ZH
                    onLanguageChanged()
                }
            }
            item {
                OptionRow(stringResource(R.string.language_en), language == Prefs.LANGUAGE_EN) {
                    language = Prefs.LANGUAGE_EN
                    prefs.language = Prefs.LANGUAGE_EN
                    onLanguageChanged()
                }
            }
            item {
                Text(
                    text = stringResource(R.string.language_changed),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                )
            }
            item {
                Text(
                    text = stringResource(R.string.theme),
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(12.dp, 12.dp, 12.dp, 4.dp)
                )
            }
            item {
                OptionRow(stringResource(R.string.theme_system), theme == Prefs.THEME_SYSTEM) {
                    theme = Prefs.THEME_SYSTEM
                    prefs.theme = Prefs.THEME_SYSTEM
                    onThemeChanged(Prefs.THEME_SYSTEM)
                }
            }
            item {
                OptionRow(stringResource(R.string.theme_light), theme == Prefs.THEME_LIGHT) {
                    theme = Prefs.THEME_LIGHT
                    prefs.theme = Prefs.THEME_LIGHT
                    onThemeChanged(Prefs.THEME_LIGHT)
                }
            }
            item {
                OptionRow(stringResource(R.string.theme_dark), theme == Prefs.THEME_DARK) {
                    theme = Prefs.THEME_DARK
                    prefs.theme = Prefs.THEME_DARK
                    onThemeChanged(Prefs.THEME_DARK)
                }
            }
            item {
                Text(
                    text = stringResource(R.string.crash_log),
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(12.dp, 12.dp, 12.dp, 4.dp)
                )
            }
            item {
                Text(
                    text = stringResource(R.string.crash_log_hint),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                )
            }
            item {
                val crash = crashLog
                if (crash == null) {
                    Text(
                        text = stringResource(R.string.crash_log_none),
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(12.dp, 8.dp, 12.dp, 12.dp)
                    )
                } else {
                    val summary = CrashLog.parseSummary(crash)
                        ?: (crash.lines().firstOrNull { it.isNotBlank() }.orEmpty() to "")
                    Surface(
                        shape = RectangleShape,
                        border = BorderStroke(
                            1.dp, MaterialTheme.colorScheme.outlineVariant
                        ),
                        color = MaterialTheme.colorScheme.surface,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                            .clickable { crashDetail = crash }
                    ) {
                        Column(Modifier.padding(12.dp)) {
                            Text(
                                text = summary.first,
                                fontSize = 14.sp
                            )
                            Text(
                                text = summary.second,
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
    crashDetail?.let { text ->
        MtDialog(
            onDismiss = { crashDetail = null },
            title = stringResource(R.string.crash_log),
            leftButton = {
                MtTextButton(stringResource(R.string.cancel)) { crashDetail = null }
            },
            rightButtons = {
                MtTextButton(stringResource(R.string.copy)) {
                    val cm = context.getSystemService(Context.CLIPBOARD_SERVICE)
                        as ClipboardManager
                    cm.setPrimaryClip(
                        ClipData.newPlainText("crash-log", text)
                    )
                    Toast.makeText(
                        context,
                        context.getString(R.string.copied),
                        Toast.LENGTH_SHORT
                    ).show()
                }
                MtTextButton(stringResource(R.string.crash_log_share)) {
                    val send = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, text)
                    }
                    context.startActivity(
                        Intent.createChooser(
                            send,
                            context.getString(R.string.crash_log_share)
                        )
                    )
                }
            }
        ) {
            Text(
                text = text,
                fontSize = 12.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 400.dp)
                    .verticalScroll(rememberScrollState())
            )
        }
    }
}

@Composable
fun AboutScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    var copied by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize()) {
        MtTopBarOneLine(
            title = stringResource(R.string.about),
            onBack = onBack
        )
        LazyColumn(
            Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp)
        ) {
            item {
                // In-app icon: the drawable copy, NOT the mipmap icon.
                // painterResource on a mipmap adaptive icon crashes on
                // first frame (TuxunDown 1.3.0 lesson).
                Image(
                    painter = painterResource(R.drawable.ic_launcher_foreground),
                    contentDescription = null,
                    modifier = Modifier
                        .size(64.dp)
                        .padding(top = 12.dp)
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = stringResource(R.string.app_name),
                    fontSize = 18.sp
                )
                Text(
                    text = stringResource(R.string.version) + ": " + BuildConfig.VERSION_NAME,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    text = stringResource(R.string.about_intro),
                    fontSize = 14.sp
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = stringResource(R.string.about_icon_note),
                    fontSize = 14.sp
                )
                Spacer(Modifier.height(12.dp))
                Surface(
                    shape = RectangleShape,
                    border = BorderStroke(
                        1.dp, MaterialTheme.colorScheme.outlineVariant
                    ),
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(12.dp)) {
                        Text(
                            text = stringResource(R.string.license),
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = stringResource(R.string.license_gplv3),
                            fontSize = 14.sp
                        )
                        Spacer(Modifier.height(12.dp))
                        Text(
                            text = stringResource(R.string.repo_address),
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "github.com/liyuzhou79-star/TXManager",
                                fontSize = 14.sp,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(onClick = {
                                val cm = context.getSystemService(Context.CLIPBOARD_SERVICE)
                                    as ClipboardManager
                                cm.setPrimaryClip(
                                    ClipData.newPlainText(
                                        "repo",
                                        "https://github.com/liyuzhou79-star/TXManager"
                                    )
                                )
                                copied = true
                            }) {
                                Icon(Icons.Filled.ContentCopy, stringResource(R.string.copied))
                            }
                        }
                        if (copied) {
                            Text(
                                text = stringResource(R.string.copied),
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}
