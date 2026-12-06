package com.example.e_commerce.ui.screens.product

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ProductRoute(
    productId: Int,
    onBack: () -> Unit,
    productViewModel: ProductViewModel = viewModel(
        key = "product_$productId"
    )
) {
    ProductScreen(
        product = productViewModel.product,
        quantity = productViewModel.quantity,
        totalPrice = productViewModel.totalPrice,
        isFavorite = productViewModel.isFavorite,
        onIncrease = productViewModel::increaseQuantity,
        onDecrease = productViewModel::decreaseQuantity,
        onToggleFavorite = productViewModel::toggleFavorite,
        onBack = onBack
    )
}