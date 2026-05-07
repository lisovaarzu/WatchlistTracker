package com.example.watchlisttracker

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.watchlisttracker.ui.theme.WatchlistTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.BLACK
        window.navigationBarColor = Color.BLACK

        setContent {
            WatchlistTrackerTheme {
                val viewModel: WatchViewModel = viewModel()
                val uiState by viewModel.uiState.collectAsState()

                WatchlistScreen(
                    uiState = uiState,
                    onQueryChange = viewModel::updateQuery,
                    onFilterChange = viewModel::setFilter,
                    onStatusToggle = viewModel::toggleStatus
                )
            }
        }
    }
}