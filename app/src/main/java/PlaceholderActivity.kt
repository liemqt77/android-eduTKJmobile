package com.example.edutkjmobile

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class PlaceholderActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val label = intent.getStringExtra("title") ?: "Menu"
        val tv = TextView(this)
        tv.text = "Halaman $label sedang dikembangkan."
        tv.textSize = 20f
        tv.setPadding(32, 64, 32, 32)
        setContentView(tv)
    }
}