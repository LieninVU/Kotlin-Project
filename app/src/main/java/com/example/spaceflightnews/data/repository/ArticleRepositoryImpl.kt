package com.example.spaceflightnews.data.repository

import com.example.spaceflightnews.data.database.dao.ArticleDao
import com.example.spaceflightnews.data.database.entity.ArticleEntity
import com.example.spaceflightnews.data.network.ApiService
import com.example.spaceflightnews.data.network.dto.ArticleDto
import com.example.spaceflightnews.domain.model.Article
import com.example.spaceflightnews.domain.repository.ArticleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

class ArticleRepositoryImpl(
    private val apiService: ApiService,
    private val articleDao: ArticleDao
) : ArticleRepository {

    override suspend fun getArticles(): Flow<List<Article>> = flow {
        val articles = apiService.getArticles().results.map { dto ->
            dto.toDomain()
        }
        emit(articles)
    }

    override suspend fun getArticleById(id: Long): Flow<Article> = flow {
        val article = apiService.getArticleById(id).toDomain()
        emit(article)
    }

    override suspend fun addToFavorites(article: Article) {
        articleDao.insertArticle(article.toEntity())
    }

    override suspend fun removeFromFavorites(articleId: Long) {
        articleDao.deleteArticle(articleId)
    }

    override fun getFavoriteArticles(): Flow<List<Article>> {
        return articleDao.getAllArticles().map {
            it.map { entity -> entity.toDomain() }
        }
    }

    override fun isFavorite(articleId: Long): Flow<Boolean> {
        return articleDao.isFavorite(articleId)
    }

    private fun ArticleDto.toDomain() = Article(
        id = id,
        title = title,
        summary = summary ?: "",
        imageUrl = imageUrl ?: "",
        url = url,
        newsSite = newsSite ?: "",
        publishedAt = publishedAt ?: ""
    )

    private fun Article.toEntity() = ArticleEntity(id, title, summary, imageUrl, url, newsSite, publishedAt)
    private fun ArticleEntity.toDomain() = Article(id, title, summary, imageUrl, url, newsSite, publishedAt)
}
