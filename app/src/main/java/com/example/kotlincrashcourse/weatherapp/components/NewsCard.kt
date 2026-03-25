package com.example.kotlincrashcourse.weatherapp.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kotlincrashcourse.R

data class NewsData(
    val title: String,
    val time: String,
    val channel: String,
    val imageRes: Int,
)

@Composable
fun NewsCard(data: NewsData) {
    Column(
        modifier =
            Modifier
                .fillMaxWidth()
                .padding(vertical = 11.dp, horizontal = 16.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(Color.White)
                .border(
                    1.dp,
                    Color.LightGray.copy(alpha = 0.5f),
                    RoundedCornerShape(20.dp),
                ),
    )
    {
        Image(
            painter = painterResource(data.imageRes),
            contentDescription = "News Image",
            modifier = Modifier.fillMaxWidth().height(150.dp),
            contentScale = ContentScale.Crop,
        )
        Text(
            data.title,
            maxLines = 2,
            minLines = 2,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 16.dp, horizontal = 24.dp),
        )
        Row(
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp, start = 24.dp, bottom = 23.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(data.time, fontSize = 14.sp, color = Color.Gray)
            Text(
                data.channel,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(end = 24.dp),
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun NewsCardPreview() {
    NewsCard(
        NewsData(
            "Here is what to expect from Tuesday weather forecast",
            "14 mins ago",
            "WC Channel",
            R.drawable.gridlayout,
        ),
    )
}
