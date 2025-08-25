package com.mb.app.r.dsp.dao.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.mb.app.r.dsp.client.WeatherbitClient;
import com.mb.app.r.dsp.dao.WeatherDAO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Implementation of WeatherDAO using WeatherbitClient for data retrieval.
 * <p>
 * This implementation provides weather data access through the Weatherbit API client,
 * with proper error handling and Optional return types for safe null handling.
 * </p>
 * 
 * @author jsharma
 * @version 2.0
 * @since 1.0
 */
@Slf4j
@Repository
public class WeatherDAOImpl implements WeatherDAO {
    
    private final WeatherbitClient client;
    
    /**
     * Constructor with dependency injection.
     * 
     * @param client the WeatherbitClient for API communication
     */
    @Autowired
    public WeatherDAOImpl(WeatherbitClient client) {
        this.client = client;
    }
    
    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<JsonNode> getCurrentWeather(String city) {
        validateCity(city);
        log.debug("Fetching current weather for city: {}", city);
        return client.getCurrentWeather(city);
    }
    
    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<JsonNode> getForecast(String city) {
        validateCity(city);
        log.debug("Fetching forecast for city: {}", city);
        return client.getForecast(city);
    }
    
    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<JsonNode> getAirQuality(String city) {
        validateCity(city);
        log.debug("Fetching air quality for city: {}", city);
        return client.getAirQuality(city);
    }
    
    /**
     * Validates the city parameter.
     * 
     * @param city the city name to validate
     * @throws IllegalArgumentException if city is null or blank
     */
    private void validateCity(String city) {
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("City name cannot be null or blank");
        }
    }
}