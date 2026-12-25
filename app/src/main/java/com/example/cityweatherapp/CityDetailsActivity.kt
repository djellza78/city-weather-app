package com.example.cityweatherapp

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.cityweatherapp.CityData
import com.example.cityweatherapp.R

class CityDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_city_details)

        val cityData = intent.getSerializableExtra("cityData") as? CityData
        cityData?.let { displayCityDetails(it) }
    }

    private fun displayCityDetails(cityData: CityData) {
        supportActionBar?.title = cityData.cityName

        val flagImageView: ImageView = findViewById(R.id.flagImageView)
        flagImageView.setImageResource(cityData.imageResId)

        val cityNameTextView: TextView = findViewById(R.id.cityNameTextView)
        cityNameTextView.text = cityData.cityName

        val countryNameTextView: TextView = findViewById(R.id.countryNameTextView)
        countryNameTextView.text = cityData.countryName

        val temperatureTextView: TextView = findViewById(R.id.temperatureTextView)
        temperatureTextView.text = getString(R.string.temperature_format, cityData.temperatureCelsius)

        val convertButton: Button = findViewById(R.id.convertButton)
        val fahrenheitTextView: TextView = findViewById(R.id.fahrenheitTextView)

        convertButton.setOnClickListener {
            val fahrenheitTemperature = convertCelsiusToFahrenheit(cityData.temperatureCelsius)
            fahrenheitTextView.text = getString(R.string.fahrenheit_format, fahrenheitTemperature)
        }
    }

    private fun convertCelsiusToFahrenheit(celsius: Double): Double {
        return (celsius * 9 / 5) + 32
    }
}
