package com.mb.app.r.dsp.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(MockitoExtension.class)
public class WeatherbitClientTest {

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private WeatherbitClient weatherbitClient;

    private JsonNode mockJsonNode;

    @BeforeEach
    public void setUp() throws Exception {
        ReflectionTestUtils.setField(weatherbitClient, "apiKey", "test-api-key");
        ReflectionTestUtils.setField(weatherbitClient, "baseUrl", "http://api.weatherbit.io/v2.0");
        ReflectionTestUtils.setField(weatherbitClient, "currentEndpoint", "/current");
        ReflectionTestUtils.setField(weatherbitClient, "forecastEndpoint", "/forecast/daily");
        ReflectionTestUtils.setField(weatherbitClient, "airQualityEndpoint", "/current/airquality");

        ObjectMapper objectMapper = new ObjectMapper();
        mockJsonNode = objectMapper.readTree("{\"data\":[{\"temp\":25.5}]}");
    }

    @Test
    public void testGetCurrentWeather() {
        String city = "London";
        String expectedUrl = "http://api.weatherbit.io/v2.0/current?city=London&key=test-api-key";
        
        when(restTemplate.getForObject(expectedUrl, JsonNode.class)).thenReturn(mockJsonNode);

        JsonNode result = weatherbitClient.getCurrentWeather(city);

        assertEquals(mockJsonNode, result);
        verify(restTemplate).getForObject(expectedUrl, JsonNode.class);
    }

    @Test
    public void testGetForecast() {
        String city = "London";
        String expectedUrl = "http://api.weatherbit.io/v2.0/forecast/daily?city=London&key=test-api-key";
        
        when(restTemplate.getForObject(expectedUrl, JsonNode.class)).thenReturn(mockJsonNode);

        JsonNode result = weatherbitClient.getForecast(city);

        assertEquals(mockJsonNode, result);
        verify(restTemplate).getForObject(expectedUrl, JsonNode.class);
    }

    @Test
    public void testGetAirQuality() {
        String city = "London";
        String expectedUrl = "http://api.weatherbit.io/v2.0/current/airquality?city=London&key=test-api-key";
        
        when(restTemplate.getForObject(expectedUrl, JsonNode.class)).thenReturn(mockJsonNode);

        JsonNode result = weatherbitClient.getAirQuality(city);

        assertEquals(mockJsonNode, result);
        verify(restTemplate).getForObject(expectedUrl, JsonNode.class);
    }
}