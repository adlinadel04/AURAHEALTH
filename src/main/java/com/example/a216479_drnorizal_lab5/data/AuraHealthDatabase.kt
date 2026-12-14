package com.example.a216479_drnorizal_lab5.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        ReminderEntity::class,
        UserProfileEntity::class
    ],
    version = 1
)
abstract class AuraHealthDatabase : RoomDatabase() {

    abstract fun reminderDao(): ReminderDao

    abstract fun userProfileDao(): UserProfileDao

    companion object {

        @Volatile
        private var INSTANCE: AuraHealthDatabase? = null

        fun getDatabase(context: Context): AuraHealthDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AuraHealthDatabase::class.java,
                    "aurahealth_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}