package com.example.fitgear

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Log.d("LIFECYCLE", "MainActivity - onCreate appele")

        val btnStart = findViewById<Button>(R.id.btnStart)
        btnStart.setOnClickListener {
            Toast.makeText(this, "Bienvenue sur FitGear !", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
    }
}