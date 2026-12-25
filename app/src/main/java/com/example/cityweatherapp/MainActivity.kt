package com.example.cityweatherapp

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.example.cityweatherapp.CityData
import com.example.cityweatherapp.R
import com.example.cityweatherapp.adapters.CityAdapter
import java.io.Serializable

class MainActivity : AppCompatActivity() {

    private val cities = arrayOf(
        CityData("New York City", "New York", "USA", 13.0, R.drawable.usa),
        CityData("Tokyo", "", "Japan", 17.0, R.drawable.japan),
        CityData("Sydney", "", "Australia", 22.0, R.drawable.australia),
        CityData("Mexico City", "", "Mexico", 18.0, R.drawable.mexico),
        CityData("Paris", "", "France", 12.0, R.drawable.france),
        CityData("Rio de Janeiro", "", "Brazil", 24.0, R.drawable.brazil),
        CityData("Moscow", "", "Russia", 5.0, R.drawable.russia),
        CityData("Cape Town", "", "South Africa", 18.0, R.drawable.africa),
        CityData("Mumbai", "", "India", 28.0, R.drawable.india),
        CityData("Beijing", "", "China", 12.0, R.drawable.china),
        CityData("Buenos Aires", "", "Argentina", 20.0, R.drawable.argentina),
        CityData("London", "", "United Kingdom", 11.0, R.drawable.uk),
        CityData("Istanbul", "", "Turkey", 15.0, R.drawable.turkey),
        CityData("Cairo", "", "Egypt", 25.0, R.drawable.egypt),
        CityData("Toronto", "", "Canada", 8.0, R.drawable.canada),
        CityData("Dubai", "", "United Arab Emirates", 30.0, R.drawable.uae),
        CityData("Seoul", "", "South Korea", 14.0, R.drawable.korea),
        CityData("Los Angeles", "California", "USA", 20.0, R.drawable.usa),
        CityData("Prishtina", "", "Kosova", 10.0, R.drawable.kosova),
        CityData("Rome", "", "Italy", 16.0, R.drawable.italy)

    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listView: ListView = findViewById(R.id.listView)
        val adapter = CityAdapter(this, cities)
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val selectedCity = cities[position]
            navigateToCityDetails(selectedCity)
        }
    }

    private fun navigateToCityDetails(city: CityData) {
        val intent = Intent(this, CityDetailsActivity::class.java)
        intent.putExtra("cityData", city)
        startActivity(intent)
    }

}
