package com.mb.app.r.dsp.dao.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.mb.app.r.dsp.client.WeatherbitClient;
import com.mb.app.r.dsp.dao.WeatherDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class WeatherDAOImpl implements WeatherDAO {
    
    @Autowired
    private WeatherbitClient client;
    
    public JsonNode getCurrentWeather(String city) {
        return client.getCurrentWeather(city);
    }
    
    public JsonNode getForecast(String city) {
        return client.getForecast(city);
    }
    
    public JsonNode getAirQuality(String city) {
        return client.getAirQuality(city);
    }
}