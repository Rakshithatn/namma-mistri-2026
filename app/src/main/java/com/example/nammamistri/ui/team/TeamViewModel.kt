package com.example.nammamistri.ui.team

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.nammamistri.data.AppDatabase
import com.example.nammamistri.data.Worker
import kotlinx.coroutines.launch

class TeamViewModel(app: Application) : AndroidViewModel(app) {
    private val dao = AppDatabase.getDatabase(app).workerDao()
    val workers = dao.getAllWorkers()

    fun addWorker(w: Worker) = viewModelScope.launch { dao.insertWorker(w) }
    fun addDay(w: Worker) = viewModelScope.launch { dao.updateWorker(w.copy(daysWorked = w.daysWorked + 1)) }
    fun addAdvance(w: Worker, amount: Double) = viewModelScope.launch { dao.updateWorker(w.copy(totalAdvance = w.totalAdvance + amount)) }
    fun deleteWorker(w: Worker) = viewModelScope.launch { dao.deleteWorker(w) }
}
