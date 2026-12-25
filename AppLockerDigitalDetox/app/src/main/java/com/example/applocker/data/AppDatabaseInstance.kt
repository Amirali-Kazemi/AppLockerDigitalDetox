package com.example.applocker.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [LockedAppEntity::class], version = 1, exportSchema = false)
abstract class AppDatabaseInstance : RoomDatabase() {
    abstract fun lockedAppDao(): LockedAppDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabaseInstance? = null

        fun getDatabase(context: Context): AppDatabaseInstance {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabaseInstance::class.java,
                    "app_locker_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
