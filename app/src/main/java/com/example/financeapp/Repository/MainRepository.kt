package com.example.financeapp.Repository

import com.example.financeapp.Domain.BudgetDomain
import com.example.financeapp.Domain.ExpenseDomain

class MainRepository {
    val items = mutableListOf(
        ExpenseDomain("Restaurant", 57.12, "restaurant", "17 jun 2025 19:15"),
        ExpenseDomain("Macdonald", 77.56, "mcdonald", "16 jun 2025 13:57"),
        ExpenseDomain("Cinema", 37.25, "cinema", "16 jun 2025 20:45"),
        ExpenseDomain("Restaurant", 67.66, "restaurant", "15 jun 2025 22:18")

    )

    val budgets = mutableListOf(
        BudgetDomain("Home load", 1200.00, 80.00),
        BudgetDomain("Subscription", 550.34, 10.0),
        BudgetDomain("Car Loan", 800.00, 30.00)
    )
}