package com.example.lab05

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var products: List<Product>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        products = listOf(
            Product(R.drawable.img1, "Desen A-1", "3500 RON"),
            Product(R.drawable.img2, "Desen A-2", "150 RON"),
            Product(R.drawable.img3, "Desen A-3", "800 RON")
        )

        val adapter = ProductAdapter(this, products)
        recyclerView.adapter = adapter
    }
}
