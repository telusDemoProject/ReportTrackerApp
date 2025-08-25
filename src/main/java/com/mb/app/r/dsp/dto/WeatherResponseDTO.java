package com.mb.app.r.dsp.dto;

import com.mb.app.r.dsp.beans.WeatherMetrics;
import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Data Transfer Object for weather response data.
 * <p>
 * This DTO encapsulates comprehensive weather information including
 * current conditions and forecast data for a specific city and date.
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
public class WeatherResponseDTO {
    
    /**
     * The city name for which weather data is provided.
     */
    private String city;
    
    /**
     * The date for which weather data is provided (ISO format).
     */
    private String date;
    
    /**
     * Current weather metrics and conditions.
     */
    private WeatherMetrics current;
    
    /**
     * List of forecast summaries for upcoming days.
     */
    private List<ForecastSummaryDTO> forecast;
    
    /**
     * Gets the city name as an Optional.
     * 
     * @return Optional containing city name, empty if null or blank
     */
    public Optional<String> getCityOptional() {
        return Optional.ofNullable(city)
                .filter(c -> !c.isBlank());
    }
    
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
     * Gets the current weather metrics as an Optional.
     * 
     * @return Optional containing WeatherMetrics, empty if null
     */
    public Optional<WeatherMetrics> getCurrentOptional() {
        return Optional.ofNullable(current);
    }
    
    /**
     * Gets forecast data as a stream.
     * 
     * @return Stream of ForecastSummaryDTO, empty stream if forecast is null
     */
    public Stream<ForecastSummaryDTO> getForecastStream() {
        return Optional.ofNullable(forecast)
                .map(List::stream)
                .orElse(Stream.empty());
    }
    
    /**
     * Gets the number of forecast days available.
     * 
     * @return number of forecast entries, 0 if forecast is null or empty
     */
    public int getForecastDaysCount() {
        return Optional.ofNullable(forecast)
                .map(List::size)
                .orElse(0);
    }
    
    /**
     * Checks if the weather response contains valid data.
     * 
     * @return true if city, date, and current weather are all present
     */
    public boolean isValid() {
        return getCityOptional().isPresent() &&
               getDateAsLocalDate().isPresent() &&
               getCurrentOptional().isPresent();
    }
    
    /**
     * Gets a summary string of the weather response.
     * 
     * @return formatted summary string
     */
    public String getSummary() {
        return String.format("Weather for %s on %s: %s", 
            getCityOptional().orElse("Unknown"),
            date != null ? date : "Unknown",
            getCurrentOptional()
                .map(WeatherMetrics::getDescription)
                .orElse("No data"));
    }
}