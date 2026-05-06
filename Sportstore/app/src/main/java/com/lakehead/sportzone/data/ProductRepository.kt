package com.lakehead.sportzone.data

import com.lakehead.sportzone.R

object ProductRepository {
    val products = listOf(
        Product(
            id = 1,
            name = "Nike Air Max Pre-Day",
            category = "Running",
            price = 137.50,
            imageRes = R.drawable.product_1,
            description = "The Nike Air Max Pre-Day takes the look of heritage Nike Running into a new realm with a fast-paced look that's ready for today's world."
        ),
        Product(
            id = 2,
            name = "Nike Crater Impact",
            category = "Lifestyle",
            price = 99.56,
            imageRes = R.drawable.product_2,
            description = "Nike Crater Impact is part of our sustainability journey to transform trash into shoes that tread a little lighter."
        ),
        Product(
            id = 3,
            name = "Adidas Pro Bounce",
            category = "Basketball",
            price = 129.99,
            imageRes = R.drawable.product_3,
            description = "Built for the all-around player, these mid-cut shoes have a textile upper for a lightweight feel."
        ),
        Product(
            id = 4,
            name = "Puma Future Z Soccer Boot",
            category = "Soccer",
            price = 89.99,
            imageRes = R.drawable.product_4,
            description = "More adaptive and comfortable than ever, the advanced FUTURE Z is a progressive and explosive boot for players who shape the game to their vision."
        ),
        Product(
            id = 5,
            name = "Wilson Pro Tennis Racket",
            category = "Tennis",
            price = 179.00,
            imageRes = R.drawable.product_5,
            description = "Designed for the next generation of tennis stars, the Wilson Pro Tennis Racket offers incredible control and feel."
        ),
        Product(
            id = 6,
            name = "Spalding NBA Basketball",
            category = "Basketball",
            price = 39.99,
            imageRes = R.drawable.product_6,
            description = "The Spalding NBA Official Game Ball features a full grain leather cover that provides excellent grip and feel."
        ),
        Product(
            id = 7,
            name = "Nike Premier League Ball",
            category = "Soccer",
            price = 49.99,
            imageRes = R.drawable.product_7,
            description = "The Premier League Strike Football is ready for everyday play with high-contrast graphics to help you track it."
        ),
        Product(
            id = 8,
            name = "Dri-FIT Sports Jersey",
            category = "Apparel",
            price = 34.99,
            imageRes = R.drawable.product_8,
            description = "The Nike Dri-FIT Jersey is made from 100% recycled polyester fibers with a breathable mesh construction."
        )
    )

    fun getProductById(id: Int): Product? = products.find { it.id == id }
}
