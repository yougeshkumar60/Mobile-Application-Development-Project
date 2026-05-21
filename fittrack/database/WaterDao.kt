package com.example.fittrack.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface WaterDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWater(water: WaterEntity)

    @Query("SELECT * FROM water_table WHERE id = 0")
    fun getWater(): Flow<WaterEntity?>
}