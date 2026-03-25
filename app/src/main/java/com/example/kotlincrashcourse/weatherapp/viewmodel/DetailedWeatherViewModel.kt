package com.example.kotlincrashcourse.weatherapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.kotlincrashcourse.weatherapp.components.WeatherData
import com.example.kotlincrashcourse.weatherapp.repository.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

data class DetailedWeatherUiState(
    val selectedCity: WeatherData? = null,
    val hourlyForecast: List<HourlyItemData> = emptyList(),
    val detailItems: List<DetailBoxData> = emptyList(),
    val tipMessage: String = "",
)

data class HourlyItemData(
    val time: String,
    val icon: Int,
    val temp: String,
)

data class DetailBoxData(
    val icon: Int,
    val value: String,
    val label: String,
)

class DetailedWeatherViewModel(
    private val repository: WeatherRepository = WeatherRepository(),
) : ViewModel() {
    private val _uiState = MutableStateFlow(DetailedWeatherUiState())
    val uiState = _uiState.asStateFlow()

    fun updateDetailedData(city: WeatherData) {
        _uiState.value =
            DetailedWeatherUiState(
                selectedCity = city,
                hourlyForecast = repository.getHourlyForecast(),
                detailItems = repository.getDetailedItems(city),
                tipMessage = repository.getWeatherTip(),
            )
    }
}
