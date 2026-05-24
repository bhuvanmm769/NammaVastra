package com.nammaVastra.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

data class SareeItem(
    val title: String,
    val origin: String,
    val material: String,
    val price: String,
    val bgColor: Int,
    val weaverPhone: String
)

class LoomGalleryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_loom_gallery)

        supportActionBar?.title = "Loom Gallery"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val sarees = listOf(
            SareeItem("Kasuti Silk", "Ilkal, Karnataka", "Pure Silk", "₹4,500", 0xFFC8A882.toInt(), "9876543210"),
            SareeItem("Checked Cotton", "Molakalmuru", "Cotton", "₹2,200", 0xFFA8B882.toInt(), "9876543211"),
            SareeItem("Festival Silk", "Ilkal, Karnataka", "Silk-Cotton", "₹6,800", 0xFFB882C8.toInt(), "9876543212"),
            SareeItem("Everyday Wear", "Molakalmuru", "Pure Silk", "₹3,100", 0xFF82B8C8.toInt(), "9876543213"),
            SareeItem("Bridal Border", "Ilkal, Karnataka", "Pure Silk", "₹9,200", 0xFFD4A882.toInt(), "9876543214"),
            SareeItem("Light Summer", "Molakalmuru", "Cotton-Linen", "₹1,800", 0xFF82C8A8.toInt(), "9876543215")
        )

        val rv = findViewById<RecyclerView>(R.id.rvGallery)
        rv.layoutManager = GridLayoutManager(this, 2)
        rv.adapter = GalleryAdapter(sarees) { phone ->
            openWhatsApp(phone)
        }
    }

    private fun openWhatsApp(phone: String) {
        try {
            val url = "https://api.whatsapp.com/send?phone=91$phone&text=Hello, I am interested in your saree from Namma-Vastra."
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "WhatsApp not installed", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
