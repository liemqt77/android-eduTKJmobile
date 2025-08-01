package com.example.edutkjmobile

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ModulInputActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_modul_input)

        val etJudul = findViewById<EditText>(R.id.etJudul)
        val etIsi = findViewById<EditText>(R.id.etIsi)
        val spinnerKelas = findViewById<Spinner>(R.id.spinnerKelas)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)

        val kelasOptions = listOf("X", "XI", "XII")
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, kelasOptions)
        spinnerKelas.adapter = spinnerAdapter

        val modulId = intent.getIntExtra("editModulId", -1)
        val db = AppDatabase.getInstance(this)
        var existingModul: Modul? = null

        if (modulId != -1) {
            existingModul = db.modulDao().getModulById(modulId)
            existingModul?.let {
                etJudul.setText(it.judul)
                etIsi.setText(it.isi)
                val pos = kelasOptions.indexOf(it.kelas)
                if (pos >= 0) spinnerKelas.setSelection(pos)
            }
        }

        btnSimpan.setOnClickListener {
            val judul = etJudul.text.toString().trim()
            val isi = etIsi.text.toString().trim()
            val kelas = spinnerKelas.selectedItem?.toString() ?: ""

            if (judul.isEmpty() || isi.isEmpty()) {
                Toast.makeText(this, "Harap isi semua data", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val modul = Modul(
                id = existingModul?.id ?: 0,
                kelas = kelas,
                judul = judul,
                isi = isi
            )

            if (existingModul == null) {
                db.modulDao().insert(modul)
                Toast.makeText(this, "Modul berhasil ditambahkan", Toast.LENGTH_SHORT).show()
            } else {
                db.modulDao().update(modul)
                Toast.makeText(this, "Modul berhasil diperbarui", Toast.LENGTH_SHORT).show()
            }
            finish()
        }
    }
}
