package com.example.tgs22

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    lateinit var sp: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        sp = getSharedPreferences("DATA", MODE_PRIVATE)

        val etUser = findViewById<EditText>(R.id.etUsername)
        val etPass = findViewById<EditText>(R.id.etPassword)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        btnRegister.setOnClickListener {
            val editor = sp.edit()

            editor.putString("username", etUser.text.toString())
            editor.putString("password", etPass.text.toString())
            editor.apply()

            Toast.makeText(this, "Berhasil Register", Toast.LENGTH_SHORT).show()

            startActivity(Intent(this, LoginActivity::class.java))
        }
    }
}