package com.mb.app.r.dsp.mapper;

import com.fasterxml.jackson.databind.JsonNode;
import com.mb.app.r.dsp.beans.WeatherMetrics;
import com.mb.app.r.dsp.dto.ForecastSummaryDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.StreamSupport;

/**
 * Mapper component for converting weather API responses to domain objects.
 * <p>
 * This mapper uses modern Java features including Optional for null safety,
 * Stream API for collection processing, and comprehensive error handling
 * to transform external API data into internal data structures.
 * </p>
 * 
 * @author jsharma
 * @version 2.0
 * @since 1.0
 */
@Slf4j
@Component
public class WeatherMapper {
    
    /**
     * Converts current weather and air quality JSON data to WeatherMetrics object.
     * <p>
     * This method safely extracts weather data from API responses using Optional
     * to handle potential null values and missing fields gracefully.
     * </p>
     * 
     * @param currentNode JSON node containing current weather data
     * @param aqiNode JSON node containing air quality data
     * @return WeatherMetrics object with extracted data
     * @throws IllegalArgumentException if required nodes are missing
     * @throws RuntimeException if data extraction fails
     */
    public WeatherMetrics toWeatherMetrics(JsonNode currentNode, JsonNode aqiNode) {
        try {
            JsonNode weatherData = extractWeatherData(currentNode);
            JsonNode aqiData = extractAqiData(aqiNode);
            
            return WeatherMetrics.builder()
                    .temperature(getDoubleValue(weatherData, "temp"))
                    .humidity(getDoubleValue(weatherData, "rh"))
                    .windSpeed(getDoubleValue(weatherData, "wind_spd"))
                    .description(getWeatherDescription(weatherData))
                    .aqi(getDoubleValue(aqiData, "aqi"))
                    .build();
                    
        } catch (Exception e) {
            log.error("Error mapping weather metrics", e);
            throw new RuntimeException("Failed to map weather data", e);
        }
    }

    /**
     * Converts forecast JSON data to list of ForecastSummaryDTO objects.
     * <p>
     * Uses Stream API to process forecast data efficiently and safely,
     * filtering out invalid entries and handling missing data gracefully.
     * </p>
     * 
     * @param forecastNode JSON node containing forecast data array
     * @return List of ForecastSummaryDTO objects
     * @throws IllegalArgumentException if forecastNode is null or invalid
     */
    public List<ForecastSummaryDTO> toForecastList(JsonNode forecastNode) {
        return Optional.ofNullable(forecastNode)
                .map(node -> node.get("data"))
                .filter(JsonNode::isArray)
                .map(dataArray -> StreamSupport.stream(dataArray.spliterator(), false)
                        .map(this::mapToForecastSummary)
                        .filter(Optional::isPresent)
                        .map(Optional::get)
                        .toList())
                .orElseThrow(() -> new IllegalArgumentException("Invalid forecast data structure"));
    }
    
    /**
     * Extracts weather data from current weather response.
     */
    private JsonNode extractWeatherData(JsonNode currentNode) {
        return Optional.ofNullable(currentNode)
                .map(node -> node.get("data"))
                .filter(JsonNode::isArray)
                .filter(array -> array.size() > 0)
                .map(array -> array.get(0))
                .orElseThrow(() -> new IllegalArgumentException("Invalid current weather data structure"));
    }
    
    /**
     * Extracts air quality data from AQI response.
     */
    private JsonNode extractAqiData(JsonNode aqiNode) {
        return Optional.ofNullable(aqiNode)
                .map(node -> node.get("data"))
                .filter(JsonNode::isArray)
                .filter(array -> array.size() > 0)
                .map(array -> array.get(0))
                .orElseThrow(() -> new IllegalArgumentException("Invalid air quality data structure"));
    }
    
    /**
     * Safely extracts double value from JSON node.
     */
    private double getDoubleValue(JsonNode node, String fieldName) {
        return Optional.ofNullable(node.get(fieldName))
                .filter(JsonNode::isNumber)
                .map(JsonNode::asDouble)
                .orElse(0.0);
    }
    
    /**
     * Extracts weather description from nested weather object.
     */
    private String getWeatherDescription(JsonNode weatherData) {
        return Optional.ofNullable(weatherData.get("weather"))
                .map(weather -> weather.get("description"))
                .map(JsonNode::asText)
                .orElse("Unknown");
    }
    
    /**
     * Maps individual forecast node to ForecastSummaryDTO.
     */
    private Optional<ForecastSummaryDTO> mapToForecastSummary(JsonNode node) {
        try {
            ForecastSummaryDTO dto = new ForecastSummaryDTO();
            dto.setDate(Optional.ofNullable(node.get("datetime"))
                    .map(JsonNode::asText)
                    .orElse(""));
            dto.setMaxTemp(getDoubleValue(node, "max_temp"));
            dto.setMinTemp(getDoubleValue(node, "min_temp"));
            dto.setAvgHumidity(getDoubleValue(node, "rh"));
            
            // Validate that we have meaningful data
            if (dto.getDate().isBlank()) {
                log.warn("Skipping forecast entry with missing date");
                return Optional.empty();
            }
            
            return Optional.of(dto);
        } catch (Exception e) {
            log.warn("Error mapping forecast entry, skipping: {}", e.getMessage());
            return Optional.empty();
        }
    }
}