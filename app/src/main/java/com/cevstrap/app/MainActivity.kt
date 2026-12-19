package com.cevstrap.app

import android.app.Activity
import android.app.ActivityManager
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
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
    private val bg = 0xFF0B1020.toInt()
    private val surface = 0xFF151E30.toInt()
    private val surfaceAlt = 0xFF1B2940.toInt()
    private val textMain = 0xFFF3F6FC.toInt()
    private val textMuted = 0xFF9BAAC1.toInt()
    private val accent = 0xFF8AA8FF.toInt()
    private val green = 0xFF79D6B0.toInt()
    private lateinit var body: LinearLayout
    private lateinit var nav: LinearLayout
    private var selectedPage = "Home"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        @Suppress("DEPRECATION")
        window.decorView.systemUiVisibility = 0
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
        }
        val scroll = ScrollView(this).apply { isFillViewport = true }
        body = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(20), dp(20), dp(24))
        }
        scroll.addView(body)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        nav = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(dp(8), dp(10), dp(8), dp(10))
            setBackgroundColor(0xFF111A2A.toInt())
        }
        root.addView(nav, LinearLayout.LayoutParams(-1, dp(68)))
        setContentView(root)
        showPage(selectedPage)
    }

    private fun showPage(page: String) {
        selectedPage = page
        body.removeAllViews()
        when (page) {
            "Home" -> homePage()
            "Device" -> devicePage()
            "Graphics" -> graphicsPage()
            else -> settingsPage()
        }
        buildNavigation()
    }

    private fun addHeader(kicker: String, title: String, subtitle: String) {
        val brand = row()
        val mark = label("C", 22f, 0xFF0B1020.toInt(), true).apply {
            gravity = Gravity.CENTER
            background = rounded(accent, 14)
        }
        brand.addView(mark, LinearLayout.LayoutParams(dp(42), dp(42)))
        val names = column()
        names.addView(label("CEVSTRAP", 16f, textMain, true))
        names.addView(label("ANDROID COMPANION", 9f, textMuted, true).apply { letterSpacing = .13f })
        names.setPadding(dp(11), 0, 0, 0)
        brand.addView(names)
        body.addView(brand)
        body.addView(label(kicker.uppercase(Locale.US), 10f, accent, true).apply {
            letterSpacing = .14f
            setPadding(0, dp(25), 0, dp(5))
        })
        body.addView(label(title, 27f, textMain, true))
        body.addView(label(subtitle, 13f, textMuted, false).apply {
            setPadding(0, dp(5), 0, dp(18))
        })
    }

    private fun homePage() {
        addHeader("DEVICE CONTROL CENTER", "Your device, clearly.", "A lightweight toolkit built with low-end Android phones in mind.")
        val hero = column().apply {
            setPadding(dp(18), dp(18), dp(18), dp(18))
            background = rounded(surfaceAlt, 22)
        }
        hero.addView(row().apply {
            addView(label("DEVICE STATUS", 11f, textMuted, true), LinearLayout.LayoutParams(0, -2, 1f))
            addView(pill("LIVE READINGS", green))
        })
        hero.addView(label("${Build.MANUFACTURER} ${Build.MODEL}", 19f, textMain, true).apply {
            setPadding(0, dp(15), 0, dp(4))
        })
        hero.addView(label("Android ${Build.VERSION.RELEASE}  •  API ${Build.VERSION.SDK_INT}", 12f, textMuted, false))
        hero.addView(label("Hardware information is read directly from Android. No root access required.", 12f, textMuted, false).apply {
            setPadding(0, dp(13), 0, 0)
        })
        body.addView(hero)
        sectionTitle("AT A GLANCE", "Current device readings")
        val ram = getRamInfo()
        val storage = getStorageInfo()
        val grid = row()
        grid.addView(metricCard("TOTAL RAM", ram.first, "System memory"), LinearLayout.LayoutParams(0, -2, 1f))
        grid.addView(spaceWidth(10))
        grid.addView(metricCard("DISPLAY", getRefreshRate(), "Reported refresh rate"), LinearLayout.LayoutParams(0, -2, 1f))
        body.addView(grid)
        body.addView(metricCard("AVAILABLE STORAGE", storage.second, "App storage volume • ${storage.first} total"))
        sectionTitle("PROJECT STATUS", "Built carefully, not blindly")
        infoCard("Diagnostics", "Available", "Device, Android version, CPU cores, RAM, display mode and storage.", green)
        infoCard("FPS monitor", "Not available yet", "A genuine in-game FPS measurement is not included in this version.", accent)
        infoCard("Graphics profiles", "In development", "Only supported and verifiable settings will be offered.", accent)
    }

    private fun devicePage() {
        addHeader("HARDWARE DETAILS", "Device overview", "Live system values reported by Android.")
        val ram = getRamInfo()
        val storage = getStorageInfo()
        dataCard("DEVICE", listOf(
            "Manufacturer" to Build.MANUFACTURER,
            "Model" to Build.MODEL,
            "Android version" to Build.VERSION.RELEASE,
            "SDK level" to Build.VERSION.SDK_INT.toString()
        ))
        dataCard("PROCESSOR & DISPLAY", listOf(
            "Available CPU cores" to Runtime.getRuntime().availableProcessors().toString(),
            "Display refresh rate" to getRefreshRate()
        ))
        dataCard("MEMORY", listOf("Total RAM" to ram.first, "Available RAM" to ram.second))
        dataCard("INTERNAL STORAGE", listOf("Total app volume" to storage.first, "Available app volume" to storage.second))
        body.addView(label("Readings can change while Android and other apps are running. Storage figures refer to the app's internal storage volume.", 11f, textMuted, false).apply {
            setPadding(dp(3), dp(8), dp(3), 0)
        })
    }

    private fun graphicsPage() {
        addHeader("SUPPORTED FEATURES ONLY", "Graphics tools", "No fake toggles or unsupported game modifications.")
        infoCard("FPS monitor", "Coming later", "A real measurement needs a reliable supported source. This build does not claim to measure in-game FPS.", accent)
        infoCard("Graphics profiles", "Coming later", "Profiles will be added only when settings are documented, supported and safe to apply.", accent)
        infoCard("Configuration manager", "Coming later", "Import and export will include validation before any configuration is accepted.", accent)
        val note = column().apply {
            setPadding(dp(16), dp(16), dp(16), dp(16))
            background = rounded(surface, 18)
        }
        note.addView(label("OUR RULE", 11f, green, true))
        note.addView(label("CEVSTRAP will not inject into Roblox, bypass anti-cheat, patch game memory, or promise impossible FPS gains.", 13f, textMain, false).apply {
            setPadding(0, dp(8), 0, 0)
        })
        body.addView(note)
    }

    private fun settingsPage() {
        addHeader("PREFERENCES & ABOUT", "Settings", "Simple, transparent and lightweight.")
        dataCard("APPLICATION", listOf(
            "App name" to "CEVSTRAP",
            "Version" to "0.2.0",
            "Minimum Android" to "8.0 (API 26)",
            "Root access" to "Not required"
        ))
        infoCard("Privacy", "On-device readings", "This preview reads basic device information locally. It does not need an account.", green)
        infoCard("Open source project", "GitHub", "Project source and build workflow are maintained in the CEVSTRAP repository.", accent)
        body.addView(label("CEVSTRAP • Made for the low-end Android community", 11f, textMuted, false).apply {
            gravity = Gravity.CENTER
            setPadding(0, dp(20), 0, dp(10))
        })
    }

    private fun buildNavigation() {
        nav.removeAllViews()
        listOf("Home", "Device", "Graphics", "Settings").forEach { item ->
            val active = item == selectedPage
            val symbol = when (item) {
                "Home" -> "⌂"
                "Device" -> "▣"
                "Graphics" -> "◈"
                else -> "⚙"
            }
            val tab = TextView(this).apply {
                text = "$symbol\n$item"
                gravity = Gravity.CENTER
                textSize = 10f
                setLineSpacing(dp(2).toFloat(), 1f)
                setTextColor(if (active) accent else textMuted)
                typeface = Typeface.DEFAULT_BOLD
                isClickable = true
                isFocusable = true
                setPadding(dp(2), dp(2), dp(2), dp(2))
                setOnClickListener { showPage(item) }
            }
            nav.addView(tab, LinearLayout.LayoutParams(0, -1, 1f))
        }
    }

    private fun sectionTitle(kicker: String, title: String) {
        body.addView(label(kicker, 10f, accent, true).apply {
            letterSpacing = .12f
            setPadding(0, dp(23), 0, dp(4))
        })
        body.addView(label(title, 17f, textMain, true).apply { setPadding(0, 0, 0, dp(12)) })
    }

    private fun metricCard(title: String, value: String, detail: String): View {
        val box = column().apply {
            setPadding(dp(14), dp(14), dp(14), dp(14))
            background = rounded(surface, 18)
        }
        box.addView(label(title, 9f, textMuted, true))
        box.addView(label(value, 21f, textMain, true).apply { setPadding(0, dp(8), 0, dp(3)) })
        box.addView(label(detail, 10f, textMuted, false))
        return box.apply {
            layoutParams = LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(10) }
        }
    }

    private fun infoCard(title: String, status: String, description: String, statusColor: Int) {
        val box = column().apply {
            setPadding(dp(15), dp(14), dp(15), dp(14))
            background = rounded(surface, 17)
        }
        box.addView(row().apply {
            addView(label(title, 14f, textMain, true), LinearLayout.LayoutParams(0, -2, 1f))
            addView(pill(status, statusColor))
        })
        box.addView(label(description, 11f, textMuted, false).apply { setPadding(0, dp(9), 0, 0) })
        body.addView(box, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(10) })
    }

    private fun dataCard(title: String, entries: List<Pair<String, String>>) {
        val box = column().apply {
            setPadding(dp(16), dp(15), dp(16), dp(8))
            background = rounded(surface, 18)
        }
        box.addView(label(title, 10f, accent, true).apply {
            letterSpacing = .12f
            setPadding(0, 0, 0, dp(7))
        })
        entries.forEachIndexed { index, entry ->
            box.addView(row().apply {
                setPadding(0, dp(10), 0, dp(10))
                addView(label(entry.first, 12f, textMuted, false), LinearLayout.LayoutParams(0, -2, 1f))
                addView(label(entry.second, 12f, textMain, true).apply {
                    gravity = Gravity.END
                    maxWidth = dp(190)
                })
            })
            if (index != entries.lastIndex) box.addView(View(this).apply {
                setBackgroundColor(0xFF29364B.toInt())
            }, LinearLayout.LayoutParams(-1, dp(1)))
        }
        body.addView(box, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = dp(12) })
    }

    private fun pill(value: String, color: Int): TextView = label(value, 9f, color, true).apply {
        setPadding(dp(9), dp(6), dp(9), dp(6))
        background = rounded(0x228AA8FF, 30)
    }

    private fun label(value: String, size: Float, color: Int, bold: Boolean): TextView =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) typeface = Typeface.DEFAULT_BOLD
            includeFontPadding = true
        }

    private fun column() = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
    private fun row() = LinearLayout(this).apply {
        orientation = LinearLayout.HORIZONTAL
        gravity = Gravity.CENTER_VERTICAL
    }
    private fun spaceWidth(width: Int) = View(this).apply {
        layoutParams = LinearLayout.LayoutParams(dp(width), 1)
    }
    private fun rounded(color: Int, radius: Int) = GradientDrawable().apply {
        setColor(color)
        cornerRadius = dp(radius).toFloat()
    }

    private fun getRefreshRate(): String = try {
        @Suppress("DEPRECATION")
        val display = (getSystemService(WINDOW_SERVICE) as WindowManager).defaultDisplay
        String.format(Locale.US, "%.0f Hz", display.refreshRate)
    } catch (_: Exception) { "Unavailable" }

    private fun getRamInfo(): Pair<String, String> = try {
        val manager = getSystemService(ACTIVITY_SERVICE) as ActivityManager
        val info = ActivityManager.MemoryInfo()
        manager.getMemoryInfo(info)
        formatBytes(info.totalMem) to formatBytes(info.availMem)
    } catch (_: Exception) { "Unavailable" to "Unavailable" }

    private fun getStorageInfo(): Pair<String, String> = try {
        val stats = StatFs(filesDir.absolutePath)
        formatBytes(stats.totalBytes) to formatBytes(stats.availableBytes)
    } catch (_: Exception) { "Unavailable" to "Unavailable" }

    private fun formatBytes(bytes: Long): String {
        if (bytes <= 0L) return "Unavailable"
        val gib = bytes / (1024.0 * 1024.0 * 1024.0)
        return if (gib >= 1.0) String.format(Locale.US, "%.2f GB", gib)
        else String.format(Locale.US, "%.0f MB", bytes / (1024.0 * 1024.0))
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
