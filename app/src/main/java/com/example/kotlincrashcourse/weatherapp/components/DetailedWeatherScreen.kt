package com.example.kotlincrashcourse.weatherapp.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kotlincrashcourse.R
import com.example.kotlincrashcourse.weatherapp.viewmodel.DetailBoxData
import com.example.kotlincrashcourse.weatherapp.viewmodel.DetailedWeatherUiState
import com.example.kotlincrashcourse.weatherapp.viewmodel.HourlyItemData

@Composable
fun DetailedWeatherScreen(
    uiState: DetailedWeatherUiState,
    onBackClick: () -> Unit,
) {
    val data = uiState.selectedCity ?: return
    val localDensity = LocalDensity.current
    var parentHeight by remember { mutableStateOf(0.dp) }
    var childHeight by remember { mutableStateOf(0.dp) }

    LazyColumn(modifier = Modifier.background(Color(0xFFF2F2F2))) {
        item {
            Box(modifier = Modifier.fillMaxWidth()) {
                Box(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .height(parentHeight - (childHeight / 2))
                            .clip(RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp))
                            .background(data.backgroundColor),
                )
                Column(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .onGloballyPositioned { coordinates ->
                                parentHeight = with(localDensity) { coordinates.size.height.toDp() }
                            },
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Row(
                        modifier =
                            Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        IconButton(onClick = onBackClick, modifier = Modifier.size(48.dp)) {
                            Image(
                                painterResource(id = R.drawable.backbutton),
                                "Back",
                                modifier = Modifier.size(24.dp),
                            )
                        }
                        Text(
                            data.location,
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                        )
                        Icon(
                            Icons.Default.MoreVert,
                            "Options",
                            modifier = Modifier.size(24.dp),
                            tint = Color.White,
                        )
                    }
                    Image(
                        painterResource(id = R.drawable.weatherimage),
                        null,
                        Modifier.size(130.dp),
                    )
                    Text(
                        data.condition,
                        color = Color.White,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        "Tuesday, 24 August 2020",
                        color = Color.White.copy(alpha = 0.8f),
                        fontSize = 14.sp,
                    )
                    Column(
                        modifier =
                            Modifier
                                .fillMaxWidth()
                                .onGloballyPositioned { coordinates ->
                                    childHeight =
                                        with(localDensity) { coordinates.size.height.toDp() }
                                }.padding(horizontal = 20.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .background(Color.White)
                                .padding(30.dp),
                    ) {
                        Row(
                            modifier =
                                Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 15.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Text("Yesterday", color = Color.Gray)
                            Text("Today", color = Color(0xFF3C6FD1), fontWeight = FontWeight.Bold)
                            Text("Tomorrow", color = Color.Gray)
                        }
                        HourlyForecastRow(uiState.hourlyForecast)
                    }
                }
            }
        }
        item {
            Column(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp),
            ) {
                Text("Details", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
                Spacer(modifier = Modifier.height(16.dp))
                uiState.detailItems.chunked(2).forEach { rowItems ->
                    Row(modifier = Modifier.fillMaxWidth()) {
                        rowItems.forEachIndexed { index, item ->
                            DetailItem(item.icon, item.value, item.label, Modifier.weight(1f))
                            if (index == 0) Spacer(modifier = Modifier.width(16.dp))
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }
                Text(
                    "Tips",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(top = 20.dp),
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(15.dp))
                            .background(Color.White)
                            .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Image(
                        painterResource(id = R.drawable.image1),
                        null,
                        modifier = Modifier.size(25.dp),
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(uiState.tipMessage, fontSize = 15.sp, color = Color.DarkGray)
                }
                Spacer(modifier = Modifier.height(400.dp))
            }
        }
    }
}

@Composable
fun HourlyForecastRow(items: List<HourlyItemData>) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        items.forEach { item ->
            HourlyItem(item.time, item.icon, item.temp)
        }
    }
}

@Composable
fun HourlyItem(
    time: String,
    imageRes: Int,
    temp: String,
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(time, color = Color.Gray, fontSize = 12.sp)
        Image(
            painterResource(id = imageRes),
            null,
            modifier =
                Modifier
                    .size(28.dp)
                    .padding(vertical = 4.dp),
        )
        Text(temp, fontWeight = FontWeight.Bold, fontSize = 15.sp)
    }
}

@Composable
fun DetailItem(
    imageRes: Int,
    value: String,
    label: String,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier =
            modifier
                .aspectRatio(1.5f)
                .clip(RoundedCornerShape(30.dp))
                .background(Color.White)
                .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start,
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = null,
            modifier = Modifier.size(40.dp),
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column(
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                value,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
            )
            Text(
                label,
                fontSize = 14.sp,
                color = Color.Gray,
            )
        }
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun DetailedWeatherScreenPreview() {
    DetailedWeatherScreen(
        onBackClick = {},
        uiState =
            DetailedWeatherUiState(
                selectedCity =
                    WeatherData(
                        "Chance of rain 60%",
                        "Partly Cloudy",
                        "Washington DC, USA",
                        "72°",
                        "0.5",
                        "124 mp/h",
                        "10%",
                    ),
                hourlyForecast =
                    listOf(
                        HourlyItemData("2 PM", R.drawable.image1, "28°"),
                        HourlyItemData("3 PM", R.drawable.image2, "27°"),
                        HourlyItemData("4 PM", R.drawable.image3, "26°"),
                        HourlyItemData("5 PM", R.drawable.image4, "22°"),
                        HourlyItemData("6 PM", R.drawable.image5, "25°"),
                    ),
                detailItems =
                    listOf(
                        DetailBoxData(R.drawable.detail1, "28°", "Fahrenheit"),
                        DetailBoxData(R.drawable.detail2, "12 mp/h", "Pressure"),
                        DetailBoxData(R.drawable.detail3, "90%", "UV Index"),
                        DetailBoxData(R.drawable.detail4, "45%", "Humidity"),
                    ),
                tipMessage = "Its ok to hangout with your friend!",
            ),
    )
}
