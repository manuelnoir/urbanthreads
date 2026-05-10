package com.manuel.urbanthreads.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.manuel.urbanthreads.data.FashionPost
import com.manuel.urbanthreads.ui.viewmodel.FashionViewModel
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FashionFeedScreen(
    onBack: () -> Unit,
    onAddPostClick: () -> Unit,
    viewModel: FashionViewModel = viewModel()
) {
    val posts by viewModel.posts.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Fashion Hub") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = onAddPostClick) {
                        Icon(Icons.Default.Add, contentDescription = "Post Fashion")
                    }
                }
            )
        }
    ) { padding ->
        if (posts.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("No posts yet. Be the first to share your style!", color = Color.Gray)
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(onClick = onAddPostClick) {
                        Text("Share Your Fashion")
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.padding(padding).fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(posts) { post ->
                    FashionPostItem(post = post, onRate = { rating -> viewModel.ratePost(post.id, rating) })
                }
            }
        }
    }
}

@Composable
fun FashionPostItem(post: FashionPost, onRate: (Float) -> Unit) {
    val formattedRating = String.format(Locale.getDefault(), "%.1f", post.averageRating)
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column {
            AsyncImage(
                model = post.imageUrl,
                contentDescription = "Fashion Post",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp),
                contentScale = ContentScale.Crop
            )
            
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "@${post.username}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = post.description, style = MaterialTheme.typography.bodyMedium)
                
                Spacer(modifier = Modifier.height(12.dp))
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Rating: $formattedRating",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "(${post.ratingCount} rates)", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(text = "Rate this look:", style = MaterialTheme.typography.labelMedium)
                RatingBar(onRatingSelected = onRate)
            }
        }
    }
}

@Composable
fun RatingBar(onRatingSelected: (Float) -> Unit) {
    var currentRating by remember { mutableFloatStateOf(0f) }
    Row {
        (1..5).forEach { index ->
            IconButton(onClick = { 
                currentRating = index.toFloat()
                onRatingSelected(currentRating)
            }) {
                Icon(
                    imageVector = if (index <= currentRating) Icons.Default.Star else Icons.Default.StarBorder,
                    contentDescription = null,
                    tint = if (index <= currentRating) Color(0xFFFFC107) else Color.Gray
                )
            }
        }
    }
}
