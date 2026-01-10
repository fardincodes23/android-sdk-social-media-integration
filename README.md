# Research Topic: Interacting with Social Media

**Authors:** Fardin & Farhan

**Course:** CIS2250 - Mobile Application Development

**Date:** January 2026

---

## 1. Overview
This research topic explores how mobile applications communicate with social media platforms. For mobile developers, "interaction" typically falls into two categories:

1.  **Outbound (Sharing):** Sending text, images, or links from your app to platforms like Facebook, X (Twitter), or LinkedIn.
2.  **Inbound (Authentication):** Allowing users to "Sign in with Google" or "Log in with Facebook" (SSO).

## 2. The Core Concept: SDKs vs. Native Intents
Before writing code, it is important to understand the two ways to build this.

### What is an SDK? (The "Toolbox")
**SDK** stands for **S**oftware **D**evelopment **K**it.
Think of an SDK like a **pre-mixed cake box**.
* **Without an SDK:** You have to buy flour, sugar, and eggs separately and hope you get the chemistry right.
* **With an SDK:** Facebook or Google gives you a "box" of code that is pre-made. You just add it to your project, and it handles the hard work for you.

**The Trade-off:**
* **SDKs are powerful** (they let you do complex things like Log In), but they are **heavy** (they increase app size) and **strict** (you need API keys and permissions).
* **Native Intents are simple**, but they can only do basic things like sharing text.

---

## 3. Implementation Strategies

### Strategy A: The Native Sharesheet (No SDK)
**Best for:** Simply sharing a link, text, or photo.
**Difficulty:** Low (Beginner Friendly)

You do not need a specific "Facebook Kit" just to share a photo. You can use the Android System to find *any* app capable of sharing. We use **Implicit Intents** for this.

**How it works:**
You tell Android: *"I have text to share."* Android then asks the user: *"Which app do you want to use?"*

**Code Example (Kotlin):**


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