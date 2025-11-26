package com.example.spaceflightnews.ui.articles

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spaceflightnews.domain.model.Article
import com.example.spaceflightnews.domain.usecase.AddToFavoritesUseCase
import com.example.spaceflightnews.domain.usecase.GetArticlesUseCase
import com.example.spaceflightnews.domain.usecase.IsFavoriteUseCase
import com.example.spaceflightnews.domain.usecase.RemoveFromFavoritesUseCase
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

sealed class ArticlesUiState {
    object Loading : ArticlesUiState()
    data class Success(val articles: List<Pair<Article, Boolean>>) : ArticlesUiState()
    data class Error(val message: String) : ArticlesUiState()
}

@OptIn(ExperimentalCoroutinesApi::class)
class ArticlesViewModel(
    private val getArticlesUseCase: GetArticlesUseCase,
    private val addToFavoritesUseCase: AddToFavoritesUseCase,
    private val removeFromFavoritesUseCase: RemoveFromFavoritesUseCase,
    private val isFavoriteUseCase: IsFavoriteUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<ArticlesUiState>(ArticlesUiState.Loading)
    val uiState: StateFlow<ArticlesUiState> = _uiState

    init {
        loadArticles()
    }

    fun loadArticles() { // Make it public to allow pull-to-refresh
        viewModelScope.launch {
            _uiState.value = ArticlesUiState.Loading

            try {
                val articlesFlow = getArticlesUseCase()

                val combinedFlow = articlesFlow.flatMapLatest { articles ->
                    if (articles.isEmpty()) {
                        return@flatMapLatest flowOf(emptyList())
                    }
                    val favoriteFlows = articles.map { article ->
                        isFavoriteUseCase(article.id)
                    }
                    combine(favoriteFlows) { favoriteStatuses ->
                        articles.zip(favoriteStatuses.toList())
                    }
                }

                combinedFlow
                    .catch { exception -> // This will catch errors from the database (isFavoriteUseCase)
                        _uiState.value = ArticlesUiState.Error(exception.message ?: "An error occurred in the database")
                    }
                    .collect { articlesWithStatus ->
                        _uiState.value = ArticlesUiState.Success(articlesWithStatus)
                    }
            } catch (e: Exception) { // This will catch errors from the network (getArticlesUseCase)
                _uiState.value = ArticlesUiState.Error(e.message ?: "An unknown network error occurred")
            }
        }
    }

    fun onFavoriteClick(article: Article, shouldBeFavorite: Boolean) {
        viewModelScope.launch {
            if (shouldBeFavorite) {
                addToFavoritesUseCase(article)
            } else {
                removeFromFavoritesUseCase(article.id)
            }
        }
    }
}
