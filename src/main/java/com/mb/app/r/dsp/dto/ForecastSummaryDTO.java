package com.mb.app.r.dsp.dto;

import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.Optional;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Data Transfer Object for weather forecast summary information.
 * <p>
 * This DTO contains forecast data for a single day including temperature
 * ranges and humidity information with validation and utility methods.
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
public class ForecastSummaryDTO {
    
    /**
     * The forecast date in ISO format (yyyy-MM-dd).
     */
    private String date;
    
    /**
     * Maximum temperature for the day.
     */
    private double maxTemp;
    
    /**
     * Minimum temperature for the day.
     */
    private double minTemp;
    
    /**
     * Average humidity percentage for the day.
     */
    private double avgHumidity;
    
    /**
     * Parses the date string to LocalDate.
     * 
     * @return Optional containing LocalDate, empty if date is null or invalid
     */
    public Optional<LocalDate> getDateAsLocalDate() {
        return Optional.ofNullable(date)
                .filter(d -> !d.isBlank())
                .map(d -> {
                    try {
                        return LocalDate.parse(d, DateTimeFormatter.ISO_LOCAL_DATE);
                    } catch (DateTimeParseException e) {
                        return null;
                    }
                })
                .filter(localDate -> localDate != null);
    }
    
    /**
     * Calculates the temperature range (max - min).
     * 
     * @return temperature range in degrees
     */
    public double getTemperatureRange() {
        return maxTemp - minTemp;
    }
    
    /**
     * Calculates the average temperature.
     * 
     * @return average temperature between max and min
     */
    public double getAverageTemperature() {
        return (maxTemp + minTemp) / 2.0;
    }
    
    /**
     * Checks if the forecast data is valid.
     * 
     * @return true if date is present and temperature values are reasonable
     */
    public boolean isValid() {
        return getDateAsLocalDate().isPresent() &&
               maxTemp >= minTemp &&
               avgHumidity >= 0 && avgHumidity <= 100;
    }
    
    /**
     * Determines comfort level based on temperature and humidity.
     * 
     * @return comfort level description
     */
    public String getComfortLevel() {
        double avgTemp = getAverageTemperature();
        
        if (avgTemp < 10) return "Cold";
        if (avgTemp < 20) return "Cool";
        if (avgTemp < 25 && avgHumidity < 70) return "Comfortable";
        if (avgTemp < 30) return "Warm";
        return "Hot";
    }
    
    /**
     * Gets a formatted summary of the forecast.
     * 
     * @return formatted forecast summary string
     */
    public String getSummary() {
        return String.format("%s: %.1f°-%.1f°C, Humidity: %.0f%%, %s",
            date != null ? date : "Unknown",
            minTemp, maxTemp, avgHumidity, getComfortLevel());
    }
}