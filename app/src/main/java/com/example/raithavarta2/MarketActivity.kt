package com.example.raithavarta2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MarketActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_market)

        val cropInput =
            findViewById<EditText>(R.id.cropInput)

        val priceText =
            findViewById<TextView>(R.id.priceText)

        val searchButton =
            findViewById<Button>(R.id.searchPriceButton)

        searchButton.setOnClickListener {

            val crop =
                cropInput.text.toString().lowercase()

            when(crop){

                "rice" -> {

                    priceText.text =
                        """
🌾 Rice Market Price

💰 ₹2400 / quintal

📍 Bangalore Market

📈 Demand: High
            """.trimIndent()
                }

                "wheat" -> {

                    priceText.text =
                        """
🌾 Wheat Market Price

💰 ₹2200 / quintal

📍 Delhi Market

📈 Demand: Medium
            """.trimIndent()
                }

                "tomato" -> {

                    priceText.text =
                        """
🍅 Tomato Market Price

💰 ₹1800 / quintal

📍 Mysore Market

📈 Demand: High
            """.trimIndent()
                }

                "onion" -> {

                    priceText.text =
                        """
🧅 Onion Market Price

💰 ₹2600 / quintal

📍 Mumbai Market

📈 Demand: High
            """.trimIndent()
                }

                "potato" -> {

                    priceText.text =
                        """
🥔 Potato Market Price

💰 ₹1500 / quintal

📍 Hassan Market

📈 Demand: Medium
            """.trimIndent()
                }

                "carrot" -> {

                    priceText.text =
                        """
🥕 Carrot Market Price

💰 ₹3200 / quintal

📍 Ooty Market

📈 Demand: High
            """.trimIndent()
                }

                "cabbage" -> {

                    priceText.text =
                        """
🥬 Cabbage Market Price

💰 ₹1700 / quintal

📍 Pune Market

📈 Demand: Medium
            """.trimIndent()
                }

                "beans" -> {

                    priceText.text =
                        """
🫘 Beans Market Price

💰 ₹2800 / quintal

📍 Hyderabad Market

📈 Demand: High
            """.trimIndent()
                }

                "banana" -> {

                    priceText.text =
                        """
🍌 Banana Market Price

💰 ₹3500 / quintal

📍 Kerala Market

📈 Demand: Very High
            """.trimIndent()
                }

                "mango" -> {

                    priceText.text =
                        """
🥭 Mango Market Price

💰 ₹6000 / quintal

📍 Mysore Market

📈 Seasonal Demand: Very High
            """.trimIndent()
                }

                "apple" -> {

                    priceText.text =
                        """
🍎 Apple Market Price

💰 ₹8000 / quintal

📍 Kashmir Market

📈 Demand: High
            """.trimIndent()
                }

                "orange" -> {

                    priceText.text =
                        """
🍊 Orange Market Price

💰 ₹4200 / quintal

📍 Nagpur Market

📈 Demand: High
            """.trimIndent()
                }

                "grapes" -> {

                    priceText.text =
                        """
🍇 Grapes Market Price

💰 ₹5000 / quintal

📍 Nashik Market

📈 Export Demand: High
            """.trimIndent()
                }

                "watermelon" -> {

                    priceText.text =
                        """
🍉 Watermelon Market Price

💰 ₹2000 / quintal

📍 Bangalore Market

📈 Summer Demand: High
            """.trimIndent()
                }

                "papaya" -> {

                    priceText.text =
                        """
🥭 Papaya Market Price

💰 ₹3000 / quintal

📍 Tamil Nadu Market

📈 Demand: Medium
            """.trimIndent()
                }

                "cotton" -> {

                    priceText.text =
                        """
🌿 Cotton Market Price

💰 ₹7200 / quintal

📍 Gujarat Market

📈 Export Demand: High
            """.trimIndent()
                }

                "sugarcane" -> {

                    priceText.text =
                        """
🎋 Sugarcane Market Price

💰 ₹3400 / quintal

📍 Mandya Market

📈 Factory Demand: High
            """.trimIndent()
                }

                else -> {

                    priceText.text =
                        """
❌ Crop data not available

Try searching:

🌾 Rice
🍅 Tomato
🥭 Mango
🍌 Banana
🍎 Apple
🥔 Potato
🧅 Onion
🌿 Cotton
            """.trimIndent()
                }
            }
        }}}