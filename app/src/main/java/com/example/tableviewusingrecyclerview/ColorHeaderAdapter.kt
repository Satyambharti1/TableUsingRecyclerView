package com.example.tableviewusingrecyclerview

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView


class ColorHeaderAdapter(
    private val colors: List<ProductColor>
) : RecyclerView.Adapter<ColorHeaderAdapter.VH>() {

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        val txtName: TextView = view.findViewById(R.id.txtColorHeaderName)
        val swatch: View = view.findViewById(R.id.viewColorHeaderSwatch)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        return VH(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.color_header_item, parent, false)
        )
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val c = colors[position]
        holder.txtName.text = c.name
        try {
            holder.swatch.setBackgroundColor(Color.parseColor(c.hex))
        } catch (_: Exception) {
            holder.swatch.setBackgroundColor(Color.LTGRAY)
        }
    }

    override fun getItemCount(): Int = colors.size
}
