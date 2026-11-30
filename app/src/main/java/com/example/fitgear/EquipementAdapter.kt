package com.example.fitgear

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

class EquipementAdapter(
    context: Context,
    private val liste: List<Equipement>
) : ArrayAdapter<Equipement>(context, 0, liste) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_equipement, parent, false)

        val item = liste[position]

        val ivIcon = view.findViewById<ImageView>(R.id.ivEquipIcon)
        val tvNom = view.findViewById<TextView>(R.id.tvEquipNom)
        val tvCat = view.findViewById<TextView>(R.id.tvEquipCat)
        val tvPrix = view.findViewById<TextView>(R.id.tvEquipPrix)

        tvNom.text = item.nom
        tvCat.text = item.categorie
        tvPrix.text = "${item.prix} DT"

        val imageRes = when (item.imageKey) {
            "yoga" -> R.drawable.ic_prod_yoga
            "halteres" -> R.drawable.ic_prod_halteres
            "bouteille" -> R.drawable.ic_prod_bouteille
            "corde" -> R.drawable.ic_prod_corde
            "gants" -> R.drawable.ic_prod_gants
            "bande" -> R.drawable.ic_prod_bande
            else -> R.drawable.ic_prod_yoga
        }
        ivIcon.setImageResource(imageRes)

        return view
    }
}