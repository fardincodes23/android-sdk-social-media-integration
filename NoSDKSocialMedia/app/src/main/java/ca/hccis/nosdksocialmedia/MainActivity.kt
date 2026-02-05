package com.example.nosdksocialmedia

import android.os.Bundle

import androidx.activity.ComponentActivity

import androidx.activity.compose.setContent

import androidx.compose.material3.MaterialTheme
import ca.hccis.nosdksocialmedia.SocialMediaApp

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

