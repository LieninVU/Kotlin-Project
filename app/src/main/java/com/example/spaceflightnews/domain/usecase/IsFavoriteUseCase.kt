package com.example.spaceflightnews.domain.usecase

import com.example.spaceflightnews.domain.repository.ArticleRepository

class IsFavoriteUseCase(private val repository: ArticleRepository) {
    operator fun invoke(articleId: Long) = repository.isFavorite(articleId)
}
