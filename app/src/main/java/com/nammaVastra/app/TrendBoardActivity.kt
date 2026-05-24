package com.nammaVastra.app

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

data class TrendItem(val name: String, val palette: String, val tag: String, val bgColor: Int)
data class ColorSwatch(val hex: String, val colorInt: Int)

class TrendBoardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_trend_board)

        supportActionBar?.title = "Trend Board"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val trends = listOf(
            TrendItem("Warm Pastels", "Blush · Cream · Sand", "🔥 Trending", 0xFFD4B896.toInt()),
            TrendItem("Sage & Mint", "Sage · Mint · Fern", "📈 Rising", 0xFFB8C4A8.toInt()),
            TrendItem("Dusky Rose", "Rose · Mauve · Plum", "❤️ Hot", 0xFFC4A8B8.toInt()),
            TrendItem("Ivory & Gold", "Ivory · Champagne · Gold", "✨ Classic", 0xFFD4C896.toInt()),
            TrendItem("Steel Blues", "Slate · Sky · Cobalt", "💙 Modern", 0xFFA8BEC8.toInt()),
            TrendItem("Terracotta", "Clay · Rust · Burnt Orange", "🌿 Artisan", 0xFFC8956A.toInt())
        )

        val rvTrends = findViewById<RecyclerView>(R.id.rvTrends)
        rvTrends.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvTrends.adapter = TrendAdapter(trends)

        val tvMonth = findViewById<TextView>(R.id.tvMonth)
        tvMonth.text = "City Fashion Insights — April 2026"
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
