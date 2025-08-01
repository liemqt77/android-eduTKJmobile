package com.example.edutkjmobile

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class TentangPembuatActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tentang_pembuat)
        supportActionBar?.title = "Tentang Pembuat"
    }
}
