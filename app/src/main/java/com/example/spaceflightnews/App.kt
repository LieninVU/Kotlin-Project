package com.example.spaceflightnews

import android.app.Application
import com.example.spaceflightnews.di.appModule
import com.example.spaceflightnews.di.dataModule
import com.example.spaceflightnews.di.domainModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@App)
            modules(listOf(appModule, dataModule, domainModule))
        }
    }
}