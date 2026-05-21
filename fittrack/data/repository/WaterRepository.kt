package com.example.fittrack.data.repository

import com.example.fittrack.database.WaterDao
import com.example.fittrack.database.WaterEntity

class WaterRepository(
    private val dao: WaterDao
) {

    fun getWater() = dao.getWater()

    suspend fun saveWater(glasses: Int) {
        dao.insertWater(
            WaterEntity(glasses = glasses)
        )
    }
}
