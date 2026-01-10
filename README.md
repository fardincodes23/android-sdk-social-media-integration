# Research Topic: Interacting with Social Media

## 1. Overview
This research topic explores how mobile applications communicate with social media platforms. For mobile developers, "interaction" typically falls into two categories:
1.  **Outbound (Sharing):** Sending text, images, or links from your app to platforms like Facebook, X (Twitter), or LinkedIn.
2.  **Inbound (Authentication/Data):** Allowing users to sign in using social accounts (SSO) or retrieving user data (profile photos, friend lists).

## 2. Implementation Strategies

### Strategy A: The Native Sharesheet (Implicit Intents)
**Best for:** Simple sharing of text, URLs, or images.
**Difficulty:** Low
**Dependencies:** None

The most efficient way to interact with social media on Android is not to integrate a specific SDK (like Facebook's), but to use the Android OS to find *any* app capable of sharing. This relies on **Implicit Intents**.

**Code Example (Kotlin):**

```kotlin
fun shareToSocialMedia(context: Context, textToShare: String) {
    // 1. Create the Intent with ACTION_SEND
    val sendIntent: Intent = Intent().apply {
        action = Intent.ACTION_SEND
        putExtra(Intent.EXTRA_TEXT, textToShare)
        type = "text/plain"
    }

    // 2. Create the "Chooser" (The UI that asks: "Share with...?")
    val shareIntent = Intent.createChooser(sendIntent, "Share this via...")

    // 3. Launch the activity
    context.startActivity(shareIntent)
}