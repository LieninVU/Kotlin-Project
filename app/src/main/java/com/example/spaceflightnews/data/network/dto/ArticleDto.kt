package com.example.spaceflightnews.data.network.dto

import com.google.gson.annotations.SerializedName

data class ArticleDto(
    @SerializedName("id") val id: Long,
    @SerializedName("title") val title: String,
    @SerializedName("summary") val summary: String?,
    @SerializedName("image_url") val imageUrl: String?,
    @SerializedName("url") val url: String,
    @SerializedName("news_site") val newsSite: String?,
    @SerializedName("published_at") val publishedAt: String?
)
