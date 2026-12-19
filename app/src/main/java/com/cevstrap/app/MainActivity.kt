package com.cevstrap.app

import android.app.Activity
import android.app.ActivityManager
import android.os.Build
import android.os.Bundle
import android.os.StatFs
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import java.util.Locale

class MainActivity : Activity() {

    private val pageBackground = 0xFF101522.toInt()
    private val cardBackground = 0xFF1A2334.toInt()
    private val primaryText = 0xFFF4F7FF.toInt()
    private val secondaryText = 0xFFAAB6CC.toInt()
    private val accent = 0xFF7EA1FF.toInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = pageBackground
        window.navigationBarColor = pageBackground
        window.decorView.systemUiVisibility = 0

        val scroll = ScrollView(this).apply {
            setBackgroundColor(pageBackground)
            isFillViewport = true
        }
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(26), dp(20), dp(28))
        }

        content.addView(text("CEVSTRAP", 30f, primaryText, true))
        content.addView(text("LOW-END ANDROID COMPANION", 11f, accent, true).apply {
            letterSpacing = 0.12f
            setPadding(0, dp(4), 0, dp(18))
        })

        content.addView(card(
            "DEVICE OVERVIEW",
            listOf(
                "Device" to "${Build.MANUFACTURER} ${Build.MODEL}",
                "Android" to "${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})",
                "Processor cores" to Runtime.getRuntime().availableProcessors().toString(),
                "Display refresh rate" to getRefreshRate()
            )
        ))

        content.addView(card(
            "MEMORY",
            listOf(
                "Total RAM" to getRamInfo().first,
                "Available RAM" to getRamInfo().second
            )
        ))

        content.addView(card(
            "STORAGE",
            listOf(
                "Internal storage total" to getStorageInfo().first,
                "Internal storage available" to getStorageInfo().second
            )
        ))

        content.addView(card(
            "PERFORMANCE TOOLS",
            listOf(
                "FPS monitor" to "Planned — not enabled in this build",
                "Graphics profiles" to "Planned — supported settings only",
                "Configuration manager" to "Planned — validation first"
            )
        ))

        val footer = text(
            "CEVSTRAP 0.1.0 • Device diagnostics preview\nNo root access required. No performance boost is claimed by this preview.",
            12f,
            secondaryText,
            false
        )
        footer.setPadding(dp(2), dp(18), dp(2), 0)
        content.addView(footer)

        scroll.addView(content)
        setContentView(scroll)
    }

    private fun card(title: String, rows: List<Pair<String, String>>): View {
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(15), dp(16), dp(15))
            setBackgroundColor(cardBackground)
        }
        container.addView(text(title, 12f, accent, true).apply {
            letterSpacing = 0.08f
            setPadding(0, 0, 0, dp(12))
        })

        rows.forEachIndexed { index, pair ->
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(0, dp(7), 0, dp(7))
            }
            val label = text(pair.first, 13f, secondaryText, false)
            val value = text(pair.second, 13f, primaryText, true).apply {
                gravity = Gravity.END
            }
            row.addView(label, LinearLayout.LayoutParams(0, -2, 1f))
            row.addView(value, LinearLayout.LayoutParams(0, -2, 1f))
            container.addView(row)
            if (index != rows.lastIndex) {
                val divider = View(this).apply {
                    setBackgroundColor(0xFF2B374C.toInt())
                }
                container.addView(divider, LinearLayout.LayoutParams(-1, dp(1)))
            }
        }

        return container.apply {
            val params = LinearLayout.LayoutParams(-1, -2)
            params.bottomMargin = dp(14)
            layoutParams = params
        }
    }

    private fun text(value: String, size: Float, color: Int, bold: Boolean): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) setTypeface(typeface, android.graphics.Typeface.BOLD)
            includeFontPadding = true
        }
    }

    private fun getRefreshRate(): String {
        return try {
            @Suppress("DEPRECATION")
            val display = (getSystemService(WINDOW_SERVICE) as WindowManager).defaultDisplay
            String.format(Locale.US, "%.0f Hz", display.refreshRate)
        } catch (_: Exception) {
            "Unavailable"
        }
    }

    private fun getRamInfo(): Pair<String, String> {
        return try {
            val manager = getSystemService(ACTIVITY_SERVICE) as ActivityManager
            val info = ActivityManager.MemoryInfo()
            manager.getMemoryInfo(info)
            formatBytes(info.totalMem) to formatBytes(info.availMem)
        } catch (_: Exception) {
            "Unavailable" to "Unavailable"
        }
    }

    private fun getStorageInfo(): Pair<String, String> {
        return try {
            val stats = StatFs(filesDir.absolutePath)
            val total = stats.totalBytes
            val available = stats.availableBytes
            formatBytes(total) to formatBytes(available)
        } catch (_: Exception) {
            "Unavailable" to "Unavailable"
        }
    }

    private fun formatBytes(bytes: Long): String {
        if (bytes <= 0L) return "Unavailable"
        val gib = bytes / (1024.0 * 1024.0 * 1024.0)
        return if (gib >= 1.0) {
            String.format(Locale.US, "%.2f GB", gib)
        } else {
            String.format(Locale.US, "%.0f MB", bytes / (1024.0 * 1024.0))
        }
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()
}
