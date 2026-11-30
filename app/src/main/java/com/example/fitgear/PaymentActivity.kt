package com.example.fitgear

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class PaymentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        val userName = intent.getStringExtra("USER_NAME") ?: "Sportif"
        val total = intent.getDoubleExtra("TOTAL_AMOUNT", 0.0)

        val tvClient = findViewById<TextView>(R.id.tvPaymentClient)
        val tvItemsCount = findViewById<TextView>(R.id.tvPaymentItemsCount)
        val tvTotal = findViewById<TextView>(R.id.tvPaymentTotal)
        val etAddress = findViewById<EditText>(R.id.etAddress)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val rgMethod = findViewById<RadioGroup>(R.id.rgPaymentMethod)
        val rbCard = findViewById<RadioButton>(R.id.rbCard)
        val layoutCardDetails = findViewById<LinearLayout>(R.id.layoutCardDetails)
        val etCardNumber = findViewById<EditText>(R.id.etCardNumber)
        val etExpiry = findViewById<EditText>(R.id.etExpiry)
        val etCvv = findViewById<EditText>(R.id.etCvv)
        val btnConfirm = findViewById<Button>(R.id.btnConfirmPayment)

        tvClient.text = "Client : $userName"
        tvTotal.text = "$total DT"

        val nbArticles = compterArticlesPanier()
        tvItemsCount.text = "Articles sélectionnés : $nbArticles"

        rgMethod.setOnCheckedChangeListener { _, _ ->
            layoutCardDetails.visibility = if (rbCard.isChecked) View.VISIBLE else View.GONE
        }

        btnConfirm.setOnClickListener {
            if (total <= 0.0 || nbArticles == 0) {
                Toast.makeText(this, "Votre panier est vide", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val adresse = etAddress.text.toString().trim()
            val telephone = etPhone.text.toString().trim()

            if (adresse.isEmpty()) {
                etAddress.error = "Adresse requise"
                Toast.makeText(this, "Veuillez saisir l'adresse de livraison", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (telephone.length < 8) {
                etPhone.error = "Numéro invalide"
                Toast.makeText(this, "Veuillez saisir un numéro de téléphone valide", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (rbCard.isChecked) {
                val cardNum = etCardNumber.text.toString().trim()
                val expiry = etExpiry.text.toString().trim()
                val cvv = etCvv.text.toString().trim()

                if (cardNum.length < 12) {
                    etCardNumber.error = "Numéro de carte invalide"
                    return@setOnClickListener
                }
                if (expiry.length < 4) {
                    etExpiry.error = "Date invalide"
                    return@setOnClickListener
                }
                if (cvv.length < 3) {
                    etCvv.error = "CVV invalide"
                    return@setOnClickListener
                }
            }

            val mode = if (rbCard.isChecked) "Carte Bancaire / e-Dinar" else "Paiement à la livraison"
            val refCommande = "FG-${Random.nextInt(10000, 99999)}"

            val dbHelper = DBHelper(this)
            val db = dbHelper.writableDatabase
            db.execSQL("DELETE FROM panier")
            db.close()

            AlertDialog.Builder(this)
                .setTitle("Commande validée — $refCommande")
                .setMessage(
                    "Merci $userName pour votre confiance !\n\n" +
                            "• Articles : $nbArticles\n" +
                            "• Montant : $total DT\n" +
                            "• Paiement : $mode\n" +
                            "• Téléphone : $telephone\n" +
                            "• Livraison : $adresse"
                )
                .setPositiveButton("Terminer") { _, _ ->
                    val intent = Intent(this, CatalogActivity::class.java)
                    intent.putExtra("USER_NAME", userName)
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                    startActivity(intent)
                    finish()
                }
                .setCancelable(false)
                .show()
        }
    }

    private fun compterArticlesPanier(): Int {
        val dbHelper = DBHelper(this)
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery("SELECT COUNT(*) FROM panier", null)
        var count = 0
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0)
        }
        cursor.close()
        db.close()
        return count
    }
}