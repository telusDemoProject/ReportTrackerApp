package com.mb.app.r.dsp.util;


import com.mb.app.r.dsp.dto.ForecastSummaryDTO;
import com.mb.app.r.dsp.dto.WeatherResponseDTO;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
/**
 * Utility class for exporting weather data to a CSV file.
 */
public class CsvExporter {

    /**
     * Exports the given weather response to a CSV file.
     *
     * @param response the weather response DTO
     * @return the generated CSV file
     * @throws IOException if an I/O error occurs
     */
    public File exportToCsv(WeatherResponseDTO response) throws IOException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
        String fileName = "files/weather_" + response.getCity() + "_" + LocalDateTime.now().format(formatter) + ".csv";

        try (FileWriter writer = new FileWriter(fileName)) {
            // Write current weather section using text block
            writer.append("""
                CURRENT WEATHER
                City,Date,Temperature,Humidity,Wind Speed,Description,AQI
                """);
            writer.append(response.getCity()).append(",")
                   .append(response.getDate()).append(",")
                   .append(String.valueOf(response.getCurrent().getTemperature())).append(",")
                   .append(String.valueOf(response.getCurrent().getHumidity())).append(",")
                   .append(String.valueOf(response.getCurrent().getWindSpeed())).append(",")
                   .append(response.getCurrent().getDescription()).append(",")
                   .append(String.valueOf(response.getCurrent().getAqi())).append("\n");

            // Add separator
            writer.append("\n");

            // Write forecast section using text block for header
            writer.append("""
                FORECAST
                Date,Max Temperature,Min Temperature,Average Humidity
                """);
            response.getForecast().stream()
                .forEach(forecast -> {
                    try {
                        writer.append(forecast.getDate()).append(",")
                              .append(String.valueOf(forecast.getMaxTemp())).append(",")
                              .append(String.valueOf(forecast.getMinTemp())).append(",")
                              .append(String.valueOf(forecast.getAvgHumidity())).append("\n");
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                });
        }
        System.out.println("CSV file exported: " + fileName);
        return new File(fileName);
    }
}