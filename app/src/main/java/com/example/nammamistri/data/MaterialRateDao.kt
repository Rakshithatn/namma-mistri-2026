package com.example.nammamistri.data

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface MaterialRateDao {

    @Query("SELECT * FROM material_rates ORDER BY materialName ASC")
    fun getAllRates(): LiveData<List<MaterialRate>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRate(rate: MaterialRate)

    @Update
    suspend fun updateRate(rate: MaterialRate)

    @Delete
    suspend fun deleteRate(rate: MaterialRate)

    // NEW - for cost calculation
    @Query("SELECT * FROM material_rates")
    suspend fun getAllRatesOnce(): List<MaterialRate>
}

