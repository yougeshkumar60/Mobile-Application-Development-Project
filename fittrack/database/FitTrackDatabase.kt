package com.example.fittrack.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [WaterEntity::class, WorkoutEntity::class],
    version = 2
)
abstract class FitTrackDatabase : RoomDatabase() {

    abstract fun waterDao(): WaterDao
    abstract fun workoutDao(): WorkoutDao

    companion object {

        @Volatile
        private var INSTANCE: FitTrackDatabase? = null

        fun getDatabase(context: Context): FitTrackDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context,
                    FitTrackDatabase::class.java,
                    "fittrack_db"
                )
                .fallbackToDestructiveMigration()
                .build()

                INSTANCE = instance
                instance
            }
        }
    }
}