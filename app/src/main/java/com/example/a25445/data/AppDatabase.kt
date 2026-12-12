package com.example.a25445.data

import androidx.room.Room
import android.content.Context
import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [User::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDAO(): UserDAO

    companion object {

        @Volatile
        private var instance: AppDatabase? = null
        private val lock = Any()
        operator fun invoke(context: Context): AppDatabase {

            return instance ?: synchronized(lock) {
                if (instance != null) return instance!!

                instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app.db"
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()

                return instance!!

            }
        }
    }
}