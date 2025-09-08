package com.example.financeapp.Activities.IntroActivity.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.example.financeapp.R

@Composable
@Preview(showBackground = true)
fun IntroScreen(onStartClick: () -> Unit = {}) {
    ConstraintLayout(
        modifier = Modifier.fillMaxSize()
    ) {
        // ✅ Use createRefs() for multiple references
        val (image, btn, title) = createRefs()

        // Background image
        Image(
            painter = painterResource(id = R.drawable.intro_pic), // replace with your drawable
            contentDescription = "Intro Image",
            modifier = Modifier
                .constrainAs(image) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    bottom.linkTo(parent.bottom)
                }
                .fillMaxSize()
        )

        // Welcome text
        Text(
            text = "Welcome to Finance App\nmanage your\nmoney",
            color = Color.White,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.constrainAs(title) {
                bottom.linkTo(btn.top, margin = 32.dp)
                start.linkTo(parent.start, margin = 0.dp) // ✅ moved towards left
                end.linkTo(parent.end)
            }
        )

        // Custom button
        Box(
            modifier = Modifier
                .constrainAs(btn) {
                    start.linkTo(parent.start, margin = 32.dp)
                    bottom.linkTo(parent.bottom, margin = 48.dp)
                    end.linkTo(parent.end, margin = 32.dp)
                }
                .width(135.dp)
                .height(50.dp)
                .border(
                    width = 2.dp,
                    color = Color.White,
                    shape = RoundedCornerShape(10.dp)
                )
                .background(color = Color.Transparent, shape = RoundedCornerShape(10.dp))
                .clickable {
                    onStartClick()
                },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Get Started",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 22.sp // ✅ fixed (was dp before)
            )
        }
    }
}
