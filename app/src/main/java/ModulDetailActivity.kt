package com.example.edutkjmobile

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class ModulDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_modul_detail)

        val modulId = intent.getIntExtra("modulId", -1)
        val db = AppDatabase.getInstance(this)
        val modul = db.modulDao().getModulById(modulId)

        val tvKonten = findViewById<TextView>(R.id.tvKontenModul)
        val btnEdit = findViewById<Button>(R.id.btnEdit)

        if (modul != null) {
            tvKonten.text = modul.judul + "\n\n" + modul.isi

            val prefs = getSharedPreferences("login", Context.MODE_PRIVATE)
            val isAdmin = prefs.getBoolean("isAdmin", false)

            if (isAdmin) {
                btnEdit.visibility = View.VISIBLE
                btnEdit.setOnClickListener {
                    val intent = Intent(this, ModulInputActivity::class.java)
                    intent.putExtra("editModulId", modul.id)
                    startActivity(intent)
                }

                val btnDelete = Button(this).apply {
                    text = "Hapus Modul"
                    layoutParams = btnEdit.layoutParams
                    setOnClickListener {
                        AlertDialog.Builder(this@ModulDetailActivity)
                            .setTitle("Konfirmasi Hapus")
                            .setMessage("Yakin ingin menghapus modul ini?")
                            .setPositiveButton("Ya") { _, _ ->
                                db.modulDao().delete(modul)
                                val intent = Intent(this@ModulDetailActivity, ModulListActivity::class.java)
                                intent.putExtra("status", "Modul berhasil dihapus")
                                startActivity(intent)
                                finish()
                            }
                            .setNegativeButton("Batal", null)
                            .show()
                    }
                }

                (btnEdit.parent as? ViewGroup)?.addView(btnDelete)
            }
        }
    }
}
