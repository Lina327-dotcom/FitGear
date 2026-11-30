package com.example.fitgear

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        Log.d("LIFECYCLE", "LoginActivity - onCreate appele")

        val etUserName = findViewById<EditText>(R.id.etUserName)
        val cbRemember = findViewById<CheckBox>(R.id.cbRemember)
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        prefs = getSharedPreferences("FitGearPrefs", MODE_PRIVATE)

        etUserName.setText(prefs.getString("USER_NAME", ""))
        cbRemember.isChecked = prefs.getBoolean("REMEMBER_ME", false)

        btnLogin.setOnClickListener {
            val nomUtilisateur = etUserName.text.toString().trim()

            if (nomUtilisateur.isEmpty()) {
                Toast.makeText(this, "Veuillez saisir votre nom", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val editor = prefs.edit()
            if (cbRemember.isChecked) {
                editor.putString("USER_NAME", nomUtilisateur)
                editor.putBoolean("REMEMBER_ME", true)
            } else {
                editor.clear()
            }
            editor.apply()

            Toast.makeText(this, "Bonjour $nomUtilisateur !", Toast.LENGTH_SHORT).show()

            val intent = Intent(this, CatalogActivity::class.java)
            intent.putExtra("USER_NAME", nomUtilisateur)
            startActivity(intent)
        }
    }
}