package com.mb.app.r.dsp.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mb.app.r.dsp.beans.WeatherMetrics;
import com.mb.app.r.dsp.dao.WeatherDAO;
import com.mb.app.r.dsp.dto.ForecastSummaryDTO;
import com.mb.app.r.dsp.dto.WeatherResponseDTO;
import com.mb.app.r.dsp.mapper.WeatherMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for WeatherServiceImpl using JUnit 5 and Mockito.
 */
@ExtendWith(MockitoExtension.class)
public class WeatherServiceImplTest {

    @Mock
    private WeatherDAO weatherDAO;

    @Mock
    private WeatherMapper mapper;

    @InjectMocks
    private WeatherServiceImpl weatherService;

    private JsonNode mockCurrentNode;
    private JsonNode mockForecastNode;
    private JsonNode mockAqiNode;

    @BeforeEach
    public void setUp() throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        mockCurrentNode = objectMapper.readTree("{\"data\":[{\"temp\":25.5}]}");
        mockForecastNode = objectMapper.readTree("{\"data\":[{\"datetime\":\"2023-01-01\"}]}");
        mockAqiNode = objectMapper.readTree("{\"data\":[{\"aqi\":45}]}");
    }

    @Test
    void testGetWeather() {
        String city = "London";
        WeatherMetrics mockMetrics = new WeatherMetrics();
        mockMetrics.setTemperature(25.5);

        List<ForecastSummaryDTO> mockForecasts = Arrays.asList(new ForecastSummaryDTO());

        when(weatherDAO.getCurrentWeather(city)).thenReturn(mockCurrentNode);
        when(weatherDAO.getForecast(city)).thenReturn(mockForecastNode);
        when(weatherDAO.getAirQuality(city)).thenReturn(mockAqiNode);
        when(mapper.toWeatherMetrics(mockCurrentNode, mockAqiNode)).thenReturn(mockMetrics);
        when(mapper.toForecastList(mockForecastNode)).thenReturn(mockForecasts);

        WeatherResponseDTO result = weatherService.getWeather(city);

        assertNotNull(result);
        assertEquals(city, result.getCity());
        assertEquals(mockMetrics, result.getCurrent());
        assertEquals(mockForecasts, result.getForecast());
        assertNotNull(result.getDate());

        verify(weatherDAO).getCurrentWeather(city);
        verify(weatherDAO).getForecast(city);
        verify(weatherDAO).getAirQuality(city);
        verify(mapper).toWeatherMetrics(mockCurrentNode, mockAqiNode);
        verify(mapper).toForecastList(mockForecastNode);
    }
}