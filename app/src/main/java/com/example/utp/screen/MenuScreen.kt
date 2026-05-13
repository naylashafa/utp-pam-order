package com.example.utp.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.utp.FoodItem
import androidx.compose.ui.Alignment

@Composable
fun MenuScreen(
    foodList: SnapshotStateList<FoodItem>,
    navController: NavController

) {

    val totalItem = foodList.sumOf { it.quantity }

    val totalPrice =
        foodList.sumOf { it.quantity * it.price }

    val drinks =
        foodList.filter {
            it.category == "Drink"
        }

    val foods =
        foodList.filter {
            it.category == "Food"
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF0F5))
            .padding(16.dp)
    ) {

        Text(
            text = "🎀 Pink Cafe",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFE91E63)
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (totalItem == 0) {

            Text(
                text = "No orders yet 💔",
                color = Color.Gray,
                fontSize = 18.sp
            )

        } else {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFFFC1E3)
                ),
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 6.dp
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "🛒 Order Summary",
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Total Item: $totalItem",
                        fontSize = 18.sp
                    )

                    Text(
                        text = "Total Price: Rp$totalPrice",
                        fontSize = 18.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    foodList.filter { it.quantity > 0 }
                        .forEach { food ->

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = food.name,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )

                            Row(
                                verticalAlignment =
                                    Alignment.CenterVertically
                            ) {

                                IconButton(
                                    onClick = {

                                        if (food.quantity > 0) {
                                            food.quantity--
                                        }

                                    }
                                ) {

                                    Text(
                                        text = "-",
                                        fontSize = 20.sp
                                    )
                                }

                                Text(
                                    text = "${food.quantity}",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold
                                )

                                IconButton(
                                    onClick = {

                                        food.quantity++

                                    }
                                ) {

                                    Text(
                                        text = "+",
                                        fontSize = 20.sp
                                    )
                                }
                            }
                        }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {

            item {

                Text(
                    text = "☕ Drinks",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFE91E63)
                )

                Spacer(modifier = Modifier.height(8.dp))
            }

            items(drinks) { food ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                        .clickable {

                            navController.navigate(
                                "detail/${food.id}"
                            )
                        }
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),

                        horizontalArrangement =
                            Arrangement.SpaceBetween
                    ) {

                        Column {

                            Text(
                                text = food.name,
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp
                            )

                            Text(
                                text = "Rp${food.price}"
                            )
                        }

                        Text(
                            text = "Qty: ${food.quantity}",
                            fontSize = 18.sp
                        )
                    }
                }
            }

            item {

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "🍴 Foods",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFE91E63)
                )

                Spacer(modifier = Modifier.height(8.dp))
            }

            items(foods) { food ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                        .clickable {

                            navController.navigate(
                                "detail/${food.id}"
                            )
                        }
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),

                        horizontalArrangement =
                            Arrangement.SpaceBetween
                    ) {

                        Column {

                            Text(
                                text = food.name,
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp
                            )

                            Text(
                                text = "Rp${food.price}"
                            )
                        }

                        Text(
                            text = "Qty: ${food.quantity}",
                            fontSize = 18.sp
                        )
                    }
                }
            }
        }

    }
}

