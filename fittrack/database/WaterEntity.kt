package com.example.fittrack.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "water_table")
data class WaterEntity(

    @PrimaryKey
    val id: Int = 0,

    val glasses: Int
)