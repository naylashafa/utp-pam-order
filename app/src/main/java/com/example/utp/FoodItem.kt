package com.example.utp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class FoodItem(

    val id: Int,
    val name: String,
    val price: Int,
    val category: String,
    quantity: Int = 0

) {

    var quantity by mutableStateOf(quantity)

}