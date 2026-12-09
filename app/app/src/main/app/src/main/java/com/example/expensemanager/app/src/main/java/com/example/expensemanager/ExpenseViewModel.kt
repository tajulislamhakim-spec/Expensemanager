package com.example.expensemanager

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ExpenseViewModel(app: Application) : AndroidViewModel(app) {
    private val dao = AppDatabase.get(app).entryDao()

    val entries: StateFlow<List<Entry>> = dao.getAll()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val totalIncome: StateFlow<Double> = entries
        .map { list -> list.filter { it.isIncome }.sumOf { it.amount } }
        .stateIn(viewModelScope, SharingStarted.Lazily, 0.0)

    val totalExpense: StateFlow<Double> = entries
        .map { list -> list.filter { !it.isIncome }.sumOf { it.amount } }
        .stateIn(viewModelScope, SharingStarted.Lazily, 0.0)

    fun add(title: String, amount: Double, isIncome: Boolean, category: String) {
        viewModelScope.launch {
            dao.insert(Entry(title = title, amount = amount, isIncome = isIncome, category = category))
        }
    }

    fun delete(entry: Entry) {
        viewModelScope.launch { dao.delete(entry) }
    }
}
