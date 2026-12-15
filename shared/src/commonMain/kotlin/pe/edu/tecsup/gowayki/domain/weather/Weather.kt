package pe.edu.tecsup.gowayki.domain.weather

import pe.edu.tecsup.gowayki.data.citypack.parseJson

data class Weather(val temperatureC: Double, val weatherCode: Int)

sealed interface WeatherUiState {
    data object Loading : WeatherUiState
    data class Success(val weather: Weather) : WeatherUiState
    data class Error(val message: String) : WeatherUiState
}

interface WeatherRepository {
    suspend fun current(): Weather
}

/** Cada plataforma crea su propio cliente HTTP. */
expect fun createWeatherRepository(): WeatherRepository

fun parseWeather(json: String): Weather {
    val current = (parseJson(json) as? Map<*, *>)?.get("current") as? Map<*, *>
        ?: error("respuesta sin 'current'")
    val temp = (current["temperature_2m"] as? Number)?.toDouble() ?: error("sin temperatura")
    val code = (current["weather_code"] as? Number)?.toInt() ?: 0
    return Weather(temp, code)
}