package com.example.watchlisttracker

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class WatchViewModel : ViewModel() {

    private val initialItems = listOf(
        WatchlistItem(1, "Стальной алхимик", "2009, Bones, приключения, 64 эп.", Status.DONE),
        WatchlistItem(2, "Атака титанов", "2013, WIT/MAPPA, тёмное фэнтези, 87 эп.", Status.WATCHING),
        WatchlistItem(3, "Клинок, рассекающий демонов", "2019, ufotable, экшен, 55+ эп.", Status.PLANNED),
        WatchlistItem(4, "Тетрадь смерти", "2006, Madhouse, триллер, 37 эп.", Status.DONE),
        WatchlistItem(5, "Ванпанчмен", "2015, Madhouse, комедия/экшен, 24 эп.", Status.PLANNED),
        WatchlistItem(6, "Ходячий замок", "2004, Studio Ghibli, полнометражный фильм", Status.WATCHING),
        WatchlistItem(7, "Магическая битва", "2020, MAPPA, сверхъестественное, 47 эп.", Status.WATCHING),
        WatchlistItem(8, "Евангелион", "1995, Gainax, меха/драма, 26 эп.", Status.PLANNED),
        WatchlistItem(9, "Наруто", "2002, Pierrot, сёнэн, 220 эп.", Status.DONE),
        WatchlistItem(10, "Берсерк", "1997, OLM, тёмное фэнтези, 25 эп.", Status.PLANNED),
        WatchlistItem(11, "Твоё имя", "2016, CoMix Wave Films, полнометражный фильм", Status.DONE),
        WatchlistItem(12, "Форма голоса", "2016, Kyoto Animation, драма, полнометражный фильм", Status.PLANNED)
    )

    private val _uiState = MutableStateFlow(
        createUiState(
            items = initialItems,
            query = "",
            filter = null
        )
    )

    val uiState: StateFlow<WatchlistUiState> = _uiState.asStateFlow()

    fun updateQuery(newQuery: String) {
        _uiState.update { currentState ->
            createUiState(
                items = currentState.items,
                query = newQuery,
                filter = currentState.filter
            )
        }
    }

    fun setFilter(status: Status?) {
        _uiState.update { currentState ->
            createUiState(
                items = currentState.items,
                query = currentState.query,
                filter = status
            )
        }
    }

    fun toggleStatus(itemId: Int) {
        _uiState.update { currentState ->
            val updatedItems = currentState.items.map { item ->
                if (item.id == itemId) {
                    item.copy(status = getNextStatus(item.status))
                } else {
                    item
                }
            }

            createUiState(
                items = updatedItems,
                query = currentState.query,
                filter = currentState.filter
            )
        }
    }

    private fun getNextStatus(status: Status): Status {
        return when (status) {
            Status.PLANNED -> Status.WATCHING
            Status.WATCHING -> Status.DONE
            Status.DONE -> Status.PLANNED
        }
    }

    private fun createUiState(
        items: List<WatchlistItem>,
        query: String,
        filter: Status?
    ): WatchlistUiState {
        val filteredItems = items
            .filter { item ->
                query.isBlank() || item.title.contains(query, ignoreCase = true)
            }
            .filter { item ->
                filter == null || item.status == filter
            }

        return WatchlistUiState(
            items = items,
            filteredItems = filteredItems,
            query = query,
            filter = filter,
            totalCount = items.size,
            plannedCount = items.count { it.status == Status.PLANNED },
            watchingCount = items.count { it.status == Status.WATCHING },
            doneCount = items.count { it.status == Status.DONE }
        )
    }
}