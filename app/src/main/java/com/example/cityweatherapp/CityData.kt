package com.example.cityweatherapp

import java.io.Serializable

data class CityData(
    val cityName: String,
    val stateName: String,
    val countryName: String,
    val temperatureCelsius: Double,
    val imageResId: Int
) : Serializable
