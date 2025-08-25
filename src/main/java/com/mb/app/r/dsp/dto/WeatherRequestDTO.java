
package com.mb.app.r.dsp.dto;

import lombok.Data;

/**
 * DTO representing a weather report request.
 */
@Data
public class WeatherRequestDTO {
    /** The city for which the weather report is requested. */
    private String city;
    /** The latitude coordinate (optional). */
    private Double latitude;
    /** The longitude coordinate (optional). */
    private Double longitude;
    /** The date for the weather report (yyyy-MM-dd, optional). */
    private String date;
}