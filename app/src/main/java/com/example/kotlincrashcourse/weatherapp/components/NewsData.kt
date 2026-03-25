package com.example.kotlincrashcourse.weatherapp.components

import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.items

fun LazyListScope.newsFeedItems(newsList: List<NewsData>) {
    items(newsList) { newsItem ->
        NewsCard(data = newsItem)
    }
}
