package com.example.tableviewusingrecyclerview

import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import androidx.recyclerview.widget.RecyclerView


class QtyRowAdapter(
    private val sizeId: String,
    private val colors: List<ProductColor>,
    private val qtyList: MutableList<SizeColorQty>
) : RecyclerView.Adapter<QtyRowAdapter.VH>() {

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        val edtQty: EditText = view.findViewById(R.id.edtQty)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_color_qty, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val color = colors[position]

        val model = qtyList.first { it.sizeId == sizeId && it.colorId == color.id }

        // Remove old watcher
        val old = holder.edtQty.getTag(R.id.tag_text_watcher) as? TextWatcher
        old?.let { holder.edtQty.removeTextChangedListener(it) }

        holder.edtQty.setText(if (model.qty == 0) "" else model.qty.toString())

        val w = object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                model.qty = s?.toString()?.toIntOrNull() ?: 0
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        }

        holder.edtQty.addTextChangedListener(w)
        holder.edtQty.setTag(R.id.tag_text_watcher, w)
    }

    override fun getItemCount(): Int = colors.size
}
