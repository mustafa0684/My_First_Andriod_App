package com.example.kotlincrashcourse.weatherapp.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun WeatherCarousel(
    weatherList: List<WeatherData>,
    onCardClick: (WeatherData) -> Unit,
) {
    val pagerState = rememberPagerState(pageCount = { weatherList.size })
    HorizontalPager(
        state = pagerState,
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(start = 16.dp, end = 40.dp),
        pageSpacing = 12.dp,
    ) { index ->
        WeatherForecast(
            data = weatherList[index],
            onClick = { onCardClick(weatherList[index]) },
        )
    }
}
