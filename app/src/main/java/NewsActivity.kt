package com.example.raithavarta2

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class NewsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_news)

        val newsText = findViewById<TextView>(R.id.newsText)

        newsText.text = """
🌾 Agriculture News

📰 Government announces new farmer schemes.

🌦️ Rain expected in Karnataka this week.

🌱 Experts suggest crop rotation for better soil.

🚜 Modern farming equipment subsidies increased.

🌿 Organic farming demand rising in India.
        """.trimIndent()
    }
}