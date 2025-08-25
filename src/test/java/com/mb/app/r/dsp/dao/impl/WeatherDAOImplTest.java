package com.mb.app.r.dsp.dao.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mb.app.r.dsp.client.WeatherbitClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@DisplayName("WeatherDAOImpl Tests")
@ExtendWith(MockitoExtension.class)
class WeatherDAOImplTest {

    @Mock
    private WeatherbitClient client;

    private WeatherDAOImpl weatherDAO;
    private JsonNode mockJsonNode;

    @BeforeEach
    void setUp() throws Exception {
        weatherDAO = new WeatherDAOImpl(client);
        ObjectMapper objectMapper = new ObjectMapper();
        mockJsonNode = objectMapper.readTree("{\"data\":[{\"temp\":25.5}]}");
    }

    @Nested
    @DisplayName("Current Weather Tests")
    class CurrentWeatherTests {
        
        @Test
        @DisplayName("Should return current weather data for valid city")
        void shouldReturnCurrentWeatherDataForValidCity() {
            String city = "London";
            when(client.getCurrentWeather(city)).thenReturn(Optional.of(mockJsonNode));

            Optional<JsonNode> result = weatherDAO.getCurrentWeather(city);

            assertThat(result).isPresent();
            assertThat(result.get()).isEqualTo(mockJsonNode);
            verify(client).getCurrentWeather(city);
        }
        
        @Test
        @DisplayName("Should return empty Optional when client returns empty")
        void shouldReturnEmptyOptionalWhenClientReturnsEmpty() {
            String city = "London";
            when(client.getCurrentWeather(city)).thenReturn(Optional.empty());

            Optional<JsonNode> result = weatherDAO.getCurrentWeather(city);

            assertThat(result).isEmpty();
            verify(client).getCurrentWeather(city);
        }
        
        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {"   ", "\t", "\n"})
        @DisplayName("Should throw exception for invalid city")
        void shouldThrowExceptionForInvalidCity(String invalidCity) {
            assertThrows(IllegalArgumentException.class, () -> 
                weatherDAO.getCurrentWeather(invalidCity));
        }
    }

    @Nested
    @DisplayName("Forecast Tests")
    class ForecastTests {
        
        @Test
        @DisplayName("Should return forecast data for valid city")
        void shouldReturnForecastDataForValidCity() {
            String city = "Paris";
            when(client.getForecast(city)).thenReturn(Optional.of(mockJsonNode));

            Optional<JsonNode> result = weatherDAO.getForecast(city);

            assertThat(result).isPresent();
            assertThat(result.get()).isEqualTo(mockJsonNode);
            verify(client).getForecast(city);
        }
    }

    @Nested
    @DisplayName("Air Quality Tests")
    class AirQualityTests {
        
        @Test
        @DisplayName("Should return air quality data for valid city")
        void shouldReturnAirQualityDataForValidCity() {
            String city = "Tokyo";
            when(client.getAirQuality(city)).thenReturn(Optional.of(mockJsonNode));

            Optional<JsonNode> result = weatherDAO.getAirQuality(city);

            assertThat(result).isPresent();
            assertThat(result.get()).isEqualTo(mockJsonNode);
            verify(client).getAirQuality(city);
        }
    }
}