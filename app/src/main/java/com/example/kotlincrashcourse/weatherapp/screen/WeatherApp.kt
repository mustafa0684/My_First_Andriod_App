package com.example.kotlincrashcourse.weatherapp.screen

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.kotlincrashcourse.weatherapp.components.DetailedWeatherScreen
import com.example.kotlincrashcourse.weatherapp.components.NavigationDrawerWrapper
import com.example.kotlincrashcourse.weatherapp.components.WeatherCarousel
import com.example.kotlincrashcourse.weatherapp.components.WeatherTopBar
import com.example.kotlincrashcourse.weatherapp.components.newsFeedItems
import com.example.kotlincrashcourse.weatherapp.viewmodel.DetailedWeatherViewModel
import com.example.kotlincrashcourse.weatherapp.viewmodel.WeatherViewModel
import kotlinx.coroutines.launch

@Composable
fun WeatherApp(
    viewModel: WeatherViewModel = viewModel(),
    detailedViewModel: DetailedWeatherViewModel = viewModel(),
) {
    val selectedCity by viewModel.selectedCity.collectAsStateWithLifecycle()
    val detailedUiState by detailedViewModel.uiState.collectAsStateWithLifecycle()

    if (selectedCity == null) {
        NavigationDrawerWrapper { drawerState, scope ->
            Scaffold(
                topBar = { WeatherTopBar(onMenuClick = { scope.launch { drawerState.open() } }) },
            ) { innerPadding ->
                LazyColumn(modifier = Modifier.padding(innerPadding)) {
                    item {
                        WeatherCarousel(
                            weatherList = viewModel.weatherList,
                            onCardClick = { city ->
                                detailedViewModel.updateDetailedData(city)
                                viewModel.selectCity(city)
                            },
                        )
                        Text(
                            "News",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(top = 20.dp, start = 24.dp, bottom = 4.dp),
                        )
                    }
                    newsFeedItems(newsList = viewModel.newsList)
                }
            }
        }
    } else {
        DetailedWeatherScreen(
            uiState = detailedUiState,
            onBackClick = { viewModel.deselectCity() },
        )
    }
}
