package com.mb.app.r.dsp.dto;



import com.mb.app.r.dsp.beans.WeatherMetrics;

import java.util.List;

public class WeatherResponseDTO {
    private String city;
    private String date;
    private WeatherMetrics current;
    private List<ForecastSummaryDTO> forecast;

    // Getters and Setters

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public WeatherMetrics getCurrent() {
        return current;
    }

    public void setCurrent(WeatherMetrics current) {
        this.current = current;
    }

    public List<ForecastSummaryDTO> getForecast() {
        return forecast;
    }

    public void setForecast(List<ForecastSummaryDTO> forecast) {
        this.forecast = forecast;
    }
}