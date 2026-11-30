package com.example.fitgear

import android.content.ContentValues
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONObject

data class Equipement(
    val nom: String,
    val categorie: String,
    val prix: Double,
    val imageKey: String
)

class CatalogActivity : AppCompatActivity() {

    private lateinit var tousEquipements: List<Equipement>
    private lateinit var equipementsAffiches: ArrayList<Equipement>
    private lateinit var adapter: EquipementAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_catalog)

        val userName = intent.getStringExtra("USER_NAME") ?: "Sportif"
        val tvHeader = findViewById<TextView>(R.id.tvCatalogHeader)
        tvHeader.text = "Bienvenue, $userName"

        val etSearch = findViewById<EditText>(R.id.etSearchEquipement)
        val listView = findViewById<ListView>(R.id.listViewEquipements)
        val btnProfile = findViewById<Button>(R.id.btnProfile)

        tousEquipements = lireEquipementsDepuisJSON()
        equipementsAffiches = ArrayList(tousEquipements)
        adapter = EquipementAdapter(this, equipementsAffiches)
        listView.adapter = adapter

        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filtrerEquipements(s?.toString() ?: "")
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        listView.setOnItemClickListener { _, _, position, _ ->
            val item = equipementsAffiches[position]

            val dbHelper = DBHelper(this)
            val db = dbHelper.writableDatabase
            val values = ContentValues().apply {
                put("nom", item.nom)
                put("prix", item.prix)
            }
            db.insert("panier", null, values)
            db.close()

            Toast.makeText(
                this,
                "${item.nom} (${item.prix} DT) ajouté au panier",
                Toast.LENGTH_SHORT
            ).show()
        }

        btnProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("USER_NAME", userName)
            startActivity(intent)
        }
    }

    private fun filtrerEquipements(query: String) {
        val q = query.trim().lowercase()
        equipementsAffiches.clear()
        if (q.isEmpty()) {
            equipementsAffiches.addAll(tousEquipements)
        } else {
            equipementsAffiches.addAll(
                tousEquipements.filter {
                    it.nom.lowercase().contains(q) || it.categorie.lowercase().contains(q)
                }
            )
        }
        adapter.notifyDataSetChanged()
    }

    private fun lireEquipementsDepuisJSON(): ArrayList<Equipement> {
        val liste = ArrayList<Equipement>()
        val inputStream = assets.open("equipements.json")
        val jsonString = inputStream.bufferedReader().use { it.readText() }

        val jsonObject = JSONObject(jsonString)
        val jsonArray = jsonObject.getJSONArray("equipements")

        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            val nom = obj.getString("nom")
            val categorie = obj.optString("categorie", "Fitness")
            val prix = obj.getDouble("prix")
            val imageKey = obj.optString("imageKey", "yoga")
            liste.add(Equipement(nom, categorie, prix, imageKey))
        }
        return liste
    }
}