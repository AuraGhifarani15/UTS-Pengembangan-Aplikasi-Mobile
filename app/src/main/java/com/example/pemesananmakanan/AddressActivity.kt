package com.example.pemesananmakanan

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddressActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_address)

        val username = intent.getStringExtra("username") ?: "User"
        val makanan = intent.getStringExtra("makanan") ?: "Menu"

        val btnOrderSend = findViewById<Button>(R.id.btnOrderSend)
        val etFullName = findViewById<EditText>(R.id.etFullName)
        val etAddress = findViewById<EditText>(R.id.etAddress)
        val etFullAddress = findViewById<EditText>(R.id.etFullAddress)

        btnOrderSend.setOnClickListener {
            val name = etFullName.text.toString().trim()
            val address = etAddress.text.toString().trim()
            val fullAddress = etFullAddress.text.toString().trim()

            if (name.isNotEmpty() && address.isNotEmpty() && fullAddress.isNotEmpty()) {
                val intent = Intent(this, ConfirmationActivity::class.java)
                intent.putExtra("username", username)
                intent.putExtra("makanan", makanan)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Isi semua data alamat", Toast.LENGTH_SHORT).show()
            }
        }
    }
}