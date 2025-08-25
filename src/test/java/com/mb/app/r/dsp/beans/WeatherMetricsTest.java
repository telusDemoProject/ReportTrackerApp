package com.mb.app.r.dsp.beans;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WeatherMetricsTest {

    @Test
    public void testGettersAndSetters() {
        WeatherMetrics metrics = new WeatherMetrics();
        
        metrics.setTemperature(25.5);
        metrics.setHumidity(60.0);
        metrics.setWindSpeed(10.2);
        metrics.setDescription("Clear sky");
        metrics.setAqi(45.0);
        
        assertEquals(25.5, metrics.getTemperature(), 0.01);
        assertEquals(60.0, metrics.getHumidity(), 0.01);
        assertEquals(10.2, metrics.getWindSpeed(), 0.01);
        assertEquals("Clear sky", metrics.getDescription());
        assertEquals(45.0, metrics.getAqi(), 0.01);
    }
}