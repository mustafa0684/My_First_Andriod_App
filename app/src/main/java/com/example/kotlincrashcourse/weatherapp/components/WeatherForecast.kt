package com.example.kotlincrashcourse.weatherapp.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kotlincrashcourse.R

data class WeatherData(
    val rainChance: String,
    val condition: String,
    val location: String,
    val temperature: String,
    val uvIndex: String,
    val windSpeed: String,
    val humidity: String,
    val backgroundColor: Color = Color(0xFF3C6FD1),
)

@Composable
fun WeatherForecast(
    data: WeatherData,
    onClick: () -> Unit,
) {
    Box(
        modifier =
            Modifier
                .fillMaxWidth()
                .padding(vertical = 11.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(data.backgroundColor)
                .clickable { onClick() },
    ) {
        Column(modifier = Modifier.padding(top = 34.dp, start = 22.dp))
        {
            Text(
                data.rainChance,
                fontSize = 16.sp,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                data.condition,
                fontSize = 24.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(25.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.LocationOn,
                    "Location",
                    tint = Color.White,
                    modifier = Modifier.size(20.dp),
                )
                Spacer(modifier = Modifier.width(7.dp))
                Text(data.location, fontSize = 16.sp, color = Color.White)
            }
            Spacer(modifier = Modifier.height(25.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(bottom = 20.dp),
            ) {
                Text(
                    data.temperature,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    fontSize = 24.sp,
                )
                Text("F", fontSize = 15.sp, color = Color.White)
                Spacer(modifier = Modifier.width(30.dp))
                WeatherDetailItem(R.drawable.cloud, data.humidity)
                WeatherDetailItem(R.drawable.sun, data.uvIndex)
                WeatherDetailItem(R.drawable.wind, data.windSpeed)
            }
        }
        Image(
            painter = painterResource(id = R.drawable.suncloud),
            contentDescription = "Weather Image",
            modifier = Modifier.size(150.dp).align(Alignment.TopEnd)
                    .padding(top = 10.dp, end = 10.dp),
        )
    }
}
@Composable
fun WeatherDetailItem(
    icon: Int,
    value: String,
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(end = 20.dp),
    ) {
        Image(
            painterResource(icon),
            null,
            modifier = Modifier.size(20.dp),
        )
        Spacer(modifier = Modifier.width(5.dp))
        Text(
            value,
            fontSize = 15.sp,
            color = Color.White,
            fontWeight = FontWeight.SemiBold,
        )
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun WeatherForecastPreview() {
    WeatherForecast(onClick = {},
        data = WeatherData(
            "Chance of rain 60%",
            "Partly Cloudy",
            "Washington DC, USA",
            "72°",
            "0.5",
            "124 mp/h",
            "10%"))
}
