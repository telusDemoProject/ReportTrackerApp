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

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Service
public class WeatherServiceImpl implements WeatherService {

    @Autowired
    private WeatherDAO weatherDAO;
    @Autowired
    private WeatherMapper mapper;

    @Override
    public WeatherResponseDTO getWeather(String city) {
        JsonNode current = weatherDAO.getCurrentWeather(city);
        JsonNode forecast = weatherDAO.getForecast(city);
        JsonNode aqi = weatherDAO.getAirQuality(city);

        WeatherMetrics metrics = mapper.toWeatherMetrics(current, aqi);
        List<ForecastSummaryDTO> forecasts = mapper.toForecastList(forecast);

        WeatherResponseDTO response = new WeatherResponseDTO();
        response.setCity(city);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        response.setDate(dateFormat.format(new Date()));
        response.setCurrent(metrics);
        response.setForecast(forecasts);

        return response;
    }
}
