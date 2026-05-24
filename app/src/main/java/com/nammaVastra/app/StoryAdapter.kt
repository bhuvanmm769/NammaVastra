package com.nammaVastra.app

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class StoryAdapter(private val items: List<WeaverStory>) :
    RecyclerView.Adapter<StoryAdapter.VH>() {

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val tvInitials: TextView = v.findViewById(R.id.tvInitials)
        val tvName: TextView = v.findViewById(R.id.tvWeaverName)
        val tvLocation: TextView = v.findViewById(R.id.tvWeaverLocation)
        val tvYears: TextView = v.findViewById(R.id.tvWeaverYears)
        val tvStory: TextView = v.findViewById(R.id.tvStoryText)
        val avatarBg: View = v.findViewById(R.id.viewAvatar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_story, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.tvInitials.text = item.initials
        holder.tvName.text = item.name
        holder.tvLocation.text = item.location
        holder.tvYears.text = item.years
        holder.tvStory.text = item.story
        holder.avatarBg.setBackgroundColor(item.avatarColor)
    }

    override fun getItemCount() = items.size
}
