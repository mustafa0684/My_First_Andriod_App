package com.example.kotlincrashcourse.weatherapp.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kotlincrashcourse.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherTopBar(onMenuClick: () -> Unit) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                "Berlin, Germany",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily.SansSerif,
            )
        },
        navigationIcon = {
            IconButton(onClick = onMenuClick) {
                Image(
                    painter = painterResource(id = R.drawable.leftbar),
                    contentDescription = "left bar",
                    modifier =
                        Modifier
                            .padding(start = 5.dp)
                            .size(50.dp),
                )
            }
        },
        actions = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                modifier =
                    Modifier
                        .padding(16.dp)
                        .size(40.dp),
            )
        },
    )
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
fun WeatherTopBarPreview() {
    WeatherTopBar(onMenuClick = {})
}
