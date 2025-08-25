package com.mb.app.r.dsp.service.impl;

import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.stereotype.Service;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import com.mb.app.r.dsp.configuration.AppConfiguration;
import com.mb.app.r.dsp.service.HttpService;

import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.stream.IntStream;

/**
 * Modern HTTP service implementation using Spring RestTemplate and JDK 17 features.
 * <p>
 * This service provides HTTP communication capabilities with retry logic,
 * timeout configuration, and comprehensive error handling. Uses modern
 * Java features for improved performance and maintainability.
 * </p>
 * 
 * @author gsingh5
 * @version 2.0
 * @since 1.0
 */
@Slf4j
@Service("httpService")
public class HttpServiceImpl implements HttpService {

    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private AppConfiguration appConfiguration;

    /**
     * Executes HTTP GET request with retry logic and error handling.
     *
     * @param url the target URL
     * @param headers request headers
     * @return ResponseEntity with response data, null if all retries failed
     * @throws IllegalArgumentException if url is null or blank
     */
    @Override
    public Object get(String url, MultiValueMap<String, String> headers) {
        validateUrl(url);
        
        HttpEntity<?> httpEntity = new HttpEntity<>(headers);
        String sanitizedUrl = sanitizeUrlForLogging(url);
        
        return IntStream.rangeClosed(1, appConfiguration.getRetryCount())
                .mapToObj(attempt -> executeGetWithRetry(url, httpEntity, sanitizedUrl, attempt))
                .filter(Optional::isPresent)
                .map(Optional::get)
                .findFirst()
                .orElse(null);
    }
    
    /**
     * Executes a single GET attempt with error handling.
     */
    private Optional<ResponseEntity<String>> executeGetWithRetry(String url, HttpEntity<?> httpEntity, 
                                                                String sanitizedUrl, int attempt) {
        try {
            log.info("GET request to: {}", sanitizedUrl);
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, httpEntity, String.class);
            return Optional.ofNullable(response);
        } catch (HttpClientErrorException | HttpServerErrorException e) {
            handleHttpError(e, attempt);
            sleepBetweenRetries(Duration.ofSeconds(15));
        } catch (ResourceAccessException e) {
            log.error("Resource access error on attempt {}: {}", attempt, e.getMessage());
        }
        return Optional.empty();
    }

    /**
     * Executes HTTP POST request with authentication token.
     *
     * @param requestBody the request payload
     * @param url the target URL
     * @param token authentication token
     * @return ResponseEntity with response data, null if request failed
     * @throws IllegalArgumentException if url is null or blank
     */
    @Override
    public Object post(Object requestBody, String url, String token) {
        validateUrl(url);
        
        HttpHeaders headers = createPostHeaders(token);
        HttpEntity<?> httpEntity = new HttpEntity<>(requestBody, headers);
        
        try {
            configureRestTemplate();
            logPostRequest(url, httpEntity);
            
            return restTemplate.exchange(url, HttpMethod.POST, httpEntity, Object.class);
        } catch (HttpClientErrorException | HttpServerErrorException e) {
            handleHttpError(e, 1);
            return null;
        }
    }
    
    /**
     * Creates HTTP headers for POST requests.
     */
    private HttpHeaders createPostHeaders(String token) {
        HttpHeaders headers = new HttpHeaders();
        Optional.ofNullable(token)
                .filter(t -> !t.isBlank())
                .ifPresent(t -> headers.add("ttd-auth", t));
        headers.add("Content-Type", "application/json; charset=utf-8");
        return headers;
    }
	
    /**
     * Executes HTTP POST request with custom headers.
     *
     * @param requestBody the request payload
     * @param url the target URL
     * @param headers custom request headers
     * @return ResponseEntity with response data, null if request failed
     * @throws IllegalArgumentException if url is null or blank
     */
    @Override
    public Object post(Object requestBody, String url, MultiValueMap<String, String> headers) {
        validateUrl(url);
        
        HttpEntity<?> httpEntity = new HttpEntity<>(requestBody, headers);
        
        try {
            configureRestTemplate();
            logPostRequest(url, httpEntity);
            
            return restTemplate.exchange(url, HttpMethod.POST, httpEntity, Object.class);
        } catch (HttpClientErrorException | HttpServerErrorException e) {
            handleHttpError(e, 1);
            return null;
        }
    }

    /**
     * Executes HTTP DELETE request with error handling.
     *
     * @param url the target URL
     * @param headers request headers
     * @return ResponseEntity with response data, null if request failed
     * @throws IllegalArgumentException if url is null or blank
     */
    @Override
    public Object delete(String url, MultiValueMap<String, String> headers) {
        validateUrl(url);
        
        HttpEntity<?> httpEntity = new HttpEntity<>(headers);
        String sanitizedUrl = sanitizeUrlForLogging(url);
        
        try {
            log.info("DELETE request to: {}", sanitizedUrl);
            return restTemplate.exchange(url, HttpMethod.DELETE, httpEntity, String.class);
        } catch (HttpClientErrorException | HttpServerErrorException e) {
            handleHttpError(e, 1);
        } catch (ResourceAccessException e) {
            log.error("Resource access error for DELETE: {}", e.getMessage());
        }
        return null;
    }
    
    /**
     * Validates URL parameter.
     */
    private void validateUrl(String url) {
        if (url == null || url.isBlank()) {
            throw new IllegalArgumentException("URL cannot be null or blank");
        }
    }
    
    /**
     * Sanitizes URL for logging by removing query parameters.
     */
    private String sanitizeUrlForLogging(String url) {
        return url.contains("?") ? url.substring(0, url.indexOf("?")) : url;
    }
    
    /**
     * Configures RestTemplate with timeouts and message converters.
     */
    private void configureRestTemplate() {
        appConfiguration.getMaxResponseWaitDuration().ifPresent(timeout -> {
            HttpComponentsClientHttpRequestFactory factory = new HttpComponentsClientHttpRequestFactory();
            factory.setConnectionRequestTimeout(timeout);
            factory.setConnectTimeout(timeout);
            restTemplate.setRequestFactory(factory);
        });
        
        restTemplate.getMessageConverters().add(0, new StringHttpMessageConverter(StandardCharsets.UTF_8));
    }
    
    /**
     * Logs POST request details.
     */
    private void logPostRequest(String url, HttpEntity<?> httpEntity) {
        String sanitizedUrl = sanitizeUrlForLogging(url);
        log.info("POST request to: {}", sanitizedUrl);
        
        if (!url.equals(appConfiguration.getAuthURL()) && httpEntity.getBody() != null) {
            log.debug("Request body: {}", httpEntity.getBody().toString());
        }
    }
    
    /**
     * Handles HTTP errors with detailed logging.
     */
    private void handleHttpError(Exception e, int attempt) {
        log.error("HTTP error on attempt {}: {}", attempt, e.getMessage());
        if (e instanceof HttpClientErrorException || e instanceof HttpServerErrorException) {
            var httpError = (HttpClientErrorException) e;
            log.error("Status code: {}", httpError.getStatusCode());
            log.error("Response body: {}", httpError.getResponseBodyAsString());
        }
    }
    
    /**
     * Sleeps between retry attempts.
     */
    private void sleepBetweenRetries(Duration duration) {
        try {
            Thread.sleep(duration.toMillis());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Sleep interrupted: {}", e.getMessage());
        }
    }
}
