package com.example.tableviewusingrecyclerview


data class ProductColor(val id: String, val name: String, val hex: String)
data class ProductSize(val id: String, val label: String)
data class SizeColorQty(val sizeId: String, val colorId: String, var qty: Int = 0)

