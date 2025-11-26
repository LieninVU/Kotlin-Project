package com.example.spaceflightnews.di

import com.example.spaceflightnews.domain.usecase.*
import org.koin.dsl.module

val domainModule = module {
    factory { GetArticlesUseCase(get()) }
    factory { GetArticleUseCase(get()) }
    factory { GetFavoriteArticlesUseCase(get()) }
    factory { AddToFavoritesUseCase(get()) }
    factory { RemoveFromFavoritesUseCase(get()) }
    factory { IsFavoriteUseCase(get()) }
}
