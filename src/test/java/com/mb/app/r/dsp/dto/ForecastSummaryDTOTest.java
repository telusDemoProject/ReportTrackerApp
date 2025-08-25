package com.mb.app.r.dsp.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ForecastSummaryDTOTest {

    @Test
    public void testGettersAndSetters() {
        ForecastSummaryDTO dto = new ForecastSummaryDTO();

        dto.setDate("2023-01-01");
        dto.setMaxTemp(28.0);
        dto.setMinTemp(15.0);
        dto.setAvgHumidity(65.0);

        assertEquals("2023-01-01", dto.getDate());
        assertEquals(28.0, dto.getMaxTemp(), 0.01);
        assertEquals(15.0, dto.getMinTemp(), 0.01);
        assertEquals(65.0, dto.getAvgHumidity(), 0.01);
    }
}