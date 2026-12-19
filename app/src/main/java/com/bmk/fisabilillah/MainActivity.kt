package com.bmk.fisabilillah

import android.app.Activity
import android.os.Bundle
import android.graphics.Typeface
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.*
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.Executors

class MainActivity : Activity() {
    private val black = Color.rgb(23, 23, 23)
    private val panel = Color.rgb(35, 35, 35)
    private val red = Color.rgb(143, 37, 43)
    private val white = Color.rgb(232, 230, 225)
    private val green = Color.rgb(49, 91, 70)
    private val worker = Executors.newSingleThreadExecutor()
    private val prefs by lazy { getSharedPreferences("fisabilillah", MODE_PRIVATE) }
    private var surahs = JSONArray()
    private var currentTab = "UTAMA"
    private var currentSurah = 1
    private var readingOpen = false
    private var surahsLoading = false
    private val surahLoadCallbacks = mutableListOf<() -> Unit>()
    private lateinit var readingScroll: ScrollView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = black
        window.navigationBarColor = black
        showHome()
        loadSurahs()
    }

    @Suppress("DEPRECATION")
    override fun onBackPressed() {
        when {
            readingOpen -> showSurahs()
            currentTab != "UTAMA" -> showHome()
            else -> super.onBackPressed()
        }
    }

    override fun onDestroy() {
        worker.shutdown()
        super.onDestroy()
    }

    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    private fun request(path: String): JSONObject {
        val connection = URL("https://api.alquran.cloud/v1/" + path).openConnection() as HttpURLConnection
        connection.requestMethod = "GET"
        connection.connectTimeout = 15000
        connection.readTimeout = 20000
        connection.setRequestProperty("Accept", "application/json")
        try {
            val code = connection.responseCode
            val stream = if (code in 200..299) connection.inputStream else connection.errorStream
            val text = stream.bufferedReader(Charsets.UTF_8).use { it.readText() }
            if (code !in 200..299) throw Exception("Pelayan memberi kod " + code)
            val result = JSONObject(text)
            if (result.optString("code") != "200") throw Exception(result.optString("status", "Data tidak tersedia"))
            return result
        } finally {
            connection.disconnect()
        }
    }

    private fun runRequest(path: String, onSuccess: (JSONObject) -> Unit) {
        showLoading()
        worker.execute {
            try {
                val result = request(path)
                runOnUiThread { onSuccess(result) }
            } catch (e: Exception) {
                runOnUiThread { showError(e.message ?: "Sambungan gagal") }
            }
        }
    }

    private fun label(value: String, size: Float, color: Int = white, bold: Boolean = false): TextView =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) typeface = Typeface.DEFAULT_BOLD
            setTextIsSelectable(true)
        }

    private fun gap(parent: LinearLayout, height: Int = 10) {
        parent.addView(View(this), LinearLayout.LayoutParams(1, dp(height)))
    }

    private lateinit var body: LinearLayout

    private fun root(title: String, builder: (LinearLayout) -> Unit) {
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(black)
            setPadding(dp(18), dp(30), dp(18), dp(18))
        }
        page.addView(label("𝐀𝐋-𝐐𝐔𝐑𝐀𝐍 彡", 21f, white, true))
        page.addView(label("FISABILILLAH", 11f, red, true))
        gap(page, 18)
        page.addView(label(title, 23f, white, true))
        gap(page, 12)
        val scroll = ScrollView(this)
        readingScroll = scroll
        body = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        scroll.addView(body)
        page.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        builder(body)
        val bar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(0, dp(8), 0, dp(12))
        }
        listOf("UTAMA", "SURAH", "JUZ", "BOOKMARK").forEach { tab ->
            val b = Button(this).apply {
                text = tab
                textSize = 9f
                isAllCaps = false
                setTextColor(white)
                setBackgroundColor(if (currentTab == tab) green else black)
                setOnClickListener { navigate(tab) }
            }
            bar.addView(b, LinearLayout.LayoutParams(0, dp(46), 1f))
        }
        page.addView(bar)
        setContentView(page)
    }

    private fun actionCard(title: String, subtitle: String, action: () -> Unit) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(15), dp(14), dp(15), dp(14))
            setBackgroundColor(panel)
            isClickable = true
            isFocusable = true
            setOnClickListener { action() }
        }
        card.addView(label(title, 16f, white, true))
        gap(card, 4)
        card.addView(label(subtitle, 12f, Color.LTGRAY))
        body.addView(card)
        gap(body, 9)
    }

    private fun navigate(tab: String) {
        currentTab = tab
        when (tab) {
            "UTAMA" -> showHome()
            "SURAH" -> showSurahs()
            "JUZ" -> showJuz()
            "BOOKMARK" -> showBookmarks()
        }
    }

    private fun showHome() {
        readingOpen = false
        currentTab = "UTAMA"
        root("Assalamualaikum") { parent ->
            parent.addView(label("Al-Quran untuk bacaan harian.", 15f))
            gap(parent, 14)
            actionCard("Sambung bacaan", "Teruskan dari kedudukan terakhir") {
                openSurah(prefs.getInt("last_surah", 1), prefs.getInt("last_ayah", 1))
            }
            actionCard("Senarai 114 Surah", "Pilih surah dan baca ayat") { showSurahs() }
            actionCard("Senarai 30 Juzuk", "Buka bacaan mengikut juzuk") { showJuz() }
            actionCard("Penanda buku", "Ayat yang telah disimpan") { showBookmarks() }
            gap(parent, 8)
            parent.addView(label("Teks Arab dan terjemahan dimuatkan daripada AlQuran Cloud apabila internet tersedia.", 11f, Color.LTGRAY))
        }
    }

    private fun loadSurahs(onLoaded: (() -> Unit)? = null) {
        if (surahs.length() > 0) {
            onLoaded?.invoke()
            return
        }
        if (onLoaded != null) surahLoadCallbacks.add(onLoaded)
        if (surahsLoading) return
        surahsLoading = true
        worker.execute {
            try {
                val data = request("surah").getJSONArray("data")
                runOnUiThread {
                    surahs = data
                    surahsLoading = false
                    val callbacks = surahLoadCallbacks.toList()
                    surahLoadCallbacks.clear()
                    callbacks.forEach { it() }
                }
            } catch (_: Exception) {
                runOnUiThread {
                    surahsLoading = false
                    surahLoadCallbacks.clear()
                }
            }
        }
    }

    private fun showSurahs() {
        readingOpen = false
        currentTab = "SURAH"
        root("Senarai Surah") { parent ->
            val search = EditText(this).apply {
                hint = "Cari nama atau nombor surah"
                setHintTextColor(Color.LTGRAY)
                setTextColor(white)
                setSingleLine(true)
                setPadding(dp(12), dp(10), dp(12), dp(10))
                setBackgroundColor(panel)
            }
            parent.addView(search)
            gap(parent, 10)
            val list = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
            parent.addView(list)
            fun render(query: String) {
                list.removeAllViews()
                if (surahs.length() == 0) {
                    list.addView(label("Memuatkan senarai surah…", 14f, Color.LTGRAY))
                    return
                }
                for (i in 0 until surahs.length()) {
                    val s = surahs.getJSONObject(i)
                    val number = s.getInt("number")
                    val english = s.optString("englishName")
                    val hay = (number.toString() + " " + s.optString("name") + " " + english + " " + s.optString("englishNameTranslation")).lowercase()
                    if (query.isNotBlank() && !hay.contains(query.lowercase())) continue
                    val card = LinearLayout(this).apply {
                        orientation = LinearLayout.VERTICAL
                        setPadding(dp(13), dp(12), dp(13), dp(12))
                        setBackgroundColor(panel)
                        isClickable = true
                        setOnClickListener { openSurah(number) }
                    }
                    card.addView(label(number.toString() + ". " + english, 15f, white, true))
                    card.addView(label(s.optString("name") + "  •  " + s.optInt("numberOfAyahs") + " ayat  •  " + s.optString("revelationType"), 12f, Color.LTGRAY))
                    list.addView(card)
                    gap(list, 6)
                }
            }
            search.addTextChangedListener(object : android.text.TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) { render(s?.toString() ?: "") }
                override fun afterTextChanged(s: android.text.Editable?) {}
            })
            render("")
            if (surahs.length() == 0) loadSurahs {
                if (list.isAttachedToWindow) render(search.text?.toString() ?: "")
            }
        }
    }

    private fun showJuz() {
        readingOpen = false
        currentTab = "JUZ"
        root("Senarai 30 Juzuk") { parent ->
            for (j in 1..30) actionCard("Juzuk " + j, "Buka bacaan juzuk " + j) { openJuz(j) }
        }
    }

    private fun mergeEditions(result: JSONObject, juzMode: Boolean, title: String, targetAyah: Int = 1) {
        val editions = result.getJSONArray("data")
        val arabic = editions.getJSONObject(0).getJSONArray("ayahs")
        val translation = editions.getJSONObject(1).getJSONArray("ayahs")
        val merged = JSONArray()
        for (i in 0 until arabic.length()) {
            val a = arabic.getJSONObject(i)
            val t = if (i < translation.length()) translation.getJSONObject(i) else JSONObject()
            val surahNo = a.optJSONObject("surah")?.optInt("number") ?: currentSurah
            merged.put(JSONObject()
                .put("numberInSurah", a.optInt("numberInSurah"))
                .put("surahNumber", surahNo)
                .put("text", a.optString("text"))
                .put("translation", t.optString("text")))
        }
        showReading(title, merged, targetAyah)
    }

    private fun openSurah(number: Int, targetAyah: Int = 1) {
        currentSurah = number
        prefs.edit().putInt("last_surah", number).apply()
        runRequest("surah/" + number + "/editions/quran-uthmani,ms.basmeih") { result ->
            val meta = (0 until surahs.length()).map { surahs.getJSONObject(it) }.firstOrNull { it.optInt("number") == number }
            val english = meta?.optString("englishName", "") ?: ""
            val arabicName = meta?.optString("name", "") ?: ""
            val ayahCount = meta?.optInt("numberOfAyahs", 0) ?: 0
            val title = if (english.isNotBlank()) "$number. $english  $arabicName  •  $ayahCount ayat" else "Surah $number"
            mergeEditions(result, false, title, targetAyah)
        }
    }

    private fun openJuz(number: Int) {
        runRequest("juz/" + number + "/editions/quran-uthmani,ms.basmeih") { result ->
            mergeEditions(result, true, "Juzuk " + number)
        }
    }

    private fun showReading(title: String, ayahs: JSONArray, targetAyah: Int = 1) {
        readingOpen = true
        currentTab = "SURAH"
        root(title) { parent ->
            parent.addView(label("Arab: teks Uthmani", 11f, green, true))
            parent.addView(label("Terjemahan Melayu: Abdullah Muhammad Basmeih", 11f, Color.LTGRAY))
            gap(parent, 12)
            var targetView: View? = null
            for (i in 0 until ayahs.length()) {
                val a = ayahs.getJSONObject(i)
                val num = a.optInt("numberInSurah")
                val surahNo = a.optInt("surahNumber", currentSurah)
                val block = LinearLayout(this).apply {
                    orientation = LinearLayout.VERTICAL
                    setPadding(dp(14), dp(13), dp(14), dp(13))
                    setBackgroundColor(panel)
                }
                block.addView(label("AYAT " + num, 11f, green, true))
                if (num == targetAyah) targetView = block
                gap(block, 7)
                val arabic = label(a.optString("text"), 25f, white)
                arabic.gravity = Gravity.END
                arabic.textDirection = View.TEXT_DIRECTION_RTL
                block.addView(arabic)
                gap(block, 8)
                block.addView(label(a.optString("translation"), 15f, white))
                gap(block, 8)
                block.addView(Button(this).apply {
                    text = "Simpan penanda buku"
                    isAllCaps = false
                    setOnClickListener { saveBookmark(surahNo, num) }
                })
                block.addView(Button(this).apply {
                    text = "Simpan kedudukan bacaan"
                    isAllCaps = false
                    setOnClickListener {
                        prefs.edit()
                            .putInt("last_surah", surahNo)
                            .putInt("last_ayah", num)
                            .apply()
                        Toast.makeText(this@MainActivity, "Kedudukan bacaan disimpan", Toast.LENGTH_SHORT).show()
                    }
                })
                parent.addView(block)
                gap(parent, 9)
            }
            parent.addView(label("Sumber teks Arab dan terjemahan: AlQuran Cloud. Terjemahan oleh Abdullah Muhammad Basmeih.", 10f, Color.LTGRAY))
            targetView?.let { target ->
                readingScroll.post {
                    readingScroll.smoothScrollTo(0, target.top)
                }
            }
        }
    }

    private fun saveBookmark(surah: Int, ayah: Int) {
        prefs.edit().putBoolean("bookmark_" + surah + "_" + ayah, true).apply()
        Toast.makeText(this, "Penanda buku disimpan", Toast.LENGTH_SHORT).show()
    }

    private fun showBookmarks() {
        currentTab = "BOOKMARK"
        root("Penanda Buku") { parent ->
            var count = 0
            val all = prefs.all.keys.filter { it.startsWith("bookmark_") }.sorted()
            for (key in all) {
                val parts = key.removePrefix("bookmark_").split("_")
                if (parts.size != 2) continue
                val s = parts[0].toIntOrNull() ?: continue
                val a = parts[1].toIntOrNull() ?: continue
                count++
                actionCard("Surah " + s + " • Ayat " + a, "Buka semula bacaan pada ayat ini") { openSurah(s, a) }
            }
            if (count == 0) parent.addView(label("Belum ada penanda buku. Simpan ayat daripada paparan bacaan.", 14f, Color.LTGRAY))
        }
    }

    private fun showLoading() {
        root("Memuatkan bacaan…") {
            it.addView(label("Sedang mengambil data Al-Quran. Pastikan sambungan internet aktif.", 14f, Color.LTGRAY))
        }
    }

    private fun showError(message: String) {
        root("Tidak dapat memuatkan data") { parent ->
            parent.addView(label(message, 14f, red))
            gap(parent, 12)
            parent.addView(label("Semak sambungan internet dan cuba lagi.", 13f, Color.LTGRAY))
            parent.addView(Button(this).apply {
                text = "Kembali ke senarai surah"
                setOnClickListener { showSurahs() }
            })
        }
    }
}
