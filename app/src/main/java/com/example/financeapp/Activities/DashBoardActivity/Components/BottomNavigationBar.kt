package com.example.financeapp.Activities.DashBoardActivity.Components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.ModifierLocalModifierNode
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.financeapp.R

@Composable

fun BottomNavigationBar(onItemSelected: (Int) -> Unit, modifier: Modifier) {

    NavigationBar(
        containerColor = colorResource(id = R.color.lightBlue),
        modifier = modifier
            .fillMaxWidth()
            .height(80.dp)
    ) {

        NavigationBarItem(
            selected = false,
            onClick = { onItemSelected(R.id.wallet) },
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.wallet),
                    contentDescription = null
                )
            }, label = { Text(text = "Home") }

        )

        NavigationBarItem(
            selected = false,
            onClick = { onItemSelected(R.id.market) },
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.market),
                    contentDescription = null
                )
            }, label = { Text(text = "Market") }

        )


        NavigationBarItem(
            selected = false,
            onClick = { onItemSelected(R.id.trade) },
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.trade),
                    contentDescription = null
                )
            }, label = { Text(text = "Trade") }

        )



        NavigationBarItem(
            selected = false,
            onClick = { onItemSelected(R.id.futures) },
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.futures),
                    contentDescription = null
                )
            }, label = { Text(text = "Futures") }

        )

        NavigationBarItem(
            selected = false,
            onClick = { onItemSelected(R.id.profile) },
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.profile),
                    contentDescription = null
                )
            }, label = { Text(text = "Profile") }

        )


    }
}