package com.example.kotlincrashcourse.weatherapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.kotlincrashcourse.weatherapp.components.WeatherData
import com.example.kotlincrashcourse.weatherapp.repository.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class WeatherViewModel(
    private val repository: WeatherRepository = WeatherRepository(),
) : ViewModel() {
    private val _selectedCity = MutableStateFlow<WeatherData?>(null)
    val selectedCity: StateFlow<WeatherData?> = _selectedCity.asStateFlow()
    val weatherList = repository.getWeatherList()
    val newsList = repository.getNewsList()

    fun selectCity(data: WeatherData) {
        _selectedCity.value = data
    }

    fun deselectCity() {
        _selectedCity.value = null
    }
}
