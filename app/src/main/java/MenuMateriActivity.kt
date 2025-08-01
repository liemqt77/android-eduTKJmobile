package com.example.edutkjmobile

import android.content.Intent
import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.example.edutkjmobile.viewer.PdfViewerActivity

class MenuMateriActivity : AppCompatActivity() {

    private val daftarMateri = listOf(
        "Konfigurasi IP Address" to "materi_jaringan.pdf",
        "Topologi Jaringan" to "topologi_jaringan.pdf",
        "Perangkat Keras Jaringan" to "hardware_jaringan.pdf",
        "Administrasi Sistem Jaringan" to "administrasi_sistem_jaringan.pdf",
        "Instalasi dan Konfigurasi Jaringan" to "instalasi_dan_konfigutasi.pdf",
        "Teknologi Jaringan Nirkabel" to "teknologi_jaringan_nirkabel.pdf",
        "Pemasangan dan Pengalamatan" to "pemasangan_dan_pengalamatan.pdf",
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu_materi)
        supportActionBar?.title = "Menu Materi"

        val listView = findViewById<ListView>(R.id.listMateri)
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, daftarMateri.map { it.first })
        listView.adapter = adapter

        listView.onItemClickListener = AdapterView.OnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, PdfViewerActivity::class.java)
            intent.putExtra("filename", daftarMateri[position].second)
            startActivity(intent)
        }
    }
}