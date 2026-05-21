package com.example.fittrack.data.repository

import com.example.fittrack.database.WorkoutDao
import com.example.fittrack.database.WorkoutEntity
import kotlinx.coroutines.flow.Flow

class WorkoutRepository(private val dao: WorkoutDao) {
    val allWorkouts: Flow<List<WorkoutEntity>> = dao.getAllWorkouts()
    val completedWorkoutsCount: Flow<Int> = dao.getCompletedWorkoutsCount()

    suspend fun insertWorkout(workout: WorkoutEntity) {
        dao.insertWorkout(workout)
    }

    suspend fun updateWorkout(workout: WorkoutEntity) {
        dao.updateWorkout(workout)
    }

    suspend fun deleteWorkout(workout: WorkoutEntity) {
        dao.deleteWorkout(workout)
    }
}
