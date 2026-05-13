package com.example.nammamistri.data

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface SiteDao {
    @Query("SELECT * FROM sites ORDER BY id DESC")
    fun getAllSites(): LiveData<List<Site>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSite(site: Site)

    @Update
    suspend fun updateSite(site: Site)

    @Delete
    suspend fun deleteSite(site: Site)
}

