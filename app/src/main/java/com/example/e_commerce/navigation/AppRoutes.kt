package com.example.e_commerce.navigation

import kotlinx.serialization.Serializable

@Serializable
object Home
@Serializable
object Favorites
@Serializable
data class ProductDetails(val productId: Int)