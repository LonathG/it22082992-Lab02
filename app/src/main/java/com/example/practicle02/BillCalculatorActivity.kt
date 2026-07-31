package com.example.practicle02

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

class BillCalculatorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_bill_calculator)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etUnits = findViewById<EditText>(R.id.etUnits)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnCalculate.setOnClickListener {
            val inputText = etUnits.text.toString().trim()

            if (inputText.isNotEmpty()) {
                val units = inputText.toDoubleOrNull() ?: 0.0

                // Rates from image specs
                val fixedCharge = 150.0
                val unitCost = 29.0
                val vatRate = 0.15

                // Formula: Bill = Fixed Charge + Energy Charge + Service Charge + VAT
                val energyCharge = units * unitCost
                val serviceCharge = 0.0
                val subtotal = fixedCharge + energyCharge + serviceCharge
                val vat = subtotal * vatRate
                val totalBill = subtotal + vat

                tvResult.text = String.format(Locale.getDefault(), "Electricity Bill: %.2f LKR", totalBill)
            } else {
                Toast.makeText(this, "Please enter the number of units", Toast.LENGTH_SHORT).show()
            }
        }
    }
}