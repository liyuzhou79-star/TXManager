package com.tuxunmanager.android

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.BackHandler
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
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Save
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.SystemUpdate
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.vector.ImageVector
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
        }
    }
}

@Composable
fun AboutScreen(prefs: Prefs, onBack: () -> Unit) {
    val context = LocalContext.current
    var showLicense by remember { mutableStateOf(false) }
    var saveLog by remember { mutableStateOf(prefs.saveCrashLog) }
    // Read once: the log only changes when the app crashes, and a
    // crash always restarts the app, so it cannot change under us.
    val crashLog = remember { CrashLog.read(context) }
    val crashFile = remember { CrashLog.exportFile(CrashLog.dir(context)) }
    var crashDetail by remember { mutableStateOf<String?>(null) }
    BackHandler(enabled = showLicense) { showLicense = false }
    if (showLicense) {
        LicenseScreen(onBack = { showLicense = false })
        return
    }
    Column(Modifier.fillMaxSize()) {
        MtTopBarOneLine(
            title = stringResource(R.string.about),
            onBack = onBack
        )
        LazyColumn(Modifier.fillMaxSize()) {
            item {
                Surface(
                    shape = RectangleShape,
                    border = BorderStroke(
                        1.dp, MaterialTheme.colorScheme.outlineVariant
                    ),
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                ) {
                    Column(Modifier.padding(12.dp)) {
                        // In-app icon: the drawable copy, NOT the mipmap icon.
                        // painterResource on a mipmap adaptive icon crashes on
                        // first frame (TuxunDown 1.3.0 lesson).
                        Image(
                            painter = painterResource(R.drawable.ic_launcher_foreground),
                            contentDescription = null,
                            modifier = Modifier.size(64.dp)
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
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = stringResource(R.string.about_intro),
                            fontSize = 14.sp
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = stringResource(R.string.about_icon_note),
                            fontSize = 14.sp
                        )
                    }
                }
            }
            item {
                Text(
                    text = stringResource(R.string.about_group),
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(12.dp, 12.dp, 12.dp, 4.dp)
                )
            }
            item {
                AboutRow(
                    icon = Icons.Filled.Code,
                    title = stringResource(R.string.about_view_source),
                    subtitle = "github.com/liyuzhou79-star/TXManager",
                    onClick = {
                        if (!openLink(
                                context,
                                "https://github.com/liyuzhou79-star/TXManager"
                            )
                        ) {
                            Toast.makeText(
                                context,
                                context.getString(R.string.about_open_link_failed),
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                )
            }
            item {
                AboutRow(
                    icon = Icons.Filled.Description,
                    title = stringResource(R.string.about_license_open),
                    subtitle = stringResource(R.string.license_gplv3),
                    onClick = { showLicense = true }
                )
            }
            item {
                AboutRow(
                    icon = Icons.Filled.SystemUpdate,
                    title = stringResource(R.string.about_get_updates),
                    subtitle = stringResource(R.string.about_get_updates_sub),
                    onClick = {
                        if (!openLink(
                                context,
                                "https://github.com/liyuzhou79-star/TXManager/releases"
                            )
                        ) {
                            Toast.makeText(
                                context,
                                context.getString(R.string.about_open_link_failed),
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                )
            }
            item {
                Text(
                    text = stringResource(R.string.about_debug_group),
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(12.dp, 12.dp, 12.dp, 4.dp)
                )
            }
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Filled.Save, null, modifier = Modifier.size(24.dp))
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 12.dp, end = 8.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.about_save_log),
                            fontSize = 15.sp
                        )
                        Text(
                            text = stringResource(R.string.about_save_log_sub),
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Switch(
                        checked = saveLog,
                        onCheckedChange = {
                            saveLog = it
                            prefs.saveCrashLog = it
                        }
                    )
                }
            }
            item {
                AboutRow(
                    icon = Icons.Filled.Share,
                    title = stringResource(R.string.about_export_log),
                    subtitle = if (crashFile != null) {
                        stringResource(R.string.about_export_log_sub)
                    } else {
                        stringResource(R.string.crash_log_none)
                    },
                    onClick = {
                        val file = crashFile
                        if (file == null) {
                            Toast.makeText(
                                context,
                                context.getString(R.string.crash_log_none),
                                Toast.LENGTH_SHORT
                            ).show()
                        } else if (!shareFiles(context, listOf(file))) {
                            Toast.makeText(
                                context,
                                context.getString(R.string.about_export_failed),
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                )
            }
            item {
                if (crashLog == null) {
                    AboutRow(
                        icon = Icons.Filled.BugReport,
                        title = stringResource(R.string.crash_log),
                        subtitle = stringResource(R.string.crash_log_none),
                        onClick = null
                    )
                } else {
                    val summary = CrashLog.parseSummary(crashLog)
                        ?: (crashLog.lines().firstOrNull { it.isNotBlank() }.orEmpty() to "")
                    AboutRow(
                        icon = Icons.Filled.BugReport,
                        title = stringResource(R.string.crash_log),
                        subtitle = if (summary.second.isEmpty()) {
                            summary.first
                        } else {
                            summary.first + "\n" + summary.second
                        },
                        onClick = { crashDetail = crashLog }
                    )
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

/**
 * One About page list row: left icon + title + subtitle + right
 * arrow. Padding goes BEFORE clickable, so the whole row takes
 * taps (v0.1.81 sweep rule). onClick null means the row is plain
 * text with no arrow and no tap target — never a dead button.
 */
@Composable
private fun AboutRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: (() -> Unit)?
) {
    var rowModifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 12.dp, vertical = 10.dp)
    if (onClick != null) {
        rowModifier = rowModifier.clickable(onClick = onClick)
    }
    Row(
        modifier = rowModifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, modifier = Modifier.size(24.dp))
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 12.dp, end = 8.dp)
        ) {
            Text(
                text = title,
                fontSize = 15.sp
            )
            Text(
                text = subtitle,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        if (onClick != null) {
            Icon(
                Icons.Filled.KeyboardArrowRight,
                null,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

/** GPLv3 text page: the repo LICENSE, verbatim, from assets. */
@Composable
private fun LicenseScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val text = remember {
        try {
            context.assets.open("gplv3.txt").bufferedReader().readText()
        } catch (_: Exception) {
            null
        }
    }
    Column(Modifier.fillMaxSize()) {
        MtTopBarOneLine(
            title = stringResource(R.string.license),
            onBack = onBack
        )
        if (text == null) {
            Text(
                text = stringResource(R.string.about_license_error),
                fontSize = 14.sp,
                modifier = Modifier.padding(12.dp)
            )
        } else {
            Text(
                text = text,
                fontSize = 13.sp,
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(12.dp)
            )
        }
    }
}

/** Opens a web link in the browser. False when no app can open it. */
private fun openLink(context: Context, url: String): Boolean {
    return try {
        context.startActivity(
            Intent(Intent.ACTION_VIEW, Uri.parse(url))
        )
        true
    } catch (_: Exception) {
        false
    }
}
