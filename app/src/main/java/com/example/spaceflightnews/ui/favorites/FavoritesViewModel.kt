package com.example.spaceflightnews.ui.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spaceflightnews.domain.model.Article
import com.example.spaceflightnews.domain.usecase.GetFavoriteArticlesUseCase
import com.example.spaceflightnews.domain.usecase.RemoveFromFavoritesUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FavoritesViewModel(
    getFavoriteArticlesUseCase: GetFavoriteArticlesUseCase,
    private val removeFromFavoritesUseCase: RemoveFromFavoritesUseCase
) : ViewModel() {

    val favoriteArticles: StateFlow<List<Article>> = getFavoriteArticlesUseCase()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun onFavoriteClick(article: Article) {
        viewModelScope.launch {
            removeFromFavoritesUseCase(article.id)
        }
    }
}
