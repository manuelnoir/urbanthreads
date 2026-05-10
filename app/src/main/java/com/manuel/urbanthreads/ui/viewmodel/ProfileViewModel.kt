package com.manuel.urbanthreads.ui.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.manuel.urbanthreads.data.AppDatabase
import com.manuel.urbanthreads.data.User
import com.manuel.urbanthreads.data.UserPreferences
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class ProfileViewModel(application: Application) : AndroidViewModel(application) {
    private val userDao = AppDatabase.getDatabase(application).userDao()
    private val userPreferences = UserPreferences(application)

    var user by mutableStateOf<User?>(null)
        private set

    var name by mutableStateOf("")
    var profilePictureUrl by mutableStateOf("")
    var isEditing by mutableStateOf(false)
    var isSaving by mutableStateOf(false)

    init {
        loadUserProfile()
    }

    private fun loadUserProfile() {
        viewModelScope.launch {
            val userId = userPreferences.loggedInUserId.first()
            if (userId != null) {
                user = userDao.getUserById(userId)
                user?.let {
                    name = it.name
                    profilePictureUrl = it.profilePictureUrl
                }
            }
        }
    }

    fun startEditing() {
        isEditing = true
    }

    fun cancelEditing() {
        isEditing = false
        user?.let {
            name = it.name
            profilePictureUrl = it.profilePictureUrl
        }
    }

    fun saveProfile() {
        viewModelScope.launch {
            isSaving = true
            user?.let {
                val updatedUser = it.copy(name = name, profilePictureUrl = profilePictureUrl)
                userDao.updateUser(updatedUser)
                user = updatedUser
            }
            isSaving = false
            isEditing = false
        }
    }
}
