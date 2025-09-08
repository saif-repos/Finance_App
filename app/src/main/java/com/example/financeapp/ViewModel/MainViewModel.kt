package com.example.financeapp.ViewModel

import androidx.lifecycle.ViewModel
import com.example.financeapp.Repository.MainRepository

class MainViewModel(val repository: MainRepository) : ViewModel() {

    constructor() : this(repository = MainRepository())

    fun loadData() = repository.items

    val items = repository.items

    fun onCardClick() {
        // TODO: Add your logic here
        // Example: Log, navigate, or update state
        println("Card clicked!")
    }

    fun loadBudgets() = repository.budgets



}