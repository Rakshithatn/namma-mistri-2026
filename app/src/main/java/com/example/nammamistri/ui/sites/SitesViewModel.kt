package com.example.nammamistri.ui.sites

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.nammamistri.data.AppDatabase
import com.example.nammamistri.data.Site
import kotlinx.coroutines.launch

class SitesViewModel(app: Application) : AndroidViewModel(app) {
    private val dao = AppDatabase.getDatabase(app).siteDao()
    val sites = dao.getAllSites()

    fun addSite(s: Site) = viewModelScope.launch { dao.insertSite(s) }
    fun completeSite(s: Site) = viewModelScope.launch { dao.updateSite(s.copy(status = "Completed")) }
    fun deleteSite(s: Site) = viewModelScope.launch { dao.deleteSite(s) }
}

