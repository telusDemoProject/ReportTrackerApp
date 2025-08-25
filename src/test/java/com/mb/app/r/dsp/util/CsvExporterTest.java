package com.mb.app.r.dsp.util;

import com.mb.app.r.dsp.beans.WeatherMetrics;
import com.mb.app.r.dsp.dto.ForecastSummaryDTO;
import com.mb.app.r.dsp.dto.WeatherResponseDTO;
import org.junit.Before;
import org.junit.Test;
import org.junit.Rule;
import org.junit.rules.TemporaryFolder;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

import static org.junit.Assert.*;

public class CsvExporterTest {

    @Rule
    public TemporaryFolder tempFolder = new TemporaryFolder();

    private CsvExporter csvExporter;
    private WeatherResponseDTO weatherResponse;

    @Before
    public void setUp() {
        csvExporter = new CsvExporter();
        
        WeatherMetrics metrics = new WeatherMetrics();
        metrics.setTemperature(25.5);
        metrics.setHumidity(60.0);
        metrics.setWindSpeed(10.2);
        metrics.setDescription("Clear sky");
        metrics.setAqi(45.0);

        ForecastSummaryDTO forecast1 = new ForecastSummaryDTO();
        forecast1.setDate("2023-01-01");
        forecast1.setMaxTemp(28.0);
        forecast1.setMinTemp(15.0);
        forecast1.setAvgHumidity(65.0);

        weatherResponse = new WeatherResponseDTO();
        weatherResponse.setCity("London");
        weatherResponse.setDate("2023-01-01");
        weatherResponse.setCurrent(metrics);
        weatherResponse.setForecast(Arrays.asList(forecast1));
    }

    @Test
    public void testExportToCsv() throws IOException {
        File result = csvExporter.exportToCsv(weatherResponse);

        assertNotNull(result);
        assertTrue(result.exists());
        assertTrue(result.getName().contains("weather_London_"));
        assertTrue(result.getName().endsWith(".csv"));
        assertTrue(result.length() > 0);
    }
}