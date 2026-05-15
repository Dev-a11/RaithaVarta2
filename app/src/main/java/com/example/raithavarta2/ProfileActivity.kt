package com.example.raithavarta2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_profile)

        val diseaseButton =
            findViewById<Button>(R.id.diseaseButton)

        diseaseButton.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    DiseaseActivity::class.java
                )
            )
        }
    }
}