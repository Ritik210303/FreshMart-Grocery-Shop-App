package com.example.a1332705_ritik_patel_exercise_1.data

import androidx.compose.ui.graphics.Color

data class GroceryItem(
    val id: Int,
    val name: String,
    val category: String,
    val price: Double,
    val description: String,
    val emoji: String,
    val backgroundColor: Color
)

val groceryItems = listOf(
    GroceryItem(
        id = 1,
        name = "Fresh Apples",
        category = "Fruits",
        price = 4.99,
        description = "Fresh red apples that are sweet, juicy, and perfect for daily healthy snacks.",
        emoji = "🍎",
        backgroundColor = Color(0xFFFFE5E5)
    ),
    GroceryItem(
        id = 2,
        name = "Organic Bananas",
        category = "Fruits",
        price = 2.99,
        description = "Naturally grown bananas that are rich in energy and great for breakfast or smoothies.",
        emoji = "🍌",
        backgroundColor = Color(0xFFFFF4CC)
    ),
    GroceryItem(
        id = 3,
        name = "Whole Milk",
        category = "Dairy",
        price = 3.49,
        description = "Fresh whole milk with a rich taste, suitable for tea, coffee, cereal, and cooking.",
        emoji = "🥛",
        backgroundColor = Color(0xFFE8F3FF)
    ),
    GroceryItem(
        id = 4,
        name = "Brown Bread",
        category = "Bakery",
        price = 2.79,
        description = "Soft brown bread made for sandwiches, breakfast, and everyday meals.",
        emoji = "🍞",
        backgroundColor = Color(0xFFFFEEDB)
    ),
    GroceryItem(
        id = 5,
        name = "Basmati Rice",
        category = "Grains",
        price = 12.99,
        description = "Premium basmati rice with long grains and a natural aroma for home cooking.",
        emoji = "🍚",
        backgroundColor = Color(0xFFF2F2F2)
    ),
    GroceryItem(
        id = 6,
        name = "Fresh Tomatoes",
        category = "Vegetables",
        price = 3.99,
        description = "Fresh tomatoes useful for salads, curries, sandwiches, and healthy meals.",
        emoji = "🍅",
        backgroundColor = Color(0xFFFFE0DC)
    ),
    GroceryItem(
        id = 7,
        name = "Egg Pack",
        category = "Dairy",
        price = 5.49,
        description = "A pack of fresh eggs, good for breakfast, baking, and daily protein needs.",
        emoji = "🥚",
        backgroundColor = Color(0xFFFFF7E6)
    ),
    GroceryItem(
        id = 8,
        name = "Orange Juice",
        category = "Drinks",
        price = 4.29,
        description = "Refreshing orange juice with a fresh citrus taste, perfect for breakfast.",
        emoji = "🧃",
        backgroundColor = Color(0xFFFFE8CC)
    )
)