package com.bmk.fisabilillah

import android.app.Activity
import android.os.Bundle
import android.graphics.Typeface
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private val matteBlack = Color.rgb(23, 23, 23)
    private val panel = Color.rgb(35, 35, 35)
    private val matteRed = Color.rgb(143, 37, 43)
    private val matteWhite = Color.rgb(232, 230, 225)
    private val matteGreen = Color.rgb(49, 91, 70)
    private lateinit var content: LinearLayout
    private lateinit var nav: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = matteBlack
        window.navigationBarColor = matteBlack
        showHome()
    }

    private fun pageRoot(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(matteBlack)
            setPadding(dp(20), dp(18), dp(20), dp(12))
        }
    }

    private fun text(value: String, size: Float, color: Int = matteWhite, bold: Boolean = false): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) typeface = Typeface.DEFAULT_BOLD
        }
    }

    private fun addSpace(parent: LinearLayout, height: Int = 12) {
        parent.addView(View(this), LinearLayout.LayoutParams(1, dp(height)))
    }

    private fun card(title: String, subtitle: String, action: () -> Unit): View {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(14), dp(16), dp(14))
            setBackgroundColor(panel)
            isClickable = true
            isFocusable = true
            setOnClickListener { action() }
            addView(text(title, 17f, matteWhite, true))
            addSpace(this, 5)
            addView(text(subtitle, 13f, Color.LTGRAY))
        }
    }

    private fun setScreen(title: String, builder: (LinearLayout) -> Unit) {
        val root = pageRoot()
        root.addView(text("𝐀𝐋-𝐐𝐔𝐑𝐀𝐍 彡", 22f, matteWhite, true))
        root.addView(text("FISABILILLAH", 11f, matteRed, true))
        addSpace(root, 22)
        root.addView(text(title, 24f, matteWhite, true))
        addSpace(root, 14)

        val scroll = ScrollView(this)
        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }
        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f
        ))
        builder(content)
        addBottomNavigation(root)
        setContentView(root)
    }

    private fun addBottomNavigation(root: LinearLayout) {
        nav = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(0, dp(10), 0, dp(4))
        }
        val items = listOf("UTAMA", "SURAH", "JUZ", "BOOKMARK", "TETAPAN")
        items.forEach { item ->
            val button = Button(this).apply {
                text = item
                textSize = 9f
                isAllCaps = false
                setTextColor(matteWhite)
                setBackgroundColor(if (item == currentTab) matteGreen else matteBlack)
                setOnClickListener { navigate(item) }
            }
            nav.addView(button, LinearLayout.LayoutParams(0, dp(48), 1f))
        }
        root.addView(nav)
    }

    private var currentTab: String = "UTAMA"

    private fun navigate(tab: String) {
        currentTab = tab
        when (tab) {
            "UTAMA" -> showHome()
            "SURAH" -> showSurah()
            "JUZ" -> showJuz()
            "BOOKMARK" -> showBookmarks()
            "TETAPAN" -> showSettings()
        }
    }

    private fun showHome() {
        currentTab = "UTAMA"
        setScreen("Assalamualaikum", ::buildHome)
    }

    private fun buildHome(parent: LinearLayout) {
        parent.addView(text("Selamat datang ke FISABILILLAH", 16f, matteWhite))
        addSpace(parent, 18)
        parent.addView(card("Sambung Bacaan", "Kedudukan bacaan terakhir akan dipaparkan di sini.") {
            showReading()
        })
        addSpace(parent)
        parent.addView(card("Baca Al-Quran", "Buka paparan bacaan dan navigasi ayat.") {
            showReading()
        })
        addSpace(parent)
        parent.addView(card("Audio Murattal", "Pilihan qari dan kawalan audio akan dibina di sini.") {
            showAudio()
        })
        addSpace(parent)
        parent.addView(card("Waktu Solat", "Paparan waktu solat akan dibina di sini.") {
            showUtility("Waktu Solat", "Modul waktu solat belum disambungkan.")
        })
        addSpace(parent)
        parent.addView(card("Arah Kiblat", "Kompas kiblat akan dibina di sini.") {
            showUtility("Arah Kiblat", "Modul kiblat belum disambungkan.")
        })
        addSpace(parent, 18)
        parent.addView(text("Aplikasi mobile sahaja • Tiada sambungan Android Auto", 11f, Color.LTGRAY))
    }

    private fun showSurah() {
        currentTab = "SURAH"
        setScreen("Senarai Surah") { parent ->
            parent.addView(text("SURAH  •  JUZ  •  BOOKMARK", 13f, matteGreen, true))
            addSpace(parent, 12)
            parent.addView(text("Struktur senarai 114 surah akan dimasukkan selepas pangkalan data Al-Quran dan sumber terjemahan disahkan.", 15f))
            addSpace(parent, 12)
            parent.addView(text("Paparan sasaran: nombor surah, nama Arab, nama rumi, jumlah ayat dan kategori Makkiyah/Madaniyah.", 13f, Color.LTGRAY))
        }
    }

    private fun showJuz() {
        currentTab = "JUZ"
        setScreen("Senarai Juz") { parent ->
            parent.addView(text("30 juzuk akan dipaparkan di sini selepas data Al-Quran disahkan.", 15f))
        }
    }

    private fun showBookmarks() {
        currentTab = "BOOKMARK"
        setScreen("Penanda Buku") { parent ->
            parent.addView(text("Belum ada ayat disimpan.", 15f))
            addSpace(parent, 8)
            parent.addView(text("Ayat pilihan dan kedudukan bacaan terakhir akan disenaraikan di sini.", 13f, Color.LTGRAY))
        }
    }

    private fun showSettings() {
        currentTab = "TETAPAN"
        setScreen("Tetapan") { parent ->
            listOf(
                "Saiz dan jenis tulisan Arab",
                "Tema paparan",
                "Paparan transliterasi",
                "Terjemahan Bahasa Melayu",
                "Panduan warna tajwid",
                "Kekalkan skrin menyala"
            ).forEach { option ->
                parent.addView(card(option, "Tetapan ini akan diaktifkan dalam fasa seterusnya.") {
                    showUtility(option, "Tetapan belum diaktifkan.")
                })
                addSpace(parent, 8)
            }
        }
    }

    private fun showReading() {
        currentTab = "SURAH"
        setScreen("Paparan Bacaan") { parent ->
            parent.addView(text("بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ", 26f, matteWhite))
            addSpace(parent, 18)
            parent.addView(text("Ruang ayat Al-Quran, transliterasi dan terjemahan Bahasa Melayu.", 15f))
            addSpace(parent, 12)
            parent.addView(text("Kandungan sebenar akan dimuatkan daripada sumber yang disahkan. Teks contoh tidak digunakan sebagai ayat Al-Quran.", 13f, Color.LTGRAY))
        }
    }

    private fun showAudio() {
        setScreen("Audio Murattal") { parent ->
            parent.addView(text("Senarai qari, pilihan surah, muat turun luar talian dan kawalan main/jeda akan dibina selepas hak penggunaan audio disahkan.", 15f))
        }
    }

    private fun showUtility(title: String, message: String) {
        setScreen(title) { parent -> parent.addView(text(message, 15f)) }
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
