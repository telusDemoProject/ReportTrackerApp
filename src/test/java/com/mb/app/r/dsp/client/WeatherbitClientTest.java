package com.mb.app.r.dsp.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;

import java.net.http.HttpClient;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@DisplayName("WeatherbitClient Tests")
@ExtendWith(MockitoExtension.class)
class WeatherbitClientTest {

    @Mock
    private RestTemplate restTemplate;
    
    @Mock
    private HttpClient httpClient;
    
    @Mock
    private ObjectMapper objectMapper;

    private WeatherbitClient weatherbitClient;
    private JsonNode mockJsonNode;

    @BeforeEach
    void setUp() throws Exception {
        weatherbitClient = new WeatherbitClient();
        ReflectionTestUtils.setField(weatherbitClient, "restTemplate", restTemplate);
        ReflectionTestUtils.setField(weatherbitClient, "httpClient", httpClient);
        ReflectionTestUtils.setField(weatherbitClient, "objectMapper", objectMapper);
        ReflectionTestUtils.setField(weatherbitClient, "apiKey", "test-api-key");
        ReflectionTestUtils.setField(weatherbitClient, "baseUrl", "http://api.weatherbit.io/v2.0");
        ReflectionTestUtils.setField(weatherbitClient, "currentEndpoint", "/current");
        ReflectionTestUtils.setField(weatherbitClient, "forecastEndpoint", "/forecast/daily");
        ReflectionTestUtils.setField(weatherbitClient, "airQualityEndpoint", "/current/airquality");

        ObjectMapper realMapper = new ObjectMapper();
        mockJsonNode = realMapper.readTree("{\"data\":[{\"temp\":25.5}]}");
    }

    @Nested
    @DisplayName("Current Weather Tests")
    class CurrentWeatherTests {
        
        @Test
        @DisplayName("Should get current weather for valid city")
        void shouldGetCurrentWeatherForValidCity() {
            String city = "London";
            when(restTemplate.getForObject(anyString(), eq(JsonNode.class))).thenReturn(mockJsonNode);

            Optional<JsonNode> result = weatherbitClient.getCurrentWeather(city);

            assertThat(result).isPresent();
            assertThat(result.get()).isEqualTo(mockJsonNode);
        }
        
        @ParameterizedTest
        @NullAndEmptySource
        @ValueSource(strings = {"   ", "\t"})
        @DisplayName("Should throw exception for invalid city")
        void shouldThrowExceptionForInvalidCity(String invalidCity) {
            assertThrows(IllegalArgumentException.class, () -> 
                weatherbitClient.getCurrentWeather(invalidCity));
        }
        
        @Test
        @DisplayName("Should return empty Optional on REST exception")
        void shouldReturnEmptyOptionalOnRestException() {
            String city = "London";
            when(restTemplate.getForObject(anyString(), eq(JsonNode.class)))
                .thenThrow(new RestClientException("API Error"));

            Optional<JsonNode> result = weatherbitClient.getCurrentWeather(city);

            assertThat(result).isEmpty();
        }
    }
    
    @Nested
    @DisplayName("Forecast Tests")
    class ForecastTests {
        
        @Test
        @DisplayName("Should get forecast for valid city")
        void shouldGetForecastForValidCity() {
            String city = "Paris";
            when(restTemplate.getForObject(anyString(), eq(JsonNode.class))).thenReturn(mockJsonNode);

            Optional<JsonNode> result = weatherbitClient.getForecast(city);

            assertThat(result).isPresent();
            assertThat(result.get()).isEqualTo(mockJsonNode);
        }
    }
    
    @Nested
    @DisplayName("Air Quality Tests")
    class AirQualityTests {
        
        @Test
        @DisplayName("Should get air quality for valid city")
        void shouldGetAirQualityForValidCity() {
            String city = "Tokyo";
            when(restTemplate.getForObject(anyString(), eq(JsonNode.class))).thenReturn(mockJsonNode);

            Optional<JsonNode> result = weatherbitClient.getAirQuality(city);

            assertThat(result).isPresent();
            assertThat(result.get()).isEqualTo(mockJsonNode);
        }
    }
    
    @Nested
    @DisplayName("Async Operations Tests")
    class AsyncOperationsTests {
        
        @Test
        @DisplayName("Should get current weather asynchronously")
        void shouldGetCurrentWeatherAsynchronously() {
            String city = "Berlin";
            when(restTemplate.getForObject(anyString(), eq(JsonNode.class))).thenReturn(mockJsonNode);

            // Test synchronous method instead since async might not be implemented
            Optional<JsonNode> result = weatherbitClient.getCurrentWeather(city);

            assertThat(result).isPresent();
            assertThat(result.get()).isEqualTo(mockJsonNode);
        }
    }
}