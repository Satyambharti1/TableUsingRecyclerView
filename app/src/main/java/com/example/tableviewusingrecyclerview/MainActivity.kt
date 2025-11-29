package com.example.tableviewusingrecyclerview

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var colorHeaderRV: RecyclerView
    private lateinit var sizeRowsRV: RecyclerView

    private lateinit var colors: List<ProductColor>
    private lateinit var sizes: List<ProductSize>

    private val qtyList = mutableListOf<SizeColorQty>()

    // Main table rows (size + color qty list)
    private lateinit var rowList: MutableList<SizeColorQty>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        colorHeaderRV = findViewById(R.id.colorHeaderRV)
        sizeRowsRV = findViewById(R.id.sizeRowsRV)

        loadSampleData()   // later replace with DB
        initQtyGrid()      // create empty qty grid
        setupHeader()
        setupSizeRows()
    }

    private fun loadSampleData() {
        colors = listOf(
            ProductColor("1", "BRN", "#A97458"),
            ProductColor("2", "TAN", "#C9B09A"),
            ProductColor("3", "RED", "#C84747"),
            ProductColor("4", "BLK", "#2D2D2D")
        )

        sizes = listOf(
            ProductSize("s1", "6X8"),
            ProductSize("s2", "6X10"),
            ProductSize("s3", "7X10"),
            ProductSize("s4", "8X10")
        )
    }
    private fun initQtyGrid() {
        qtyList.clear()
        for (s in sizes) {
            for (c in colors) {
                qtyList.add(SizeColorQty(s.id, c.id, 0))
            }
        }
    }

    private fun setupHeader() {
        colorHeaderRV.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        colorHeaderRV.adapter = ColorHeaderAdapter(colors)
    }

    private fun setupSizeRows() {
        sizeRowsRV.layoutManager = LinearLayoutManager(this)
        sizeRowsRV.adapter = SizeRowAdapter(this, sizes, colors, qtyList)
    }

}