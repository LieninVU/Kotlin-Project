package com.example.spaceflightnews.di

import androidx.room.Room
import com.example.spaceflightnews.data.database.AppDatabase
import com.example.spaceflightnews.data.network.ApiService
import com.example.spaceflightnews.data.repository.ArticleRepositoryImpl
import com.example.spaceflightnews.domain.repository.ArticleRepository
import okhttp3.OkHttpClient
import org.koin.android.ext.koin.androidApplication
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val dataModule = module {

    // Database
    single {
        Room.databaseBuilder(
            androidApplication(),
            AppDatabase::class.java,
            "spaceflight_news_database"
        )
        .fallbackToDestructiveMigration()
        .build()
    }

    single { get<AppDatabase>().articleDao() }

    // Network
    single {
        OkHttpClient.Builder().build()
    }

    single {
        Retrofit.Builder()
            .baseUrl("https://api.spaceflightnewsapi.net/v4/")
            .client(get<OkHttpClient>())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    single<ApiService> {
        get<Retrofit>().create(ApiService::class.java)
    }

    // Repository
    single<ArticleRepository> { ArticleRepositoryImpl(get(), get()) }
}
