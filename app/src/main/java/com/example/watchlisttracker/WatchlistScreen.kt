package com.example.watchlisttracker

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val DarkBackground = Color(0xFF0B0506)
private val CardBackground = Color(0xFF1A0B0D)
private val RedAccent = Color(0xFFE53935)
private val SoftRed = Color(0xFFFF6B6B)
private val TextSecondary = Color(0xFFD8BABA)

@Composable
fun WatchlistScreen(
    uiState: WatchlistUiState,
    onQueryChange: (String) -> Unit,
    onFilterChange: (Status?) -> Unit,
    onStatusToggle: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF210608),
                        DarkBackground,
                        Color(0xFF050505)
                    )
                )
            )
            .padding(16.dp)
    ) {
        Text(
            text = "Anime Tracker",
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White
        )

        Text(
            text = "Список аниме для просмотра",
            style = MaterialTheme.typography.bodyMedium,
            color = TextSecondary,
            modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
        )

        OutlinedTextField(
            value = uiState.query,
            onValueChange = onQueryChange,
            label = { Text("Поиск по названию") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = RedAccent,
                unfocusedBorderColor = TextSecondary,
                focusedLabelColor = RedAccent,
                unfocusedLabelColor = TextSecondary,
                cursorColor = RedAccent
            )
        )

        StatisticsBlock(uiState = uiState)

        FilterRow(
            currentFilter = uiState.filter,
            onFilterChange = onFilterChange
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (uiState.filteredItems.isEmpty()) {
            EmptyResult()
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(
                    items = uiState.filteredItems,
                    key = { item -> item.id }
                ) { item ->
                    WatchlistItemRow(
                        item = item,
                        onStatusToggle = onStatusToggle
                    )
                }
            }
        }
    }
}

@Composable
fun StatisticsBlock(uiState: WatchlistUiState) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 14.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardBackground
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Статистика",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = "Всего: ${uiState.totalCount}", color = TextSecondary)
            Text(text = "Planned: ${uiState.plannedCount}", color = TextSecondary)
            Text(text = "Watching: ${uiState.watchingCount}", color = TextSecondary)
            Text(text = "Done: ${uiState.doneCount}", color = TextSecondary)
        }
    }
}

@Composable
fun FilterRow(
    currentFilter: Status?,
    onFilterChange: (Status?) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(bottom = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        FilterChip(
            selected = currentFilter == null,
            onClick = { onFilterChange(null) },
            label = { Text("All") },
            colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = RedAccent,
                selectedLabelColor = Color.White,
                labelColor = TextSecondary,
                containerColor = CardBackground
            )
        )

        Status.entries.forEach { status ->
            FilterChip(
                selected = currentFilter == status,
                onClick = { onFilterChange(status) },
                label = { Text(status.title) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = RedAccent,
                    selectedLabelColor = Color.White,
                    labelColor = TextSecondary,
                    containerColor = CardBackground
                )
            )
        }
    }
}

@Composable
fun WatchlistItemRow(
    item: WatchlistItem,
    onStatusToggle: (Int) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardBackground
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = item.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Статус: ${item.status.title}",
                    style = MaterialTheme.typography.bodySmall,
                    color = SoftRed
                )
            }

            Column {
                Text(
                    text = item.status.title,
                    style = MaterialTheme.typography.labelLarge,
                    color = SoftRed
                )

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = { onStatusToggle(item.id) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = RedAccent,
                        contentColor = Color.White
                    )
                ) {
                    Text("Next")
                }
            }
        }
    }
}

@Composable
fun EmptyResult() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardBackground
        )
    ) {
        Text(
            text = "Ничего не найдено",
            style = MaterialTheme.typography.bodyLarge,
            color = TextSecondary,
            modifier = Modifier.padding(16.dp)
        )
    }
}