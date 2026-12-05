package com.tuxunmanager.android

import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.graphics.drawable.Drawable
import java.io.File

data class ApkInfo(
    val label: String,
    val packageName: String,
    val versionName: String,
    val versionCode: Long,
    val icon: Drawable?,
    val permissions: List<String>,
    val fileSize: Long
)

/** Read an APK file's info without installing it. Returns null when
 *  the file cannot be parsed (broken download, not really an APK). */
fun loadApkInfo(pm: PackageManager, apkFile: File): ApkInfo? {
    return try {
        val flags = PackageManager.GET_PERMISSIONS or PackageManager.GET_META_DATA
        val info: PackageInfo = pm.getPackageArchiveInfo(apkFile.absolutePath, flags) ?: return null
        val appInfo = info.applicationInfo ?: return null
        appInfo.sourceDir = apkFile.absolutePath
        appInfo.publicSourceDir = apkFile.absolutePath
        val label = try {
            appInfo.loadLabel(pm).toString()
        } catch (_: Exception) {
            apkFile.nameWithoutExtension
        }
        val icon = try {
            appInfo.loadIcon(pm)
        } catch (_: Exception) {
            null
        }
        val permissions = info.requestedPermissions?.toList()?.sorted() ?: emptyList()
        val versionCode = try {
            @Suppress("DEPRECATION")
            if (android.os.Build.VERSION.SDK_INT >= 28) info.longVersionCode else info.versionCode.toLong()
        } catch (_: Exception) {
            0L
        }
        ApkInfo(
            label = label,
            packageName = appInfo.packageName,
            versionName = info.versionName ?: "",
            versionCode = versionCode,
            icon = icon,
            permissions = permissions,
            fileSize = apkFile.length()
        )
    } catch (_: Exception) {
        null
    }
}
