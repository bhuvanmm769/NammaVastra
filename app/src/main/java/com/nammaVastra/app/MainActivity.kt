package com.nammaVastra.app

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val cardTrend = findViewById<CardView>(R.id.cardTrend)
        val cardGallery = findViewById<CardView>(R.id.cardGallery)
        val cardPrice = findViewById<CardView>(R.id.cardPrice)
        val cardStory = findViewById<CardView>(R.id.cardStory)

        cardTrend.setOnClickListener {
            startActivity(Intent(this, TrendBoardActivity::class.java))
        }
        cardGallery.setOnClickListener {
            startActivity(Intent(this, LoomGalleryActivity::class.java))
        }
        cardPrice.setOnClickListener {
            startActivity(Intent(this, PriceCalculatorActivity::class.java))
        }
        cardStory.setOnClickListener {
            startActivity(Intent(this, WeaverStoryActivity::class.java))
        }
    }
}
