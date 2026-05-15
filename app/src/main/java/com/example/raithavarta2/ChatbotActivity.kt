package com.example.raithavarta2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ChatbotActivity : AppCompatActivity() {

    private lateinit var questionInput: EditText
    private lateinit var answerText: TextView
    private lateinit var askButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_chatbot)

        questionInput =
            findViewById(R.id.userQuestion)

        answerText =
            findViewById(R.id.answerText)

        askButton =
            findViewById(R.id.askButton)

        askButton.setOnClickListener {

            val question =
                questionInput.text.toString().lowercase()

            val answer = when {

                question.contains("mango") ->
                    "🥭 Mango grows best in warm climate with good sunlight. Water regularly and use organic compost."

                question.contains("rice") ->
                    "🌾 Rice requires wet soil and warm weather. Maintain proper irrigation."

                question.contains("wheat") ->
                    "🌱 Wheat grows well in cool climate and fertile soil."

                question.contains("tomato") ->
                    "🍅 Tomato plants need sunlight, regular watering and well-drained soil."

                question.contains("cotton") ->
                    "🌿 Cotton grows best in black soil and moderate rainfall."

                question.contains("fertilizer") ->
                    "🧪 Use organic fertilizers for better soil health and crop quality."

                question.contains("pesticide") ->
                    "🐛 Use pesticides carefully and only when necessary."

                question.contains("water") ->
                    "💧 Drip irrigation helps save water efficiently."

                question.contains("soil") ->
                    "🌱 Healthy soil improves crop yield and plant growth."

                question.contains("tractor") ->
                    "🚜 Modern tractors improve farming efficiency."

                question.contains("market") ->
                    "📈 Check local mandi prices before selling crops."

                question.contains("weather") ->
                    "☁️ Monitor weather regularly for better farming decisions."

                question.contains("hello") ->
                    "👋 Hello Farmer! How can I help you today?"

                question.contains("hi") ->
                    "😊 Hi! Ask me anything about farming."

                else ->
                    "🤖 Sorry, I am still learning agriculture knowledge."
            }

            answerText.text = answer
        }
    }
}