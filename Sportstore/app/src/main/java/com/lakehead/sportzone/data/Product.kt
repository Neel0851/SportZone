package com.lakehead.sportzone.data

data class Product(
    val id: Int,
    val name: String,
    val category: String,
    val price: Double,
    val imageRes: Int,
    val description: String,
    val rating: Double = 4.5,
    val reviews: Int = 100
)
