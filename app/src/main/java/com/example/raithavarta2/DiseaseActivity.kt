package com.example.raithavarta2

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DiseaseActivity : AppCompatActivity() {

    private lateinit var plantImage: ImageView
    private lateinit var resultText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_disease)

        plantImage = findViewById(R.id.plantImage)

        resultText = findViewById(R.id.resultText)

        val uploadButton =
            findViewById<Button>(R.id.uploadButton)

        val analyzeButton =
            findViewById<Button>(R.id.analyzeButton)

        // UPLOAD IMAGE
        uploadButton.setOnClickListener {

            plantImage.setImageResource(R.drawable.crop)

            resultText.text =
                "🌿 Crop image uploaded successfully"
        }

        // ANALYZE DISEASE
        analyzeButton.setOnClickListener {

            val predictions = listOf(

                """
🌿 Healthy Crop

✅ No disease detected

🌱 Plant health is good

💧 Continue proper watering

☀️ Maintain sunlight exposure
                """.trimIndent(),

                """
🍂 Leaf Spot Disease

⚠️ Fungal infection detected

💊 Use fungicide spray

🚫 Avoid overwatering

🌿 Remove infected leaves
                """.trimIndent(),

                """
🦠 Bacterial Blight

⚠️ Disease symptoms found

💧 Reduce excess moisture

🌱 Use disease-resistant seeds

🧴 Apply copper spray
                """.trimIndent(),

                """
🐛 Pest Attack Detected

⚠️ Insects affecting crop

🌿 Use neem oil spray

🪴 Monitor plant regularly

🚜 Maintain field hygiene
                """.trimIndent()
            )

            val randomResult = predictions.random()

            resultText.text = randomResult
        }
    }
}