package com.example.fitgear

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    private lateinit var tvResume: TextView
    private lateinit var listViewPanier: ListView
    private var totalPanier: Double = 0.0
    private var userName: String = "Sportif"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        userName = intent.getStringExtra("USER_NAME") ?: "Sportif"
        val tvTitle = findViewById<TextView>(R.id.tvProfileTitle)
        tvResume = findViewById(R.id.tvPanierResume)
        listViewPanier = findViewById(R.id.listViewPanier)
        val btnCheckout = findViewById<Button>(R.id.btnCheckout)
        val btnClear = findViewById<Button>(R.id.btnClearPanier)

        tvTitle.text = "Profil de $userName"
        chargerPanier()

        btnCheckout.setOnClickListener {
            if (totalPanier <= 0.0) {
                Toast.makeText(this, "Ajoutez au moins un article avant de payer", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val intent = Intent(this, PaymentActivity::class.java)
            intent.putExtra("USER_NAME", userName)
            intent.putExtra("TOTAL_AMOUNT", totalPanier)
            startActivity(intent)
        }

        btnClear.setOnClickListener {
            val dbHelper = DBHelper(this)
            val db = dbHelper.writableDatabase
            db.execSQL("DELETE FROM panier")
            db.close()
            chargerPanier()
            Toast.makeText(this, "Panier vidé", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onResume() {
        super.onResume()
        chargerPanier()
    }

    private fun chargerPanier() {
        val itemsPanier = ArrayList<String>()
        var total = 0.0

        val dbHelper = DBHelper(this)
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery("SELECT nom, prix FROM panier", null)

        if (cursor.moveToFirst()) {
            do {
                val nom = cursor.getString(0)
                val prix = cursor.getDouble(1)
                total += prix
                itemsPanier.add("• $nom — $prix DT")
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()

        totalPanier = total
        tvResume.text = "Panier (${itemsPanier.size} article(s)) — Total : $total DT"
        listViewPanier.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, itemsPanier)
    }
}