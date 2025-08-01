package com.example.edutkjmobile

import android.content.Intent
import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.example.edutkjmobile.viewer.PdfViewerActivity

class SoalLatihanActivity : AppCompatActivity() {

    // Daftar soal beserta file PDF yang terkait
    private val daftarSoal = listOf(
        "Soal Latihan 1" to "soal_latihan_1.pdf",
        "Soal Latihan 2" to "soal_latihan_2.pdf",
        "Soal Latihan 3" to "soal_latihan_3.pdf",
        "Soal Latihan 4" to "soal_latihan_4.pdf",
        "Soal Latihan 5" to "soal_latihan_5.pdf",
        "Soal Latihan 6" to "soal_latihan_6.pdf",
        "Soal Latihan 7" to "soal_latihan_7.pdf"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_soal_latihan)

        // Menyambungkan ListView dengan daftar soal
        val listView = findViewById<ListView>(R.id.listSoalLatihan)
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, daftarSoal.map { it.first })
        listView.adapter = adapter

        // Menangani klik item dalam ListView
        listView.onItemClickListener = AdapterView.OnItemClickListener { _, _, position, _ ->
            // Mengirimkan nama file PDF yang dipilih ke PdfViewerActivity
            val intent = Intent(this, PdfViewerActivity::class.java)
            intent.putExtra("filename", daftarSoal[position].second)  // Mengirimkan nama file PDF
            startActivity(intent)
        }
    }
}
