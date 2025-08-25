









package com.mb.app.r.dsp.dto;

import lombok.Data;

/**
 * DTO representing a daily weather forecast summary.
 */
@Data
public class ForecastSummaryDTO {
    /** The date of the forecast (yyyy-MM-dd). */
    private String date;
    /** The maximum temperature for the day. */
    private double maxTemp;
    /** The minimum temperature for the day. */
    private double minTemp;
    /** The average humidity for the day. */
    private double avgHumidity;
}