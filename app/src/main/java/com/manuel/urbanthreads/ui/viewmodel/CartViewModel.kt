package com.manuel.urbanthreads.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.manuel.urbanthreads.data.AppDatabase
import com.manuel.urbanthreads.data.CartItem
import com.manuel.urbanthreads.model.Product
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CartViewModel(application: Application) : AndroidViewModel(application) {
    private val cartDao = AppDatabase.getDatabase(application).cartDao()

    val cartItems: StateFlow<List<CartItem>> = cartDao.getAllCartItems()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addToCart(product: Product) {
        viewModelScope.launch {
            val existingItem = cartItems.value.find { it.productId == product.id }
            if (existingItem != null) {
                cartDao.updateQuantity(product.id, existingItem.quantity + 1)
            } else {
                cartDao.addToCart(CartItem(
                    productId = product.id,
                    name = product.name,
                    price = product.price,
                    quantity = 1,
                    category = product.category,
                    imageUrl = product.imageUrl
                ))
            }
        }
    }

    fun removeFromCart(item: CartItem) {
        viewModelScope.launch {
            cartDao.removeFromCart(item)
        }
    }

    fun updateQuantity(item: CartItem, newQuantity: Int) {
        viewModelScope.launch {
            if (newQuantity <= 0) {
                cartDao.removeFromCart(item)
            } else {
                cartDao.updateQuantity(item.productId, newQuantity)
            }
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            cartDao.clearCart()
        }
    }
}
