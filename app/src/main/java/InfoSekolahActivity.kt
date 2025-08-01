package com.example.edutkjmobile

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class InfoSekolahActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_info_sekolah)

        // Mendapatkan referensi ke TextViews di layout
        val textViewNamaSekolah: TextView = findViewById(R.id.textViewNamaSekolah)
        val textViewNPSN: TextView = findViewById(R.id.textViewNPSN)
        val textViewJenjang: TextView = findViewById(R.id.textViewJenjangPendidikan)
        val textViewStatus: TextView = findViewById(R.id.textViewStatusSekolah)
        val textViewAlamat: TextView = findViewById(R.id.textViewAlamatSekolah)
        val textViewRT_RW: TextView = findViewById(R.id.textViewRTRW)
        val textViewKodePos: TextView = findViewById(R.id.textViewKodePos)
        val textViewKelurahan: TextView = findViewById(R.id.textViewKelurahan)
        val textViewKecamatan: TextView = findViewById(R.id.textViewKecamatan)
        val textViewKabupaten: TextView = findViewById(R.id.textViewKabupaten)
        val textViewProvinsi: TextView = findViewById(R.id.textViewProvinsi)
        val textViewNegara: TextView = findViewById(R.id.textViewNegara)
        val textViewPosisiGeografis: TextView = findViewById(R.id.textViewPosisiGeografis)
        val textViewTelepon: TextView = findViewById(R.id.textViewTelepon)
        val textViewFax: TextView = findViewById(R.id.textViewFax)
        val textViewEmail: TextView = findViewById(R.id.textViewEmail)
        val textViewWebsite: TextView = findViewById(R.id.textViewWebsite) // Pastikan ID ini ada di XML

        // Mengisi data statis di TextViews
        textViewNamaSekolah.text = "Nama Sekolah: SMKN 4 KALABAHI"
        textViewNPSN.text = "NPSN: 50305904"
        textViewJenjang.text = "Jenjang Pendidikan: SMK"
        textViewStatus.text = "Status Sekolah: Negeri"
        textViewAlamat.text = "Alamat Sekolah: JL. AHMAD YANI NO. 13"
        textViewRT_RW.text = "RT / RW: 9 / 10"
        textViewKodePos.text = "Kode Pos: 85813"
        textViewKelurahan.text = "Kelurahan: Kalabahi Kota"
        textViewKecamatan.text = "Kecamatan: Kec. Teluk Mutiara"
        textViewKabupaten.text = "Kabupaten/Kota: Kab. Alor"
        textViewProvinsi.text = "Provinsi: Prov. Nusa Tenggara Timur"
        textViewNegara.text = "Negara: Indonesia"
        textViewPosisiGeografis.text = "Posisi Geografis: -8 Lintang, 124 Bujur"
        textViewTelepon.text = "Nomor Telepon: 38621648"
        textViewFax.text = "Nomor Fax: 0"
        textViewEmail.text = "Email: smkn4kalabahi.alor@gmail.com"
        textViewWebsite.text = "Website: http://smkn4kalabahi.sch.id"
    }
}
