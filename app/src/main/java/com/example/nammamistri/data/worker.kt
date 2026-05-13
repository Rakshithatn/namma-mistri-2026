package com.example.nammamistri.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workers")
data class Worker(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val role: String,
    val dailyWage: Double,
    val totalAdvance: Double = 0.0,
    val daysWorked: Int = 0
)

