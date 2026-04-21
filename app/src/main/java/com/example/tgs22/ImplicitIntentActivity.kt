package com.example.tgs22

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ImplicitIntentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_implicit)

        val btnMaps = findViewById<Button>(R.id.btnMaps)
        val btnCamera = findViewById<Button>(R.id.btnCamera)
        val btnShare = findViewById<Button>(R.id.btnShare)
        val btnNews = findViewById<Button>(R.id.btnNews)

        btnMaps.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse("geo:0,0?q=Jayapura")
            startActivity(intent)
        }

        btnCamera.setOnClickListener {
            val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            startActivity(intent)
        }

        btnShare.setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_TEXT, "Halo saya kirim pesan dari aplikasi Android")
            startActivity(Intent.createChooser(intent, "Kirim Via"))
        }

        btnNews.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse("https://www.instagram.com")
            startActivity(intent)
        }
    }
}