package com.example.mychatasistapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Store your API key securely in local.properties / BuildConfig
        val repository = ChatRepository(apiKey = "AQ.Ab8RN6LAEG6ET0ftk99GcCpkepnRGV2R-gHU32svD7_l1eEclg")

        val viewModel = ViewModelProvider(
            this,
            object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    @Suppress("UNCHECKED_CAST")
                    return ChatViewModel(repository) as T
                }
            }
        )[ChatViewModel::class.java]

        setContent {
            MaterialTheme {
                ChatScreen(viewModel = viewModel)
            }
        }
    }
}
