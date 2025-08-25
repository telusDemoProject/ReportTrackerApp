package com.mb.app.r.dsp.client;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;
import java.time.Duration;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

/**
 * Client for interacting with Weatherbit API services.
 * <p>
 * This client provides methods to fetch current weather, forecast data,
 * and air quality information from the Weatherbit API using both traditional
 * RestTemplate and modern HttpClient approaches.
 * </p>
 * 
 * @author jsharma
 * @version 2.0
 * @since 1.0
 */
@Component
public class WeatherbitClient {

    /**
     * API key for Weatherbit service authentication.
     */
    @Value("${weatherbit.api.key}")
    private String apiKey;

    /**
     * Base URL for Weatherbit API.
     */
    @Value("${weatherbit.api.base.url}")
    private String baseUrl;

    /**
     * Endpoint path for current weather data.
     */
    @Value("${weatherbit.api.current.endpoint}")
    private String currentEndpoint;

    /**
     * Endpoint path for weather forecast data.
     */
    @Value("${weatherbit.api.forecast.endpoint}")
    private String forecastEndpoint;

    /**
     * Endpoint path for air quality data.
     */
    @Value("${weatherbit.api.airquality.endpoint}")
    private String airQualityEndpoint;

    /**
     * RestTemplate for HTTP operations.
     */
    @Autowired
    private RestTemplate restTemplate;
    
    /**
     * Modern HTTP client for async operations.
     */
    @Autowired
    private HttpClient httpClient;
    
    /**
     * ObjectMapper for JSON processing.
     */
    @Autowired
    private ObjectMapper objectMapper;

    /**
     * Retrieves current weather data for a specified city.
     * 
     * @param city the city name to get weather data for
     * @return Optional containing JsonNode with weather data, empty if request fails
     * @throws IllegalArgumentException if city is null or blank
     */
    public Optional<JsonNode> getCurrentWeather(String city) {
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("City cannot be null or blank");
        }
        
        try {
            String url = buildUrl(currentEndpoint, city);
            JsonNode response = restTemplate.getForObject(url, JsonNode.class);
            return Optional.ofNullable(response);
        } catch (RestClientException e) {
            return Optional.empty();
        }
    }

    /**
     * Retrieves weather forecast data for a specified city.
     * 
     * @param city the city name to get forecast data for
     * @return Optional containing JsonNode with forecast data, empty if request fails
     * @throws IllegalArgumentException if city is null or blank
     */
    public Optional<JsonNode> getForecast(String city) {
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("City cannot be null or blank");
        }
        
        try {
            String url = buildUrl(forecastEndpoint, city);
            JsonNode response = restTemplate.getForObject(url, JsonNode.class);
            return Optional.ofNullable(response);
        } catch (RestClientException e) {
            return Optional.empty();
        }
    }

    /**
     * Retrieves air quality data for a specified city.
     * 
     * @param city the city name to get air quality data for
     * @return Optional containing JsonNode with air quality data, empty if request fails
     * @throws IllegalArgumentException if city is null or blank
     */
    public Optional<JsonNode> getAirQuality(String city) {
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("City cannot be null or blank");
        }
        
        try {
            String url = buildUrl(airQualityEndpoint, city);
            JsonNode response = restTemplate.getForObject(url, JsonNode.class);
            return Optional.ofNullable(response);
        } catch (RestClientException e) {
            return Optional.empty();
        }
    }
    
    /**
     * Asynchronously retrieves current weather data using modern HttpClient.
     * 
     * @param city the city name to get weather data for
     * @return CompletableFuture containing Optional with JsonNode data
     * @throws IllegalArgumentException if city is null or blank
     */
    public CompletableFuture<Optional<JsonNode>> getCurrentWeatherAsync(String city) {
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("City cannot be null or blank");
        }
        
        String url = buildUrl(currentEndpoint, city);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(30))
                .GET()
                .build();
        
        return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(response -> {
                    if (response.statusCode() == 200) {
                        try {
                            JsonNode jsonNode = objectMapper.readTree(response.body());
                            return Optional.of(jsonNode);
                        } catch (Exception e) {
                            return Optional.<JsonNode>empty();
                        }
                    }
                    return Optional.<JsonNode>empty();
                })
                .exceptionally(throwable -> Optional.empty());
    }
    
    /**
     * Builds the complete URL for API requests.
     * 
     * @param endpoint the API endpoint path
     * @param city the city parameter
     * @return complete URL string
     */
    private String buildUrl(String endpoint, String city) {
        return """
                %s%s?city=%s&key=%s
                """.formatted(baseUrl, endpoint, city, apiKey).trim();
    }
}