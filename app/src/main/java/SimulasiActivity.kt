package com.example.edutkjmobile

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SimulasiActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_simulasi)

        val btnPing: Button = findViewById(R.id.btnPing)
        val tvResult: TextView = findViewById(R.id.tvResult)

        // URL Video YouTube
        val youtubeLinks = listOf(
            "https://www.youtube.com/playlist?list=PLxpkbwmC86UZFb8TZO2I5AV2ZlCE9wizW",
            "https://www.youtube.com/watch?si=LmTEdVlMh2cNAhnN&v=4Q29Xjy0uUM&feature=youtu.be",
            "https://www.youtube.com/watch?si=DdIkviHz2gAeO9U0&v=SNvn9yASw8g&feature=youtu.be",
            "https://www.youtube.com/watch?si=vM98RdQopME-ddJ-&v=8t34nwuUBs4&feature=youtu.be"
        )

        // Tombol Video
        val btnVideo1: Button = findViewById(R.id.btnVideo1)
        val btnVideo2: Button = findViewById(R.id.btnVideo2)
        val btnVideo3: Button = findViewById(R.id.btnVideo3)
        val btnVideo4: Button = findViewById(R.id.btnVideo4)

        // Set onClickListener untuk tombol video
        btnVideo1.setOnClickListener {
            openYouTubeLink(youtubeLinks[0])
        }
        btnVideo2.setOnClickListener {
            openYouTubeLink(youtubeLinks[1])
        }
        btnVideo3.setOnClickListener {
            openYouTubeLink(youtubeLinks[2])
        }
        btnVideo4.setOnClickListener {
            openYouTubeLink(youtubeLinks[3])
        }

        // Tombol untuk melakukan ping ke gateway
        btnPing.setOnClickListener {
            // Tampilkan hasil ping
            tvResult.visibility = View.VISIBLE
            tvResult.text = "Reply from 192.168.1.1: bytes=32 time<1ms TTL=64"
        }
    }

    // Membuka URL YouTube menggunakan Intent
    private fun openYouTubeLink(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        startActivity(intent)
    }
}
