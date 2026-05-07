package com.example.watchlisttracker

data class WatchlistUiState(
    val items: List<WatchlistItem> = emptyList(),
    val filteredItems: List<WatchlistItem> = emptyList(),
    val query: String = "",
    val filter: Status? = null,
    val totalCount: Int = 0,
    val plannedCount: Int = 0,
    val watchingCount: Int = 0,
    val doneCount: Int = 0
)