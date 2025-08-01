package com.example.edutkjmobile

import android.content.Intent
import android.os.Bundle
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.example.edutkjmobile.viewer.PdfViewerActivity

class InformasiPentingActivity : AppCompatActivity() {

    // Daftar file PDF yang ingin ditampilkan
    private val daftarInfoPenting = listOf(
        "Informasi Penting 1" to "informasi_penting_1.pdf",
        "Informasi Penting 2" to "informasi_penting_2.pdf",
        "Informasi Penting 3" to "informasi_penting_3.pdf"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_informasi_penting)

        // Menyambungkan ListView dengan daftar PDF
        val listView = findViewById<ListView>(R.id.listInfoPenting)
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, daftarInfoPenting.map { it.first })
        listView.adapter = adapter

        // Menangani klik item dalam ListView
        listView.onItemClickListener = AdapterView.OnItemClickListener { _, _, position, _ ->
            // Mengirimkan nama file PDF yang dipilih ke PdfViewerActivity
            val intent = Intent(this, PdfViewerActivity::class.java)
            intent.putExtra("filename", daftarInfoPenting[position].second)  // Mengirimkan nama file PDF
            startActivity(intent)
        }
    }
}
