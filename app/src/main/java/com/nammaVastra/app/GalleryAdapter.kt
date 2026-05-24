package com.nammaVastra.app
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
class GalleryAdapter(
    private val items: List<SareeItem>,
    private val onInquire: (String) -> Unit
) : RecyclerView.Adapter<GalleryAdapter.VH>() {
    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val card: CardView = v.findViewById(R.id.cardGalleryItem)
        val tvTitle: TextView = v.findViewById(R.id.tvSareeTitle)
        val tvOrigin: TextView = v.findViewById(R.id.tvSareeOrigin)
        val tvMaterial: TextView = v.findViewById(R.id.tvSareeMaterial)
        val tvPrice: TextView = v.findViewById(R.id.tvSareePrice)
        val btnInquire: Button = v.findViewById(R.id.btnInquire)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_gallery, parent, false)
        return VH(v)
    }
    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.tvTitle.text = item.title
        holder.tvOrigin.text = item.origin
        holder.tvMaterial.text = item.material
        holder.tvPrice.text = item.price
        holder.card.setCardBackgroundColor(item.bgColor)
        holder.btnInquire.setOnClickListener { onInquire(item.weaverPhone) }
    }
    override fun getItemCount() = items.size
}