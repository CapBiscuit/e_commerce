package com.example.e_commerce.data

import com.example.e_commerce.model.Product

object ProductCatalog {
    val products = listOf(
        Product(
            id = 1,
            name = "Anchovy",
            price = 14000,
            description = "Duce! Duce!"
        ),
        Product(
            id = 2,
            name = "Darjeeling & Orange Pekoe Set",
            price = 12000,
            description = "Have you heard of this proverb before?"
        ),
        Product(
            id = 3,
            name = "Maho Nishizumi & Erika Itsumi Set",
            price = 12000,
            description = "The veterans of Kuromorimine Girls High are joining the figma series!"
        )
    )

    fun findById(id: Int): Product? {
        return products.find { it.id == id }
    }
}