package com.example.tableviewusingrecyclerview

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView


class SizeRowAdapter(
    private val context: Context,
    private val sizes: List<ProductSize>,
    private val colors: List<ProductColor>,
    private val qtyList: MutableList<SizeColorQty>
) : RecyclerView.Adapter<SizeRowAdapter.VH>() {

    inner class VH(view: android.view.View) : RecyclerView.ViewHolder(view) {
        val txtSizeLabel: TextView = view.findViewById(R.id.txtSizeLabel)
        val qtyRowRV: RecyclerView = view.findViewById(R.id.qtyRowRV)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        return VH(
            LayoutInflater.from(parent.context).inflate(R.layout.item_row_size, parent, false)
        )
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val size = sizes[position]

        holder.txtSizeLabel.text = size.label

        holder.qtyRowRV.layoutManager =
            LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)

        holder.qtyRowRV.adapter =
            QtyRowAdapter(size.id, colors, qtyList)
    }

    override fun getItemCount(): Int = sizes.size
}
