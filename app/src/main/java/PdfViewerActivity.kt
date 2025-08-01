package com.example.edutkjmobile.viewer

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.github.barteksc.pdfviewer.PDFView
import com.example.edutkjmobile.R

class PdfViewerActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pdf_viewer)

        val pdfView: PDFView = findViewById(R.id.pdfView)
        val filename = intent.getStringExtra("filename") ?: return

        // Menampilkan PDF dari assets dengan nama file yang diteruskan
        pdfView.fromAsset(filename)
            .enableSwipe(true) // Enable swipe untuk berpindah halaman
            .swipeHorizontal(false) // Menampilkan PDF secara vertikal
            .enableDoubletap(true) // Enable double tap untuk zoom
            .load()
    }
}
