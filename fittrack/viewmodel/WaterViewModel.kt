package com.example.fittrack.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fittrack.data.repository.WaterRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class WaterViewModel(
    private val repository: WaterRepository
) : ViewModel() {

    val waterCount: StateFlow<Int> = repository.getWater()
        .map { it?.glasses ?: 0 }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )

    fun increaseWater() {
        viewModelScope.launch {
            repository.saveWater(waterCount.value + 1)
        }
    }

    fun decreaseWater() {
        if (waterCount.value > 0) {
            viewModelScope.launch {
                repository.saveWater(waterCount.value - 1)
            }
        }
    }
}
