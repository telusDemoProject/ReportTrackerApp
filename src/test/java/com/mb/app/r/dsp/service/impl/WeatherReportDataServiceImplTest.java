package com.mb.app.r.dsp.service.impl;

import com.mb.app.r.dsp.dto.WeatherResponseDTO;
import com.mb.app.r.dsp.util.AWSUtil;
import com.mb.app.r.dsp.util.CsvExporter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.io.File;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

/**
 * Unit tests for WeatherReportDataServiceImpl using JUnit 5 and Mockito.
 */
@ExtendWith(MockitoExtension.class)
public class WeatherReportDataServiceImplTest {

    @Mock
    private CsvExporter csvExporter;

    @Mock
    private AWSUtil awsUtil;

    @InjectMocks
    private WeatherReportDataServiceImpl weatherReportDataService;

    @BeforeEach
    public void setUp() {
        ReflectionTestUtils.setField(weatherReportDataService, "region", "us-east-1");
    }

    @Test
    void testGenerateWeatherReportSuccess() throws Exception {
        WeatherResponseDTO response = createMockWeatherResponse();

        File mockFile = mock(File.class);
        when(mockFile.getName()).thenReturn("weather_London_20230101.csv");
        when(csvExporter.exportToCsv(response)).thenReturn(mockFile);
        doNothing().when(awsUtil).uploadToS3Bucket(any(File.class), anyString(), any());

        weatherReportDataService.generateWeatherReport(response);

        verify(csvExporter).exportToCsv(response);
        verify(awsUtil).uploadToS3Bucket(any(File.class), anyString(), any());
    }

    private WeatherResponseDTO createMockWeatherResponse() {
        WeatherResponseDTO response = mock(WeatherResponseDTO.class);
        com.mb.app.r.dsp.beans.WeatherMetrics mockMetrics = mock(com.mb.app.r.dsp.beans.WeatherMetrics.class);
        when(mockMetrics.getTemperature()).thenReturn(25.0);
        when(mockMetrics.getHumidity()).thenReturn(60.0);
        when(mockMetrics.getDescription()).thenReturn("Clear");
        when(mockMetrics.getWindSpeed()).thenReturn(10.0);
        when(mockMetrics.getAqi()).thenReturn(45.0);

        when(response.getCity()).thenReturn("London");
        when(response.getDate()).thenReturn("2023-01-01");
        when(response.getCurrent()).thenReturn(mockMetrics);
        return response;
    }

    @Test
    void testGenerateWeatherReportCsvException() throws Exception {
        WeatherResponseDTO response = createMockWeatherResponse();

        when(csvExporter.exportToCsv(response)).thenThrow(new RuntimeException("CSV export failed"));

        weatherReportDataService.generateWeatherReport(response);

        verify(csvExporter).exportToCsv(response);
        // S3 upload should NOT be called if CSV export fails
        verify(awsUtil, never()).uploadToS3Bucket(any(File.class), anyString(), any());
    }

    @Test
    void testGenerateWeatherReportS3Exception() throws Exception {
        WeatherResponseDTO response = createMockWeatherResponse();

        File mockFile = mock(File.class);
        when(mockFile.getName()).thenReturn("weather_London_20230101.csv");
        when(csvExporter.exportToCsv(response)).thenReturn(mockFile);
        doThrow(new RuntimeException("S3 upload failed")).when(awsUtil).uploadToS3Bucket(any(File.class), anyString(), any());

        weatherReportDataService.generateWeatherReport(response);

        verify(csvExporter).exportToCsv(response);
        verify(awsUtil).uploadToS3Bucket(any(File.class), anyString(), any());
    }
}