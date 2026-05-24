package com.nammaVastra.app

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

class TrendAdapter(private val items: List<TrendItem>) :
    RecyclerView.Adapter<TrendAdapter.VH>() {

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val card: CardView = v.findViewById(R.id.cardTrendItem)
        val tvName: TextView = v.findViewById(R.id.tvTrendName)
        val tvPalette: TextView = v.findViewById(R.id.tvTrendPalette)
        val tvTag: TextView = v.findViewById(R.id.tvTrendTag)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_trend, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.tvName.text = item.name
        holder.tvPalette.text = item.palette
        holder.tvTag.text = item.tag
        holder.card.setCardBackgroundColor(item.bgColor)
    }

    override fun getItemCount() = items.size
}
