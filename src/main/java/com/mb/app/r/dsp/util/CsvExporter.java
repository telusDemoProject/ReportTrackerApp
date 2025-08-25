package com.mb.app.r.dsp.util;


import com.mb.app.r.dsp.dto.ForecastSummaryDTO;
import com.mb.app.r.dsp.dto.WeatherResponseDTO;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

@Component
public class CsvExporter {
    
    public File exportToCsv(WeatherResponseDTO response) throws IOException {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd_HHmmss");
        String fileName = "files/weather_" + response.getCity() + "_" + dateFormat.format(new Date()) + ".csv";
        
        FileWriter writer = new FileWriter(fileName);
        
        // Write current weather section
        writer.append("CURRENT WEATHER\n");
        writer.append("City,Date,Temperature,Humidity,Wind Speed,Description,AQI\n");
        writer.append(response.getCity()).append(",")
               .append(response.getDate()).append(",")
               .append(String.valueOf(response.getCurrent().getTemperature())).append(",")
               .append(String.valueOf(response.getCurrent().getHumidity())).append(",")
               .append(String.valueOf(response.getCurrent().getWindSpeed())).append(",")
               .append(response.getCurrent().getDescription()).append(",")
               .append(String.valueOf(response.getCurrent().getAqi())).append("\n");
        
        // Add separator
        writer.append("\n");
        
        // Write forecast section
        writer.append("FORECAST\n");
        writer.append("Date,Max Temperature,Min Temperature,Average Humidity\n");
        for (ForecastSummaryDTO forecast : response.getForecast()) {
            writer.append(forecast.getDate()).append(",")
                   .append(String.valueOf(forecast.getMaxTemp())).append(",")
                   .append(String.valueOf(forecast.getMinTemp())).append(",")
                   .append(String.valueOf(forecast.getAvgHumidity())).append("\n");
        }
        
        writer.close();
        System.out.println("CSV file exported: " + fileName);
        return new File(fileName);
    }
}