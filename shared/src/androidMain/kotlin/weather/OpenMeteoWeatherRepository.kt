package pe.edu.tecsup.gowayki.domain.weather

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL

private const val URL_CLIMA =
    "https://api.open-meteo.com/v1/forecast?latitude=-16.40&longitude=-71.54&current=temperature_2m,weather_code"

class OpenMeteoWeatherRepository : WeatherRepository {
    override suspend fun current(): Weather = withContext(Dispatchers.IO) {
        val conn = URL(URL_CLIMA).openConnection() as HttpURLConnection
        try {
            conn.connectTimeout = 8000
            conn.readTimeout = 8000
            if (conn.responseCode != 200) error("HTTP ${conn.responseCode}")
            parseWeather(conn.inputStream.bufferedReader().use { it.readText() })
        } finally {
            conn.disconnect()
        }
    }
}

actual fun createWeatherRepository(): WeatherRepository = OpenMeteoWeatherRepository()