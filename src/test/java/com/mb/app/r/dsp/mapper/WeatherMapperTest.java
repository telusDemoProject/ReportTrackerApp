package com.mb.app.r.dsp.mapper;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mb.app.r.dsp.beans.WeatherMetrics;
import com.mb.app.r.dsp.dto.ForecastSummaryDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for WeatherMapper using JUnit 5.
 */
public class WeatherMapperTest {

    private WeatherMapper weatherMapper;
    private ObjectMapper objectMapper;

    @BeforeEach
    public void setUp() {
        weatherMapper = new WeatherMapper();
        objectMapper = new ObjectMapper();
    }

    @Test
    void testToWeatherMetrics() throws Exception {
        String currentJson = "{\"data\":[{\"temp\":25.5,\"rh\":60.0,\"wind_spd\":10.2,\"weather\":{\"description\":\"Clear sky\"}}]}";
        String aqiJson = "{\"data\":[{\"aqi\":45.0}]}";

        JsonNode currentNode = objectMapper.readTree(currentJson);
        JsonNode aqiNode = objectMapper.readTree(aqiJson);

        WeatherMetrics result = weatherMapper.toWeatherMetrics(currentNode, aqiNode);

        assertNotNull(result);
        assertEquals(25.5, result.getTemperature(), 0.01);
        assertEquals(60.0, result.getHumidity(), 0.01);
        assertEquals(10.2, result.getWindSpeed(), 0.01);
        assertEquals("Clear sky", result.getDescription());
        assertEquals(45.0, result.getAqi(), 0.01);
    }

    @Test
    void testToForecastList() throws Exception {
        String forecastJson = "{\"data\":[{\"datetime\":\"2023-01-01\",\"max_temp\":28.0,\"min_temp\":15.0,\"rh\":65.0}," +
                              "{\"datetime\":\"2023-01-02\",\"max_temp\":30.0,\"min_temp\":18.0,\"rh\":70.0}]}";

        JsonNode forecastNode = objectMapper.readTree(forecastJson);

        List<ForecastSummaryDTO> result = weatherMapper.toForecastList(forecastNode);

        assertNotNull(result);
        assertEquals(2, result.size());

        ForecastSummaryDTO first = result.get(0);
        assertEquals("2023-01-01", first.getDate());
        assertEquals(28.0, first.getMaxTemp(), 0.01);
        assertEquals(15.0, first.getMinTemp(), 0.01);
        assertEquals(65.0, first.getAvgHumidity(), 0.01);

        ForecastSummaryDTO second = result.get(1);
        assertEquals("2023-01-02", second.getDate());
        assertEquals(30.0, second.getMaxTemp(), 0.01);
        assertEquals(18.0, second.getMinTemp(), 0.01);
        assertEquals(70.0, second.getAvgHumidity(), 0.01);
    }
}