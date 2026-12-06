package com.example.e_commerce.ui.screens.product

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.e_commerce.data.ProductCatalog
import com.example.e_commerce.model.Product

class ProductViewModel(
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    val productId: Int = savedStateHandle.get<Int>("productId") ?: -1

    val product: Product? = ProductCatalog.findById(productId)

    private var _quantity by mutableIntStateOf(1)
    val quantity: Int get() = _quantity

    private var _isFavorite by mutableStateOf(false)
    val isFavorite: Boolean get() = _isFavorite

    val totalPrice: Int
        get() = (product?.price ?: 0) * quantity

    fun increaseQuantity() {
        _quantity++
    }

    fun decreaseQuantity() {
        if (_quantity > 1) {
            _quantity--
        }
    }

    fun toggleFavorite() {
        _isFavorite = !_isFavorite
    }
}