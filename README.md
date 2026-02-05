# No SDK Social Media App — Android (Kotlin + Compose)

**Authors:** Fardin & Farhan
**Course:** CIS2250 - Mobile Application Development

This repository demonstrates a native Android social media application built entirely with **Kotlin** and **Jetpack Compose**, without relying on any external SDKs. 

The project serves as a blueprint for students or developers to understand dynamic data handling, reactive UI, and state management in a modern Android environment.

## 🎬 Features
* **Dynamic Post Feed:** View a list of posts with usernames, content, and like counts.
* **Like Button:** Increment likes dynamically for each post using state hoisting.
* **Create Post:** Add new posts in real-time using input fields.
* **Zero Dependencies:** Fully native implementation with no external SDKs required.

## 📱 App Screenshots / Demo
![App Screenshot](path/to/your/image.png)

## 📜 History of Android Development
* **2008:** Android development started with the release of the Android SDK and the first Android devices.
* **2017:** Kotlin was officially supported by Google as a first-class language for Android, providing modern syntax and improved safety.
* **2021:** **Jetpack Compose** was released, introducing a declarative UI framework. This made it easier to build responsive Android apps without using XML layouts.

This project demonstrates modern Compose practices in a small social media-style application, showing state-driven UI updates and dynamic lists.

## ⚙️ Environment & Setup
To run this project, you need:
* **IDE:** Android Studio (Arctic Fox or newer recommended)
* **Build System:** Kotlin DSL build configuration
* **Minimum SDK:** 26
* **Target SDK:** 36

---

## 🛠️ Technical Implementation

### Step 1: Define the Data Model
We use a data class that holds the post information. We use `mutableStateOf` for the likes so that the UI updates automatically when the number changes.

```kotlin
data class Post(
    val id: Int,
    val username: String,
    val content: String,
) {
    // likes is a Compose observable property to allow dynamic updates
    var likes by mutableStateOf(0)
}

### Step 2: Build the UI with Compose
We utilize standard Compose components to build the interface without XML:

* **Column / LazyColumn:** Vertical layouts for the feed.
* **OutlinedTextField:** For creating new posts.
* **Button:** To post or like.
* **Card:** To display individual posts.
* **Spacer:** For spacing between elements.

**Feed Implementation:**
```kotlin
LazyColumn {
    items(posts) { post ->
        PostItem(post)
    }
}

### Step 3: Manage State & Interactivity
We use Jetpack Compose's state management to handle interactivity:

* **`mutableStateListOf<Post>()`**: An observable list that tracks all posts.
* **`mutableStateOf`**: Tracks likes and input text fields.
* **Dynamic updates**: Clicking "Like" increments the count; creating a post adds it to the top of the feed instantly.

**Like Button Logic:**
```kotlin
Button(onClick = { post.likes++ }) {
    Text("Like (${post.likes})")
}


## ✅ Summary Checklist
- [x] Install Android Studio and set up Kotlin DSL
- [x] Create a `Post` data class with observable likes
- [x] Use `mutableStateListOf` to manage posts dynamically
- [x] Build UI using Jetpack Compose components (`LazyColumn`, `Column`, `Card`)
- [x] Implement dynamic interactivity: likes and creating new posts