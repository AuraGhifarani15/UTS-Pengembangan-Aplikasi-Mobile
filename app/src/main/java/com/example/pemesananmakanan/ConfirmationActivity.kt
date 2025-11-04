package com.example.pemesananmakanan

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConfirmationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmation)

        val username = intent.getStringExtra("username") ?: "User"
        val makanan = intent.getStringExtra("makanan") ?: "Menu"

        val tvHello = findViewById<TextView>(R.id.tvHello)
        val tvMessage = findViewById<TextView>(R.id.tvMessage)
        tvHello.text = "Halo, $username!"
        tvMessage.text =
            "Terima kasih sudah memesan $makanan.\nMohon tunggu di lokasi sampai kurir mengantarkan pesanan anda ya!"

        val btnFinish = findViewById<Button>(R.id.btnFinish)
        btnFinish.setOnClickListener {
            finishAffinity()
        }
    }
}
