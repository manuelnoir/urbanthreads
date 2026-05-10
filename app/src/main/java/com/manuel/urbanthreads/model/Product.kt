package com.manuel.urbanthreads.model

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val category: String,
    val description: String,
    val imageUrl: String
)

val sampleProducts = listOf(
    Product(
        id = 1,
        name = "Classic White T-Shirt",
        price = 19.99,
        category = "Clothes",
        description = "A comfortable classic white cotton t-shirt, perfect for everyday wear.",
        imageUrl = "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?q=80&w=500"
    ),
    Product(
        id = 2,
        name = "Blue Denim Jeans",
        price = 49.99,
        category = "Clothes",
        description = "Durable and stylish blue denim jeans with a slim fit.",
        imageUrl = "https://images.unsplash.com/photo-1542272604-787c3835535d?q=80&w=500"
    ),
    Product(
        id = 3,
        name = "Leather Sneakers",
        price = 89.99,
        category = "Shoes",
        description = "Premium leather sneakers that combine style and comfort.",
        imageUrl = "https://images.unsplash.com/photo-1549298916-b41d501d3772?q=80&w=500"
    ),
    Product(
        id = 4,
        name = "Running Shoes",
        price = 120.00,
        category = "Shoes",
        description = "High-performance running shoes designed for professional athletes.",
        imageUrl = "https://images.unsplash.com/photo-1542291026-7eec264c27ff?q=80&w=500"
    ),
    Product(
        id = 5,
        name = "Summer Dress",
        price = 35.00,
        category = "Clothes",
        description = "Light and airy floral dress perfect for summer outings.",
        imageUrl = "https://images.unsplash.com/photo-1515372039744-b8f02a3ae446?q=80&w=500"
    ),
    Product(
        id = 6,
        name = "Canvas High Tops",
        price = 55.00,
        category = "Shoes",
        description = "Classic canvas high top sneakers in a versatile black color.",
        imageUrl = "https://images.unsplash.com/photo-1525966222134-fcfa99b8ae77?q=80&w=500"
    )
)
