package com.example.spaceflightnews.domain.usecase

import com.example.spaceflightnews.domain.repository.ArticleRepository

class GetArticleUseCase(private val repository: ArticleRepository) {
    suspend operator fun invoke(id: Long) = repository.getArticleById(id)
}
