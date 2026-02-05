package ca.hccis.nosdksocialmedia

import android.os.Bundle

import androidx.activity.ComponentActivity

import androidx.activity.compose.setContent

import androidx.compose.foundation.layout.*

import androidx.compose.foundation.lazy.LazyColumn

import androidx.compose.foundation.lazy.items

import androidx.compose.material3.*

import androidx.compose.runtime.*

import androidx.compose.ui.Modifier

import androidx.compose.ui.unit.dp

import androidx.compose.runtime.getValue

import androidx.compose.runtime.setValue

// Post data class with observable likes

data class Post(

    val id: Int,

    val username: String,

    val content: String,

    ) {

    var likes by mutableStateOf(0)

}

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            MaterialTheme {

                SocialMediaApp()

            }

        }

    }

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

    Column(modifier = Modifier

        .fillMaxSize()

        .padding(16.dp)) {

        // Input fields for creating a new post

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

        Spacer(modifier = Modifier.height(8.dp))

        Button(

            onClick = {

                if (newUsername.isNotBlank() && newContent.isNotBlank()) {

                    // Add new post to the top of the feed

                    val newPost = Post(posts.size + 1, newUsername, newContent)

                    posts.add(0, newPost)

                    // Reset input fields

                    newUsername = ""

                    newContent = ""

                }

            },

            modifier = Modifier.fillMaxWidth()

        ) {

            Text("Post")

        }

        Spacer(modifier = Modifier.height(16.dp))

        // LazyColumn for feed

        LazyColumn(modifier = Modifier.fillMaxSize()) {

            items(posts) { post ->

                PostItem(post)

            }

        }

    }

}

@Composable

fun PostItem(post: Post) {

    Card(

        modifier = Modifier

            .fillMaxWidth()

            .padding(bottom = 12.dp)

    ) {

        Column(modifier = Modifier.padding(12.dp)) {

            Text(

                text = post.username,

                style = MaterialTheme.typography.titleMedium

            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(text = post.content)

            Spacer(modifier = Modifier.height(8.dp))

            Button(onClick = { post.likes++ }) {

                Text("Like (${post.likes})")

            }

        }

    }

}

