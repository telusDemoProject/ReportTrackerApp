package com.mb.app.r.dsp.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.mb.app.r.dsp.beans.WeatherMetrics;
import com.mb.app.r.dsp.dao.WeatherDAO;
import com.mb.app.r.dsp.dto.ForecastSummaryDTO;
import com.mb.app.r.dsp.dto.WeatherResponseDTO;
import com.mb.app.r.dsp.mapper.WeatherMapper;
import com.mb.app.r.dsp.service.WeatherService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

/**
 * Weather service implementation providing comprehensive weather data retrieval.
 * <p>
 * This service orchestrates weather data collection from multiple sources,
 * processes the data using modern Java features, and returns structured
 * weather information with current conditions and forecasts.
 * </p>
 * 
 * @author jsharma
 * @version 2.0
 * @since 1.0
 */
@Slf4j
@Service
public class WeatherServiceImpl implements WeatherService {

    private final WeatherDAO weatherDAO;
    private final WeatherMapper mapper;
    
    /**
     * Constructor with dependency injection.
     * 
     * @param weatherDAO the weather data access object
     * @param mapper the weather data mapper
     */
    @Autowired
    public WeatherServiceImpl(WeatherDAO weatherDAO, WeatherMapper mapper) {
        this.weatherDAO = weatherDAO;
        this.mapper = mapper;
    }

    /**
     * Retrieves comprehensive weather data for the specified city.
     * <p>
     * This method fetches current weather, forecast, and air quality data
     * concurrently for improved performance, then combines the results
     * into a unified response object.
     * </p>
     * 
     * @param city the city name to get weather data for
     * @return comprehensive weather response with current conditions and forecast
     * @throws IllegalArgumentException if city is null or blank
     * @throws RuntimeException if weather data retrieval fails
     */
    @Override
    public WeatherResponseDTO getWeather(String city) {
        validateCity(city);
        
        log.info("Fetching weather data for city: {}", city);
        
        try {
            // Fetch all weather data concurrently for better performance
            CompletableFuture<Optional<JsonNode>> currentFuture = 
                CompletableFuture.supplyAsync(() -> weatherDAO.getCurrentWeather(city));
            CompletableFuture<Optional<JsonNode>> forecastFuture = 
                CompletableFuture.supplyAsync(() -> weatherDAO.getForecast(city));
            CompletableFuture<Optional<JsonNode>> aqiFuture = 
                CompletableFuture.supplyAsync(() -> weatherDAO.getAirQuality(city));
            
            // Wait for all requests to complete
            CompletableFuture.allOf(currentFuture, forecastFuture, aqiFuture).join();
            
            // Process results
            JsonNode current = currentFuture.get().orElseThrow(() -> 
                new RuntimeException("Failed to fetch current weather data"));
            JsonNode forecast = forecastFuture.get().orElseThrow(() -> 
                new RuntimeException("Failed to fetch forecast data"));
            JsonNode aqi = aqiFuture.get().orElseThrow(() -> 
                new RuntimeException("Failed to fetch air quality data"));
            
            return buildWeatherResponse(city, current, forecast, aqi);
            
        } catch (Exception e) {
            log.error("Error fetching weather data for city: {}", city, e);
            throw new RuntimeException("Failed to retrieve weather data for " + city, e);
        }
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
    
    /**
     * Builds the weather response from fetched data.
     * 
     * @param city the city name
     * @param current current weather data
     * @param forecast forecast data
     * @param aqi air quality data
     * @return complete weather response
     */
    private WeatherResponseDTO buildWeatherResponse(String city, JsonNode current, 
                                                   JsonNode forecast, JsonNode aqi) {
        WeatherMetrics metrics = mapper.toWeatherMetrics(current, aqi);
        List<ForecastSummaryDTO> forecasts = mapper.toForecastList(forecast);
        
        WeatherResponseDTO response = new WeatherResponseDTO();
        response.setCity(city);
        response.setDate(LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE));
        response.setCurrent(metrics);
        response.setForecast(forecasts);
        
        log.info("Successfully processed weather data for city: {}", city);
        return response;
    }
    
    /**
     * Retrieves weather data asynchronously.
     * 
     * @param city the city name
     * @return CompletableFuture containing weather response
     */
    public CompletableFuture<WeatherResponseDTO> getWeatherAsync(String city) {
        return CompletableFuture.supplyAsync(() -> getWeather(city));
    }
}
