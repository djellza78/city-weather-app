package com.example.cityweatherapp.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import com.example.cityweatherapp.CityData
import com.example.cityweatherapp.R

class CityAdapter(context: Context, private val cities: Array<CityData>) :
    ArrayAdapter<CityData>(context, R.layout.city_list_item, cities) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.city_list_item, parent, false)
        val cityData = getItem(position)

        val cityNameTextView: TextView = view.findViewById(R.id.cityNameTextView)
        val countryNameTextView: TextView = view.findViewById(R.id.countryNameTextView)
        val temperatureTextView: TextView = view.findViewById(R.id.temperatureTextView)
        val flagImageView: ImageView = view.findViewById(R.id.flagImageView)

        cityNameTextView.text = cityData?.cityName
        countryNameTextView.text = cityData?.countryName
        temperatureTextView.text = "${cityData?.temperatureCelsius}°C"
        flagImageView.setImageResource(cityData?.imageResId ?: R.drawable.noflag)

        return view
    }
}
