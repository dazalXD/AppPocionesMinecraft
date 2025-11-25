package com.example.consumodeapies.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.consumodeapies.data.Posion
import com.example.consumodeapies.R

class PocionAdapter(
    private val Lista: List<Posion>,
    private val onPotionClick: (Posion) -> Unit
) : RecyclerView.Adapter<PocionAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titulo: TextView = itemView.findViewById(R.id.title_potion)
        val descripcion: TextView = itemView.findViewById(R.id.description_potion)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val vista =
            LayoutInflater.from(parent.context).inflate(R.layout.item_card_pocion, parent, false)
        return ViewHolder(vista)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = Lista[position]
        holder.titulo.text = item.nombre
        holder.descripcion.text = item.descripcion?.descripcion ?: "No disponible"
        holder.itemView.setOnClickListener {
            onPotionClick(item)
        }
    }

    override fun getItemCount(): Int {
        return Lista.size
    }
}

