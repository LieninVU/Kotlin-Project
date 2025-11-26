package com.example.spaceflightnews.domain.model

data class Article(
    val id: Long,
    val title: String,
    val summary: String,
    val imageUrl: String,
    val url: String,
    val newsSite: String,
    val publishedAt: String
)
