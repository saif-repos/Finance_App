package com.example.financeapp.Activities.DashBoardActivity.Components

import android.net.http.HeaderBlock
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.financeapp.R

@Composable
@Preview(showBackground = true)
fun HeaderSection() {
    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 16.dp, top = 48.dp, end = 16.dp, bottom = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column {
            Text(
                text = "Hello Saif Ali",
                color = colorResource(id = R.color.darkBlue),
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "s4saif@gmail.com",
                color = colorResource(id = R.color.darkBlue),
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )


        }

        Image(
            painter = painterResource(id = R.drawable.saif3),
            contentDescription = null,
            modifier = Modifier
                .size(60.dp)        // thora bara kar dia
                .clip(CircleShape)  // round kar dia
        )


    }
}