package com.example.nammamistri.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "material_rates")
data class MaterialRate(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val materialName: String,
    val unit: String,
    val pricePerUnit: Double,
    val supplier: String = ""
)

