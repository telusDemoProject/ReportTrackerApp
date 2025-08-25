package com.mb.app.r.dsp.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mb.app.r.dsp.beans.WeatherMetrics;
import com.mb.app.r.dsp.dao.WeatherDAO;
import com.mb.app.r.dsp.dto.ForecastSummaryDTO;
import com.mb.app.r.dsp.dto.WeatherResponseDTO;
import com.mb.app.r.dsp.mapper.WeatherMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

/**
 * Modern JUnit 5 test suite for WeatherServiceImpl.
 * 
 * @author jsharma
 * @version 2.0
 * @since 1.0
 */
@DisplayName("WeatherServiceImpl Tests")
@ExtendWith(MockitoExtension.class)
class WeatherServiceImplTest {

    @Mock
    private WeatherDAO weatherDAO;
    
    @Mock
    private WeatherMapper mapper;
    
    private WeatherServiceImpl weatherService;
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        weatherService = new WeatherServiceImpl(weatherDAO, mapper);
        objectMapper = new ObjectMapper();
    }

    @Nested
    @DisplayName("Get Weather Tests")
    class GetWeatherTests {

        @Test
        @DisplayName("Should return weather data for valid city")
        void shouldReturnWeatherDataForValidCity() throws Exception {
            // Given
            String city = "London";
            JsonNode currentWeather = objectMapper.readTree("{\"data\":[{\"temp\":20.5}]}");
            JsonNode forecast = objectMapper.readTree("{\"data\":[{\"datetime\":\"2023-12-25\"}]}");
            JsonNode aqi = objectMapper.readTree("{\"data\":[{\"aqi\":50}]}");
            
            WeatherMetrics metrics = WeatherMetrics.builder()
                    .temperature(20.5)
                    .build();
            
            List<ForecastSummaryDTO> forecasts = List.of(new ForecastSummaryDTO());
            
            when(weatherDAO.getCurrentWeather(city)).thenReturn(Optional.of(currentWeather));
            when(weatherDAO.getForecast(city)).thenReturn(Optional.of(forecast));
            when(weatherDAO.getAirQuality(city)).thenReturn(Optional.of(aqi));
            when(mapper.toWeatherMetrics(currentWeather, aqi)).thenReturn(metrics);
            when(mapper.toForecastList(forecast)).thenReturn(forecasts);

            // When
            WeatherResponseDTO result = weatherService.getWeather(city);

            // Then
            assertThat(result).isNotNull();
            assertThat(result.getCity()).isEqualTo(city);
            assertThat(result.getCurrent()).isEqualTo(metrics);
            assertThat(result.getForecast()).isEqualTo(forecasts);
            
            verify(weatherDAO).getCurrentWeather(city);
            verify(weatherDAO).getForecast(city);
            verify(weatherDAO).getAirQuality(city);
        }

        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {"   ", "\t", "\n"})
        @DisplayName("Should throw exception for invalid city")
        void shouldThrowExceptionForInvalidCity(String invalidCity) {
            assertThrows(IllegalArgumentException.class, () -> 
                weatherService.getWeather(invalidCity));
        }

        @Test
        @DisplayName("Should throw exception when current weather data is missing")
        void shouldThrowExceptionWhenCurrentWeatherDataIsMissing() {
            // Given
            String city = "London";
            when(weatherDAO.getCurrentWeather(city)).thenReturn(Optional.empty());
            when(weatherDAO.getForecast(city)).thenReturn(Optional.of(mock(JsonNode.class)));
            when(weatherDAO.getAirQuality(city)).thenReturn(Optional.of(mock(JsonNode.class)));

            // When & Then
            assertThrows(RuntimeException.class, () -> 
                weatherService.getWeather(city));
        }
    }

    @Nested
    @DisplayName("Async Weather Tests")
    class AsyncWeatherTests {

        @Test
        @DisplayName("Should return weather data asynchronously")
        void shouldReturnWeatherDataAsynchronously() throws Exception {
            // Given
            String city = "Paris";
            JsonNode mockNode = mock(JsonNode.class);
            WeatherMetrics metrics = WeatherMetrics.builder().temperature(15.0).build();
            
            when(weatherDAO.getCurrentWeather(city)).thenReturn(Optional.of(mockNode));
            when(weatherDAO.getForecast(city)).thenReturn(Optional.of(mockNode));
            when(weatherDAO.getAirQuality(city)).thenReturn(Optional.of(mockNode));
            when(mapper.toWeatherMetrics(any(), any())).thenReturn(metrics);
            when(mapper.toForecastList(any())).thenReturn(List.of());

            // When
            CompletableFuture<WeatherResponseDTO> future = weatherService.getWeatherAsync(city);
            WeatherResponseDTO result = future.get();

            // Then
            assertThat(result).isNotNull();
            assertThat(result.getCity()).isEqualTo(city);
            assertThat(future.isDone()).isTrue();
        }
    }

    @Nested
    @DisplayName("Error Handling Tests")
    class ErrorHandlingTests {

        @Test
        @DisplayName("Should handle DAO exceptions gracefully")
        void shouldHandleDAOExceptionsGracefully() {
            // Given
            String city = "London";
            when(weatherDAO.getCurrentWeather(city)).thenThrow(new RuntimeException("API Error"));

            // When & Then
            RuntimeException exception = assertThrows(RuntimeException.class, () -> 
                weatherService.getWeather(city));
            
            assertThat(exception.getMessage()).contains("Failed to retrieve weather data");
        }

        @Test
        @DisplayName("Should handle mapper exceptions gracefully")
        void shouldHandleMapperExceptionsGracefully() throws Exception {
            // Given
            String city = "London";
            JsonNode mockNode = mock(JsonNode.class);
            
            when(weatherDAO.getCurrentWeather(city)).thenReturn(Optional.of(mockNode));
            when(weatherDAO.getForecast(city)).thenReturn(Optional.of(mockNode));
            when(weatherDAO.getAirQuality(city)).thenReturn(Optional.of(mockNode));
            when(mapper.toWeatherMetrics(any(), any())).thenThrow(new RuntimeException("Mapping Error"));

            // When & Then
            RuntimeException exception = assertThrows(RuntimeException.class, () -> 
                weatherService.getWeather(city));
            
            assertThat(exception.getMessage()).contains("Failed to retrieve weather data");
        }
    }
}