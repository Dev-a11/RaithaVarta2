package com.example.raithavarta2

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        // Bottom Navigation

        val bottomNav =
            findViewById<BottomNavigationView>(R.id.bottomNav)

        bottomNav.setOnItemSelectedListener {

            when (it.itemId) {

                R.id.nav_home -> {

                    true
                }

                R.id.nav_weather -> {

                    startActivity(
                        Intent(
                            this,
                            WeatherActivity::class.java
                        )
                    )

                    true
                }

                R.id.nav_ai -> {

                    startActivity(
                        Intent(
                            this,
                            ChatbotActivity::class.java
                        )
                    )

                    true
                }

                R.id.nav_market -> {

                    startActivity(
                        Intent(
                            this,
                            MarketActivity::class.java
                        )
                    )

                    true
                }

                R.id.nav_profile -> {

                    startActivity(
                        Intent(
                            this,
                            ProfileActivity::class.java
                        )
                    )

                    true
                }

                else -> false
            }
        }

        // Soil Page

        val soilImage =
            findViewById<ImageView>(R.id.soilImage)

        soilImage.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    SoilDetailActivity::class.java
                )
            )
        }

        // Water Page

        val waterImage =
            findViewById<ImageView>(R.id.waterImage)

        waterImage.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    WaterDetailActivity::class.java
                )
            )
        }

        // Organic Page

        val organicImage =
            findViewById<ImageView>(R.id.organicImage)

        organicImage.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    OrganicDetailActivity::class.java
                )
            )
        }
    }
}