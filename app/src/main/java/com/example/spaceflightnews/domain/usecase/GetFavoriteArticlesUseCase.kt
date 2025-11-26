package com.example.spaceflightnews.domain.usecase

import com.example.spaceflightnews.domain.repository.ArticleRepository

class GetFavoriteArticlesUseCase(private val repository: ArticleRepository) {
    operator fun invoke() = repository.getFavoriteArticles()
}
