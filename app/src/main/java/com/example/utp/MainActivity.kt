package com.example.utp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.*
import com.example.utp.screen.DetailScreen
import com.example.utp.screen.MenuScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            val navController =
                rememberNavController()

            val foodList = remember {
                mutableStateListOf(

                    // DRINKS
                    FoodItem(1, "🧋 Cherry Milk", 18000, "Drink"),
                    FoodItem(2, "🍓 Strawberry Latte", 22000, "Drink"),
                    FoodItem(3, "🍫 Choco Milkshake", 25000, "Drink"),
                    FoodItem(4, "🥤 Dragon Fruit Juice", 20000, "Drink"),
                    FoodItem(5, "🍵 Matcha Latte", 24000, "Drink"),
                    FoodItem(6, "☕ Caramel Coffee", 23000, "Drink"),

                    // FOODS
                    FoodItem(7, "🍩 Pink Donut", 15000, "Food"),
                    FoodItem(8, "🍓 Strawberry Cake", 25000, "Food"),
                    FoodItem(9, "🍞 Honey Toast", 28000, "Food"),
                    FoodItem(10, "🍨 Vanilla Ice Cream", 17000, "Food"),
                    FoodItem(11, "🧇 Waffle Berry", 26000, "Food"),
                    FoodItem(12, "🥞 Pancake Sweet", 24000, "Food"),
                    FoodItem(13, "🍰 Cheesecake", 30000, "Food"),
                    FoodItem(14, "🍪 Cookies Cream", 19000, "Food")

                )
            }

            NavHost(
                navController = navController,
                startDestination = "menu"
            ) {

                composable("menu") {

                    MenuScreen(
                        foodList = foodList,
                        navController = navController
                    )
                }

                composable(
                    "detail/{itemId}"
                ) { backStackEntry ->

                    val itemId =
                        backStackEntry.arguments
                            ?.getString("itemId")
                            ?.toInt()

                    val selectedFood =
                        foodList.find {
                            it.id == itemId
                        }

                    selectedFood?.let {

                        DetailScreen(
                            food = it,
                            navController = navController
                        )
                    }
                }
            }
        }
    }
}