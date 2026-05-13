package com.example.utp.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.utp.FoodItem

@Composable
fun DetailScreen(
    food: FoodItem,
    navController: NavController
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF0F5))
            .padding(20.dp),

        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {

        Text(
            text = food.name,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFE91E63)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Rp${food.price}",
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Quantity: ${food.quantity}",
            fontSize = 22.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row {

            Button(
                onClick = {

                    if (food.quantity > 0) {
                        food.quantity--
                    }

                },

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFF80AB)
                )
            ) {

                Text("-")
            }

            Spacer(modifier = Modifier.width(16.dp))

            Button(
                onClick = {

                    food.quantity++

                },

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE91E63)
                )
            ) {

                Text("+")
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {

                navController.popBackStack()

            },

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFFD6EB)
            )

        ) {

            Text(
                text = "Back",
                color = Color(0xFFE91E63),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}