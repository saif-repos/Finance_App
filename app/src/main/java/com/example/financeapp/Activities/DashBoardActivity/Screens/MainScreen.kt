package com.example.financeapp.Activities.DashBoardActivity.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.financeapp.Activities.DashBoardActivity.Components.ActionButtonRow
import com.example.financeapp.Activities.DashBoardActivity.Components.BottomNavigationBar
import com.example.financeapp.Activities.DashBoardActivity.Components.CardSection
import com.example.financeapp.Activities.DashBoardActivity.Components.ExpenseItem
import com.example.financeapp.Activities.DashBoardActivity.Components.HeaderSection
import com.example.financeapp.Domain.ExpenseDomain
import com.example.financeapp.R

@Composable
@Preview(showBackground = true)
fun MainScreenPreview() {
    val expenses = listOf(
        ExpenseDomain("Restaurant", 57.12, "restaurant", "17 jun 2025 19:15"),
        ExpenseDomain("Macdonald", 77.56, "mcdonald", "16 jun 2025 13:57"),
        ExpenseDomain("Cinema", 37.25, "cinema", "16 jun 2025 20:45"),
        ExpenseDomain("Restaurant", 67.66, "restaurant", "15 jun 2025 22:18")
    )

    MainScreen(expenses = expenses)
}

@Composable
fun MainScreen(
    onCardClick: () -> Unit = {},
    expenses: List<ExpenseDomain>
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        // Scrollable content
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 80.dp), // leave space for bottom nav
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { HeaderSection() }
            item { CardSection(onClick = onCardClick) }
            item { ActionButtonRow() }
            items(expenses) { expense ->
                ExpenseItem(expense)
            }
        }

        // Fixed Bottom Navigation Bar
        BottomNavigationBar(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .height(80.dp),
            onItemSelected = { itemId ->
                if (itemId == R.id.wallet) {
                    // TODO: handle wallet click
                }
            }
        )
    }
}
