package com.nammaVastra.app

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat
import java.util.Locale

class PriceCalculatorActivity : AppCompatActivity() {

    private lateinit var etSilk: EditText
    private lateinit var etCotton: EditText
    private lateinit var etHours: EditText
    private lateinit var tvRetailPrice: TextView
    private lateinit var tvLaborCost: TextView
    private lateinit var tvMaterialCost: TextView
    private lateinit var tvProfit: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_price_calculator)

        supportActionBar?.title = "Fair Price Calculator"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        etSilk = findViewById(R.id.etSilkCost)
        etCotton = findViewById(R.id.etCottonCost)
        etHours = findViewById(R.id.etHours)
        tvRetailPrice = findViewById(R.id.tvRetailPrice)
        tvLaborCost = findViewById(R.id.tvLaborCost)
        tvMaterialCost = findViewById(R.id.tvMaterialCost)
        tvProfit = findViewById(R.id.tvProfit)

        // Set default values
        etSilk.setText("1200")
        etCotton.setText("300")
        etHours.setText("18")
        calculatePrice()

        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { calculatePrice() }
        }
        etSilk.addTextChangedListener(watcher)
        etCotton.addTextChangedListener(watcher)
        etHours.addTextChangedListener(watcher)
    }

    private fun calculatePrice() {
        val silk = etSilk.text.toString().toDoubleOrNull() ?: 0.0
        val cotton = etCotton.text.toString().toDoubleOrNull() ?: 0.0
        val hours = etHours.text.toString().toDoubleOrNull() ?: 0.0

        val material = silk + cotton
        val labor = hours * 80.0
        val subtotal = material + labor
        val retail = (subtotal * 1.8).toLong()
        val profit = retail - subtotal.toLong()

        val fmt = NumberFormat.getNumberInstance(Locale("en", "IN"))

        tvMaterialCost.text = "₹${fmt.format(material.toLong())}"
        tvLaborCost.text = "₹${fmt.format(labor.toLong())}"
        tvRetailPrice.text = "₹${fmt.format(retail)}"
        tvProfit.text = "₹${fmt.format(profit)} profit"
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
