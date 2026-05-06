package com.example.a1332705_ritik_patel_exercise_1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.graphics.Color
import com.example.a1332705_ritik_patel_exercise_1.data.GroceryItem
import com.example.a1332705_ritik_patel_exercise_1.data.groceryItems
import com.example.a1332705_ritik_patel_exercise_1.screens.CartScreen
import com.example.a1332705_ritik_patel_exercise_1.screens.DetailScreen
import com.example.a1332705_ritik_patel_exercise_1.screens.HomeScreen
import com.example.a1332705_ritik_patel_exercise_1.screens.WelcomeScreen
import androidx.activity.compose.BackHandler
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FreshMartApp()
        }
    }
}

@Composable
fun FreshMartApp() {
    var currentScreen by remember { mutableStateOf("welcome") }
    var selectedItem by remember { mutableStateOf<GroceryItem?>(null) }
    val cartItems = remember { mutableStateListOf<GroceryItem>() }
    BackHandler(enabled = currentScreen != "welcome") {
        currentScreen = when (currentScreen) {
            "detail" -> "home"
            "cart" -> "home"
            "home" -> "welcome"
            else -> "welcome"
        }
    }

    Surface(
        color = Color(0xFFF6F8F5)
    ) {
        when (currentScreen) {
            "welcome" -> {
                WelcomeScreen(
                    onStartClick = {
                        currentScreen = "home"
                    }
                )
            }

            "home" -> {
                HomeScreen(
                    items = groceryItems,
                    cartCount = cartItems.size,
                    onItemClick = { item ->
                        selectedItem = item
                        currentScreen = "detail"
                    },
                    onAddToCart = { item ->
                        cartItems.add(item)
                    },
                    onCartClick = {
                        currentScreen = "cart"
                    }
                )
            }

            "detail" -> {
                selectedItem?.let { item ->
                    DetailScreen(
                        item = item,
                        onBackClick = {
                            currentScreen = "home"
                        },
                        onAddToCart = { quantity ->
                            repeat(quantity) {
                                cartItems.add(item)
                            }
                            currentScreen = "cart"
                        }
                    )
                }
            }

            "cart" -> {
                CartScreen(
                    cartItems = cartItems,
                    onBackClick = {
                        currentScreen = "home"
                    },
                    onRemoveItem = { item ->
                        cartItems.remove(item)
                    }
                )
            }
        }
    }
}