package com.example.edutkjmobile

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnKelasXI).setOnClickListener {
            openModulList("XI")
        }
    }

    private fun openModulList(kelas: String) {
        val intent = Intent(this, ModulListActivity::class.java)
        intent.putExtra("kelas", kelas)
        startActivity(intent)
    }
}