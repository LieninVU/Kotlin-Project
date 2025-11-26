package com.example.spaceflightnews.domain.usecase

import com.example.spaceflightnews.domain.repository.ArticleRepository

class RemoveFromFavoritesUseCase(private val repository: ArticleRepository) {
    suspend operator fun invoke(articleId: Long) = repository.removeFromFavorites(articleId)
}
