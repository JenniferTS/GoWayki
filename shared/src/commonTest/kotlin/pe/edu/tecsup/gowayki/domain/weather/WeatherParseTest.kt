package pe.edu.tecsup.gowayki.domain.weather

import kotlin.test.Test
import kotlin.test.assertEquals

class WeatherParseTest {
    @Test
    fun parsesTemperature() {
        val w = parseWeather("""{"current":{"temperature_2m":17.4,"weather_code":1}}""")
        assertEquals(17.4, w.temperatureC)
        assertEquals(1, w.weatherCode)
    }
}