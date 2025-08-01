package com.example.edutkjmobile

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class GrupWhatsappActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_grup_whatsapp)

        // Tombol Grup 1
        findViewById<Button>(R.id.btnGrup1).setOnClickListener {
            bukaGrup("https://chat.whatsapp.com/FfbX87tgwnREiT63FGBRse")
        }

        // Tombol Grup 2
        findViewById<Button>(R.id.btnGrup2).setOnClickListener {
            bukaGrup("https://chat.whatsapp.com/BcNH0g7mMy8IhokR5ihVm4")
        }

        // Tombol Grup 3
        findViewById<Button>(R.id.btnGrup3).setOnClickListener {
            bukaGrup("https://chat.whatsapp.com/Gr1yAtOJ4N80le0m4GWElL")
        }

        // Tombol Grup 4
        findViewById<Button>(R.id.btnGrup4).setOnClickListener {
            bukaGrup("https://chat.whatsapp.com/BcNH0g7mMy8IhokR5ihVm4")
        }

        // Tombol Grup 5
        findViewById<Button>(R.id.btnGrup5).setOnClickListener {
            bukaGrup("https://chat.whatsapp.com/BsZGRIhiStP2xGsJNDPAYN")
        }

        // Tombol Grup 6
        findViewById<Button>(R.id.btnGrup6).setOnClickListener {
            bukaGrup("https://chat.whatsapp.com/FfbX87tgwnREiT63FGBRse ")
        }

        // Tombol Grup 7
        findViewById<Button>(R.id.btnGrup7).setOnClickListener {
            bukaGrup("https://chat.whatsapp.com/Gr1yAtOJ4N80le0m4GWElL ")
        }
    }

    // Fungsi untuk membuka grup WhatsApp
    private fun bukaGrup(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        startActivity(intent)
    }
}
