package com.example.lab05

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView

class DetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        val imgDetail: ImageView = findViewById(R.id.imgDetail)
        val txtNameDetail: TextView = findViewById(R.id.txtNameDetail)
        val txtPriceDetail: TextView = findViewById(R.id.txtPriceDetail)

        val image = intent.getIntExtra("image", 0)
        val name = intent.getStringExtra("name")
        val price = intent.getStringExtra("price")

        imgDetail.setImageResource(image)
        txtNameDetail.text = name
        txtPriceDetail.text = price
    }
}
