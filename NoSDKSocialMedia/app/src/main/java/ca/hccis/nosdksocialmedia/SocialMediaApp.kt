package ca.hccis.nosdksocialmedia

import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

// Post data class with observable likes
data class Post(
    val id: Int,
    val username: String,
    val content: String,
) {
    var likes by mutableStateOf(0)
}

@Composable
fun SocialMediaApp() {
    // Posts list
    val posts = remember {
        mutableStateListOf(
            Post(1, "alice", "Hello Android World!").apply { likes = 2 },
            Post(2, "bob", "Kotlin makes Android easier 🔥").apply { likes = 5 },
            Post(3, "charlie", "Building social media without SDKs").apply { likes = 1 }
        )
    }

    // State for new post input
    var newUsername by remember { mutableStateOf("") }
    var newContent by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        // --- Input Section ---
        Text("Create Post", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = newUsername,
            onValueChange = { newUsername = it },
            label = { Text("Username") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = newContent,
            onValueChange = { newContent = it },
            label = { Text("Content") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                if (newUsername.isNotBlank() && newContent.isNotBlank()) {
                    val newPost = Post(posts.size + 1, newUsername, newContent)
                    posts.add(0, newPost) // Add to top
                    newUsername = ""
                    newContent = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Post Update")
        }

        Divider(modifier = Modifier.padding(vertical = 24.dp))

        // --- Feed Section ---
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(posts) { post ->
                PostItem(post)
            }
        }
    }
}

@Composable
fun PostItem(post: Post) {
    val context = LocalContext.current // Need this context to launch the Intent

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "@${post.username}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = post.content,
                style = MaterialTheme.typography.bodyLarge
            )
            Spacer(modifier = Modifier.height(12.dp))

            // Row for Buttons (Like and Share)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                // LIKE BUTTON
                Button(
                    onClick = { post.likes++ },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Default.ThumbUp, contentDescription = "Like", tint = MaterialTheme.colorScheme.onSecondaryContainer)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "${post.likes}", color = MaterialTheme.colorScheme.onSecondaryContainer)
                }

                Spacer(modifier = Modifier.width(8.dp))

                // SHARE BUTTON (The Native Intent Feature)
                Button(
                    onClick = {
                        // --- THIS IS THE NATIVE INTENT CODE ---
                        val sendIntent = Intent().apply {
                            action = Intent.ACTION_SEND
                            putExtra(Intent.EXTRA_TEXT, "${post.username} says: ${post.content}")
                            type = "text/plain"
                        }
                        val shareIntent = Intent.createChooser(sendIntent, "Share post via...")
                        context.startActivity(shareIntent)
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Default.Share, contentDescription = "Share")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Share")
                }
            }
        }
    }
}