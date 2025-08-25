package com.mb.app.r.dsp.dao;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.Optional;

/**
 * Data Access Object for weather-related operations.
 * <p>
 * This interface defines methods for retrieving weather data from external APIs,
 * including current conditions, forecasts, and air quality information.
 * All methods return Optional to handle potential API failures gracefully.
 * </p>
 * 
 * @author jsharma
 * @version 2.0
 * @since 1.0
 */
public interface WeatherDAO {
    
    /**
     * Retrieves current weather data for the specified city.
     * 
     * @param city the city name to get weather data for
     * @return Optional containing JsonNode with current weather data, empty if request fails
     * @throws IllegalArgumentException if city is null or blank
     */
    Optional<JsonNode> getCurrentWeather(String city);
    
    /**
     * Retrieves weather forecast data for the specified city.
     * 
     * @param city the city name to get forecast data for
     * @return Optional containing JsonNode with forecast data, empty if request fails
     * @throws IllegalArgumentException if city is null or blank
     */
    Optional<JsonNode> getForecast(String city);
    
    /**
     * Retrieves air quality data for the specified city.
     * 
     * @param city the city name to get air quality data for
     * @return Optional containing JsonNode with air quality data, empty if request fails
     * @throws IllegalArgumentException if city is null or blank
     */
    Optional<JsonNode> getAirQuality(String city);
}