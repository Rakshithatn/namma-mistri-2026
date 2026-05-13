package com.example.nammamistri.ui.rates

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.nammamistri.data.AppDatabase
import com.example.nammamistri.data.MaterialRate
import kotlinx.coroutines.launch

class RatesViewModel(app: Application) : AndroidViewModel(app) {
    private val dao = AppDatabase.getDatabase(app).materialRateDao()
    val rates = dao.getAllRates()

    fun addRate(r: MaterialRate) = viewModelScope.launch { dao.insertRate(r) }
    fun deleteRate(r: MaterialRate) = viewModelScope.launch { dao.deleteRate(r) }
}
