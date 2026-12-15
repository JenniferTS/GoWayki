package pe.edu.tecsup.gowayki.ui.weather

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import pe.edu.tecsup.gowayki.domain.weather.WeatherRepository
import pe.edu.tecsup.gowayki.domain.weather.WeatherUiState
import pe.edu.tecsup.gowayki.domain.weather.createWeatherRepository

class WeatherViewModel(
    private val repository: WeatherRepository,
    private val scope: CoroutineScope,
) {
    private val _state = MutableStateFlow<WeatherUiState>(WeatherUiState.Loading)
    val state: StateFlow<WeatherUiState> = _state.asStateFlow()

    fun load() {
        scope.launch {
            _state.value = WeatherUiState.Loading
            _state.value = try {
                WeatherUiState.Success(repository.current())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                WeatherUiState.Error("Sin conexión")
            }
        }
    }
}