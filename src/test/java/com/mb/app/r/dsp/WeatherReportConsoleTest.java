package com.mb.app.r.dsp;

import com.mb.app.r.dsp.dto.WeatherResponseDTO;
import com.mb.app.r.dsp.service.WeatherReportDataService;
import com.mb.app.r.dsp.service.WeatherService;
import com.mb.app.r.dsp.util.CsvExporter;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.runners.MockitoJUnitRunner;
import org.springframework.test.util.ReflectionTestUtils;

import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class WeatherReportConsoleTest {

    @Mock
    private WeatherService weatherService;

    @Mock
    private WeatherReportDataService weatherReportDataService;

    @Mock
    private CsvExporter csvExporter;

    @InjectMocks
    private WeatherReportConsole weatherReportConsole;

    @Before
    public void setUp() {
        ReflectionTestUtils.setField(weatherReportConsole, "city", "London");
    }

    @Test
    public void testRun() {
        WeatherResponseDTO mockResponse = new WeatherResponseDTO();
        mockResponse.setCity("London");

        when(weatherService.getWeather("London")).thenReturn(mockResponse);
        doNothing().when(weatherReportDataService).generateWeatherReport(mockResponse);

        weatherReportConsole.run();

        verify(weatherService).getWeather("London");
        verify(weatherReportDataService).generateWeatherReport(mockResponse);
    }

    @Test
    public void testRunWithException() {
        WeatherResponseDTO mockResponse = new WeatherResponseDTO();
        mockResponse.setCity("London");

        when(weatherService.getWeather("London")).thenReturn(mockResponse);
        doThrow(new RuntimeException("Test exception")).when(weatherReportDataService).generateWeatherReport(mockResponse);

        weatherReportConsole.run();

        verify(weatherService).getWeather("London");
        verify(weatherReportDataService).generateWeatherReport(mockResponse);
    }
}