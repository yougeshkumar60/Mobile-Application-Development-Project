package com.example.fittrack.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class BMIViewModel : ViewModel() {

    private val _bmi = MutableStateFlow(0.0)
    val bmi: StateFlow<Double> = _bmi

    fun calculateBMI(weight: Double, height: Double) {

        val result = weight / (height * height)
        _bmi.value = result
    }

    fun getCategory(bmi: Double): String {

        return when {
            bmi < 18.5 -> "Underweight"
            bmi < 25 -> "Normal"
            bmi < 30 -> "Overweight"
            else -> "Obese"
        }
    }
}