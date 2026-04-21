package com.example.tgs22

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ForgotActivity : AppCompatActivity() {

    lateinit var sp: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot)

        sp = getSharedPreferences("DATA", MODE_PRIVATE)

        val etUserLama = findViewById<EditText>(R.id.etUserLama)
        val etUserBaru = findViewById<EditText>(R.id.etUserBaru)
        val etPassBaru = findViewById<EditText>(R.id.etPassBaru)
        val btnReset = findViewById<Button>(R.id.btnReset)

        btnReset.setOnClickListener {

            val savedUser = sp.getString("username", "")

            if (etUserLama.text.toString() == savedUser) {

                val editor = sp.edit()

                if (etUserBaru.text.toString().isNotEmpty()) {
                    editor.putString("username", etUserBaru.text.toString())
                }

                if (etPassBaru.text.toString().isNotEmpty()) {
                    editor.putString("password", etPassBaru.text.toString())
                }

                editor.apply()

                Toast.makeText(this, "Data berhasil diubah", Toast.LENGTH_SHORT).show()

            } else {
                Toast.makeText(this, "Username lama salah", Toast.LENGTH_SHORT).show()
            }
        }
    }
}