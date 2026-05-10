package com.manuel.urbanthreads.ui.viewmodel

import android.app.Application
import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.manuel.urbanthreads.data.AppDatabase
import com.manuel.urbanthreads.data.User
import com.manuel.urbanthreads.data.UserPreferences
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class LoginViewModel(application: Application) : AndroidViewModel(application) {
    private val userDao = AppDatabase.getDatabase(application).userDao()
    private val userPreferences = UserPreferences(application)

    var email by mutableStateOf("")
    var password by mutableStateOf("")
    var errorMessage by mutableStateOf<String?>(null)
    var isLoading by mutableStateOf(false)

    private fun validateInputs(): Boolean {
        if (email.isBlank() || password.isBlank()) {
            errorMessage = "Please fill in all fields"
            return false
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            errorMessage = "Please enter a valid email address"
            return false
        }
        if (password.length < 6) {
            errorMessage = "Password must be at least 6 characters"
            return false
        }
        return true
    }

    fun login(onSuccess: () -> Unit) {
        if (!validateInputs()) return
        
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            delay(1000)
            val user = userDao.login(email, password)
            isLoading = false
            if (user != null) {
                userPreferences.saveUserId(user.id)
                onSuccess()
            } else {
                errorMessage = "Invalid email or password"
            }
        }
    }

    fun register(onSuccess: () -> Unit) {
        if (!validateInputs()) return
        
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            delay(1000)
            val existingUser = userDao.getUserByEmail(email)
            if (existingUser != null) {
                errorMessage = "An account with this email already exists"
                isLoading = false
            } else {
                userDao.register(User(email = email, password = password))
                isLoading = false
                onSuccess()
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            userPreferences.saveUserId(null)
        }
    }
}
