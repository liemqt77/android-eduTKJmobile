package com.example.edutkjmobile

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView

class HomeMenuActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var drawer: DrawerLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home_menu)

        drawer = findViewById(R.id.drawer_layout)
        val navigationView: NavigationView = findViewById(R.id.nav_view)
        val toggle = ActionBarDrawerToggle(
            this, drawer,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        drawer.addDrawerListener(toggle)
        toggle.syncState()
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        navigationView.setNavigationItemSelectedListener(this)

        // Set onClickListener untuk tombol menu lainnya
        findViewById<ImageButton>(R.id.btnMateri).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }

        findViewById<ImageButton>(R.id.btnSimulasi).setOnClickListener {
            startActivity(Intent(this, SimulasiActivity::class.java))
        }

        findViewById<ImageButton>(R.id.btnTentangKami).setOnClickListener {
            startActivity(Intent(this, TentangKamiActivity::class.java))
        }

        findViewById<ImageButton>(R.id.btnTentangPembuat).setOnClickListener {
            startActivity(Intent(this, TentangPembuatActivity::class.java))
        }

        findViewById<ImageButton>(R.id.btnGrupWa).setOnClickListener {
            startActivity(Intent(this, GrupWhatsappActivity::class.java))
        }

        findViewById<ImageButton>(R.id.btnSoalLatihan).setOnClickListener {
            // Memulai SoalLatihanActivity
            startActivity(Intent(this, SoalLatihanActivity::class.java))
        }

        findViewById<ImageButton>(R.id.btnInfo).setOnClickListener {
            startActivity(Intent(this, InformasiPentingActivity::class.java))
        }

        findViewById<ImageButton>(R.id.btnMenuMateriPdf).setOnClickListener {
            startActivity(Intent(this, MenuMateriActivity::class.java))
        }

        // Set onClickListener untuk tombol Informasi Sekolah
        findViewById<ImageButton>(R.id.btnInfoSekolah).setOnClickListener {
            // Membuka InfoSekolahActivity ketika tombol diklik
            startActivity(Intent(this, InfoSekolahActivity::class.java))
        }
    }

    private fun startPlaceholder(title: String) {
        val intent = Intent(this, PlaceholderActivity::class.java)
        intent.putExtra("title", title)
        startActivity(intent)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val toggle = ActionBarDrawerToggle(
            this, drawer,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )
        return toggle.onOptionsItemSelected(item) || super.onOptionsItemSelected(item)
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.nav_login -> {
                startActivity(Intent(this, LoginActivity::class.java))
            }
            R.id.nav_logout -> {
                val prefs = getSharedPreferences("login", Context.MODE_PRIVATE)
                prefs.edit().putBoolean("isAdmin", false).apply()
                Toast.makeText(this, "Berhasil logout", Toast.LENGTH_SHORT).show()
            }
        }
        drawer.closeDrawer(GravityCompat.START)
        return true
    }
}
