package com.ai.advent.challenge.presentation.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.ai.advent.challenge.di.mainDIComponent
import com.ai.advent.challenge.presentation.MainViewModel
import com.ai.advent.challenge.presentation.ui.theme.AIAdventChallengeTheme

class MainActivity : ComponentActivity() {

    private val mainViewModel by viewModels<MainViewModel>(
        factoryProducer = { mainDIComponent().vmFactory() }
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AIAdventChallengeTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { paddings ->
                    MainScreen(
                        vm = mainViewModel,
                        modifier = Modifier.padding(paddingValues = paddings)
                    )
                }
            }
        }
    }
}