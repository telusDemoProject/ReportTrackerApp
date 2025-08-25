package com.mb.app.r.dsp.beans;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.Optional;

/**
 * Model representing weather metrics data.
 * <p>
 * This class encapsulates various weather-related measurements including
 * temperature, humidity, wind speed, weather description, and air quality index.
 * </p>
 * 
 * @author jsharma
 * @version 2.0
 * @since 1.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WeatherMetrics {
    
    /**
     * Temperature measurement in degrees.
     */
    @JsonProperty("temperature")
    private double temperature;
    
    /**
     * Humidity percentage (0-100).
     */
    @JsonProperty("humidity")
    private double humidity;
    
    /**
     * Wind speed measurement.
     */
    @JsonProperty("windSpeed")
    private double windSpeed;
    
    /**
     * Weather condition description.
     */
    @JsonProperty("description")
    private String description;
    
    /**
     * Air Quality Index (AQI) measurement.
     */
    @JsonProperty("aqi")
    private double aqi;
    
    /**
     * Gets the weather description as an Optional.
     * 
     * @return Optional containing description, empty if null or blank
     */
    public Optional<String> getDescriptionOptional() {
        return Optional.ofNullable(description)
                .filter(desc -> !desc.isBlank());
    }
    
    /**
     * Determines air quality category based on AQI value.
     * 
     * @return air quality category as string
     */
    public String getAirQualityCategory() {
        int aqiValue = (int) aqi;
        if (aqiValue <= 50) return "Good";
        if (aqiValue <= 100) return "Moderate";
        if (aqiValue <= 150) return "Unhealthy for Sensitive Groups";
        if (aqiValue <= 200) return "Unhealthy";
        if (aqiValue <= 300) return "Very Unhealthy";
        return "Hazardous";
    }
    
    /**
     * Checks if weather conditions are favorable (good air quality and moderate conditions).
     * 
     * @return true if conditions are favorable
     */
    public boolean isFavorableWeather() {
        return aqi <= 100 && 
               humidity >= 30 && humidity <= 70 && 
               windSpeed < 25;
    }
    
    /**
     * Converts temperature from Celsius to Fahrenheit.
     * 
     * @return temperature in Fahrenheit
     */
    public double getTemperatureInFahrenheit() {
        return (temperature * 9.0 / 5.0) + 32;
    }
}