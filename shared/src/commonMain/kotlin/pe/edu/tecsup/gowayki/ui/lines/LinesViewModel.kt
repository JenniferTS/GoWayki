package pe.edu.tecsup.gowayki.ui.lines

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import pe.edu.tecsup.gowayki.domain.lines.LineSummary
import pe.edu.tecsup.gowayki.domain.lines.filterLines

data class LinesUiState(
    val query: String = "",
    val all: List<LineSummary> = emptyList(),
    val results: List<LineSummary> = emptyList(),
    val selectedId: String? = null,
)

class LinesViewModel {
    private val _state = MutableStateFlow(LinesUiState())
    val state: StateFlow<LinesUiState> = _state.asStateFlow()

    fun onLinesLoaded(lines: List<LineSummary>) =
        _state.update { it.copy(all = lines, results = filterLines(it.query, lines)) }

    fun onQueryChange(text: String) =
        _state.update { it.copy(query = text, results = filterLines(text, it.all)) }

    fun onClear() = onQueryChange("")

    fun onSelect(id: String) = _state.update { it.copy(selectedId = id) }
}