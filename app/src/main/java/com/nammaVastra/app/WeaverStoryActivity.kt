package com.nammaVastra.app

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

data class WeaverStory(
    val name: String,
    val location: String,
    val years: String,
    val story: String,
    val initials: String,
    val avatarColor: Int
)

class WeaverStoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_weaver_story)

        supportActionBar?.title = "Weaver's Stories"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val stories = listOf(
            WeaverStory(
                "Rathnamma Devi",
                "Ilkal, Karnataka",
                "30 years weaving",
                "My mother taught me the kasuti patterns. Each saree takes three weeks to finish. The borders tell stories of our village festivals — something no machine can replicate. I use natural indigo and turmeric dyes passed down from my grandmother.",
                "RD",
                0xFFC4956A.toInt()
            ),
            WeaverStory(
                "Venkateshappa",
                "Molakalmuru, Karnataka",
                "22 years weaving",
                "Molakalmuru silk is known for its unique zari work. I learned from my father at age 12. Every pattern I weave is a prayer. My family has woven sarees for four generations and each piece carries the soul of our craft.",
                "VK",
                0xFF8B5E3C.toInt()
            ),
            WeaverStory(
                "Savithri Bai",
                "Ilkal, Karnataka",
                "18 years weaving",
                "The Ilkal saree is unique because of its 'Rumal' pallu technique. I specialise in wedding sarees with traditional temple border designs. City boutiques have started recognising our work and that gives me great pride.",
                "SB",
                0xFF6B8060.toInt()
            ),
            WeaverStory(
                "Manjunath Weavers",
                "Molakalmuru, Karnataka",
                "35 years weaving",
                "Our cooperative has 12 weavers. We produce fine pure-silk sarees using fly-shuttle looms. The Geographical Indication tag for Molakalmuru silk is our greatest achievement. Quality over quantity — always.",
                "MW",
                0xFF805060.toInt()
            )
        )

        val rv = findViewById<RecyclerView>(R.id.rvStories)
        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = StoryAdapter(stories)
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
