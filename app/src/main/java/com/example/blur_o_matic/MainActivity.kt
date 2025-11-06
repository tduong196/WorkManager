package com.example.blur_o_matic

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val viewModel: BlurViewModel by viewModels { BlurViewModel.Factory }
        setContent {
            BlurScreen(viewModel)
        }
    }
}