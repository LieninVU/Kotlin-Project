package com.example.spaceflightnews.domain.usecase

import com.example.spaceflightnews.domain.model.Article
import com.example.spaceflightnews.domain.repository.ArticleRepository

class AddToFavoritesUseCase(private val repository: ArticleRepository) {
    suspend operator fun invoke(article: Article) = repository.addToFavorites(article)
}
