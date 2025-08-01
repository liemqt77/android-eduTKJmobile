package com.example.edutkjmobile

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar

class ModulListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_modul_list)

        val kelas = intent.getStringExtra("kelas") ?: ""
        val db = AppDatabase.getInstance(this)
        val modulList = db.modulDao().getModulByKelas(kelas)
        val judulList = modulList.map { it.judul }

        val listView = findViewById<ListView>(R.id.listModul)
        listView.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, judulList)

        listView.setOnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, ModulDetailActivity::class.java)
            intent.putExtra("modulId", modulList[position].id)
            startActivity(intent)
        }

        val btnTambah = findViewById<Button>(R.id.btnTambahModul)
        val prefs = getSharedPreferences("login", Context.MODE_PRIVATE)
        val isAdmin = prefs.getBoolean("isAdmin", false)

        if (isAdmin) {
            btnTambah.visibility = View.VISIBLE
            btnTambah.setOnClickListener {
                startActivity(Intent(this, ModulInputActivity::class.java))
                Snackbar.make(it, "Buka form input modul", Snackbar.LENGTH_SHORT).show()
            }
        }

        // Notifikasi jika kembali dari tambah/edit/hapus
        intent.getStringExtra("status")?.let {
            Snackbar.make(listView, it, Snackbar.LENGTH_LONG).show()
        }
    }
}