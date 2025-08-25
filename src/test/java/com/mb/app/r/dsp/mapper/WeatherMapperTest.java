package com.mb.app.r.dsp.mapper;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mb.app.r.dsp.beans.WeatherMetrics;
import com.mb.app.r.dsp.dto.ForecastSummaryDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;

@DisplayName("WeatherMapper Tests")
@Execution(ExecutionMode.CONCURRENT)
class WeatherMapperTest {

    private WeatherMapper weatherMapper;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        weatherMapper = new WeatherMapper();
        objectMapper = new ObjectMapper();
    }

    @Nested
    @DisplayName("Weather Metrics Mapping Tests")
    class WeatherMetricsMappingTests {
        
        @Test
        @DisplayName("Should map complete weather metrics successfully")
        void shouldMapCompleteWeatherMetricsSuccessfully() throws Exception {
            String currentJson = "{\"data\":[{\"temp\":25.5,\"rh\":60.0,\"wind_spd\":10.2,\"weather\":{\"description\":\"Clear sky\"}}]}";
            String aqiJson = "{\"data\":[{\"aqi\":45.0}]}";
            
            JsonNode currentNode = objectMapper.readTree(currentJson);
            JsonNode aqiNode = objectMapper.readTree(aqiJson);

            WeatherMetrics result = weatherMapper.toWeatherMetrics(currentNode, aqiNode);

            assertThat(result).isNotNull();
            assertThat(result.getTemperature()).isEqualTo(25.5);
            assertThat(result.getHumidity()).isEqualTo(60.0);
            assertThat(result.getWindSpeed()).isEqualTo(10.2);
            assertThat(result.getDescription()).isEqualTo("Clear sky");
            assertThat(result.getAqi()).isEqualTo(45.0);
        }
        
        @Test
        @DisplayName("Should handle missing weather description gracefully")
        void shouldHandleMissingWeatherDescriptionGracefully() throws Exception {
            String currentJson = "{\"data\":[{\"temp\":25.5,\"rh\":60.0,\"wind_spd\":10.2}]}";
            String aqiJson = "{\"data\":[{\"aqi\":45.0}]}";
            
            JsonNode currentNode = objectMapper.readTree(currentJson);
            JsonNode aqiNode = objectMapper.readTree(aqiJson);

            WeatherMetrics result = weatherMapper.toWeatherMetrics(currentNode, aqiNode);

            assertThat(result).isNotNull();
            assertThat(result.getDescription()).isEqualTo("Unknown");
        }
        
        @Test
        @DisplayName("Should throw exception for invalid current weather structure")
        void shouldThrowExceptionForInvalidCurrentWeatherStructure() throws Exception {
            String invalidJson = "{\"invalid\":[]}";
            String aqiJson = "{\"data\":[{\"aqi\":45.0}]}";
            
            JsonNode currentNode = objectMapper.readTree(invalidJson);
            JsonNode aqiNode = objectMapper.readTree(aqiJson);

            assertThrows(RuntimeException.class, () -> 
                weatherMapper.toWeatherMetrics(currentNode, aqiNode));
        }
    }

    @Nested
    @DisplayName("Forecast List Mapping Tests")
    class ForecastListMappingTests {
        
        @Test
        @DisplayName("Should map forecast list successfully")
        void shouldMapForecastListSuccessfully() throws Exception {
            String forecastJson = "{\"data\":[{\"datetime\":\"2023-01-01\",\"max_temp\":28.0,\"min_temp\":15.0,\"rh\":65.0}," +
                                  "{\"datetime\":\"2023-01-02\",\"max_temp\":30.0,\"min_temp\":18.0,\"rh\":70.0}]}";
            
            JsonNode forecastNode = objectMapper.readTree(forecastJson);

            List<ForecastSummaryDTO> result = weatherMapper.toForecastList(forecastNode);

            assertThat(result).isNotNull().hasSize(2);
            
            ForecastSummaryDTO first = result.get(0);
            assertThat(first.getDate()).isEqualTo("2023-01-01");
            assertThat(first.getMaxTemp()).isEqualTo(28.0);
            assertThat(first.getMinTemp()).isEqualTo(15.0);
            assertThat(first.getAvgHumidity()).isEqualTo(65.0);
            
            ForecastSummaryDTO second = result.get(1);
            assertThat(second.getDate()).isEqualTo("2023-01-02");
            assertThat(second.getMaxTemp()).isEqualTo(30.0);
            assertThat(second.getMinTemp()).isEqualTo(18.0);
            assertThat(second.getAvgHumidity()).isEqualTo(70.0);
        }
        
        @Test
        @DisplayName("Should filter out invalid forecast entries")
        void shouldFilterOutInvalidForecastEntries() throws Exception {
            String forecastJson = "{\"data\":[{\"datetime\":\"2023-01-01\",\"max_temp\":28.0,\"min_temp\":15.0,\"rh\":65.0}," +
                                  "{\"max_temp\":30.0,\"min_temp\":18.0,\"rh\":70.0}]}";
            
            JsonNode forecastNode = objectMapper.readTree(forecastJson);

            List<ForecastSummaryDTO> result = weatherMapper.toForecastList(forecastNode);

            assertThat(result).hasSize(1);
            assertThat(result.get(0).getDate()).isEqualTo("2023-01-01");
        }
        
        @Test
        @DisplayName("Should throw exception for invalid forecast structure")
        void shouldThrowExceptionForInvalidForecastStructure() throws Exception {
            String invalidJson = "{\"invalid\":[]}";
            
            JsonNode forecastNode = objectMapper.readTree(invalidJson);

            assertThrows(IllegalArgumentException.class, () -> 
                weatherMapper.toForecastList(forecastNode));
        }
        
        @Test
        @DisplayName("Should handle empty forecast data")
        void shouldHandleEmptyForecastData() throws Exception {
            String emptyJson = "{\"data\":[]}";
            
            JsonNode forecastNode = objectMapper.readTree(emptyJson);

            List<ForecastSummaryDTO> result = weatherMapper.toForecastList(forecastNode);

            assertThat(result).isEmpty();
        }
    }
    
    @Nested
    @DisplayName("Error Handling Tests")
    class ErrorHandlingTests {
        
        @Test
        @DisplayName("Should handle null input gracefully")
        void shouldHandleNullInputGracefully() {
            assertThrows(RuntimeException.class, () -> 
                weatherMapper.toWeatherMetrics(null, null));
            
            assertThrows(RuntimeException.class, () -> 
                weatherMapper.toForecastList(null));
        }
        
        @ParameterizedTest
        @MethodSource("provideInvalidJsonStructures")
        @DisplayName("Should handle various invalid JSON structures")
        void shouldHandleVariousInvalidJsonStructures(String description, String jsonString) throws Exception {
            JsonNode invalidNode = objectMapper.readTree(jsonString);
            
            assertThrows(Exception.class, () -> 
                weatherMapper.toWeatherMetrics(invalidNode, invalidNode),
                "Should throw exception for: " + description);
        }
        
        static Stream<Arguments> provideInvalidJsonStructures() {
            return Stream.of(
                Arguments.of("Empty object", "{}"),
                Arguments.of("Missing data array", "{\"other\":[{\"temp\":25.5}]}"),
                Arguments.of("Empty data array", "{\"data\":[]}"),
                Arguments.of("Non-array data", "{\"data\":{\"temp\":25.5}}")
            );
        }
    }
}