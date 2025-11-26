package com.example.spaceflightnews.data.network.dto

import com.google.gson.annotations.SerializedName

data class ArticlesResponseDto(
    @SerializedName("results") val results: List<ArticleDto>
)
