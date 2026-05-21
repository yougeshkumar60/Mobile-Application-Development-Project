package com.example.fittrack.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.fittrack.data.repository.WaterRepository
import com.example.fittrack.data.repository.WorkoutRepository
import kotlinx.coroutines.flow.*

class ProgressViewModel(
    private val waterRepository: WaterRepository,
    private val workoutRepository: WorkoutRepository
) : ViewModel() {

    val workoutCount: StateFlow<Int> = workoutRepository.completedWorkoutsCount
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )

    val waterProgress: StateFlow<Float> = waterRepository.getWater()
        .map { it?.glasses?.toFloat()?.div(8f) ?: 0f }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0f
        )
}

class ProgressViewModelFactory(
    private val waterRepository: WaterRepository,
    private val workoutRepository: WorkoutRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProgressViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ProgressViewModel(waterRepository, workoutRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
