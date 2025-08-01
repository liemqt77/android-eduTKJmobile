package com.example.edutkjmobile

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLoginAdmin = findViewById<Button>(R.id.btnLoginAdmin)
        val btnLoginGuest = findViewById<Button>(R.id.btnLoginGuest)

        val prefs = getSharedPreferences("login", Context.MODE_PRIVATE)

        btnLoginAdmin.setOnClickListener {
            val user = etUsername.text.toString()
            val pass = etPassword.text.toString()

            if (user == "guru" && pass == "guru") {
                prefs.edit().putBoolean("isAdmin", true).apply()
                startActivity(Intent(this, HomeMenuActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, "Login gagal", Toast.LENGTH_SHORT).show()
            }
        }

        btnLoginGuest.setOnClickListener {
            prefs.edit().putBoolean("isAdmin", false).apply()
            startActivity(Intent(this, HomeMenuActivity::class.java))
            finish()
        }
    }
}

