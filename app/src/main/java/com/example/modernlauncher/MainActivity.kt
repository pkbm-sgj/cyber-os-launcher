/**
 * ==============================================================================
 * CYBER-OS LAUNCHER: HACKER TERMINAL x IPHONE OS HYBRID (KOTLIN + JETPACK COMPOSE)
 * ==============================================================================
 *
 * FITUR UNGGULAN:
 * 1. Cyber Dynamic Island (iPhone OS): Pill interaktif di atas layar yang dapat
 *    diperluas untuk melihat status RAM, Baterai, Senter, Terminal, & Control Center.
 * 2. Animated Background Engine: 5 mode latar animasi real-time (iOS Aurora Mesh,
 *    Matrix Digital Rain, Cyber Neural Grid, Tactical Radar, & Live Wallpaper Asli).
 * 3. iOS Bento Telemetry Widgets: Jam & tanggal gaya iOS + monitor RAM, Storage,
 *    dan Baterai secara real-time.
 * 4. Interactive Hacker Terminal (`root@cyber-os:~#`): Jalankan perintah nyata seperti
 *    `open <nama_app>`, `sysinfo`, `ls`, `bg`, `matrix`, `theme`, `hide <app>`, `vault`.
 * 5. iOS 18 Control Center x Hacker: Panel kaca buram (geser turun) dengan modul 2x2,
 *    slider vertikal Volume & Kecerahan asli, Senter, Animasi Latar, Suara, & Tema.
 * 6. Dual-Mode App Library & Secret Vault Biometrik: Kunci PIN 4-Digit (default: 1337)
 *    + Pemindai Sidik Jari tempel di layar (dengan animasi laser + BiometricPrompt).
 * 7. Paket Ikon 100% iPhone x Hacker & Menu Pengaturan Layar Penuh gaya iOS Settings.
 *
 * CATATAN PENTING:
 * - Ganti baris `package com.example.modernlauncher` di bawah jika nama package
 *   proyek Android Studio / GitHub Anda berbeda.
 * - Tidak memerlukan dependensi `material-icons-core` tambahan.
 * ==============================================================================
 */

package com.example.modernlauncher

import android.app.ActivityManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.drawable.AdaptiveIconDrawable
import android.graphics.drawable.BitmapDrawable
import android.graphics.drawable.Drawable
import android.hardware.biometrics.BiometricPrompt
import android.hardware.camera2.CameraCharacteristics
import android.hardware.camera2.CameraManager
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioTrack
import android.net.Uri
import android.os.BatteryManager
import android.os.Build
import android.os.Bundle
import android.os.CancellationSignal
import android.os.Environment
import android.os.StatFs
import android.provider.Settings
import android.util.Base64
import android.view.WindowManager
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.NetworkInterface
import java.net.Socket
import java.security.MessageDigest
import java.security.SecureRandom
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.sin
import kotlin.random.Random

// ==============================================================================
// 1. DATA MODELS, TEMA CYBER, & PREFERENCES STORAGE
// ==============================================================================

data class AppInfo(
    val label: String,
    val packageName: String,
    val icon: ImageBitmap?
)

data class SystemTelemetry(
    val batteryPct: Int = 100,
    val isCharging: Boolean = false,
    val ramUsedMb: Long = 0L,
    val ramTotalMb: Long = 1L,
    val storageUsedGb: Float = 0f,
    val storageTotalGb: Float = 1f
) {
    val ramPercent: Float get() = (ramUsedMb.toFloat() / ramTotalMb.coerceAtLeast(1L)).coerceIn(0f, 1f)
    val storagePercent: Float get() = (storageUsedGb / storageTotalGb.coerceAtLeast(1f)).coerceIn(0f, 1f)
}

data class CyberAccentTheme(
    val name: String,
    val primary: Color,
    val secondary: Color
)

val CyberThemes = listOf(
    CyberAccentTheme("Matrix Green", Color(0xFF00FF88), Color(0xFF00C86F)),
    CyberAccentTheme("Cyber Cyan", Color(0xFF00E5FF), Color(0xFF0091EA)),
    CyberAccentTheme("Crimson Hack", Color(0xFFFF2A6D), Color(0xFFD5004C)),
    CyberAccentTheme("iOS Gold", Color(0xFFFFC107), Color(0xFFFF8F00))
)

enum class AnimatedBgMode(val title: String, val shortName: String) {
    IOS_AURORA("iOS Aurora Mesh", "Aurora"),
    MATRIX_RAIN("Matrix Digital Rain", "Matrix"),
    CYBER_GRID("Cyber Neural Grid", "Neural"),
    RADAR_SCAN("Tactical Radar", "Radar"),
    ULTRA_LIGHT("Static Cyber (0% CPU)", "Enteng"),
    SYSTEM_LIVE("Live Wallpaper Asli", "System")
}

data class TerminalLine(
    val text: String,
    val isCommand: Boolean = false,
    val isError: Boolean = false
)

object CyberPrefs {
    private const val PREF_NAME = "cyber_os_launcher_prefs"
    private const val KEY_HOME_APPS = "home_apps"
    private const val KEY_DOCK_APPS = "dock_apps"
    private const val KEY_HIDDEN_APPS = "hidden_apps"
    private const val KEY_GRID_COLS = "grid_cols"
    private const val KEY_SHOW_LABELS = "show_labels"
    private const val KEY_BG_MODE = "bg_mode"
    private const val KEY_THEME_INDEX = "theme_index"
    private const val KEY_HACKER_LIST_MODE = "hacker_list_mode"
    private const val KEY_VAULT_PIN = "vault_pin"
    private const val KEY_SOUND_ENABLED = "sound_enabled"
    private const val KEY_CUSTOM_IOS_ICONS = "custom_ios_icons"

    private fun prefs(context: Context) = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun getSet(context: Context, key: String): Set<String> =
        prefs(context).getStringSet(key, emptySet())?.toSet() ?: emptySet()

    fun toggleSetItem(context: Context, key: String, pkg: String, maxSize: Int = 50): Set<String> {
        val current = getSet(context, key).toMutableSet()
        if (current.contains(pkg)) {
            current.remove(pkg)
        } else {
            if (current.size < maxSize) current.add(pkg)
        }
        prefs(context).edit().putStringSet(key, current).apply()
        return current
    }

    fun getHomeApps(context: Context) = getSet(context, KEY_HOME_APPS)
    fun toggleHomeApp(context: Context, pkg: String) = toggleSetItem(context, KEY_HOME_APPS, pkg, 20)

    fun getDockApps(context: Context) = getSet(context, KEY_DOCK_APPS)
    fun toggleDockApp(context: Context, pkg: String) = toggleSetItem(context, KEY_DOCK_APPS, pkg, 4)

    fun getHiddenApps(context: Context) = getSet(context, KEY_HIDDEN_APPS)
    fun toggleHiddenApp(context: Context, pkg: String) = toggleSetItem(context, KEY_HIDDEN_APPS, pkg, 100)

    fun getGridColumns(context: Context) = prefs(context).getInt(KEY_GRID_COLS, 4).coerceIn(4, 5)
    fun setGridColumns(context: Context, cols: Int) = prefs(context).edit().putInt(KEY_GRID_COLS, cols.coerceIn(4, 5)).apply()

    fun getShowLabels(context: Context) = prefs(context).getBoolean(KEY_SHOW_LABELS, true)
    fun setShowLabels(context: Context, show: Boolean) = prefs(context).edit().putBoolean(KEY_SHOW_LABELS, show).apply()

    fun getBgMode(context: Context): AnimatedBgMode {
        val savedName = prefs(context).getString(KEY_BG_MODE, null)
        return AnimatedBgMode.entries.firstOrNull { it.name == savedName } ?: AnimatedBgMode.MATRIX_RAIN
    }

    fun setBgMode(context: Context, mode: AnimatedBgMode) {
        prefs(context).edit().putString(KEY_BG_MODE, mode.name).apply()
    }

    fun getThemeIndex(context: Context) = prefs(context).getInt(KEY_THEME_INDEX, 0).coerceIn(0, CyberThemes.lastIndex)
    fun setThemeIndex(context: Context, idx: Int) = prefs(context).edit().putInt(KEY_THEME_INDEX, idx % CyberThemes.size).apply()

    fun isHackerListMode(context: Context) = prefs(context).getBoolean(KEY_HACKER_LIST_MODE, false)
    fun setHackerListMode(context: Context, enabled: Boolean) = prefs(context).edit().putBoolean(KEY_HACKER_LIST_MODE, enabled).apply()

    fun getVaultPin(context: Context) = prefs(context).getString(KEY_VAULT_PIN, "1337") ?: "1337"
    fun setVaultPin(context: Context, pin: String) {
        if (pin.length == 4 && pin.all { it.isDigit() }) {
            prefs(context).edit().putString(KEY_VAULT_PIN, pin).apply()
        }
    }

    fun isSoundEnabled(context: Context) = prefs(context).getBoolean(KEY_SOUND_ENABLED, true)
    fun setSoundEnabled(context: Context, enabled: Boolean) = prefs(context).edit().putBoolean(KEY_SOUND_ENABLED, enabled).apply()

    fun isCustomIosIconsEnabled(context: Context) = prefs(context).getBoolean(KEY_CUSTOM_IOS_ICONS, true)
    fun setCustomIosIconsEnabled(context: Context, enabled: Boolean) = prefs(context).edit().putBoolean(KEY_CUSTOM_IOS_ICONS, enabled).apply()
}

// ==============================================================================
// 2. CYBER SOUND ENGINE & BIOMETRIC HARDWARE HELPER
// ==============================================================================

object CyberSoundEngine {
    private const val SAMPLE_RATE = 22050

    fun playClick(enabled: Boolean) {
        if (!enabled) return
        playToneAsync(freqHz = 1150.0, durationMs = 24, volume = 0.22f)
    }

    fun playTerminal(enabled: Boolean) {
        if (!enabled) return
        playToneAsync(freqHz = 780.0, durationMs = 34, volume = 0.25f)
    }

    fun playScan(enabled: Boolean) {
        if (!enabled) return
        playSweepAsync(startFreq = 440.0, endFreq = 1320.0, durationMs = 220, volume = 0.22f)
    }

    fun playUnlock(enabled: Boolean) {
        if (!enabled) return
        playSweepAsync(startFreq = 660.0, endFreq = 1480.0, durationMs = 170, volume = 0.28f)
    }

    fun playError(enabled: Boolean) {
        if (!enabled) return
        playSweepAsync(startFreq = 320.0, endFreq = 160.0, durationMs = 190, volume = 0.30f)
    }

    private fun playToneAsync(freqHz: Double, durationMs: Int, volume: Float) {
        playSweepAsync(freqHz, freqHz, durationMs, volume)
    }

    private fun playSweepAsync(startFreq: Double, endFreq: Double, durationMs: Int, volume: Float) {
        Thread {
            try {
                val numSamples = (SAMPLE_RATE * durationMs) / 1000
                if (numSamples <= 0) return@Thread
                val buffer = ShortArray(numSamples)
                var phase = 0.0
                for (i in 0 until numSamples) {
                    val progress = i.toDouble() / numSamples.toDouble()
                    val freq = startFreq + (endFreq - startFreq) * progress
                    val env = when {
                        progress < 0.08 -> progress / 0.08
                        progress > 0.80 -> (1.0 - progress) / 0.20
                        else -> 1.0
                    }
                    phase += 2.0 * PI * freq / SAMPLE_RATE
                    buffer[i] = (sin(phase) * env * volume * Short.MAX_VALUE).toInt().toShort()
                }
                val track = AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(SAMPLE_RATE)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(buffer.size * 2)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()

                track.write(buffer, 0, buffer.size)
                track.play()
                Thread.sleep(durationMs.toLong() + 40L)
                track.stop()
                track.release()
            } catch (_: Exception) {
            }
        }.start()
    }
}

fun triggerHardwareBiometric(
    context: Context,
    onSuccess: () -> Unit,
    onFallbackOrError: (String) -> Unit
) {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.P) {
        onFallbackOrError("GUNAKAN PEMINDAI LAYAR ATAU PIN 4-DIGIT")
        return
    }
    try {
        val executor = context.mainExecutor
        val cancellationSignal = CancellationSignal()
        val prompt = BiometricPrompt.Builder(context)
            .setTitle("Cyber-OS Secret Vault")
            .setSubtitle("Verifikasi sidik jari perangkat")
            .setNegativeButton("Gunakan PIN", executor) { _, _ ->
                onFallbackOrError("GUNAKAN PIN ATAU TEMPEL SIDIK JARI DI LAYAR")
            }
            .build()

        prompt.authenticate(
            cancellationSignal,
            executor,
            object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult?) {
                    onSuccess()
                }

                override fun onAuthenticationError(errorCode: Int, errString: CharSequence?) {
                    onFallbackOrError(errString?.toString()?.uppercase() ?: "BIOMETRIK DIBATALKAN")
                }

                override fun onAuthenticationFailed() {
                    onFallbackOrError("SIDIK JARI TIDAK COCOK, COBA LAGI")
                }
            }
        )
    } catch (_: Exception) {
        onFallbackOrError("SENSOR BAWAAN TIDAK AKTIF, GUNAKAN PEMINDAI LAYAR")
    }
}

// ==============================================================================
// 3. SYSTEM UTILITIES (APPS, TELEMETRY, TORCH, INTENTS) & MAIN ACTIVITY
// ==============================================================================

fun drawableToImageBitmap(drawable: Drawable?): ImageBitmap? {
    if (drawable == null) return null
    return try {
        // Ukuran 120px: tajam di layar HP namun hemat ~60% RAM agar 100% anti-lag
        val sizePx = 120
        val bitmap = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888)
        val canvas = android.graphics.Canvas(bitmap)

        // Unwrap AdaptiveIconDrawable (Android 8+) agar bebas dari potongan bulat Android
        // dan mengisi penuh bentuk Squircle khas iPhone OS
        if (drawable is AdaptiveIconDrawable) {
            val bleed = (sizePx * 0.22f).toInt()
            drawable.background?.let { bg ->
                bg.setBounds(-bleed, -bleed, sizePx + bleed, sizePx + bleed)
                bg.draw(canvas)
            }
            drawable.foreground?.let { fg ->
                fg.setBounds(-bleed, -bleed, sizePx + bleed, sizePx + bleed)
                fg.draw(canvas)
            }
            bitmap.asImageBitmap()
        } else if (drawable is BitmapDrawable && drawable.bitmap != null) {
            // Ikon lama diletakkan rapi dengan latar gelap glossy agar tetap seragam gaya iOS
            canvas.drawColor(android.graphics.Color.rgb(22, 26, 36))
            val pad = (sizePx * 0.14f).toInt()
            drawable.setBounds(pad, pad, sizePx - pad, sizePx - pad)
            drawable.draw(canvas)
            bitmap.asImageBitmap()
        } else {
            canvas.drawColor(android.graphics.Color.rgb(22, 26, 36))
            val pad = (sizePx * 0.12f).toInt()
            drawable.setBounds(pad, pad, sizePx - pad, sizePx - pad)
            drawable.draw(canvas)
            bitmap.asImageBitmap()
        }
    } catch (_: Exception) {
        null
    }
}

suspend fun loadInstalledApps(context: Context): List<AppInfo> = withContext(Dispatchers.IO) {
    val pm = context.packageManager
    val intent = Intent(Intent.ACTION_MAIN, null).apply {
        addCategory(Intent.CATEGORY_LAUNCHER)
    }
    val activities = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        pm.queryIntentActivities(intent, PackageManager.ResolveInfoFlags.of(0))
    } else {
        @Suppress("DEPRECATION")
        pm.queryIntentActivities(intent, 0)
    }

    activities
        .mapNotNull { resolveInfo ->
            val pkg = resolveInfo.activityInfo?.packageName ?: return@mapNotNull null
            if (pkg == context.packageName) return@mapNotNull null
            val label = resolveInfo.loadLabel(pm).toString().ifBlank { pkg }
            val icon = drawableToImageBitmap(resolveInfo.loadIcon(pm))
            AppInfo(label = label, packageName = pkg, icon = icon)
        }
        .distinctBy { it.packageName }
        .sortedBy { it.label.lowercase(Locale.getDefault()) }
}

fun readSystemTelemetry(context: Context): SystemTelemetry {
    var batteryPct = 100
    var isCharging = false
    try {
        val batIntent = context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        if (batIntent != null) {
            val level = batIntent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1)
            val scale = batIntent.getIntExtra(BatteryManager.EXTRA_SCALE, 100)
            if (level >= 0 && scale > 0) batteryPct = (level * 100) / scale
            val status = batIntent.getIntExtra(BatteryManager.EXTRA_STATUS, -1)
            isCharging = status == BatteryManager.BATTERY_STATUS_CHARGING ||
                status == BatteryManager.BATTERY_STATUS_FULL
        }
    } catch (_: Exception) {
    }

    var ramUsedMb = 0L
    var ramTotalMb = 1L
    try {
        val am = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        val memInfo = ActivityManager.MemoryInfo()
        am.getMemoryInfo(memInfo)
        ramTotalMb = (memInfo.totalMem / (1024L * 1024L)).coerceAtLeast(1L)
        val availMb = memInfo.availMem / (1024L * 1024L)
        ramUsedMb = (ramTotalMb - availMb).coerceAtLeast(0L)
    } catch (_: Exception) {
    }

    var storageUsedGb = 0f
    var storageTotalGb = 1f
    try {
        val stat = StatFs(Environment.getDataDirectory().path)
        val totalBytes = stat.blockCountLong * stat.blockSizeLong
        val availBytes = stat.availableBlocksLong * stat.blockSizeLong
        val gbDiv = 1024f * 1024f * 1024f
        storageTotalGb = (totalBytes / gbDiv).coerceAtLeast(1f)
        storageUsedGb = ((totalBytes - availBytes) / gbDiv).coerceAtLeast(0f)
    } catch (_: Exception) {
    }

    return SystemTelemetry(
        batteryPct = batteryPct,
        isCharging = isCharging,
        ramUsedMb = ramUsedMb,
        ramTotalMb = ramTotalMb,
        storageUsedGb = storageUsedGb,
        storageTotalGb = storageTotalGb
    )
}

fun toggleFlashlight(context: Context, turnOn: Boolean): Boolean {
    return try {
        val cameraManager = context.getSystemService(Context.CAMERA_SERVICE) as CameraManager
        val cameraId = cameraManager.cameraIdList.firstOrNull { id ->
            cameraManager.getCameraCharacteristics(id)
                .get(CameraCharacteristics.FLASH_INFO_AVAILABLE) == true
        }
        if (cameraId != null) {
            cameraManager.setTorchMode(cameraId, turnOn)
            turnOn
        } else {
            Toast.makeText(context, "Perangkat tidak memiliki lampu senter", Toast.LENGTH_SHORT).show()
            false
        }
    } catch (_: Exception) {
        Toast.makeText(context, "Senter tidak tersedia / butuh izin kamera", Toast.LENGTH_SHORT).show()
        false
    }
}

fun launchApp(context: Context, packageName: String) {
    try {
        val intent = context.packageManager.getLaunchIntentForPackage(packageName)
        if (intent != null) {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(intent)
        } else {
            Toast.makeText(context, "Aplikasi tidak dapat dijalankan", Toast.LENGTH_SHORT).show()
        }
    } catch (_: Exception) {
        Toast.makeText(context, "Gagal membuka aplikasi", Toast.LENGTH_SHORT).show()
    }
}

fun openAppInfo(context: Context, packageName: String) {
    try {
        val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
            data = Uri.parse("package:$packageName")
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    } catch (_: Exception) {
    }
}

fun uninstallApp(context: Context, packageName: String) {
    try {
        val intent = Intent(Intent.ACTION_DELETE).apply {
            data = Uri.parse("package:$packageName")
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    } catch (_: Exception) {
    }
}

fun openSystemSettings(context: Context, action: String) {
    try {
        context.startActivity(Intent(action).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    } catch (_: Exception) {
        Toast.makeText(context, "Tidak dapat membuka pengaturan", Toast.LENGTH_SHORT).show()
    }
}

// ==============================================================================
// 3B. REAL HACKER DIAGNOSTIC & SECURITY ENGINE (OFFLINE & NETWORK)
// ==============================================================================

object RealHackerTools {
    suspend fun getNetworkInterfaces(): List<String> = withContext(Dispatchers.IO) {
        val out = mutableListOf<String>()
        try {
            val ifaces = NetworkInterface.getNetworkInterfaces()?.toList().orEmpty()
            ifaces.filter { it.isUp && !it.isLoopback }.forEach { ni ->
                val addrs = ni.inetAddresses.toList()
                    .mapNotNull { it.hostAddress }
                    .map { it.substringBefore('%') }
                if (addrs.isNotEmpty()) {
                    out.add("  [${ni.name}] MTU:${ni.mtu} -> ${addrs.joinToString(", ")}")
                }
            }
            if (out.isEmpty()) out.add("  Tidak ada antarmuka jaringan aktif.")
        } catch (e: Exception) {
            out.add("  Error membaca jaringan: ${e.message}")
        }
        out
    }

    suspend fun pingHost(host: String): List<String> = withContext(Dispatchers.IO) {
        val target = host.ifBlank { "1.1.1.1" }
        val out = mutableListOf("PING $target ...")
        try {
            val addr = InetAddress.getByName(target)
            out.add("  Resolved IP: ${addr.hostAddress}")
            for (seq in 1..3) {
                val start = System.currentTimeMillis()
                val ok = addr.isReachable(1800)
                val elapsed = System.currentTimeMillis() - start
                if (ok) {
                    out.add("  seq=$seq status=UP time=${elapsed}ms")
                } else {
                    // Fallback cek TCP port 443/80 jika ICMP diblokir firewall
                    val tcpStart = System.currentTimeMillis()
                    val tcpOk = try {
                        Socket().use { s ->
                            s.connect(InetSocketAddress(addr, 443), 1200)
                            true
                        }
                    } catch (_: Exception) {
                        false
                    }
                    val tcpMs = System.currentTimeMillis() - tcpStart
                    if (tcpOk) out.add("  seq=$seq status=TCP:443_UP time=${tcpMs}ms")
                    else out.add("  seq=$seq status=TIMEOUT (>1800ms)")
                }
            }
        } catch (e: Exception) {
            out.add("  Gagal ping (butuh izin INTERNET/koneksi): ${e.message}")
        }
        out
    }

    suspend fun dnsLookup(domain: String): List<String> = withContext(Dispatchers.IO) {
        if (domain.isBlank()) return@withContext listOf("Penggunaan: dns <domain>, contoh: dns google.com")
        try {
            val addrs = InetAddress.getAllByName(domain)
            val lines = mutableListOf("DNS RECORDS untuk $domain (${addrs.size}):")
            addrs.forEach { a -> lines.add("  -> ${a.hostAddress} (${a.canonicalHostName})") }
            lines
        } catch (e: Exception) {
            listOf("DNS gagal: ${e.message}")
        }
    }

    suspend fun scanCommonPorts(host: String): List<String> = withContext(Dispatchers.IO) {
        val target = host.ifBlank { "127.0.0.1" }
        val ports = listOf(
            21 to "FTP",
            22 to "SSH",
            23 to "TELNET",
            53 to "DNS",
            80 to "HTTP",
            443 to "HTTPS",
            3306 to "MYSQL",
            5555 to "ADB",
            8080 to "HTTP-ALT",
            8443 to "HTTPS-ALT"
        )
        val out = mutableListOf("PORT SCAN -> $target (${ports.size} port umum)")
        var openCount = 0
        try {
            val addr = InetAddress.getByName(target)
            for ((port, service) in ports) {
                val isOpen = try {
                    Socket().use { socket ->
                        socket.connect(InetSocketAddress(addr, port), 280)
                        true
                    }
                } catch (_: Exception) {
                    false
                }
                if (isOpen) {
                    openCount++
                    out.add("  [OPEN]  $port/tcp  ($service)")
                }
            }
            if (openCount == 0) out.add("  Semua port umum tertutup / terfilter.")
            else out.add("Selesai: $openCount port terbuka ditemukan.")
        } catch (e: Exception) {
            out.add("Scan gagal: ${e.message}")
        }
        out
    }

    fun computeHashes(input: String): List<String> {
        if (input.isBlank()) return listOf("Penggunaan: hash <teks>")
        fun digest(algo: String): String {
            val bytes = MessageDigest.getInstance(algo).digest(input.toByteArray())
            return bytes.joinToString("") { "%02x".format(it) }
        }
        return listOf(
            "INPUT  : $input",
            "MD5    : ${digest("MD5")}",
            "SHA1   : ${digest("SHA-1")}",
            "SHA256 : ${digest("SHA-256")}"
        )
    }

    fun base64Encode(input: String): String {
        if (input.isBlank()) return "Penggunaan: b64enc <teks>"
        return Base64.encodeToString(input.toByteArray(), Base64.NO_WRAP)
    }

    fun base64Decode(input: String): String {
        if (input.isBlank()) return "Penggunaan: b64dec <base64>"
        return try {
            String(Base64.decode(input, Base64.DEFAULT))
        } catch (_: Exception) {
            "Format Base64 tidak valid."
        }
    }

    fun generateSecurePassword(length: Int): String {
        val len = length.coerceIn(8, 32)
        val charset = "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz23456789!@#$%^&*_-+"
        val rnd = SecureRandom()
        return (1..len).map { charset[rnd.nextInt(charset.length)] }.joinToString("")
    }

    fun readCpuAndKernelInfo(): List<String> {
        val out = mutableListOf<String>()
        out.add("KERNEL  : ${System.getProperty("os.version") ?: "Unknown"}")
        out.add("ARCH    : ${System.getProperty("os.arch") ?: Build.SUPPORTED_ABIS.firstOrNull().orEmpty()}")
        out.add("CORES   : ${Runtime.getRuntime().availableProcessors()} CPU Threads")
        out.add("SEC-PAT : ${Build.VERSION.SECURITY_PATCH}")
        try {
            val uptimeFile = File("/proc/uptime")
            if (uptimeFile.canRead()) {
                val secs = uptimeFile.readText().trim().split(" ").firstOrNull()?.toDoubleOrNull()?.toLong() ?: 0L
                val hrs = secs / 3600
                val mins = (secs % 3600) / 60
                out.add("UPTIME  : ${hrs}j ${mins}m")
            }
        } catch (_: Exception) {
        }
        return out
    }

    fun inspectPackage(context: Context, query: String, allApps: List<AppInfo>): List<String> {
        if (query.isBlank()) return listOf("Penggunaan: pkginfo <nama_aplikasi>")
        val found = allApps.firstOrNull {
            it.label.contains(query, ignoreCase = true) || it.packageName.contains(query, ignoreCase = true)
        } ?: return listOf("Aplikasi '$query' tidak ditemukan.")

        return try {
            val pm = context.packageManager
            val info = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                pm.getPackageInfo(found.packageName, PackageManager.PackageInfoFlags.of(PackageManager.GET_PERMISSIONS.toLong()))
            } else {
                @Suppress("DEPRECATION")
                pm.getPackageInfo(found.packageName, PackageManager.GET_PERMISSIONS)
            }
            val perms = info.requestedPermissions?.take(6)?.map { it.substringAfterLast('.') } ?: emptyList()
            val totalPerms = info.requestedPermissions?.size ?: 0
            listOf(
                "APP      : ${found.label}",
                "PACKAGE  : ${found.packageName}",
                "VERSION  : ${info.versionName ?: "-"}",
                "TARGET   : Android API ${info.applicationInfo?.targetSdkVersion ?: 0}",
                "PERMS($totalPerms): ${if (perms.isEmpty()) "Tidak ada" else perms.joinToString(", ")}"
            )
        } catch (e: Exception) {
            listOf("Gagal inspeksi paket: ${e.message}")
        }
    }

    suspend fun runSafeShell(cmd: String): List<String> = withContext(Dispatchers.IO) {
        if (cmd.isBlank()) return@withContext listOf("Penggunaan: sh <perintah>, contoh: sh uname -a")
        try {
            val proc = ProcessBuilder("sh", "-c", cmd).redirectErrorStream(true).start()
            val output = proc.inputStream.bufferedReader().readLines().take(18)
            proc.waitFor()
            if (output.isEmpty()) listOf("(perintah selesai tanpa output)") else output
        } catch (e: Exception) {
            listOf("Shell error: ${e.message}")
        }
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Full-screen menyeluruh hingga ke balik Status Bar & Navigation Bar
        WindowCompat.setDecorFitsSystemWindows(window, false)
        window.addFlags(WindowManager.LayoutParams.FLAG_SHOW_WALLPAPER)
        window.statusBarColor = android.graphics.Color.TRANSPARENT
        window.navigationBarColor = android.graphics.Color.TRANSPARENT
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            window.isNavigationBarContrastEnforced = false
            window.isStatusBarContrastEnforced = false
        }
        WindowInsetsControllerCompat(window, window.decorView).apply {
            isAppearanceLightStatusBars = false
            isAppearanceLightNavigationBars = false
        }

        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Color(0xFF00FF88),
                    surface = Color(0xFF0E131B),
                    background = Color.Transparent
                )
            ) {
                CyberOSLauncherRoot()
            }
        }
    }
}

// ==============================================================================
// 4. ANIMATED BACKGROUND ENGINE (MATRIX, iOS AURORA, NEURAL GRID, RADAR)
// ==============================================================================

@Composable
fun CyberAnimatedBackground(
    mode: AnimatedBgMode,
    accentColor: Color,
    secondaryColor: Color,
    isActive: Boolean = true,
    modifier: Modifier = Modifier
) {
    if (!isActive || mode == AnimatedBgMode.ULTRA_LIGHT || mode == AnimatedBgMode.SYSTEM_LIVE) {
        return
    }
    when (mode) {
        AnimatedBgMode.MATRIX_RAIN -> MatrixRainOverlay(accentColor = accentColor, modifier = modifier)
        AnimatedBgMode.IOS_AURORA -> IOSAuroraOverlay(
            primary = accentColor,
            secondary = secondaryColor,
            modifier = modifier
        )
        AnimatedBgMode.CYBER_GRID -> CyberNeuralGridOverlay(
            accentColor = accentColor,
            modifier = modifier
        )
        AnimatedBgMode.RADAR_SCAN -> TacticalRadarOverlay(
            accentColor = accentColor,
            modifier = modifier
        )
        AnimatedBgMode.ULTRA_LIGHT, AnimatedBgMode.SYSTEM_LIVE -> Unit
    }
}

@Composable
fun MatrixRainOverlay(accentColor: Color, modifier: Modifier = Modifier) {
    val chars = remember { "01アイウエオカキクケコサシスセソ#$%&*<>".toCharArray() }
    val columns = 18
    val drops = remember { IntArray(columns) { Random.nextInt(-18, 28) } }
    var tick by remember { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(90L)
            for (i in 0 until columns) {
                drops[i]++
                if (drops[i] > 38 && Random.nextFloat() > 0.90f) {
                    drops[i] = Random.nextInt(-8, 0)
                }
            }
            tick++
        }
    }

    val paint = remember(accentColor) {
        Paint().apply {
            color = accentColor.copy(alpha = 0.25f).toArgb()
            textSize = 28f
            typeface = Typeface.MONOSPACE
            isAntiAlias = false
        }
    }
    val headPaint = remember(accentColor) {
        Paint().apply {
            color = Color.White.copy(alpha = 0.50f).toArgb()
            textSize = 28f
            typeface = Typeface.MONOSPACE
            isAntiAlias = false
        }
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        val currentTick = tick
        val colWidth = size.width / columns
        val rowHeight = 42f

        for (i in 0 until columns) {
            val x = i * colWidth
            val headRow = drops[i]
            for (trail in 0..5) {
                val r = headRow - trail
                if (r in 0..40) {
                    val ch = chars[(i * 7 + r + currentTick) % chars.size].toString()
                    val y = r * rowHeight
                    if (y < size.height) {
                        val activePaint = if (trail == 0) headPaint else paint
                        drawContext.canvas.nativeCanvas.drawText(ch, x, y, activePaint)
                    }
                }
            }
        }
    }
}

@Composable
fun IOSAuroraOverlay(
    primary: Color,
    secondary: Color,
    modifier: Modifier = Modifier
) {
    var phase by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(55L)
            phase += 0.022f
        }
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        val currentTick = tick
        val colWidth = size.width / columns
        val rowHeight = 38f

        for (i in 0 until columns) {
            val x = i * colWidth
            val headRow = drops[i]
            for (trail in 0..7) {
                val r = headRow - trail
                if (r in 0..45) {
                    val ch = chars[(i * 7 + r + currentTick) % chars.size].toString()
                    val y = r * rowHeight
                    if (y < size.height) {
                        val activePaint = if (trail == 0) headPaint else paint
                        drawContext.canvas.nativeCanvas.drawText(ch, x, y, activePaint)
                    }
                }
            }
        }
    }
}

@Composable
fun IOSAuroraOverlay(
    primary: Color,
    secondary: Color,
    modifier: Modifier = Modifier
) {
    var phase by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(33L)
            phase += 0.018f
        }
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        val c1 = Offset(
            x = w * (0.30f + 0.25f * sin(phase)),
            y = h * (0.24f + 0.12f * cos(phase * 0.8f))
        )
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(primary.copy(alpha = 0.36f), Color.Transparent),
                center = c1,
                radius = w * 0.85f
            ),
            radius = w * 0.85f,
            center = c1
        )

        val c2 = Offset(
            x = w * (0.75f + 0.20f * cos(phase * 0.7f)),
            y = h * (0.68f + 0.14f * sin(phase * 0.9f))
        )
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(secondary.copy(alpha = 0.32f), Color.Transparent),
                center = c2,
                radius = w * 0.80f
            ),
            radius = w * 0.80f,
            center = c2
        )

        val c3 = Offset(
            x = w * (0.50f + 0.28f * sin(phase * 0.55f + 1.4f)),
            y = h * (0.48f + 0.18f * cos(phase * 0.65f))
        )
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFF5E5CE6).copy(alpha = 0.26f), Color.Transparent),
                center = c3,
                radius = w * 0.72f
            ),
            radius = w * 0.72f,
            center = c3
        )
    }
}

@Composable
fun CyberNeuralGridOverlay(
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    data class NeuralNode(var x: Float, var y: Float, var vx: Float, var vy: Float)

    val nodes = remember {
        List(14) {
            NeuralNode(
                x = Random.nextFloat(),
                y = Random.nextFloat(),
                vx = (Random.nextFloat() - 0.5f) * 0.0045f,
                vy = (Random.nextFloat() - 0.5f) * 0.0045f
            )
        }
    }
    var frame by remember { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(55L)
            nodes.forEach { n ->
                n.x += n.vx
                n.y += n.vy
                if (n.x < 0f || n.x > 1f) n.vx = -n.vx
                if (n.y < 0f || n.y > 1f) n.vy = -n.vy
            }
            frame++
        }
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        val currentFrame = frame
        val w = size.width
        val h = size.height
        val maxDist = w * 0.34f

        val gridStep = 72.dp.toPx()
        var gx = 0f
        while (gx < w) {
            drawLine(
                color = accentColor.copy(alpha = 0.04f),
                start = Offset(gx, 0f),
                end = Offset(gx, h),
                strokeWidth = 1f
            )
            gx += gridStep
        }

        for (i in nodes.indices) {
            val a = Offset(nodes[i].x * w, nodes[i].y * h)
            for (j in i + 1 until nodes.size) {
                val b = Offset(nodes[j].x * w, nodes[j].y * h)
                val dist = hypot(a.x - b.x, a.y - b.y)
                if (dist < maxDist) {
                    val alpha = (1f - dist / maxDist) * 0.32f
                    drawLine(
                        color = accentColor.copy(alpha = alpha),
                        start = a,
                        end = b,
                        strokeWidth = 1.4f
                    )
                }
            }
            val pulse = 3.2f + sin((currentFrame * 0.08f + i).toDouble()).toFloat() * 1.1f
            drawCircle(color = accentColor.copy(alpha = 0.75f), radius = pulse, center = a)
        }
    }
}

@Composable
fun TacticalRadarOverlay(
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    var angleDeg by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(48L)
            angleDeg = (angleDeg + 2.8f) % 360f
        }
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        val center = Offset(size.width / 2f, size.height * 0.45f)
        val maxRadius = size.minDimension * 0.62f

        for (i in 1..4) {
            drawCircle(
                color = accentColor.copy(alpha = 0.13f),
                radius = maxRadius * (i / 4f),
                center = center,
                style = Stroke(width = 1.2.dp.toPx())
            )
        }

        drawLine(
            color = accentColor.copy(alpha = 0.10f),
            start = Offset(center.x - maxRadius, center.y),
            end = Offset(center.x + maxRadius, center.y),
            strokeWidth = 1f
        )
        drawLine(
            color = accentColor.copy(alpha = 0.10f),
            start = Offset(center.x, center.y - maxRadius),
            end = Offset(center.x, center.y + maxRadius),
            strokeWidth = 1f
        )

        drawArc(
            color = accentColor.copy(alpha = 0.22f),
            startAngle = angleDeg - 42f,
            sweepAngle = 42f,
            useCenter = true,
            topLeft = Offset(center.x - maxRadius, center.y - maxRadius),
            size = Size(maxRadius * 2f, maxRadius * 2f)
        )

        val rad = angleDeg * PI / 180.0
        val tip = Offset(
            x = center.x + (maxRadius * cos(rad)).toFloat(),
            y = center.y + (maxRadius * sin(rad)).toFloat()
        )
        drawLine(
            color = accentColor.copy(alpha = 0.7f),
            start = center,
            end = tip,
            strokeWidth = 2.dp.toPx(),
            cap = StrokeCap.Round
        )
    }
}

// ==============================================================================
// 5. ROOT SCREEN (CYBER-OS HYBRID ENGINE)
// ==============================================================================

@Composable
fun CyberOSLauncherRoot() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var allApps by remember { mutableStateOf<List<AppInfo>>(emptyList()) }
    var homePackages by remember { mutableStateOf(CyberPrefs.getHomeApps(context)) }
    var dockPackages by remember { mutableStateOf(CyberPrefs.getDockApps(context)) }
    var hiddenPackages by remember { mutableStateOf(CyberPrefs.getHiddenApps(context)) }
    var gridColumns by remember { mutableIntStateOf(CyberPrefs.getGridColumns(context)) }
    var showLabels by remember { mutableStateOf(CyberPrefs.getShowLabels(context)) }
    var bgMode by remember { mutableStateOf(CyberPrefs.getBgMode(context)) }
    var themeIndex by remember { mutableIntStateOf(CyberPrefs.getThemeIndex(context)) }
    var isHackerListMode by remember { mutableStateOf(CyberPrefs.isHackerListMode(context)) }
    var vaultPin by remember { mutableStateOf(CyberPrefs.getVaultPin(context)) }
    var soundEnabled by remember { mutableStateOf(CyberPrefs.isSoundEnabled(context)) }
    var customIosIcons by remember { mutableStateOf(CyberPrefs.isCustomIosIconsEnabled(context)) }

    var telemetry by remember { mutableStateOf(readSystemTelemetry(context)) }
    var isTorchOn by remember { mutableStateOf(false) }

    var isIslandExpanded by remember { mutableStateOf(false) }
    var isDrawerOpen by remember { mutableStateOf(false) }
    var isTerminalOpen by remember { mutableStateOf(false) }
    var isControlCenterOpen by remember { mutableStateOf(false) }
    var isSettingsOpen by remember { mutableStateOf(false) }
    var isVaultLockOpen by remember { mutableStateOf(false) }
    var showVaultInDrawer by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }

    val theme = CyberThemes[themeIndex]

    LaunchedEffect(Unit) {
        allApps = loadInstalledApps(context)
        while (true) {
            telemetry = readSystemTelemetry(context)
            delay(4000L)
        }
    }

    DisposableEffect(context) {
        val receiver = object : BroadcastReceiver() {
            override fun onReceive(ctx: Context?, intent: Intent?) {
                scope.launch { allApps = loadInstalledApps(context) }
            }
        }
        val filter = IntentFilter().apply {
            addAction(Intent.ACTION_PACKAGE_ADDED)
            addAction(Intent.ACTION_PACKAGE_REMOVED)
            addAction(Intent.ACTION_PACKAGE_CHANGED)
            addDataScheme("package")
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            context.registerReceiver(receiver, filter, Context.RECEIVER_NOT_EXPORTED)
        } else {
            context.registerReceiver(receiver, filter)
        }
        onDispose {
            try {
                context.unregisterReceiver(receiver)
            } catch (_: Exception) {
            }
        }
    }

    BackHandler(enabled = true) {
        when {
            isVaultLockOpen -> isVaultLockOpen = false
            isSettingsOpen -> isSettingsOpen = false
            isControlCenterOpen -> isControlCenterOpen = false
            isTerminalOpen -> isTerminalOpen = false
            isDrawerOpen -> {
                isDrawerOpen = false
                searchQuery = ""
                showVaultInDrawer = false
            }
            isIslandExpanded -> isIslandExpanded = false
        }
    }

    val visibleApps = remember(allApps, hiddenPackages) {
        allApps.filterNot { hiddenPackages.contains(it.packageName) }
    }

    val dockApps = remember(visibleApps, dockPackages) {
        if (dockPackages.isEmpty()) visibleApps.take(4)
        else visibleApps.filter { dockPackages.contains(it.packageName) }.take(4)
    }

    val homeApps = remember(visibleApps, homePackages, dockApps) {
        val dockSet = dockApps.map { it.packageName }.toSet()
        if (homePackages.isEmpty()) {
            visibleApps.filterNot { dockSet.contains(it.packageName) }.take(12)
        } else {
            visibleApps.filter { homePackages.contains(it.packageName) }
        }
    }

    val page2Apps = remember(visibleApps, homeApps, dockApps) {
        val used = (homeApps + dockApps).map { it.packageName }.toSet()
        visibleApps.filterNot { used.contains(it.packageName) }.take(20)
    }

    val pagerState = rememberPagerState(pageCount = { 2 })
    val isAnyOverlayOpen = isDrawerOpen || isControlCenterOpen || isTerminalOpen || isSettingsOpen || isVaultLockOpen

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = if (bgMode == AnimatedBgMode.SYSTEM_LIVE) {
                        listOf(Color(0x4D05080E), Color(0x2B070B12), Color(0x7304060A))
                    } else {
                        listOf(Color(0xE805080F), Color(0xCC080D16), Color(0xF004060B))
                    }
                )
            )
            .pointerInput(isAnyOverlayOpen) {
                detectVerticalDragGestures { _, dragAmount ->
                    if (!isAnyOverlayOpen) {
                        if (dragAmount < -36) {
                            CyberSoundEngine.playClick(soundEnabled)
                            isDrawerOpen = true
                        } else if (dragAmount > 36) {
                            CyberSoundEngine.playClick(soundEnabled)
                            isControlCenterOpen = true
                        }
                    }
                }
            }
    ) {
        // Animasi latar otomatis berhenti saat overlay terbuka agar 100% hemat baterai & anti-lag
        CyberAnimatedBackground(
            mode = bgMode,
            accentColor = theme.primary,
            secondaryColor = theme.secondary,
            isActive = !isAnyOverlayOpen
        )

        // Bingkai HUD Hacker halus menyeluruh di keempat sudut layar
        CyberFullScreenHudFrame(accentColor = theme.primary)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // 1. CYBER DYNAMIC ISLAND
            CyberDynamicIsland(
                expanded = isIslandExpanded,
                telemetry = telemetry,
                accentColor = theme.primary,
                isTorchOn = isTorchOn,
                onToggleExpand = {
                    CyberSoundEngine.playClick(soundEnabled)
                    isIslandExpanded = !isIslandExpanded
                },
                onToggleTorch = {
                    CyberSoundEngine.playClick(soundEnabled)
                    isTorchOn = toggleFlashlight(context, !isTorchOn)
                },
                onOpenTerminal = {
                    CyberSoundEngine.playTerminal(soundEnabled)
                    isIslandExpanded = false
                    isTerminalOpen = true
                },
                onOpenControlCenter = {
                    CyberSoundEngine.playClick(soundEnabled)
                    isIslandExpanded = false
                    isControlCenterOpen = true
                }
            )

            Spacer(modifier = Modifier.height(12.dp))

            // 2 & 3. MULTI-PAGE HOME SCREEN 100% iPHONE x HACKER (GESER KIRI/KANAN)
            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) { page ->
                if (page == 0) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        CyberBentoWidgets(
                            telemetry = telemetry,
                            accentColor = theme.primary,
                            onOpenTerminal = {
                                CyberSoundEngine.playTerminal(soundEnabled)
                                isTerminalOpen = true
                            },
                            onOpenSettings = {
                                CyberSoundEngine.playClick(soundEnabled)
                                isSettingsOpen = true
                            }
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        LazyVerticalGrid(
                            columns = GridCells.Fixed(gridColumns),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                        ) {
                            items(homeApps, key = { it.packageName }) { app ->
                                CyberAppIconItem(
                                    app = app,
                                    accentColor = theme.primary,
                                    useCustomIosIcons = customIosIcons,
                                    isHomePinned = homePackages.contains(app.packageName),
                                    isDockPinned = dockPackages.contains(app.packageName),
                                    isHidden = hiddenPackages.contains(app.packageName),
                                    showLabel = showLabels,
                                    onClick = {
                                        CyberSoundEngine.playClick(soundEnabled)
                                        launchApp(context, app.packageName)
                                    },
                                    onToggleHome = { homePackages = CyberPrefs.toggleHomeApp(context, app.packageName) },
                                    onToggleDock = { dockPackages = CyberPrefs.toggleDockApp(context, app.packageName) },
                                    onToggleHide = { hiddenPackages = CyberPrefs.toggleHiddenApp(context, app.packageName) },
                                    onAppInfo = { openAppInfo(context, app.packageName) },
                                    onUninstall = { uninstallApp(context, app.packageName) }
                                )
                            }
                        }
                    }
                } else {
                    // Halaman 2: Grid Aplikasi Penuh ala iPhone Page 2
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(gridColumns),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(top = 6.dp)
                    ) {
                        items(page2Apps, key = { it.packageName }) { app ->
                            CyberAppIconItem(
                                app = app,
                                accentColor = theme.primary,
                                useCustomIosIcons = customIosIcons,
                                isHomePinned = homePackages.contains(app.packageName),
                                isDockPinned = dockPackages.contains(app.packageName),
                                isHidden = hiddenPackages.contains(app.packageName),
                                showLabel = showLabels,
                                onClick = {
                                    CyberSoundEngine.playClick(soundEnabled)
                                    launchApp(context, app.packageName)
                                },
                                onToggleHome = { homePackages = CyberPrefs.toggleHomeApp(context, app.packageName) },
                                onToggleDock = { dockPackages = CyberPrefs.toggleDockApp(context, app.packageName) },
                                onToggleHide = { hiddenPackages = CyberPrefs.toggleHiddenApp(context, app.packageName) },
                                onAppInfo = { openAppInfo(context, app.packageName) },
                                onUninstall = { uninstallApp(context, app.packageName) }
                            )
                        }
                    }
                }
            }

            // 4. iOS PAGE DOTS, SPOTLIGHT + CLI PILL, FROSTED GLASS DOCK & HOME BAR
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                // Indikator halaman titik khas iOS
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .padding(vertical = 8.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.12f))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    repeat(2) { idx ->
                        val active = pagerState.currentPage == idx
                        Box(
                            modifier = Modifier
                                .size(if (active) 7.dp else 5.dp)
                                .clip(CircleShape)
                                .background(if (active) theme.primary else Color.White.copy(alpha = 0.45f))
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .weight(1f)
                            .height(40.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.verticalGradient(
                                    listOf(Color(0x66222938), Color(0x88121722))
                                )
                            )
                            .border(0.8.dp, Color.White.copy(alpha = 0.22f), CircleShape)
                            .clickable {
                                CyberSoundEngine.playClick(soundEnabled)
                                isDrawerOpen = true
                            }
                            .padding(horizontal = 14.dp)
                    ) {
                        Text(
                            text = "⌕",
                            color = Color.White.copy(alpha = 0.85f),
                            fontSize = 17.sp
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Spotlight (${visibleApps.size} apps)",
                            color = Color.White.copy(alpha = 0.7f),
                            fontSize = 13.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .height(40.dp)
                            .clip(CircleShape)
                            .background(theme.primary.copy(alpha = 0.18f))
                            .border(1.dp, theme.primary.copy(alpha = 0.6f), CircleShape)
                            .clickable {
                                CyberSoundEngine.playTerminal(soundEnabled)
                                isTerminalOpen = true
                            }
                            .padding(horizontal = 14.dp)
                    ) {
                        Text(
                            text = ">_ CLI",
                            color = theme.primary,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // iOS Frosted Glass Dock ringan tanpa shadow berat
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(30.dp))
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color(0x88242C3D), Color(0xAA101520))
                            )
                        )
                        .border(
                            width = 1.dp,
                            brush = Brush.verticalGradient(
                                listOf(Color.White.copy(alpha = 0.34f), Color.White.copy(alpha = 0.08f))
                            ),
                            shape = RoundedCornerShape(30.dp)
                        )
                        .padding(horizontal = 12.dp, vertical = 11.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    dockApps.forEach { app ->
                        CyberAppIconItem(
                            app = app,
                            accentColor = theme.primary,
                            useCustomIosIcons = customIosIcons,
                            isHomePinned = homePackages.contains(app.packageName),
                            isDockPinned = dockPackages.contains(app.packageName),
                            isHidden = hiddenPackages.contains(app.packageName),
                            showLabel = false,
                            iconSizeDp = 56,
                            onClick = {
                                CyberSoundEngine.playClick(soundEnabled)
                                launchApp(context, app.packageName)
                            },
                            onToggleHome = { homePackages = CyberPrefs.toggleHomeApp(context, app.packageName) },
                            onToggleDock = { dockPackages = CyberPrefs.toggleDockApp(context, app.packageName) },
                            onToggleHide = { hiddenPackages = CyberPrefs.toggleHiddenApp(context, app.packageName) },
                            onAppInfo = { openAppInfo(context, app.packageName) },
                            onUninstall = { uninstallApp(context, app.packageName) }
                        )
                    }

                    if (dockApps.size < 4) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(RoundedCornerShape(percent = 23))
                                .background(theme.primary.copy(alpha = 0.22f))
                                .border(1.dp, theme.primary.copy(alpha = 0.6f), RoundedCornerShape(percent = 23))
                                .clickable { isDrawerOpen = true },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "▲",
                                color = theme.primary,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // iPhone Home Indicator Bar (ketuk atau geser ke atas untuk App Library)
                Box(
                    modifier = Modifier
                        .width(124.dp)
                        .height(4.5.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.45f))
                        .clickable {
                            CyberSoundEngine.playClick(soundEnabled)
                            isDrawerOpen = true
                        }
                )
            }
        }

        // OVERLAY 1: APP DRAWER & SECRET VAULT
        AnimatedVisibility(
            visible = isDrawerOpen,
            enter = slideInVertically(initialOffsetY = { it / 2 }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { it / 2 }) + fadeOut()
        ) {
            CyberAppDrawerOverlay(
                apps = if (showVaultInDrawer) allApps.filter { hiddenPackages.contains(it.packageName) } else visibleApps,
                accentColor = theme.primary,
                useCustomIosIcons = customIosIcons,
                homePackages = homePackages,
                dockPackages = dockPackages,
                hiddenPackages = hiddenPackages,
                gridColumns = gridColumns,
                showLabels = showLabels,
                isHackerListMode = isHackerListMode,
                isVaultMode = showVaultInDrawer,
                searchQuery = searchQuery,
                onSearchChange = { searchQuery = it },
                onToggleViewMode = {
                    CyberSoundEngine.playClick(soundEnabled)
                    isHackerListMode = !isHackerListMode
                    CyberPrefs.setHackerListMode(context, isHackerListMode)
                },
                onToggleVault = {
                    CyberSoundEngine.playClick(soundEnabled)
                    if (showVaultInDrawer) {
                        showVaultInDrawer = false
                    } else {
                        isVaultLockOpen = true
                    }
                },
                onRefresh = {
                    scope.launch {
                        allApps = loadInstalledApps(context)
                        Toast.makeText(context, "Indeks aplikasi diperbarui", Toast.LENGTH_SHORT).show()
                    }
                },
                onClose = {
                    isDrawerOpen = false
                    searchQuery = ""
                    showVaultInDrawer = false
                },
                onLaunchApp = { pkg ->
                    CyberSoundEngine.playClick(soundEnabled)
                    isDrawerOpen = false
                    searchQuery = ""
                    launchApp(context, pkg)
                },
                onToggleHome = { pkg -> homePackages = CyberPrefs.toggleHomeApp(context, pkg) },
                onToggleDock = { pkg -> dockPackages = CyberPrefs.toggleDockApp(context, pkg) },
                onToggleHide = { pkg -> hiddenPackages = CyberPrefs.toggleHiddenApp(context, pkg) },
                onAppInfo = { pkg -> openAppInfo(context, pkg) },
                onUninstall = { pkg -> uninstallApp(context, pkg) }
            )
        }

        // OVERLAY 2: HACKER TERMINAL
        AnimatedVisibility(
            visible = isTerminalOpen,
            enter = fadeIn() + slideInVertically(initialOffsetY = { it / 3 }),
            exit = fadeOut() + slideOutVertically(targetOffsetY = { it / 3 })
        ) {
            HackerTerminalOverlay(
                allApps = allApps,
                telemetry = telemetry,
                accentColor = theme.primary,
                soundEnabled = soundEnabled,
                onClose = { isTerminalOpen = false },
                onToggleMatrix = {
                    val next = if (bgMode == AnimatedBgMode.MATRIX_RAIN) AnimatedBgMode.SYSTEM_LIVE else AnimatedBgMode.MATRIX_RAIN
                    bgMode = next
                    CyberPrefs.setBgMode(context, next)
                    next == AnimatedBgMode.MATRIX_RAIN
                },
                onCycleBgMode = {
                    val modes = AnimatedBgMode.entries
                    val next = modes[(bgMode.ordinal + 1) % modes.size]
                    bgMode = next
                    CyberPrefs.setBgMode(context, next)
                    next.title
                },
                onCycleTheme = {
                    themeIndex = (themeIndex + 1) % CyberThemes.size
                    CyberPrefs.setThemeIndex(context, themeIndex)
                    CyberThemes[themeIndex].name
                },
                onToggleHidePkg = { pkg ->
                    hiddenPackages = CyberPrefs.toggleHiddenApp(context, pkg)
                    hiddenPackages.contains(pkg)
                },
                onOpenVault = {
                    isTerminalOpen = false
                    isVaultLockOpen = true
                }
            )
        }

        // OVERLAY 3: iOS CONTROL CENTER
        AnimatedVisibility(
            visible = isControlCenterOpen,
            enter = slideInVertically(initialOffsetY = { -it / 2 }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { -it / 2 }) + fadeOut()
        ) {
            IOSControlCenterOverlay(
                accentColor = theme.primary,
                themeName = theme.name,
                bgMode = bgMode,
                telemetry = telemetry,
                isTorchOn = isTorchOn,
                soundEnabled = soundEnabled,
                onToggleTorch = {
                    CyberSoundEngine.playClick(soundEnabled)
                    isTorchOn = toggleFlashlight(context, !isTorchOn)
                },
                onCycleBgMode = {
                    CyberSoundEngine.playClick(soundEnabled)
                    val modes = AnimatedBgMode.entries
                    val next = modes[(bgMode.ordinal + 1) % modes.size]
                    bgMode = next
                    CyberPrefs.setBgMode(context, next)
                },
                onToggleSound = {
                    soundEnabled = !soundEnabled
                    CyberPrefs.setSoundEnabled(context, soundEnabled)
                    CyberSoundEngine.playClick(soundEnabled)
                },
                onCycleTheme = {
                    CyberSoundEngine.playClick(soundEnabled)
                    themeIndex = (themeIndex + 1) % CyberThemes.size
                    CyberPrefs.setThemeIndex(context, themeIndex)
                },
                onOpenWifi = {
                    CyberSoundEngine.playClick(soundEnabled)
                    openSystemSettings(context, Settings.ACTION_WIFI_SETTINGS)
                },
                onOpenBluetooth = {
                    CyberSoundEngine.playClick(soundEnabled)
                    openSystemSettings(context, Settings.ACTION_BLUETOOTH_SETTINGS)
                },
                onOpenDisplay = {
                    CyberSoundEngine.playClick(soundEnabled)
                    openSystemSettings(context, Settings.ACTION_DISPLAY_SETTINGS)
                },
                onOpenVault = {
                    CyberSoundEngine.playClick(soundEnabled)
                    isControlCenterOpen = false
                    isVaultLockOpen = true
                },
                onOpenTerminal = {
                    CyberSoundEngine.playTerminal(soundEnabled)
                    isControlCenterOpen = false
                    isTerminalOpen = true
                },
                onOpenSettings = {
                    CyberSoundEngine.playClick(soundEnabled)
                    isControlCenterOpen = false
                    isSettingsOpen = true
                },
                onClose = { isControlCenterOpen = false }
            )
        }

        // OVERLAY 4: VAULT PIN & IN-DISPLAY FINGERPRINT
        AnimatedVisibility(
            visible = isVaultLockOpen,
            enter = fadeIn(),
            exit = fadeOut()
        ) {
            VaultSecurityOverlay(
                correctPin = vaultPin,
                accentColor = theme.primary,
                soundEnabled = soundEnabled,
                onUnlocked = {
                    CyberSoundEngine.playUnlock(soundEnabled)
                    isVaultLockOpen = false
                    showVaultInDrawer = true
                    isDrawerOpen = true
                },
                onDismiss = {
                    CyberSoundEngine.playClick(soundEnabled)
                    isVaultLockOpen = false
                }
            )
        }

        // OVERLAY 5: PENGATURAN LAYAR PENUH 100% iPHONE x HACKER OS
        AnimatedVisibility(
            visible = isSettingsOpen,
            enter = slideInVertically(initialOffsetY = { it / 3 }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { it / 3 }) + fadeOut()
        ) {
            CyberSettingsOverlay(
                accentColor = theme.primary,
                telemetry = telemetry,
                gridColumns = gridColumns,
                showLabels = showLabels,
                customIosIcons = customIosIcons,
                bgMode = bgMode,
                soundEnabled = soundEnabled,
                vaultPin = vaultPin,
                themeIndex = themeIndex,
                onGridColumnsChange = {
                    CyberSoundEngine.playClick(soundEnabled)
                    gridColumns = it
                    CyberPrefs.setGridColumns(context, it)
                },
                onShowLabelsChange = {
                    CyberSoundEngine.playClick(soundEnabled)
                    showLabels = it
                    CyberPrefs.setShowLabels(context, it)
                },
                onCustomIosIconsChange = {
                    CyberSoundEngine.playClick(soundEnabled)
                    customIosIcons = it
                    CyberPrefs.setCustomIosIconsEnabled(context, it)
                },
                onBgModeChange = { mode ->
                    CyberSoundEngine.playClick(soundEnabled)
                    bgMode = mode
                    CyberPrefs.setBgMode(context, mode)
                },
                onSoundChange = {
                    soundEnabled = it
                    CyberPrefs.setSoundEnabled(context, it)
                    CyberSoundEngine.playClick(soundEnabled)
                },
                onVaultPinChange = { newPin ->
                    vaultPin = newPin
                    CyberPrefs.setVaultPin(context, newPin)
                    CyberSoundEngine.playUnlock(soundEnabled)
                    Toast.makeText(context, "PIN Vault diperbarui", Toast.LENGTH_SHORT).show()
                },
                onThemeChange = {
                    CyberSoundEngine.playClick(soundEnabled)
                    themeIndex = it
                    CyberPrefs.setThemeIndex(context, it)
                },
                onOpenSystemAction = { action ->
                    CyberSoundEngine.playClick(soundEnabled)
                    openSystemSettings(context, action)
                },
                onDismiss = { isSettingsOpen = false }
            )
        }
    }
}

// ==============================================================================
// 6. KOMPONEN UI: HUD FRAME, DYNAMIC ISLAND, BENTO WIDGETS, TERMINAL, CONTROL CENTER
// ==============================================================================

@Composable
fun CyberFullScreenHudFrame(accentColor: Color) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val m = 10.dp.toPx()
        val len = 18.dp.toPx()
        val stroke = 1.4.dp.toPx()
        val c = accentColor.copy(alpha = 0.35f)

        // Sudut kiri atas
        drawLine(c, Offset(m, m), Offset(m + len, m), stroke)
        drawLine(c, Offset(m, m), Offset(m, m + len), stroke)
        // Sudut kanan atas
        drawLine(c, Offset(size.width - m, m), Offset(size.width - m - len, m), stroke)
        drawLine(c, Offset(size.width - m, m), Offset(size.width - m, m + len), stroke)
        // Sudut kiri bawah
        drawLine(c, Offset(m, size.height - m), Offset(m + len, size.height - m), stroke)
        drawLine(c, Offset(m, size.height - m), Offset(m, size.height - m - len), stroke)
        // Sudut kanan bawah
        drawLine(c, Offset(size.width - m, size.height - m), Offset(size.width - m - len, size.height - m), stroke)
        drawLine(c, Offset(size.width - m, size.height - m), Offset(size.width - m, size.height - m - len), stroke)
    }
}

@Composable
fun CyberDynamicIsland(
    expanded: Boolean,
    telemetry: SystemTelemetry,
    accentColor: Color,
    isTorchOn: Boolean,
    onToggleExpand: () -> Unit,
    onToggleTorch: () -> Unit,
    onOpenTerminal: () -> Unit,
    onOpenControlCenter: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(if (expanded) 28.dp else 50.dp))
                .background(Color(0xF005070B))
                .border(
                    width = 1.dp,
                    color = if (expanded) accentColor.copy(alpha = 0.6f) else Color.White.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(if (expanded) 28.dp else 50.dp)
                )
                .clickable { onToggleExpand() }
                .animateContentSize(
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioMediumBouncy,
                        stiffness = Spring.StiffnessLow
                    )
                )
                .padding(horizontal = if (expanded) 18.dp else 14.dp, vertical = if (expanded) 14.dp else 8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(accentColor)
                )
                Text(
                    text = "CYBER·OS",
                    color = Color.White,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.sp,
                    letterSpacing = 1.sp
                )
                Text(
                    text = "|",
                    color = Color.White.copy(alpha = 0.3f),
                    fontSize = 11.sp
                )
                Text(
                    text = "RAM ${(telemetry.ramPercent * 100).toInt()}%",
                    color = accentColor,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 11.sp
                )
                Text(
                    text = "⚡${telemetry.batteryPct}%",
                    color = if (telemetry.isCharging) Color(0xFF00FF88) else Color.White.copy(alpha = 0.9f),
                    fontFamily = FontFamily.Monospace,
                    fontSize = 11.sp
                )
            }

            if (expanded) {
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    IslandQuickChip(
                        label = ">_ Shell",
                        active = true,
                        accentColor = accentColor,
                        onClick = onOpenTerminal
                    )
                    IslandQuickChip(
                        label = if (isTorchOn) "Flash ON" else "Flash",
                        active = isTorchOn,
                        accentColor = accentColor,
                        onClick = onToggleTorch
                    )
                    IslandQuickChip(
                        label = "Control",
                        active = false,
                        accentColor = accentColor,
                        onClick = onOpenControlCenter
                    )
                }
            }
        }
    }
}

@Composable
private fun IslandQuickChip(
    label: String,
    active: Boolean,
    accentColor: Color,
    onClick: () -> Unit
) {
    Surface(
        color = if (active) accentColor.copy(alpha = 0.22f) else Color.White.copy(alpha = 0.1f),
        shape = CircleShape,
        modifier = Modifier.clickable { onClick() }
    ) {
        Text(
            text = label,
            color = if (active) accentColor else Color.White,
            fontFamily = FontFamily.Monospace,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
        )
    }
}

@Composable
fun CyberBentoWidgets(
    telemetry: SystemTelemetry,
    accentColor: Color,
    onOpenTerminal: () -> Unit,
    onOpenSettings: () -> Unit
) {
    var timeStr by remember { mutableStateOf("") }
    var secStr by remember { mutableStateOf("") }
    var dateStr by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        val hmFmt = SimpleDateFormat("HH:mm", Locale.getDefault())
        val sFmt = SimpleDateFormat(":ss", Locale.getDefault())
        val dFmt = SimpleDateFormat("EEE, d MMM", Locale.forLanguageTag("id-ID"))
        while (true) {
            val now = Date()
            timeStr = hmFmt.format(now)
            secStr = sFmt.format(now)
            dateStr = dFmt.format(now).uppercase()
            delay(1000L)
        }
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(
            modifier = Modifier
                .weight(1.1f)
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0x78121722))
                .border(1.dp, Color.White.copy(alpha = 0.16f), RoundedCornerShape(24.dp))
                .clickable { onOpenSettings() }
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = dateStr,
                color = accentColor,
                fontFamily = FontFamily.Monospace,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.Bottom) {
                Text(
                    text = timeStr,
                    color = Color.White,
                    fontSize = 38.sp,
                    fontWeight = FontWeight.Light,
                    letterSpacing = (-1).sp
                )
                Text(
                    text = secStr,
                    color = accentColor.copy(alpha = 0.85f),
                    fontFamily = FontFamily.Monospace,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(bottom = 6.dp, start = 2.dp)
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "SYS // ${Build.MODEL.take(14)}",
                color = Color.White.copy(alpha = 0.55f),
                fontFamily = FontFamily.Monospace,
                fontSize = 10.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(24.dp))
                .background(Color(0x780C1219))
                .border(1.dp, accentColor.copy(alpha = 0.35f), RoundedCornerShape(24.dp))
                .clickable { onOpenTerminal() }
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "TELEMETRY",
                    color = accentColor,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "LIVE",
                    color = Color.White.copy(alpha = 0.6f),
                    fontFamily = FontFamily.Monospace,
                    fontSize = 9.sp
                )
            }

            TelemetryMeterBar(
                label = "RAM",
                valueText = "${telemetry.ramUsedMb}/${telemetry.ramTotalMb}M",
                progress = telemetry.ramPercent,
                color = accentColor
            )
            TelemetryMeterBar(
                label = "ROM",
                valueText = String.format(Locale.US, "%.0f/%.0fG", telemetry.storageUsedGb, telemetry.storageTotalGb),
                progress = telemetry.storagePercent,
                color = Color(0xFF00E5FF)
            )
            TelemetryMeterBar(
                label = "PWR",
                valueText = "${telemetry.batteryPct}%",
                progress = telemetry.batteryPct / 100f,
                color = if (telemetry.batteryPct < 20) Color(0xFFFF2A6D) else Color(0xFF00FF88)
            )
        }
    }
}

@Composable
private fun TelemetryMeterBar(
    label: String,
    valueText: String,
    progress: Float,
    color: Color
) {
    val clampedProgress = progress.coerceIn(0f, 1f)
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = label,
                color = Color.White.copy(alpha = 0.75f),
                fontFamily = FontFamily.Monospace,
                fontSize = 10.sp
            )
            Text(
                text = valueText,
                color = Color.White,
                fontFamily = FontFamily.Monospace,
                fontSize = 10.sp
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.12f))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(clampedProgress)
                    .fillMaxHeight()
                    .clip(CircleShape)
                    .background(color)
            )
        }
    }
}

@Composable
fun HackerTerminalOverlay(
    allApps: List<AppInfo>,
    telemetry: SystemTelemetry,
    accentColor: Color,
    soundEnabled: Boolean,
    onClose: () -> Unit,
    onToggleMatrix: () -> Boolean,
    onCycleBgMode: () -> String,
    onCycleTheme: () -> String,
    onToggleHidePkg: (String) -> Boolean,
    onOpenVault: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val listState = rememberLazyListState()

    var commandInput by remember { mutableStateOf("") }
    var isRunningAsync by remember { mutableStateOf(false) }
    val logs = remember {
        mutableStateListOf(
            TerminalLine("CYBER-OS KERNEL v4.0 // REAL HACKER SHELL READY"),
            TerminalLine("Ketik 'help' atau ketuk tombol cepat di bawah.")
        )
    }

    fun pushLog(text: String, isCommand: Boolean = false, isError: Boolean = false) {
        logs.add(TerminalLine(text = text, isCommand = isCommand, isError = isError))
        if (logs.size > 160) logs.removeAt(0)
        scope.launch {
            if (logs.isNotEmpty()) listState.animateScrollToItem(logs.lastIndex)
        }
    }

    fun executeCommand(raw: String) {
        val trimmed = raw.trim()
        if (trimmed.isEmpty()) return
        CyberSoundEngine.playTerminal(soundEnabled)
        pushLog("root@cyber-os:~# $trimmed", isCommand = true)

        val parts = trimmed.split(" ", limit = 2)
        val cmd = parts[0].lowercase(Locale.getDefault())
        val arg = parts.getOrNull(1)?.trim().orEmpty()

        when (cmd) {
            "help" -> {
                pushLog("=== REAL HACKER TOOLS ===")
                pushLog("  netinfo         - Cek IP & antarmuka jaringan aktif")
                pushLog("  ping <host>     - Tes koneksi & latensi (ms)")
                pushLog("  portscan <ip>   - Scan port TCP umum (21..8443)")
                pushLog("  dns <domain>    - Lookup alamat IP domain")
                pushLog("  hash <teks>     - Hitung MD5, SHA-1, SHA-256")
                pushLog("  b64enc / b64dec - Encode / Decode Base64")
                pushLog("  passgen [len]   - Generator password kriptografi")
                pushLog("  cpuinfo         - Info kernel, CPU, uptime")
                pushLog("  pkginfo <app>   - Forensik versi & izin aplikasi")
                pushLog("  sh <cmd>        - Jalankan perintah shell Android")
                pushLog("=== LAUNCHER CONTROL ===")
                pushLog("  open / ls / hide / vault / sysinfo / bg / theme / clear")
            }
            "clear" -> logs.clear()
            "exit" -> onClose()
            "sysinfo" -> {
                pushLog("DEVICE  : ${Build.MANUFACTURER} ${Build.MODEL}")
                pushLog("ANDROID : ${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})")
                pushLog("RAM     : ${telemetry.ramUsedMb}MB / ${telemetry.ramTotalMb}MB")
                pushLog("STORAGE : ${String.format(Locale.US, "%.1f/%.1f GB", telemetry.storageUsedGb, telemetry.storageTotalGb)}")
                pushLog("BATTERY : ${telemetry.batteryPct}% (${if (telemetry.isCharging) "CHARGING" else "DISCHARGING"})")
            }
            "cpuinfo" -> RealHackerTools.readCpuAndKernelInfo().forEach { pushLog(it) }
            "hash" -> RealHackerTools.computeHashes(arg).forEach { pushLog(it) }
            "b64enc" -> pushLog("B64: ${RealHackerTools.base64Encode(arg)}")
            "b64dec" -> pushLog("TXT: ${RealHackerTools.base64Decode(arg)}")
            "passgen" -> {
                val len = arg.toIntOrNull() ?: 16
                pushLog("KEY($len): ${RealHackerTools.generateSecurePassword(len)}")
            }
            "pkginfo" -> RealHackerTools.inspectPackage(context, arg, allApps).forEach { pushLog(it) }
            "netinfo", "ifconfig" -> {
                isRunningAsync = true
                scope.launch {
                    RealHackerTools.getNetworkInterfaces().forEach { pushLog(it) }
                    isRunningAsync = false
                }
            }
            "ping" -> {
                isRunningAsync = true
                scope.launch {
                    RealHackerTools.pingHost(arg).forEach { pushLog(it) }
                    isRunningAsync = false
                }
            }
            "dns" -> {
                isRunningAsync = true
                scope.launch {
                    RealHackerTools.dnsLookup(arg).forEach { pushLog(it) }
                    isRunningAsync = false
                }
            }
            "portscan" -> {
                isRunningAsync = true
                scope.launch {
                    RealHackerTools.scanCommonPorts(arg).forEach { pushLog(it) }
                    isRunningAsync = false
                }
            }
            "sh" -> {
                isRunningAsync = true
                scope.launch {
                    RealHackerTools.runSafeShell(arg).forEach { pushLog(it) }
                    isRunningAsync = false
                }
            }
            "bg" -> {
                val modeName = onCycleBgMode()
                pushLog("Background animasi -> $modeName")
            }
            "matrix" -> {
                val active = onToggleMatrix()
                pushLog("Matrix Rain -> ${if (active) "ENABLED" else "DISABLED"}")
            }
            "theme" -> {
                val nextTheme = onCycleTheme()
                pushLog("Tema aksen -> $nextTheme")
            }
            "vault" -> {
                pushLog("Membuka otentikasi Secret Vault...")
                onOpenVault()
            }
            "wifi" -> {
                pushLog("Membuka pengaturan Wi-Fi...")
                openSystemSettings(context, Settings.ACTION_WIFI_SETTINGS)
            }
            "bt" -> {
                pushLog("Membuka pengaturan Bluetooth...")
                openSystemSettings(context, Settings.ACTION_BLUETOOTH_SETTINGS)
            }
            "ls" -> {
                val matches = if (arg.isBlank()) allApps.take(20)
                else allApps.filter { it.label.contains(arg, ignoreCase = true) }.take(20)
                if (matches.isEmpty()) {
                    pushLog("Tidak ada aplikasi cocok dengan '$arg'", isError = true)
                } else {
                    matches.forEach { pushLog("  [APP] ${it.label} (${it.packageName})") }
                    if (allApps.size > matches.size && arg.isBlank()) {
                        pushLog("...dan ${allApps.size - matches.size} lainnya. Gunakan 'ls <nama>'.")
                    }
                }
            }
            "open" -> {
                if (arg.isBlank()) {
                    pushLog("Penggunaan: open <nama_aplikasi>", isError = true)
                } else {
                    val found = allApps.firstOrNull {
                        it.label.contains(arg, ignoreCase = true) ||
                            it.packageName.contains(arg, ignoreCase = true)
                    }
                    if (found != null) {
                        pushLog("Menjalankan ${found.label}...")
                        launchApp(context, found.packageName)
                        onClose()
                    } else {
                        pushLog("Aplikasi '$arg' tidak ditemukan.", isError = true)
                    }
                }
            }
            "hide" -> {
                if (arg.isBlank()) {
                    pushLog("Penggunaan: hide <nama_aplikasi>", isError = true)
                } else {
                    val found = allApps.firstOrNull {
                        it.label.contains(arg, ignoreCase = true) ||
                            it.packageName.contains(arg, ignoreCase = true)
                    }
                    if (found != null) {
                        val hiddenNow = onToggleHidePkg(found.packageName)
                        pushLog("${found.label} -> ${if (hiddenNow) "DIPINDAHKAN KE VAULT" else "DIPULIHKAN"}")
                    } else {
                        pushLog("Aplikasi '$arg' tidak ditemukan.", isError = true)
                    }
                }
            }
            else -> {
                CyberSoundEngine.playError(soundEnabled)
                pushLog("Perintah tidak dikenal: '$cmd'. Ketik 'help'.", isError = true)
            }
        }
        commandInput = ""
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xF505080D))
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "root@cyber-os:~# TERMINAL",
                color = accentColor,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
            IconButton(onClick = onClose) {
                Text("✕", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }

        LazyColumn(
            state = listState,
            verticalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFF0A0F17))
                .border(1.dp, accentColor.copy(alpha = 0.3f), RoundedCornerShape(16.dp))
                .padding(12.dp)
        ) {
            items(logs) { line ->
                Text(
                    text = line.text,
                    color = when {
                        line.isError -> Color(0xFFFF4D6D)
                        line.isCommand -> Color.White
                        else -> accentColor.copy(alpha = 0.9f)
                    },
                    fontFamily = FontFamily.Monospace,
                    fontSize = 12.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = commandInput,
                onValueChange = { commandInput = it },
                placeholder = {
                    Text(
                        "Ketik perintah (help, sysinfo, open ...)",
                        color = Color.White.copy(alpha = 0.4f),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 12.sp
                    )
                },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                keyboardActions = KeyboardActions(onSend = { executeCommand(commandInput) }),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = accentColor,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = accentColor,
                    unfocusedBorderColor = Color.White.copy(alpha = 0.2f),
                    focusedContainerColor = Color(0xFF0A0F17),
                    unfocusedContainerColor = Color(0xFF0A0F17)
                ),
                modifier = Modifier.weight(1f)
            )
            Surface(
                color = accentColor,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.clickable { executeCommand(commandInput) }
            ) {
                Text(
                    text = "RUN",
                    color = Color.Black,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp)
                )
            }
        }
    }
}

@Composable
fun IOSControlCenterOverlay(
    accentColor: Color,
    themeName: String,
    bgMode: AnimatedBgMode,
    telemetry: SystemTelemetry,
    isTorchOn: Boolean,
    soundEnabled: Boolean,
    onToggleTorch: () -> Unit,
    onCycleBgMode: () -> Unit,
    onToggleSound: () -> Unit,
    onCycleTheme: () -> Unit,
    onOpenWifi: () -> Unit,
    onOpenBluetooth: () -> Unit,
    onOpenDisplay: () -> Unit,
    onOpenVault: () -> Unit,
    onOpenTerminal: () -> Unit,
    onOpenSettings: () -> Unit,
    onClose: () -> Unit
) {
    val context = LocalContext.current
    val audioManager = remember { context.getSystemService(Context.AUDIO_SERVICE) as? AudioManager }
    val maxVol = remember { (audioManager?.getStreamMaxVolume(AudioManager.STREAM_MUSIC) ?: 15).coerceAtLeast(1) }
    var volumeFraction by remember {
        mutableFloatStateOf(
            ((audioManager?.getStreamVolume(AudioManager.STREAM_MUSIC) ?: 7).toFloat() / maxVol).coerceIn(0f, 1f)
        )
    }
    var brightnessFraction by remember { mutableFloatStateOf(0.75f) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xF2060911), Color(0xEB0A101C), Color(0xF505070D))
                )
            )
            .pointerInput(Unit) {
                detectVerticalDragGestures { _, dragAmount ->
                    if (dragAmount < -45) onClose()
                }
            }
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header status ala iPhone Control Center x Hacker
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "CYBER·iOS CONTROL",
                        color = accentColor,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        letterSpacing = 1.6.sp
                    )
                    Text(
                        text = "5G·ENC  •  RAM ${(telemetry.ramPercent * 100).toInt()}%  •  BAT ${telemetry.batteryPct}%",
                        color = Color.White.copy(alpha = 0.65f),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 10.sp
                    )
                }
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.12f))
                        .clickable { onClose() },
                    contentAlignment = Alignment.Center
                ) {
                    Text("✕", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                }
            }

            // BARIS 1: 2x2 Connectivity Glass Module (kiri) + Cyber Telemetry Card (kanan)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Modul 2x2 bulat khas iPhone Control Center
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .height(152.dp)
                        .clip(RoundedCornerShape(28.dp))
                        .background(Color.White.copy(alpha = 0.08f))
                        .border(1.dp, Color.White.copy(alpha = 0.16f), RoundedCornerShape(28.dp))
                        .padding(14.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        IosCircleControlButton(
                            symbol = "✈",
                            active = false,
                            activeColor = Color(0xFFFF9500),
                            onClick = { openSystemSettings(context, Settings.ACTION_AIRPLANE_MODE_SETTINGS) }
                        )
                        IosCircleControlButton(
                            symbol = "Wi",
                            active = true,
                            activeColor = Color(0xFF0A84FF),
                            onClick = onOpenWifi
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        IosCircleControlButton(
                            symbol = "BT",
                            active = true,
                            activeColor = Color(0xFF0A84FF),
                            onClick = onOpenBluetooth
                        )
                        IosCircleControlButton(
                            symbol = ">_",
                            active = true,
                            activeColor = accentColor,
                            onClick = onOpenTerminal
                        )
                    }
                }

                // Modul Cyber Telemetry & Quick Vault ala Media Card iOS
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .height(152.dp)
                        .clip(RoundedCornerShape(28.dp))
                        .background(Color.White.copy(alpha = 0.08f))
                        .border(1.dp, accentColor.copy(alpha = 0.35f), RoundedCornerShape(28.dp))
                        .padding(14.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "ROOT TELEMETRY",
                            color = accentColor,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = Build.MODEL.take(15),
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = "ROM ${String.format(Locale.US, "%.0f/%.0f GB", telemetry.storageUsedGb, telemetry.storageTotalGb)}",
                            color = Color.White.copy(alpha = 0.6f),
                            fontFamily = FontFamily.Monospace,
                            fontSize = 10.sp
                        )
                    }
                    Surface(
                        color = Color(0xFFFF2A6D).copy(alpha = 0.22f),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, Color(0xFFFF2A6D).copy(alpha = 0.6f), RoundedCornerShape(14.dp))
                            .clickable { onOpenVault() }
                    ) {
                        Text(
                            text = "🔒 SECRET VAULT",
                            color = Color(0xFFFF6B8B),
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                    }
                }
            }

            // BARIS 2: Slider Vertikal Kecerahan & Volume ala iPhone + Quick Tiles
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Slider Kecerahan Layar Vertikal iOS
                IosVerticalPillSlider(
                    label = "☀",
                    fraction = brightnessFraction,
                    accentColor = Color(0xFFFFD60A),
                    onValueChange = { next ->
                        brightnessFraction = next
                        try {
                            val act = context as? android.app.Activity
                            val lp = act?.window?.attributes
                            if (lp != null) {
                                lp.screenBrightness = next.coerceIn(0.08f, 1f)
                                act.window.attributes = lp
                            }
                        } catch (_: Exception) {
                        }
                    },
                    modifier = Modifier
                        .weight(0.5f)
                        .height(152.dp)
                )

                // Slider Volume Media Vertikal iOS
                IosVerticalPillSlider(
                    label = "♪",
                    fraction = volumeFraction,
                    accentColor = accentColor,
                    onValueChange = { next ->
                        volumeFraction = next
                        try {
                            val target = (next * maxVol).toInt().coerceIn(0, maxVol)
                            audioManager?.setStreamVolume(AudioManager.STREAM_MUSIC, target, 0)
                        } catch (_: Exception) {
                        }
                    },
                    modifier = Modifier
                        .weight(0.5f)
                        .height(152.dp)
                )

                // Kolom 2 Tile Cepat di sebelah kanan slider
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .height(152.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    ControlTile(
                        title = "Senter",
                        subtitle = if (isTorchOn) "MENYALA" else "MATI",
                        active = isTorchOn,
                        accentColor = Color(0xFFFFD60A),
                        onClick = onToggleTorch,
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    )
                    ControlTile(
                        title = "Animasi",
                        subtitle = bgMode.shortName,
                        active = bgMode != AnimatedBgMode.SYSTEM_LIVE,
                        accentColor = accentColor,
                        onClick = onCycleBgMode,
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    )
                }
            }

            // BARIS 3: Kontrol Tema, Efek Suara & Layar Sistem
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                ControlTile(
                    title = "Suara FX",
                    subtitle = if (soundEnabled) "AKTIF" else "SENYAP",
                    active = soundEnabled,
                    accentColor = accentColor,
                    onClick = onToggleSound,
                    modifier = Modifier.weight(1f)
                )
                ControlTile(
                    title = "Neon",
                    subtitle = themeName.split(" ").first(),
                    active = true,
                    accentColor = accentColor,
                    onClick = onCycleTheme,
                    modifier = Modifier.weight(1f)
                )
                ControlTile(
                    title = "Layar",
                    subtitle = "Sistem",
                    active = false,
                    accentColor = accentColor,
                    onClick = onOpenDisplay,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Tombol Pengaturan Cyber-iOS + Home Indicator geser atas
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Surface(
                color = accentColor.copy(alpha = 0.18f),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, accentColor.copy(alpha = 0.55f), RoundedCornerShape(20.dp))
                    .clickable { onOpenSettings() }
            ) {
                Text(
                    text = "⚙ Pengaturan Cyber-iOS",
                    color = accentColor,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(vertical = 13.dp)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Box(
                modifier = Modifier
                    .width(110.dp)
                    .height(4.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.4f))
                    .clickable { onClose() }
            )
        }
    }
}

@Composable
private fun IosCircleControlButton(
    symbol: String,
    active: Boolean,
    activeColor: Color,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(54.dp)
            .clip(CircleShape)
            .background(if (active) activeColor else Color.White.copy(alpha = 0.14f))
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = symbol,
            color = if (active && activeColor != Color(0xFF0A84FF)) Color.Black else Color.White,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )
    }
}

@Composable
private fun IosVerticalPillSlider(
    label: String,
    fraction: Float,
    accentColor: Color,
    onValueChange: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(26.dp))
            .background(Color.White.copy(alpha = 0.10f))
            .border(1.dp, Color.White.copy(alpha = 0.18f), RoundedCornerShape(26.dp))
            .pointerInput(Unit) {
                detectVerticalDragGestures { change, _ ->
                    val y = change.position.y
                    val h = size.height.toFloat().coerceAtLeast(1f)
                    val newFrac = (1f - (y / h)).coerceIn(0f, 1f)
                    onValueChange(newFrac)
                }
            },
        contentAlignment = Alignment.BottomCenter
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(fraction.coerceIn(0.06f, 1f))
                .background(accentColor.copy(alpha = 0.85f))
        )
        Text(
            text = label,
            color = if (fraction > 0.25f) Color.Black else Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 14.dp)
        )
    }
}

@Composable
private fun ControlTile(
    title: String,
    subtitle: String,
    active: Boolean,
    accentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(22.dp))
            .background(if (active) accentColor.copy(alpha = 0.22f) else Color.White.copy(alpha = 0.08f))
            .border(
                width = 1.dp,
                color = if (active) accentColor.copy(alpha = 0.65f) else Color.White.copy(alpha = 0.14f),
                shape = RoundedCornerShape(22.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        Text(
            text = title,
            color = if (active) accentColor else Color.White,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = subtitle,
            color = Color.White.copy(alpha = 0.65f),
            fontFamily = FontFamily.Monospace,
            fontSize = 11.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

// ==============================================================================
// 6B. KUNCI PIN & PEMINDAI SIDIK JARI TEMPEL DI LAYAR (SECRET VAULT SECURITY)
// ==============================================================================

@Composable
fun VaultSecurityOverlay(
    correctPin: String,
    accentColor: Color,
    soundEnabled: Boolean,
    onUnlocked: () -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current

    var enteredPin by remember { mutableStateOf("") }
    var statusText by remember { mutableStateOf("TEMPEL SIDIK JARI DI LAYAR ATAU MASUKKAN PIN") }
    var isError by remember { mutableStateOf(false) }

    var isPressingFinger by remember { mutableStateOf(false) }
    var scanProgress by remember { mutableFloatStateOf(0f) }
    val animatedProgress by animateFloatAsState(targetValue = scanProgress, label = "fp_scan")

    LaunchedEffect(isPressingFinger) {
        if (isPressingFinger) {
            isError = false
            statusText = "MEMINDAI POLA BIOMETRIK..."
            CyberSoundEngine.playScan(soundEnabled)
            haptic.performHapticFeedback(HapticFeedbackType.LongPress)

            val steps = 16
            for (step in 1..steps) {
                if (!isPressingFinger) break
                scanProgress = step / steps.toFloat()
                delay(48L)
            }

            if (isPressingFinger && scanProgress >= 1f) {
                statusText = "BIOMETRIK COCOK // AKSES DITERIMA"
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                delay(180L)
                onUnlocked()
            }
        } else {
            if (scanProgress in 0.05f..0.99f) {
                statusText = "TAHAN JARI LEBIH LAMA UNTUK MEMINDAI"
            }
            scanProgress = 0f
        }
    }

    fun onDigitPressed(digit: String) {
        if (enteredPin.length >= 4) return
        CyberSoundEngine.playClick(soundEnabled)
        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
        isError = false
        val updated = enteredPin + digit
        enteredPin = updated

        if (updated.length == 4) {
            if (updated == correctPin) {
                statusText = "PIN TERVERIFIKASI // MEMBUKA VAULT..."
                onUnlocked()
            } else {
                CyberSoundEngine.playError(soundEnabled)
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                isError = true
                statusText = "AKSES DITOLAK // PIN SALAH (Default: 1337)"
                enteredPin = ""
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xF7060910))
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
        IconButton(
            onClick = onDismiss,
            modifier = Modifier.align(Alignment.TopEnd)
        ) {
            Text("✕", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "🔒",
                    fontSize = 28.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "SECRET VAULT",
                    color = Color.White,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    letterSpacing = 2.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = statusText,
                    color = if (isError) Color(0xFFFF4D6D) else accentColor.copy(alpha = 0.85f),
                    fontFamily = FontFamily.Monospace,
                    fontSize = 11.sp,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(18.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    for (i in 0 until 4) {
                        val filled = i < enteredPin.length
                        Box(
                            modifier = Modifier
                                .size(14.dp)
                                .clip(CircleShape)
                                .background(
                                    when {
                                        isError -> Color(0xFFFF2A6D)
                                        filled -> accentColor
                                        else -> Color.Transparent
                                    }
                                )
                                .border(
                                    1.5.dp,
                                    if (isError) Color(0xFFFF2A6D) else accentColor,
                                    CircleShape
                                )
                        )
                    }
                }
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                val rows = listOf(
                    listOf("1", "2", "3"),
                    listOf("4", "5", "6"),
                    listOf("7", "8", "9"),
                    listOf("SYS", "0", "DEL")
                )
                rows.forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(22.dp)) {
                        row.forEach { key ->
                            Box(
                                modifier = Modifier
                                    .size(66.dp)
                                    .clip(CircleShape)
                                    .background(Color.White.copy(alpha = 0.08f))
                                    .border(1.dp, Color.White.copy(alpha = 0.16f), CircleShape)
                                    .clickable {
                                        when (key) {
                                            "DEL" -> {
                                                CyberSoundEngine.playClick(soundEnabled)
                                                if (enteredPin.isNotEmpty()) {
                                                    enteredPin = enteredPin.dropLast(1)
                                                }
                                            }
                                            "SYS" -> {
                                                CyberSoundEngine.playClick(soundEnabled)
                                                triggerHardwareBiometric(
                                                    context = context,
                                                    onSuccess = onUnlocked,
                                                    onFallbackOrError = { msg -> statusText = msg }
                                                )
                                            }
                                            else -> onDigitPressed(key)
                                        }
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = key,
                                    color = if (key == "SYS" || key == "DEL") accentColor else Color.White,
                                    fontFamily = FontFamily.Monospace,
                                    fontSize = if (key.length > 1) 12.sp else 24.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(94.dp)
                        .clip(CircleShape)
                        .background(
                            if (isPressingFinger) accentColor.copy(alpha = 0.18f)
                            else Color.White.copy(alpha = 0.05f)
                        )
                        .pointerInput(Unit) {
                            detectTapGestures(
                                onPress = {
                                    isPressingFinger = true
                                    tryAwaitRelease()
                                    isPressingFinger = false
                                }
                            )
                        }
                ) {
                    InDisplayFingerprintCanvas(
                        accentColor = accentColor,
                        progress = animatedProgress,
                        isScanning = isPressingFinger,
                        modifier = Modifier.size(84.dp)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "TEMPEL & TAHAN SIDIK JARI",
                    color = Color.White.copy(alpha = 0.6f),
                    fontFamily = FontFamily.Monospace,
                    fontSize = 10.sp,
                    letterSpacing = 1.sp
                )
            }
        }
    }
}

@Composable
private fun InDisplayFingerprintCanvas(
    accentColor: Color,
    progress: Float,
    isScanning: Boolean,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val center = Offset(size.width / 2f, size.height / 2f)
        val outerRadius = size.minDimension / 2f - 4.dp.toPx()

        drawCircle(
            color = accentColor.copy(alpha = 0.25f),
            radius = outerRadius,
            center = center,
            style = Stroke(width = 2.dp.toPx())
        )

        if (progress > 0f) {
            drawArc(
                color = accentColor,
                startAngle = -90f,
                sweepAngle = 360f * progress,
                useCenter = false,
                topLeft = Offset(center.x - outerRadius, center.y - outerRadius),
                size = Size(outerRadius * 2f, outerRadius * 2f),
                style = Stroke(width = 3.5.dp.toPx(), cap = StrokeCap.Round)
            )
        }

        val ridgeColor = if (isScanning) accentColor else Color.White.copy(alpha = 0.72f)
        val radii = listOf(0.22f, 0.38f, 0.54f, 0.70f)
        radii.forEachIndexed { idx, factor ->
            val r = outerRadius * factor
            drawArc(
                color = ridgeColor.copy(alpha = 0.9f - idx * 0.12f),
                startAngle = -140f + idx * 14f,
                sweepAngle = 250f - idx * 18f,
                useCenter = false,
                topLeft = Offset(center.x - r, center.y - r),
                size = Size(r * 2f, r * 2f),
                style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
            )
        }

        if (isScanning) {
            val scanY = center.y - outerRadius * 0.75f + (outerRadius * 1.5f * progress)
            drawLine(
                color = Color.White,
                start = Offset(center.x - outerRadius * 0.72f, scanY),
                end = Offset(center.x + outerRadius * 0.72f, scanY),
                strokeWidth = 2.5.dp.toPx(),
                cap = StrokeCap.Round
            )
        }
    }
}

// ==============================================================================
// 7. APP DRAWER (DUAL-MODE: iOS GRID & HACKER LIST) + ICON ITEM + SETTINGS
// ==============================================================================

@Composable
fun CyberAppDrawerOverlay(
    apps: List<AppInfo>,
    accentColor: Color,
    useCustomIosIcons: Boolean,
    homePackages: Set<String>,
    dockPackages: Set<String>,
    hiddenPackages: Set<String>,
    gridColumns: Int,
    showLabels: Boolean,
    isHackerListMode: Boolean,
    isVaultMode: Boolean,
    searchQuery: String,
    onSearchChange: (String) -> Unit,
    onToggleViewMode: () -> Unit,
    onToggleVault: () -> Unit,
    onRefresh: () -> Unit,
    onClose: () -> Unit,
    onLaunchApp: (String) -> Unit,
    onToggleHome: (String) -> Unit,
    onToggleDock: (String) -> Unit,
    onToggleHide: (String) -> Unit,
    onAppInfo: (String) -> Unit,
    onUninstall: (String) -> Unit
) {
    val filtered = remember(apps, searchQuery) {
        if (searchQuery.isBlank()) apps
        else apps.filter {
            it.label.contains(searchQuery.trim(), ignoreCase = true) ||
                it.packageName.contains(searchQuery.trim(), ignoreCase = true)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xF5070A12), Color(0xF20B101B))
                )
            )
            .pointerInput(Unit) {
                detectVerticalDragGestures { _, dragAmount ->
                    if (dragAmount > 65) onClose()
                }
            }
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        // Handle bar atas ala iOS Sheet
        Box(
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(bottom = 10.dp)
                .width(42.dp)
                .height(4.dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = 0.35f))
                .clickable { onClose() }
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchChange,
                placeholder = {
                    Text(
                        if (isVaultMode) "Cari di Secret Vault (${apps.size})..."
                        else "Cari ${apps.size} aplikasi...",
                        color = Color.White.copy(alpha = 0.45f),
                        fontSize = 13.sp
                    )
                },
                singleLine = true,
                leadingIcon = { Text("⌕", color = accentColor, fontSize = 18.sp) },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { onSearchChange("") }) {
                            Text("✕", color = Color.White, fontSize = 14.sp)
                        }
                    }
                },
                shape = RoundedCornerShape(22.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    focusedBorderColor = accentColor,
                    unfocusedBorderColor = Color.White.copy(alpha = 0.18f),
                    focusedContainerColor = Color.White.copy(alpha = 0.07f),
                    unfocusedContainerColor = Color.White.copy(alpha = 0.05f)
                ),
                modifier = Modifier.weight(1f)
            )
            IconButton(onClick = onToggleViewMode) {
                Text(
                    text = if (isHackerListMode) "⊞" else "☰",
                    color = accentColor,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            IconButton(onClick = onToggleVault) {
                Text(
                    text = "🔒",
                    fontSize = 16.sp
                )
            }
            IconButton(onClick = onRefresh) {
                Text("↻", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.Bold)
            }
            IconButton(onClick = onClose) {
                Text("✕", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = if (isVaultMode) "LOCKED // SECRET VAULT" else "APP LIBRARY // ${if (isHackerListMode) "HACKER CLI LIST" else "iOS GRID"}",
                color = if (isVaultMode) Color(0xFFFF2A6D) else accentColor,
                fontFamily = FontFamily.Monospace,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "${filtered.size} ITEM",
                color = Color.White.copy(alpha = 0.5f),
                fontFamily = FontFamily.Monospace,
                fontSize = 11.sp
            )
        }

        if (filtered.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = if (isVaultMode) "Vault kosong. Tekan lama aplikasi untuk menyembunyikan."
                    else "Aplikasi tidak ditemukan",
                    color = Color.White.copy(alpha = 0.55f),
                    fontFamily = FontFamily.Monospace,
                    fontSize = 12.sp,
                    textAlign = TextAlign.Center
                )
            }
        } else if (isHackerListMode) {
            LazyColumn(
                contentPadding = PaddingValues(bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filtered, key = { it.packageName }) { app ->
                    HackerAppListRow(
                        app = app,
                        accentColor = accentColor,
                        isHomePinned = homePackages.contains(app.packageName),
                        isDockPinned = dockPackages.contains(app.packageName),
                        isHidden = hiddenPackages.contains(app.packageName),
                        onClick = { onLaunchApp(app.packageName) },
                        onToggleHome = { onToggleHome(app.packageName) },
                        onToggleDock = { onToggleDock(app.packageName) },
                        onToggleHide = { onToggleHide(app.packageName) },
                        onAppInfo = { onAppInfo(app.packageName) },
                        onUninstall = { onUninstall(app.packageName) }
                    )
                }
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(gridColumns),
                contentPadding = PaddingValues(bottom = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(filtered, key = { it.packageName }) { app ->
                    CyberAppIconItem(
                        app = app,
                        accentColor = accentColor,
                        useCustomIosIcons = useCustomIosIcons,
                        isHomePinned = homePackages.contains(app.packageName),
                        isDockPinned = dockPackages.contains(app.packageName),
                        isHidden = hiddenPackages.contains(app.packageName),
                        showLabel = showLabels,
                        onClick = { onLaunchApp(app.packageName) },
                        onToggleHome = { onToggleHome(app.packageName) },
                        onToggleDock = { onToggleDock(app.packageName) },
                        onToggleHide = { onToggleHide(app.packageName) },
                        onAppInfo = { onAppInfo(app.packageName) },
                        onUninstall = { onUninstall(app.packageName) }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HackerAppListRow(
    app: AppInfo,
    accentColor: Color,
    isHomePinned: Boolean,
    isDockPinned: Boolean,
    isHidden: Boolean,
    onClick: () -> Unit,
    onToggleHome: () -> Unit,
    onToggleDock: () -> Unit,
    onToggleHide: () -> Unit,
    onAppInfo: () -> Unit,
    onUninstall: () -> Unit
) {
    var menuExpanded by remember { mutableStateOf(false) }

    Box {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(Color.White.copy(alpha = 0.05f))
                .border(1.dp, Color.White.copy(alpha = 0.08f), RoundedCornerShape(14.dp))
                .combinedClickable(onClick = onClick, onLongClick = { menuExpanded = true })
                .padding(horizontal = 12.dp, vertical = 10.dp)
        ) {
            if (app.icon != null) {
                Image(
                    bitmap = app.icon,
                    contentDescription = app.label,
                    modifier = Modifier.size(38.dp).clip(RoundedCornerShape(10.dp))
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = app.label,
                    color = Color.White,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = app.packageName,
                    color = accentColor.copy(alpha = 0.7f),
                    fontFamily = FontFamily.Monospace,
                    fontSize = 10.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Text("▶", color = accentColor, fontSize = 14.sp)
        }

        AppContextMenu(
            expanded = menuExpanded,
            isHomePinned = isHomePinned,
            isDockPinned = isDockPinned,
            isHidden = isHidden,
            onDismiss = { menuExpanded = false },
            onToggleHome = onToggleHome,
            onToggleDock = onToggleDock,
            onToggleHide = onToggleHide,
            onAppInfo = onAppInfo,
            onUninstall = onUninstall
        )
    }
}

private data class IosHackerIconSpec(
    val symbol: String,
    val bgTop: Color,
    val bgBottom: Color,
    val fgColor: Color
)

private fun resolveIosHackerIconSpec(app: AppInfo, accentColor: Color): IosHackerIconSpec? {
    val key = "${app.packageName} ${app.label}".lowercase(Locale.getDefault())
    return when {
        key.contains("dialer") || key.contains("phone") || key.contains("telepon") ->
            IosHackerIconSpec("☎", Color(0xFF00E676), Color(0xFF008E46), Color.Black)
        key.contains("whatsapp") || key.contains("messaging") || key.contains("mms") || key.contains("pesan") ->
            IosHackerIconSpec("💬", Color(0xFF34C759), Color(0xFF0A6B2B), Color.White)
        key.contains("camera") || key.contains("kamera") ->
            IosHackerIconSpec("◉", Color(0xFF2C3444), Color(0xFF121722), accentColor)
        key.contains("gallery") || key.contains("photos") || key.contains("galeri") ->
            IosHackerIconSpec("✿", Color(0xFFFF375F), Color(0xFF5E5CE6), Color.White)
        key.contains("settings") || key.contains("pengaturan") || key.contains("setelan") ->
            IosHackerIconSpec("⚙", Color(0xFF3A4252), Color(0xFF1A1F2B), accentColor)
        key.contains("chrome") || key.contains("browser") || key.contains("firefox") || key.contains("opera") ->
            IosHackerIconSpec("◎", Color(0xFF0A84FF), Color(0xFF0040A8), Color.White)
        key.contains("music") || key.contains("spotify") || key.contains("musik") || key.contains("youtube") ->
            IosHackerIconSpec("♫", Color(0xFFFF2D55), Color(0xFF9B0D31), Color.White)
        key.contains("clock") || key.contains("deskclock") || key.contains("jam") ->
            IosHackerIconSpec("◷", Color(0xFF1C1F26), Color(0xFF090B10), Color(0xFFFF9F0A))
        key.contains("calculator") || key.contains("kalkulator") ->
            IosHackerIconSpec("±", Color(0xFF252A34), Color(0xFF0D1017), Color(0xFFFF9F0A))
        key.contains("files") || key.contains("filemanager") || key.contains("berkas") ->
            IosHackerIconSpec("▤", Color(0xFF0A84FF), Color(0xFF003D82), Color.White)
        key.contains("calendar") || key.contains("kalender") ->
            IosHackerIconSpec("31", Color(0xFF1C2330), Color(0xFF0C1018), Color(0xFFFF3B30))
        key.contains("vending") || key.contains("play store") ->
            IosHackerIconSpec("▲", Color(0xFF00C7BE), Color(0xFF005B8F), Color.White)
        key.contains("notes") || key.contains("keep") || key.contains("catatan") ->
            IosHackerIconSpec("≡", Color(0xFFFFD60A), Color(0xFFB38600), Color.Black)
        key.contains("termux") || key.contains("terminal") ->
            IosHackerIconSpec(">_", Color(0xFF0D1512), Color(0xFF040806), accentColor)
        else -> null
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CyberAppIconItem(
    app: AppInfo,
    accentColor: Color,
    useCustomIosIcons: Boolean = true,
    isHomePinned: Boolean,
    isDockPinned: Boolean,
    isHidden: Boolean,
    showLabel: Boolean,
    iconSizeDp: Int = 58,
    onClick: () -> Unit,
    onToggleHome: () -> Unit,
    onToggleDock: () -> Unit,
    onToggleHide: () -> Unit,
    onAppInfo: () -> Unit,
    onUninstall: () -> Unit
) {
    var menuExpanded by remember { mutableStateOf(false) }
    val iosSquircle = RoundedCornerShape(percent = 23)
    val customSpec = remember(app.packageName, app.label, useCustomIosIcons, accentColor) {
        if (useCustomIosIcons) resolveIosHackerIconSpec(app, accentColor) else null
    }

    Box(contentAlignment = Alignment.Center) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .clip(RoundedCornerShape(18.dp))
                .combinedClickable(onClick = onClick, onLongClick = { menuExpanded = true })
                .padding(2.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(iconSizeDp.dp)
                    .shadow(elevation = 8.dp, shape = iosSquircle, clip = false)
                    .clip(iosSquircle)
                    .background(
                        if (customSpec != null) {
                            Brush.verticalGradient(listOf(customSpec.bgTop, customSpec.bgBottom))
                        } else {
                            Brush.verticalGradient(listOf(Color(0xFF1F2736), Color(0xFF101520)))
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (customSpec != null) {
                    Text(
                        text = customSpec.symbol,
                        color = customSpec.fgColor,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        fontSize = (iconSizeDp * 0.44f).sp
                    )
                } else if (app.icon != null) {
                    Image(
                        bitmap = app.icon,
                        contentDescription = app.label,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Text(
                        text = app.label.take(1).uppercase(),
                        color = accentColor,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    )
                }

                // Efek kilau kaca iOS (top glossy reflection) + bingkai neon tipis
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.White.copy(alpha = 0.24f),
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.16f)
                                )
                            )
                        )
                        .border(
                            width = 0.9.dp,
                            brush = Brush.verticalGradient(
                                listOf(
                                    Color.White.copy(alpha = 0.48f),
                                    accentColor.copy(alpha = 0.28f)
                                )
                            ),
                            shape = iosSquircle
                        )
                )
            }

            if (showLabel) {
                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    text = app.label,
                    color = Color.White.copy(alpha = 0.95f),
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Center
                )
            }
        }

        AppContextMenu(
            expanded = menuExpanded,
            isHomePinned = isHomePinned,
            isDockPinned = isDockPinned,
            isHidden = isHidden,
            onDismiss = { menuExpanded = false },
            onToggleHome = onToggleHome,
            onToggleDock = onToggleDock,
            onToggleHide = onToggleHide,
            onAppInfo = onAppInfo,
            onUninstall = onUninstall
        )
    }
}

@Composable
private fun AppContextMenu(
    expanded: Boolean,
    isHomePinned: Boolean,
    isDockPinned: Boolean,
    isHidden: Boolean,
    onDismiss: () -> Unit,
    onToggleHome: () -> Unit,
    onToggleDock: () -> Unit,
    onToggleHide: () -> Unit,
    onAppInfo: () -> Unit,
    onUninstall: () -> Unit
) {
    DropdownMenu(expanded = expanded, onDismissRequest = onDismiss) {
        DropdownMenuItem(
            text = { Text(if (isHomePinned) "🏠 Lepas dari Home" else "🏠 Sematkan ke Home") },
            onClick = { onDismiss(); onToggleHome() }
        )
        DropdownMenuItem(
            text = { Text(if (isDockPinned) "★ Lepas dari iOS Dock" else "★ Sematkan ke iOS Dock") },
            onClick = { onDismiss(); onToggleDock() }
        )
        DropdownMenuItem(
            text = { Text(if (isHidden) "🔓 Pulihkan dari Vault" else "🔒 Sembunyikan ke Vault") },
            onClick = { onDismiss(); onToggleHide() }
        )
        DropdownMenuItem(
            text = { Text("ℹ Info Aplikasi") },
            onClick = { onDismiss(); onAppInfo() }
        )
        DropdownMenuItem(
            text = { Text("🗑 Hapus Instalasi", color = Color(0xFFFF4D6D)) },
            onClick = { onDismiss(); onUninstall() }
        )
    }
}

@Composable
fun CyberSettingsOverlay(
    accentColor: Color,
    telemetry: SystemTelemetry,
    gridColumns: Int,
    showLabels: Boolean,
    customIosIcons: Boolean,
    bgMode: AnimatedBgMode,
    soundEnabled: Boolean,
    vaultPin: String,
    themeIndex: Int,
    onGridColumnsChange: (Int) -> Unit,
    onShowLabelsChange: (Boolean) -> Unit,
    onCustomIosIconsChange: (Boolean) -> Unit,
    onBgModeChange: (AnimatedBgMode) -> Unit,
    onSoundChange: (Boolean) -> Unit,
    onVaultPinChange: (String) -> Unit,
    onThemeChange: (Int) -> Unit,
    onOpenSystemAction: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var pinDraft by remember(vaultPin) { mutableStateOf(vaultPin) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFA060910))
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // Top Header ala iOS Settings
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Settings",
                    color = Color.White,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "CYBER·iOS 18 KERNEL CONFIG",
                    color = accentColor,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 10.sp,
                    letterSpacing = 1.4.sp
                )
            }
            Surface(
                color = accentColor.copy(alpha = 0.18f),
                shape = CircleShape,
                modifier = Modifier
                    .border(1.dp, accentColor.copy(alpha = 0.55f), CircleShape)
                    .clickable { onDismiss() }
            ) {
                Text(
                    text = "Selesai",
                    color = accentColor,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                )
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Kartu Profil Perangkat ala Apple ID di iPhone Settings
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .background(Color(0xFF121824))
                    .border(1.dp, accentColor.copy(alpha = 0.35f), RoundedCornerShape(22.dp))
                    .padding(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(CircleShape)
                        .background(accentColor.copy(alpha = 0.2f))
                        .border(1.5.dp, accentColor, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = ">_",
                        color = accentColor,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "root@${Build.MODEL.take(16)}",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                    Text(
                        text = "Cyber-OS Hybrid • RAM ${(telemetry.ramPercent * 100).toInt()}% • BAT ${telemetry.batteryPct}%",
                        color = Color.White.copy(alpha = 0.6f),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 11.sp
                    )
                }
            }

            // GRUP 1: TAMPILAN & PAKET IKON IPHONE x HACKER
            IosSettingsGroup(title = "TAMPILAN IPHONE x HACKER", accentColor = accentColor) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Paket Ikon iPhone x Hacker", color = Color.White, fontSize = 14.sp)
                        Text(
                            "Ubah ikon sistem menjadi gaya iOS Neon",
                            color = Color.White.copy(alpha = 0.55f),
                            fontSize = 11.sp
                        )
                    }
                    Switch(
                        checked = customIosIcons,
                        onCheckedChange = onCustomIosIconsChange,
                        colors = SwitchDefaults.colors(checkedThumbColor = Color.Black, checkedTrackColor = accentColor)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text("Aksen Warna Neon", fontSize = 12.sp, color = Color.White.copy(alpha = 0.7f))
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    CyberThemes.forEachIndexed { idx, t ->
                        val selected = idx == themeIndex
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(t.primary)
                                .border(
                                    width = if (selected) 3.dp else 0.dp,
                                    color = Color.White,
                                    shape = CircleShape
                                )
                                .clickable { onThemeChange(idx) },
                            contentAlignment = Alignment.Center
                        ) {
                            if (selected) {
                                Text("✓", color = Color.Black, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Background Animasi: ${bgMode.title}",
                    fontSize = 12.sp,
                    color = Color.White.copy(alpha = 0.75f)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    AnimatedBgMode.entries.forEach { mode ->
                        val selected = mode == bgMode
                        Surface(
                            color = if (selected) accentColor else Color.White.copy(alpha = 0.1f),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .weight(1f)
                                .clickable { onBgModeChange(mode) }
                        ) {
                            Text(
                                text = mode.shortName,
                                color = if (selected) Color.Black else Color.White,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center,
                                maxLines = 1,
                                modifier = Modifier.padding(vertical = 8.dp, horizontal = 2.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Kolom Grid Ikon", color = Color.White, fontSize = 14.sp)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(4, 5).forEach { cols ->
                            val selected = gridColumns == cols
                            Surface(
                                color = if (selected) accentColor else Color.White.copy(alpha = 0.1f),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.clickable { onGridColumnsChange(cols) }
                            ) {
                                Text(
                                    text = "$cols",
                                    color = if (selected) Color.Black else Color.White,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

        // Tombol cepat Hacker Tools 1-ketuk
        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
        ) {
            val quickCmds = listOf(
                "netinfo",
                "cpuinfo",
                "ping 1.1.1.1",
                "portscan 127.0.0.1",
                "passgen 16",
                "sh uname -a",
                "help"
            )
            quickCmds.forEach { qc ->
                Surface(
                    color = accentColor.copy(alpha = 0.14f),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .border(0.8.dp, accentColor.copy(alpha = 0.45f), RoundedCornerShape(10.dp))
                        .clickable(enabled = !isRunningAsync) { executeCommand(qc) }
                ) {
                    Text(
                        text = qc,
                        color = accentColor,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
private fun resolveIosHackerIconSpec(app: AppInfo, accentColor: Color): IosHackerIconSpec? {
    val key = "${app.packageName} ${app.label}".lowercase(Locale.getDefault())
    return when {
        key.contains("dialer") || key.contains("phone") || key.contains("telepon") ->
            IosHackerIconSpec("☎", Color(0xFF00E676), Color(0xFF008E46), Color.Black)
        key.contains("whatsapp") || key.contains("messaging") || key.contains("mms") || key.contains("pesan") ->
            IosHackerIconSpec("💬", Color(0xFF34C759), Color(0xFF0A6B2B), Color.White)
        key.contains("telegram") ->
            IosHackerIconSpec("✈", Color(0xFF29B6F6), Color(0xFF0277BD), Color.White)
        key.contains("instagram") ->
            IosHackerIconSpec("◎", Color(0xFFFF2A6D), Color(0xFF8E24AA), Color.White)
        key.contains("tiktok") || key.contains("musically") ->
            IosHackerIconSpec("♪", Color(0xFF1A1F2B), Color(0xFF05070B), Color(0xFF00E5FF))
        key.contains("facebook") ->
            IosHackerIconSpec("f", Color(0xFF1877F2), Color(0xFF0B47A1), Color.White)
        key.contains("youtube") ->
            IosHackerIconSpec("▶", Color(0xFFFF1744), Color(0xFFB71C1C), Color.White)
        key.contains("maps") || key.contains("peta") ->
            IosHackerIconSpec("⌖", Color(0xFF00C853), Color(0xFF00695C), Color.White)
        key.contains("gmail") || key.contains("mail") || key.contains("email") ->
            IosHackerIconSpec("✉", Color(0xFF0A84FF), Color(0xFF0040A8), Color.White)
        key.contains("camera") || key.contains("kamera") ->
            IosHackerIconSpec("◉", Color(0xFF2C3444), Color(0xFF121722), accentColor)
        key.contains("gallery") || key.contains("photos") || key.contains("galeri") ->
            IosHackerIconSpec("✿", Color(0xFFFF375F), Color(0xFF5E5CE6), Color.White)
        key.contains("settings") || key.contains("pengaturan") || key.contains("setelan") ->
            IosHackerIconSpec("⚙", Color(0xFF3A4252), Color(0xFF1A1F2B), accentColor)
        key.contains("chrome") || key.contains("browser") || key.contains("firefox") || key.contains("opera") ->
            IosHackerIconSpec("◎", Color(0xFF0A84FF), Color(0xFF0040A8), Color.White)
        key.contains("music") || key.contains("spotify") || key.contains("musik") ->
            IosHackerIconSpec("♫", Color(0xFFFF2D55), Color(0xFF9B0D31), Color.White)
        key.contains("clock") || key.contains("deskclock") || key.contains("jam") ->
            IosHackerIconSpec("◷", Color(0xFF1C1F26), Color(0xFF090B10), Color(0xFFFF9F0A))
        key.contains("calculator") || key.contains("kalkulator") ->
            IosHackerIconSpec("±", Color(0xFF252A34), Color(0xFF0D1017), Color(0xFFFF9F0A))
        key.contains("files") || key.contains("filemanager") || key.contains("berkas") ->
            IosHackerIconSpec("▤", Color(0xFF0A84FF), Color(0xFF003D82), Color.White)
        key.contains("calendar") || key.contains("kalender") ->
            IosHackerIconSpec("31", Color(0xFF1C2330), Color(0xFF0C1018), Color(0xFFFF3B30))
        key.contains("vending") || key.contains("play store") ->
            IosHackerIconSpec("▲", Color(0xFF00C7BE), Color(0xFF005B8F), Color.White)
        key.contains("notes") || key.contains("keep") || key.contains("catatan") ->
            IosHackerIconSpec("≡", Color(0xFFFFD60A), Color(0xFFB38600), Color.Black)
        key.contains("termux") || key.contains("terminal") ->
            IosHackerIconSpec(">_", Color(0xFF0D1512), Color(0xFF040806), accentColor)
        key.contains("dana") || key.contains("ovo") || key.contains("bca") || key.contains("bri") || key.contains("mandiri") ->
            IosHackerIconSpec("$", Color(0xFF00BFA5), Color(0xFF004D40), Color.White)
        else -> null
    }
}

private val IosSquircleShape = RoundedCornerShape(percent = 23)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CyberAppIconItem(
    app: AppInfo,
    accentColor: Color,
    useCustomIosIcons: Boolean = true,
    isHomePinned: Boolean,
    isDockPinned: Boolean,
    isHidden: Boolean,
    showLabel: Boolean,
    iconSizeDp: Int = 58,
    onClick: () -> Unit,
    onToggleHome: () -> Unit,
    onToggleDock: () -> Unit,
    onToggleHide: () -> Unit,
    onAppInfo: () -> Unit,
    onUninstall: () -> Unit
) {
    var menuExpanded by remember { mutableStateOf(false) }
    val customSpec = remember(app.packageName, app.label, useCustomIosIcons, accentColor) {
        if (useCustomIosIcons) resolveIosHackerIconSpec(app, accentColor) else null
    }

    Box(contentAlignment = Alignment.Center) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .clip(RoundedCornerShape(18.dp))
                .combinedClickable(onClick = onClick, onLongClick = { menuExpanded = true })
                .padding(2.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(iconSizeDp.dp)
                    .clip(IosSquircleShape)
                    .background(
                        if (customSpec != null) {
                            Brush.verticalGradient(listOf(customSpec.bgTop, customSpec.bgBottom))
                        } else {
                            Brush.verticalGradient(listOf(Color(0xFF1F2736), Color(0xFF101520)))
                        }
                    ),
                contentAlignment = Alignment.Center
            ) {
                if (customSpec != null) {
                    Text(
                        text = customSpec.symbol,
                        color = customSpec.fgColor,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        fontSize = (iconSizeDp * 0.44f).sp
                    )
                } else if (app.icon != null) {
                    Image(
                        bitmap = app.icon,
                        contentDescription = app.label,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Text(
                        text = app.label.take(1).uppercase(),
                        color = accentColor,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    )
                }

                // Efek kilau kaca iOS ringan (tanpa shadow GPU berat agar scroll 60fps mulus)
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.White.copy(alpha = 0.22f),
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.14f)
                                )
                            )
                        )
                        .border(
                            width = 0.85.dp,
                            color = Color.White.copy(alpha = 0.34f),
                            shape = IosSquircleShape
                        )
                )
            }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Efek Suara Cyber", color = Color.White, fontSize = 14.sp)
                    Switch(
                        checked = soundEnabled,
                        onCheckedChange = onSoundChange,
                        colors = SwitchDefaults.colors(checkedThumbColor = Color.Black, checkedTrackColor = accentColor)
                    )
                }
            }

            // GRUP 2: KEAMANAN VAULT & BIOMETRIK
            IosSettingsGroup(title = "KEAMANAN SECRET VAULT", accentColor = accentColor) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = pinDraft,
                        onValueChange = { input ->
                            if (input.length <= 4 && input.all { it.isDigit() }) pinDraft = input
                        },
                        label = { Text("PIN Vault (4 Digit)", fontSize = 11.sp) },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier.weight(1f)
                    )
                    Surface(
                        color = if (pinDraft.length == 4 && pinDraft != vaultPin) accentColor else Color.White.copy(alpha = 0.12f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.clickable(enabled = pinDraft.length == 4 && pinDraft != vaultPin) {
                            onVaultPinChange(pinDraft)
                        }
                    ) {
                        Text(
                            text = "Simpan",
                            color = if (pinDraft.length == 4 && pinDraft != vaultPin) Color.Black else Color.White.copy(alpha = 0.5f),
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp)
                        )
                    }
                }
            }

            // GRUP 3: PINTASAN SISTEM PERANGKAT ALA iPHONE SETTINGS
            IosSettingsGroup(title = "SISTEM PERANGKAT", accentColor = accentColor) {
                IosSettingsRowLink("🏠  Default Launcher (Wajib Aktif)", accentColor) {
                    onOpenSystemAction(Settings.ACTION_HOME_SETTINGS)
                }
                IosSettingsRowLink("📶  Wi-Fi & Jaringan", accentColor) {
                    onOpenSystemAction(Settings.ACTION_WIFI_SETTINGS)
                }
                IosSettingsRowLink("🔵  Bluetooth", accentColor) {
                    onOpenSystemAction(Settings.ACTION_BLUETOOTH_SETTINGS)
                }
                IosSettingsRowLink("☀  Layar & Kecerahan", accentColor) {
                    onOpenSystemAction(Settings.ACTION_DISPLAY_SETTINGS)
                }
                IosSettingsRowLink("🔊  Suara & Getaran", accentColor) {
                    onOpenSystemAction(Settings.ACTION_SOUND_SETTINGS)
                }
                IosSettingsRowLink("⚙  Semua Pengaturan Android", accentColor) {
                    onOpenSystemAction(Settings.ACTION_SETTINGS)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
private fun IosSettingsGroup(
    title: String,
    accentColor: Color,
    content: @Composable () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            text = title,
            color = accentColor.copy(alpha = 0.85f),
            fontFamily = FontFamily.Monospace,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 8.dp)
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(22.dp))
                .background(Color(0xFF121824))
                .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(22.dp))
                .padding(16.dp)
        ) {
            content()
        }
    }
}

@Composable
private fun IosSettingsRowLink(
    label: String,
    accentColor: Color,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .padding(vertical = 11.dp, horizontal = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, color = Color.White, fontSize = 14.sp)
        Text(text = "›", color = accentColor, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}
