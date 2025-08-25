package com.mb.app.r.dsp.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.mb.app.r.dsp.beans.WeatherMetrics;
import com.mb.app.r.dsp.dao.WeatherDAO;
import com.mb.app.r.dsp.dto.ForecastSummaryDTO;
import com.mb.app.r.dsp.dto.WeatherResponseDTO;
import com.mb.app.r.dsp.mapper.WeatherMapper;
import com.mb.app.r.dsp.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Service implementation for weather data aggregation and transformation.
 * <p>
 * Modernized for JDK 17: uses java.time API and improved code style.
 * </p>
 */
@Service
public class WeatherServiceImpl implements WeatherService {

    @Autowired
    private WeatherDAO weatherDAO;
    @Autowired
    private WeatherMapper mapper;

    /**
     * Gets the weather report for a city.
     *
     * @param city the city name
     * @return the weather response DTO
     */
    @Override
    public WeatherResponseDTO getWeather(String city) {
        JsonNode current = weatherDAO.getCurrentWeather(city);
        JsonNode forecast = weatherDAO.getForecast(city);
        JsonNode aqi = weatherDAO.getAirQuality(city);

        WeatherMetrics metrics = mapper.toWeatherMetrics(current, aqi);
        List<ForecastSummaryDTO> forecasts = mapper.toForecastList(forecast);

        WeatherResponseDTO response = new WeatherResponseDTO();
        response.setCity(city);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        response.setDate(LocalDate.now().format(formatter));
        response.setCurrent(metrics);
        response.setForecast(forecasts);

        return response;
    }
}
