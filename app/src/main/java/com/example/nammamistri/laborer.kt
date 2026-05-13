package com.example.nammamistri

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "labor_table")
data class Laborer(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val dailyWage: Double,
    val daysWorked: Int,
    val advancePaid: Double
) {
    // This function satisfies the internship requirement:
    // "calculate the Balance Due for each worker automatically"
    fun getBalanceDue(): Double {
        return (dailyWage * daysWorked) - advancePaid
    }
}