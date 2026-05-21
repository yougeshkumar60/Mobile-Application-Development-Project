package com.example.fittrack

import android.app.Application
import com.example.fittrack.database.FitTrackDatabase
import com.example.fittrack.data.repository.WaterRepository
import com.example.fittrack.data.repository.WorkoutRepository

class FitTrackApp : Application() {
    val database by lazy { FitTrackDatabase.getDatabase(this) }
    val waterRepository by lazy { WaterRepository(database.waterDao()) }
    val workoutRepository by lazy { WorkoutRepository(database.workoutDao()) }
}
