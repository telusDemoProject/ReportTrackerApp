package com.mb.app.r.dsp.dao.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mb.app.r.dsp.client.WeatherbitClient;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.runners.MockitoJUnitRunner;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class WeatherDAOImplTest {

    @Mock
    private WeatherbitClient client;

    @InjectMocks
    private WeatherDAOImpl weatherDAO;

    private JsonNode mockJsonNode;

    @Before
    public void setUp() throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();
        mockJsonNode = objectMapper.readTree("{\"data\":[{\"temp\":25.5}]}");
    }

    @Test
    public void testGetCurrentWeather() {
        String city = "London";
        when(client.getCurrentWeather(city)).thenReturn(mockJsonNode);

        JsonNode result = weatherDAO.getCurrentWeather(city);

        assertEquals(mockJsonNode, result);
        verify(client).getCurrentWeather(city);
    }

    @Test
    public void testGetForecast() {
        String city = "London";
        when(client.getForecast(city)).thenReturn(mockJsonNode);

        JsonNode result = weatherDAO.getForecast(city);

        assertEquals(mockJsonNode, result);
        verify(client).getForecast(city);
    }

    @Test
    public void testGetAirQuality() {
        String city = "London";
        when(client.getAirQuality(city)).thenReturn(mockJsonNode);

        JsonNode result = weatherDAO.getAirQuality(city);

        assertEquals(mockJsonNode, result);
        verify(client).getAirQuality(city);
    }
}