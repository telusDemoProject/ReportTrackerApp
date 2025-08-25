package com.mb.app.r.dsp.dao;

import com.fasterxml.jackson.databind.JsonNode;

public interface WeatherDAO {
    JsonNode getCurrentWeather(String city);
    JsonNode getForecast(String city);
    JsonNode getAirQuality(String city);
}