package com.tuxunmanager.android

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.provider.Settings
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tuxunmanager.android.ui.theme.TXManagerTheme
import java.io.File

private enum class AppScreen { BROWSER, SETTINGS, ABOUT }

class MainActivity : ComponentActivity() {

    private var hasAccess by mutableStateOf(false)
    private var themeCode by mutableStateOf(Prefs.THEME_SYSTEM)
    private var lastBackPressMs = 0L

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(wrapContextWithLanguage(newBase))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        // First thing: a crash anywhere after this point leaves a
        // readable log behind (v0.1.1).
        CrashLog.install(this)
        super.onCreate(savedInstanceState)
        val prefs = Prefs(this)
        themeCode = prefs.theme
        hasAccess = checkAllFilesAccess()
        val startDir = startDir()
        val trashRoot = File(cacheDir, "trash").apply { mkdirs() }
        setContent {
            val darkTheme = when (themeCode) {
                Prefs.THEME_LIGHT -> false
                Prefs.THEME_DARK -> true
                else -> isSystemInDarkTheme()
            }
            TXManagerTheme(darkTheme = darkTheme) {
                val vm: BrowserViewModel = viewModel(
                    factory = object : ViewModelProvider.Factory {
                        @Suppress("UNCHECKED_CAST")
                        override fun <T : ViewModel> create(modelClass: Class<T>): T {
                            return BrowserViewModel(startDir, trashRoot, prefs) as T
                        }
                    }
                )
                var screen by mutableStateOf(AppScreen.BROWSER)
                var viewer by mutableStateOf<ViewerTarget?>(null)
                val activePane by vm.activePane.collectAsState()
                val left by vm.left.collectAsState()
                val right by vm.right.collectAsState()
                val active = if (activePane == 0) left else right

                BackHandler(enabled = viewer != null) {
                    viewer = null
                }
                BackHandler(enabled = viewer == null && screen != AppScreen.BROWSER) {
                    screen = AppScreen.BROWSER
                }
                // MT: back goes up one level; at the filesystem root it
                // asks once, then exits on the second press.
                BackHandler(
                    enabled = viewer == null && screen == AppScreen.BROWSER &&
                        active.current.parentFile != null
                ) {
                    vm.goUp(activePane)
                }
                BackHandler(
                    enabled = viewer == null && screen == AppScreen.BROWSER &&
                        active.current.parentFile == null
                ) {
                    val now = System.currentTimeMillis()
                    if (now - lastBackPressMs < 2000) {
                        finish()
                    } else {
                        lastBackPressMs = now
                        Toast.makeText(
                            this@MainActivity,
                            getString(R.string.press_back_again),
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                when (val target = viewer) {
                    null -> when (screen) {
                        AppScreen.BROWSER -> BrowserScreen(
                            vm = vm,
                            hasAccess = hasAccess,
                            onRequestPermission = { openAllFilesSettings() },
                            onOpenViewer = { viewer = it },
                            onOpenSettings = { screen = AppScreen.SETTINGS },
                            onOpenAbout = { screen = AppScreen.ABOUT }
                        )
                        AppScreen.SETTINGS -> SettingsScreen(
                            prefs = prefs,
                            onLanguageChanged = { recreate() },
                            onThemeChanged = { themeCode = it },
                            onBack = { screen = AppScreen.BROWSER }
                        )
                        AppScreen.ABOUT -> AboutScreen(
                            prefs = prefs,
                            onBack = { screen = AppScreen.BROWSER }
                        )
                    }
                    else -> ViewerScreen(target = target, onBack = { viewer = null })
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        // Re-read on every resume: the user may just have come back
        // from system settings having granted all-files access.
        // BrowserScreen watches this flag and re-points both panes
        // at the real root when it flips to granted.
        hasAccess = checkAllFilesAccess()
    }

    private fun startDir(): File {
        return if (hasAccess) {
            externalRoot()
        } else {
            getExternalFilesDir(null) ?: filesDir
        }
    }

    private fun checkAllFilesAccess(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            Environment.isExternalStorageManager()
        } else {
            @Suppress("DEPRECATION")
            checkSelfPermission(
                android.Manifest.permission.READ_EXTERNAL_STORAGE
            ) == android.content.pm.PackageManager.PERMISSION_GRANTED
        }
    }

    private fun openAllFilesSettings() {
        try {
            val intent = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                Intent(
                    Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION,
                    Uri.parse("package:$packageName")
                )
            } else {
                Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                    data = Uri.parse("package:$packageName")
                }
            }
            startActivity(intent)
        } catch (_: Exception) {
            Toast.makeText(
                this,
                getString(R.string.open_settings_failed),
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
