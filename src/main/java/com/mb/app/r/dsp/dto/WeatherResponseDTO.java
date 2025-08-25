
package com.mb.app.r.dsp.dto;

import com.mb.app.r.dsp.beans.WeatherMetrics;
import lombok.Data;
import java.util.List;

/**
 * DTO representing a weather report response.
 */
@Data
public class WeatherResponseDTO {
    /** The city for which the weather report is generated. */
    private String city;
    /** The date of the weather report (yyyy-MM-dd). */
    private String date;
    /** The current weather metrics. */
    private WeatherMetrics current;
    /** The forecast summary for upcoming days. */
    private List<ForecastSummaryDTO> forecast;
}