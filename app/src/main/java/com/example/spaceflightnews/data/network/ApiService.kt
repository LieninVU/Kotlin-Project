package com.example.spaceflightnews.data.network

import com.example.spaceflightnews.data.network.dto.ArticleDto
import com.example.spaceflightnews.data.network.dto.ArticlesResponseDto
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("articles")
    suspend fun getArticles(): ArticlesResponseDto

    @GET("articles/{id}")
    suspend fun getArticleById(@Path("id") id: Long): ArticleDto
}
