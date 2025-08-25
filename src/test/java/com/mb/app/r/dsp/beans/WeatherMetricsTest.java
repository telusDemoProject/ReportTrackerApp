package com.mb.app.r.dsp.beans;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("WeatherMetrics Tests")
@Execution(ExecutionMode.CONCURRENT)
class WeatherMetricsTest {

    @Nested
    @DisplayName("Builder and Basic Operations")
    class BuilderTests {
        
        @Test
        @DisplayName("Should create instance with builder pattern")
        void shouldCreateInstanceWithBuilder() {
            WeatherMetrics metrics = WeatherMetrics.builder()
                    .temperature(25.5)
                    .humidity(60.0)
                    .windSpeed(10.2)
                    .description("Clear sky")
                    .aqi(45.0)
                    .build();
            
            assertThat(metrics.getTemperature()).isEqualTo(25.5);
            assertThat(metrics.getHumidity()).isEqualTo(60.0);
            assertThat(metrics.getWindSpeed()).isEqualTo(10.2);
            assertThat(metrics.getDescription()).isEqualTo("Clear sky");
            assertThat(metrics.getAqi()).isEqualTo(45.0);
        }
    }
    
    @Nested
    @DisplayName("Air Quality Category Tests")
    class AirQualityTests {
        
        @ParameterizedTest
        @CsvSource({
            "25, Good",
            "75, Moderate",
            "125, Unhealthy for Sensitive Groups",
            "175, Unhealthy",
            "250, Very Unhealthy",
            "350, Hazardous"
        })
        @DisplayName("Should categorize air quality correctly")
        void shouldCategorizeAirQualityCorrectly(double aqi, String expectedCategory) {
            WeatherMetrics metrics = WeatherMetrics.builder().aqi(aqi).build();
            assertThat(metrics.getAirQualityCategory()).isEqualTo(expectedCategory);
        }
    }
    
    @Nested
    @DisplayName("Weather Condition Tests")
    class WeatherConditionTests {
        
        @Test
        @DisplayName("Should identify favorable weather conditions")
        void shouldIdentifyFavorableWeatherConditions() {
            WeatherMetrics metrics = WeatherMetrics.builder()
                    .aqi(50)
                    .humidity(50)
                    .windSpeed(15)
                    .build();
            
            assertThat(metrics.isFavorableWeather()).isTrue();
        }
        
        @Test
        @DisplayName("Should identify unfavorable weather conditions")
        void shouldIdentifyUnfavorableWeatherConditions() {
            WeatherMetrics metrics = WeatherMetrics.builder()
                    .aqi(150)
                    .humidity(80)
                    .windSpeed(30)
                    .build();
            
            assertThat(metrics.isFavorableWeather()).isFalse();
        }
    }
    
    @Test
    @DisplayName("Should convert temperature to Fahrenheit")
    void shouldConvertTemperatureToFahrenheit() {
        WeatherMetrics metrics = WeatherMetrics.builder().temperature(25.0).build();
        assertThat(metrics.getTemperatureInFahrenheit()).isEqualTo(77.0);
    }
}