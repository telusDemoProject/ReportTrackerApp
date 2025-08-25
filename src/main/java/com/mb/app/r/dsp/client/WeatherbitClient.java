package com.mb.app.r.dsp.client;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class WeatherbitClient {

    @Value("${weatherbit.api.key}")
    private String apiKey;

    @Value("${weatherbit.api.base.url}")
    private String baseUrl;

    @Value("${weatherbit.api.current.endpoint}")
    private String currentEndpoint;

    @Value("${weatherbit.api.forecast.endpoint}")
    private String forecastEndpoint;

    @Value("${weatherbit.api.airquality.endpoint}")
    private String airQualityEndpoint;

    @Autowired
    private RestTemplate restTemplate;

    public JsonNode getCurrentWeather(String city) {
        String url = baseUrl + currentEndpoint + "?city=" + city + "&key=" + apiKey;
        return restTemplate.getForObject(url, JsonNode.class);
    }

    public JsonNode getForecast(String city) {
        String url = baseUrl + forecastEndpoint + "?city=" + city + "&key=" + apiKey;
        return restTemplate.getForObject(url, JsonNode.class);
    }

    public JsonNode getAirQuality(String city) {
        String url = baseUrl + airQualityEndpoint + "?city=" + city + "&key=" + apiKey;
        return restTemplate.getForObject(url, JsonNode.class);
    }
}