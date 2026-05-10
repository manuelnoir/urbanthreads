package com.manuel.urbanthreads.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.manuel.urbanthreads.data.AppDatabase
import com.manuel.urbanthreads.data.FashionPost
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FashionViewModel(application: Application) : AndroidViewModel(application) {
    private val fashionDao = AppDatabase.getDatabase(application).fashionDao()

    val posts: StateFlow<List<FashionPost>> = fashionDao.getAllPosts()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        seedSamplePosts()
    }

    private fun seedSamplePosts() {
        viewModelScope.launch {
            val currentPosts = fashionDao.getAllPosts().first()
            if (currentPosts.isEmpty()) {
                val samples = listOf(
                    FashionPost(
                        username = "StyleIcon",
                        description = "Loving this summer vibes outfit! ☀️ #UrbanStyle",
                        imageUrl = "https://images.unsplash.com/photo-1515886657613-9f3515b0c78f?q=80&w=500",
                        ratingSum = 24f,
                        ratingCount = 5
                    ),
                    FashionPost(
                        username = "StreetWearKing",
                        description = "New sneakers arrived. What do you think? 👟",
                        imageUrl = "https://images.unsplash.com/photo-1552346154-21d32810aba3?q=80&w=500",
                        ratingSum = 18f,
                        ratingCount = 4
                    )
                )
                samples.forEach { fashionDao.insertPost(it) }
            }
        }
    }

    fun addPost(username: String, description: String, imageUrl: String) {
        viewModelScope.launch {
            val newPost = FashionPost(
                username = username,
                description = description,
                imageUrl = imageUrl
            )
            fashionDao.insertPost(newPost)
        }
    }

    fun ratePost(postId: Int, rating: Float) {
        viewModelScope.launch {
            val post = fashionDao.getPostById(postId)
            if (post != null) {
                val updatedPost = post.copy(
                    ratingSum = post.ratingSum + rating,
                    ratingCount = post.ratingCount + 1
                )
                fashionDao.updatePost(updatedPost)
            }
        }
    }
}
