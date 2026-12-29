package com.example.hw_4

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AnimeAdapter(private var items: List<Anime>) :
    RecyclerView.Adapter<AnimeAdapter.AnimeHolder>() {

    private val avatarColors = intArrayOf(
        0xFF6C4AB6.toInt(), 0xFFFF5C8A.toInt(), 0xFF3D9BE9.toInt(),
        0xFFF2A93B.toInt(), 0xFF2FB96B.toInt(), 0xFFE8442E.toInt()
    )

    class AnimeHolder(view: View) : RecyclerView.ViewHolder(view) {
        val avatar: TextView = view.findViewById(R.id.avatar)
        val title: TextView = view.findViewById(R.id.itemTitle)
        val date: TextView = view.findViewById(R.id.itemDate)
        val idChip: TextView = view.findViewById(R.id.itemId)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnimeHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_anime, parent, false)
        return AnimeHolder(view)
    }

    override fun onBindViewHolder(holder: AnimeHolder, position: Int) {
        val item = items[position]
        holder.title.text = item.title
        holder.date.text = "Дата ${AnimeData.formatDate(item.date)}"
        holder.idChip.text = "#%02d".format(item.id)
        holder.avatar.text = item.title.first().toString()
        holder.avatar.backgroundTintList =
            ColorStateList.valueOf(avatarColors[item.id % avatarColors.size])
    }

    override fun getItemCount(): Int = items.size

    fun updateItems(newItems: List<Anime>) {
        items = newItems
        notifyDataSetChanged()
    }
}