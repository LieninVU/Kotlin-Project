package com.example.spaceflightnews.domain.repository

import com.example.spaceflightnews.domain.model.Article
import kotlinx.coroutines.flow.Flow

interface ArticleRepository {
    suspend fun getArticles(): Flow<List<Article>>
    suspend fun getArticleById(id: Long): Flow<Article>
    suspend fun addToFavorites(article: Article)
    suspend fun removeFromFavorites(articleId: Long)
    fun getFavoriteArticles(): Flow<List<Article>>
    fun isFavorite(articleId: Long): Flow<Boolean>
}