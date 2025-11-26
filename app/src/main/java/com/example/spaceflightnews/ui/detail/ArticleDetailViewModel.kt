package com.example.spaceflightnews.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spaceflightnews.domain.model.Article
import com.example.spaceflightnews.domain.usecase.AddToFavoritesUseCase
import com.example.spaceflightnews.domain.usecase.GetArticleUseCase
import com.example.spaceflightnews.domain.usecase.IsFavoriteUseCase
import com.example.spaceflightnews.domain.usecase.RemoveFromFavoritesUseCase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

sealed class ArticleDetailUiState {
    object Loading : ArticleDetailUiState()
    data class Success(val article: Article, val isFavorite: Boolean) : ArticleDetailUiState()
    data class Error(val message: String) : ArticleDetailUiState()
}

class ArticleDetailViewModel(
    private val articleId: Long,
    private val getArticleUseCase: GetArticleUseCase,
    private val isFavoriteUseCase: IsFavoriteUseCase,
    private val addToFavoritesUseCase: AddToFavoritesUseCase,
    private val removeFromFavoritesUseCase: RemoveFromFavoritesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<ArticleDetailUiState>(ArticleDetailUiState.Loading)
    val uiState: StateFlow<ArticleDetailUiState> = _uiState

    init {
        loadArticleDetails()
    }

    private fun loadArticleDetails() {
        viewModelScope.launch {
            _uiState.value = ArticleDetailUiState.Loading
            try {
                val articleFlow = getArticleUseCase(articleId)
                val isFavoriteFlow = isFavoriteUseCase(articleId)

                combine(articleFlow, isFavoriteFlow) { article, isFavorite ->
                    ArticleDetailUiState.Success(article, isFavorite)
                }.collect { combinedState ->
                    _uiState.value = combinedState
                }
            } catch (e: Exception) {
                _uiState.value = ArticleDetailUiState.Error(e.message ?: "An unknown error occurred")
            }
        }
    }

    fun onFavoriteClick() {
        viewModelScope.launch {
            val currentState = _uiState.value
            if (currentState is ArticleDetailUiState.Success) {
                if (currentState.isFavorite) {
                    removeFromFavoritesUseCase(currentState.article.id)
                } else {
                    addToFavoritesUseCase(currentState.article)
                }
            }
        }
    }
}
