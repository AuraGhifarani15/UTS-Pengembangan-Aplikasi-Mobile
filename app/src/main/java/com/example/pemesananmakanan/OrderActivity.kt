package com.example.pemesananmakanan

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class OrderActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)

        val username = intent.getStringExtra("username") ?: "User"
        val makanan = intent.getStringExtra("makanan") ?: "Menu"

        val tvOrderDetail = findViewById<TextView>(R.id.tvOrderDetail)
        val btnPesan = findViewById<Button>(R.id.btnPesan)

        tvOrderDetail.text = "Halo $username,\nKamu memesan: $makanan"

        btnPesan.setOnClickListener {
            if (makanan.isNotEmpty()) {
                val intent = Intent(this, AddressActivity::class.java)
                intent.putExtra("username", username)
                intent.putExtra("makanan", makanan)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Silakan pilih menu terlebih dahulu", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
