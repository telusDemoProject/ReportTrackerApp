package com.mb.app.r.dsp.beans;

import lombok.Data;

/**
 * POJO representing weather metrics for a city.
 * Includes temperature, humidity, wind speed, description, and AQI.
 *
 * @author gsingh5
 */
@Data
public class WeatherMetrics {
    /** Temperature in Celsius */
    private double temperature;
    /** Humidity percentage */
    private double humidity;
    /** Wind speed in km/h */
    private double windSpeed;
    /** Weather description */
    private String description;
    /** Air Quality Index */
    private double aqi;
}