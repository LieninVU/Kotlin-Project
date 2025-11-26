package com.example.spaceflightnews.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.spaceflightnews.data.database.dao.ArticleDao
import com.example.spaceflightnews.data.database.entity.ArticleEntity

@Database(entities = [ArticleEntity::class], version = 2) // Bump version to 2
abstract class AppDatabase : RoomDatabase() {
    abstract fun articleDao(): ArticleDao
}
