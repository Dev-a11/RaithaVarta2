package com.example.raithavarta2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import okhttp3.*
import org.json.JSONObject
import java.io.IOException

class WeatherActivity : AppCompatActivity() {

    private lateinit var cityInput: EditText
    private lateinit var searchButton: Button
    private lateinit var weatherText: TextView

    private val client = OkHttpClient()

    // YOUR WEATHER API KEY
    private val apiKey = "fef30500b159d9e648f9cfc152a93db1"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_weather)

        cityInput = findViewById(R.id.cityInput)
        searchButton = findViewById(R.id.searchButton)
        weatherText = findViewById(R.id.weatherText)

        searchButton.setOnClickListener {

            val city = cityInput.text.toString().trim()

            if (city.isNotEmpty()) {
                getWeather(city)
            } else {
                weatherText.text = "Please enter city name"
            }
        }
    }

    private fun getWeather(city: String) {

        val url =
            "https://api.openweathermap.org/data/2.5/weather?q=$city&appid=$apiKey&units=metric"

        val request = Request.Builder()
            .url(url)
            .build()

        client.newCall(request).enqueue(object : Callback {

            override fun onFailure(call: Call, e: IOException) {

                runOnUiThread {
                    weatherText.text = "Failed: ${e.message}"
                }
            }

            override fun onResponse(call: Call, response: Response) {

                val responseData = response.body?.string()

                if (responseData != null) {

                    try {

                        val jsonObject = JSONObject(responseData)

                        // CHECK IF CITY NOT FOUND
                        if (jsonObject.has("cod")) {

                            val code = jsonObject.getString("cod")

                            if (code != "200") {

                                runOnUiThread {
                                    weatherText.text = "City not found"
                                }

                                return
                            }
                        }

                        val main = jsonObject.getJSONObject("main")

                        val temperature =
                            main.getDouble("temp")

                        val humidity =
                            main.getInt("humidity")

                        val weatherArray =
                            jsonObject.getJSONArray("weather")

                        val condition =
                            weatherArray
                                .getJSONObject(0)
                                .getString("main")

                        runOnUiThread {

                            weatherText.text =
                                """
                                🌍 City: $city
                                
                                🌡 Temperature: $temperature °C
                                
                                💧 Humidity: $humidity%
                                
                                ☁ Condition: $condition
                                """.trimIndent()
                        }

                    } catch (e: Exception) {

                        runOnUiThread {
                            weatherText.text =
                                "Error: ${e.message}"
                        }
                    }
                }
            }
        })
    }
}