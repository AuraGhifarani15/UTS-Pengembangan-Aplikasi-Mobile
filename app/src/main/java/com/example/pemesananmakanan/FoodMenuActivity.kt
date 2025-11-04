package com.example.pemesananmakanan

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class FoodMenuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_food_menu)

        val username = intent.getStringExtra("username") ?: "User"
        val tvHello = findViewById<TextView>(R.id.tvHello)
        tvHello.text = "Halo $username, Mau Pesan Apa?"

        // Ambil tombol satu per satu
        findViewById<Button>(R.id.btnPilihIgaBakar).setOnClickListener { goToOrder(username, "Iga Bakar") }
        findViewById<Button>(R.id.btnPilihBatagor).setOnClickListener { goToOrder(username, "Batagor") }
        findViewById<Button>(R.id.btnPilihNasiGoreng).setOnClickListener { goToOrder(username, "Nasi Goreng Seafood") }
        findViewById<Button>(R.id.btnPilihSateAyam).setOnClickListener { goToOrder(username, "Sate Ayam Madura") }
        findViewById<Button>(R.id.btnPilihMieAyam).setOnClickListener { goToOrder(username, "Mie Ayam Bakso") }
        findViewById<Button>(R.id.btnPilihAyamGeprek).setOnClickListener { goToOrder(username, "Ayam Geprek Sambal Bawang") }
        findViewById<Button>(R.id.btnPilihBaksoJumbo).setOnClickListener { goToOrder(username, "Bakso Urat Jumbo") }
        findViewById<Button>(R.id.btnPilihAyamPenyet).setOnClickListener { goToOrder(username, "Nasi Ayam Penyet") }
        findViewById<Button>(R.id.btnPilihNasiCampur).setOnClickListener { goToOrder(username, "Nasi Campur Bali") }
        findViewById<Button>(R.id.btnPilihSotoBetawi).setOnClickListener { goToOrder(username, "Soto Betawi") }
    }

    private fun goToOrder(username: String, makanan: String) {
        val intent = Intent(this, OrderActivity::class.java)
        intent.putExtra("username", username)
        intent.putExtra("makanan", makanan)
        startActivity(intent)
    }
}
