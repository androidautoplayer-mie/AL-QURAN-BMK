package com.bmk.fisabilillah

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color
import android.graphics.Typeface

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 48, 32, 48)
            setBackgroundColor(Color.rgb(23, 23, 23))
        }

        val title = TextView(this).apply {
            text = "𝐀𝐋-𝐐𝐔𝐑𝐀𝐍 彡"
            textSize = 28f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.rgb(232, 230, 225))
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "FISABILILLAH"
            textSize = 14f
            letterSpacing = 0.18f
            setTextColor(Color.rgb(143, 37, 43))
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "Rangka aplikasi berjaya dimulakan.\nKandungan Al-Quran akan dimasukkan selepas sumber dan lesen disahkan."
            textSize = 15f
            setTextColor(Color.rgb(232, 230, 225))
            gravity = Gravity.CENTER
            setPadding(0, 32, 0, 0)
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(status)
        setContentView(root)
    }
}
