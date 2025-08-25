package com.mb.app.r.dsp.dto;

import com.mb.app.r.dsp.beans.WeatherMetrics;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class WeatherResponseDTOTest {

    @Test
    public void testGettersAndSetters() {
        WeatherResponseDTO dto = new WeatherResponseDTO();
        WeatherMetrics metrics = new WeatherMetrics();
        ForecastSummaryDTO forecast = new ForecastSummaryDTO();
        List<ForecastSummaryDTO> forecasts = Arrays.asList(forecast);

        dto.setCity("London");
        dto.setDate("2023-01-01");
        dto.setCurrent(metrics);
        dto.setForecast(forecasts);

        assertEquals("London", dto.getCity());
        assertEquals("2023-01-01", dto.getDate());
        assertEquals(metrics, dto.getCurrent());
        assertEquals(forecasts, dto.getForecast());
    }
}