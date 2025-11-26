package com.example.spaceflightnews.data.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "articles")
data class ArticleEntity(
    @PrimaryKey val id: Long,
    val title: String,
    val summary: String,
    val imageUrl: String,
    val url: String,
    val newsSite: String,
    val publishedAt: String
)
