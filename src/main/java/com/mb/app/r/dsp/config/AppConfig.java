package com.mb.app.r.dsp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.client5.http.config.RequestConfig;
import org.apache.hc.core5.util.Timeout;

import java.net.http.HttpClient;
import java.time.Duration;

/**
 * Application configuration class for HTTP clients and REST templates.
 * <p>
 * This configuration provides beans for HTTP communication including
 * modern HTTP clients and REST templates with appropriate timeouts and settings.
 * </p>
 * 
 * @author jsharma
 * @version 2.0
 * @since 1.0
 */
@Configuration
public class AppConfig {
    
    /**
     * Creates a RestTemplate bean with modern HTTP client configuration.
     * <p>
     * Configured with 30-second connection and read timeouts using
     * Apache HttpComponents Client 5.
     * </p>
     * 
     * @return configured RestTemplate instance
     */
    @Bean
    @Lazy
    public RestTemplate restTemplate() {
        RequestConfig requestConfig = RequestConfig.custom()
                .setConnectionRequestTimeout(Timeout.ofSeconds(30))
                .setResponseTimeout(Timeout.ofSeconds(30))
                .build();
        
        CloseableHttpClient httpClient = HttpClients.custom()
                .setDefaultRequestConfig(requestConfig)
                .build();
        
        HttpComponentsClientHttpRequestFactory factory = 
                new HttpComponentsClientHttpRequestFactory(httpClient);
        
        return new RestTemplate(factory);
    }
    
    /**
     * Creates a modern Java 17 HttpClient bean.
     * <p>
     * Configured with HTTP/2 support, connection pooling, and appropriate timeouts.
     * </p>
     * 
     * @return configured HttpClient instance
     */
    @Bean
    @Lazy
    public HttpClient httpClient() {
        return HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2)
                .connectTimeout(Duration.ofSeconds(30))
                .build();
    }
}