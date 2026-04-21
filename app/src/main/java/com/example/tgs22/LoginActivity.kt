package com.example.tgs22

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    lateinit var sp: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        sp = getSharedPreferences("DATA", MODE_PRIVATE)

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val btnForgot = findViewById<Button>(R.id.btnForgot)

        btnLogin.setOnClickListener {
            val user = sp.getString("username", "")
            val pass = sp.getString("password", "")

            if (user != "" && pass != "") {
                startActivity(Intent(this, HomeActivity::class.java))
            } else {
                Toast.makeText(this, "Akun belum ada", Toast.LENGTH_SHORT).show()
            }
        }

        btnRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        btnForgot.setOnClickListener {
            startActivity(Intent(this, ForgotActivity::class.java))
        }
    }
}