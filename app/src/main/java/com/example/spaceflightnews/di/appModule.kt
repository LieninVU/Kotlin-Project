package com.example.spaceflightnews.di

import com.example.spaceflightnews.ui.articles.ArticlesViewModel
import com.example.spaceflightnews.ui.detail.ArticleDetailViewModel
import com.example.spaceflightnews.ui.favorites.FavoritesViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.parameter.parametersOf
import org.koin.dsl.module

val appModule = module {
    viewModel { ArticlesViewModel(get(), get(), get(), get()) }
    viewModel { FavoritesViewModel(get(), get()) }
    viewModel { (articleId: Long) -> ArticleDetailViewModel(articleId, get(), get(), get(), get()) }
}
