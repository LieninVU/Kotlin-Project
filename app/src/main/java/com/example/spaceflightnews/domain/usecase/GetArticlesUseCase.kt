package com.example.spaceflightnews.domain.usecase

import com.example.spaceflightnews.domain.repository.ArticleRepository

class GetArticlesUseCase(private val repository: ArticleRepository) {
    suspend operator fun invoke() = repository.getArticles()
}
