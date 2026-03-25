package com.example.kotlincrashcourse.weatherapp.repository

import com.example.kotlincrashcourse.R
import com.example.kotlincrashcourse.weatherapp.components.NewsData
import com.example.kotlincrashcourse.weatherapp.components.WeatherData
import com.example.kotlincrashcourse.weatherapp.viewmodel.DetailBoxData
import com.example.kotlincrashcourse.weatherapp.viewmodel.HourlyItemData

class WeatherRepository {
    fun getWeatherList(): List<WeatherData> =
        listOf(
            WeatherData(
                "Chance of rain 60%",
                "Partly Cloudy",
                "Washington DC, USA",
                "72°",
                "0.5",
                "124 mp/h",
                "10%",
            ),
            WeatherData(
                "Chance of rain 10%",
                "Clear Sky",
                "Chennai, India",
                "98°",
                "12.0",
                "12 mp/h",
                "45%",
            ),
            WeatherData(
                "Chance of rain 80%",
                "Thunderstorm",
                "Berlin, Germany",
                "52°",
                "0.2",
                "40 mp/h",
                "90%",
            ),
        )

    fun getNewsList(): List<NewsData> =
        listOf(
            NewsData(
                "Here is what to expect from Tuesday weather forecast",
                "14 mins ago",
                "WC Channel",
                R.drawable.gridlayout,
            ),
            NewsData(
                "India is the best country in the world",
                "1 hour ago",
                "News 24",
                R.drawable.india,
            ),
            NewsData(
                "KTM is the best bike in the world",
                "3 hours ago",
                "Sports news",
                R.drawable.bikes,
            ),
        )

    fun getDetailedItems(city: WeatherData): List<DetailBoxData> =
        listOf(
            DetailBoxData(R.drawable.detail1, city.temperature, "Fahrenheit"),
            DetailBoxData(R.drawable.detail2, city.windSpeed, "Pressure"),
            DetailBoxData(R.drawable.detail3, city.uvIndex, "UV Index"),
            DetailBoxData(R.drawable.detail4, city.humidity, "Humidity"),
        )

    fun getHourlyForecast(): List<HourlyItemData> =
        listOf(
            HourlyItemData("2 PM", R.drawable.image1, "28°"),
            HourlyItemData("3 PM", R.drawable.image2, "27°"),
            HourlyItemData("4 PM", R.drawable.image3, "26°"),
            HourlyItemData("5 PM", R.drawable.image4, "22°"),
            HourlyItemData("6 PM", R.drawable.image5, "25°"),
        )

    fun getWeatherTip(): String = "Its ok to hangout with your friend!"
}
