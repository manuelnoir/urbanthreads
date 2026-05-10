package com.manuel.urbanthreads.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "fashion_posts")
data class FashionPost(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val username: String,
    val imageUrl: String,
    val description: String,
    val timestamp: Long = System.currentTimeMillis(),
    val ratingSum: Float = 0f,
    val ratingCount: Int = 0
) {
    val averageRating: Float
        get() = if (ratingCount > 0) ratingSum / ratingCount else 0f
}
