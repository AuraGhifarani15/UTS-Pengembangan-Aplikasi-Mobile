package com.example.pemesananmakanan

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.widget.Button

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val btnRegister = findViewById<Button>(R.id.btnRegister)  // Pastikan ada di layout

        btnRegister.setOnClickListener {
            // Setelah registrasi sukses (bisa tambahkan validasi di sini)
            val intent = Intent(this, FoodMenuActivity::class.java)
            // Optional: kirim username jika tersedia
            intent.putExtra("username", "UserBaru")
            startActivity(intent)
            finish()  // Optional, agar user tidak kembali ke halaman register dengan tombol back
        }
    }
}
