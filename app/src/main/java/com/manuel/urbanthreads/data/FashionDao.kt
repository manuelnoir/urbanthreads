package com.manuel.urbanthreads.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface FashionDao {
    @Query("SELECT * FROM fashion_posts ORDER BY timestamp DESC")
    fun getAllPosts(): Flow<List<FashionPost>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPost(post: FashionPost)

    @Update
    suspend fun updatePost(post: FashionPost)

    @Query("SELECT * FROM fashion_posts WHERE id = :postId")
    suspend fun getPostById(postId: Int): FashionPost?
}
