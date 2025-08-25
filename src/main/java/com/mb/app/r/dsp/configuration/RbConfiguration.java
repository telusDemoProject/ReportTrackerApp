package com.mb.app.r.dsp.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestTemplate;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.net.http.HttpClient;
import java.time.Duration;

/**
 * Configuration class for HTTP clients and JSON processing utilities.
 * <p>
 * This configuration provides beans for REST communication, JSON serialization/deserialization,
 * and HTTP client management. All beans are configured with modern JDK 17 features and
 * appropriate settings for the application's needs.
 * </p>
 * 
 * @author gsingh5
 * @version 2.0
 * @since 1.0
 */
@Configuration
public class RbConfiguration {

    /**
     * Creates and configures a RestTemplate bean for HTTP operations.
     * <p>
     * The RestTemplate is configured with Jackson message converter for
     * automatic JSON serialization and deserialization.
     * </p>
     *
     * @return configured RestTemplate instance
     */
    @Bean
    public RestTemplate initRestTemplate() {
        RestTemplate restTemplate = new RestTemplate();
        restTemplate.getMessageConverters().add(new MappingJackson2HttpMessageConverter(getObjectMapper()));
        return restTemplate;
    }

    /**
     * Creates and configures an ObjectMapper bean for JSON processing.
     * <p>
     * The ObjectMapper is configured to:
     * <ul>
     * <li>Ignore unknown properties during deserialization</li>
     * <li>Ignore ignored properties during deserialization</li>
     * <li>Handle Java 8+ time types with JavaTimeModule</li>
     * <li>Write dates as ISO strings instead of timestamps</li>
     * </ul>
     * </p>
     * 
     * @return configured ObjectMapper instance
     */
    @Bean
    public ObjectMapper getObjectMapper() {
        return new ObjectMapper()
                .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                .disable(DeserializationFeature.FAIL_ON_IGNORED_PROPERTIES)
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
                .registerModule(new JavaTimeModule());
    }

    /**
     * Creates a modern Apache HttpComponents CloseableHttpClient bean.
     * <p>
     * This replaces the deprecated commons-httpclient with the modern
     * HttpComponents Client 5 implementation.
     * </p>
     * 
     * @return configured CloseableHttpClient instance
     */
    @Bean
    public CloseableHttpClient getApacheHttpClient() {
        return HttpClients.createDefault();
    }
    
    /**
     * Creates a modern Java 17 HttpClient bean.
     * <p>
     * Configured with HTTP/2 support, connection pooling, and appropriate timeouts
     * for modern asynchronous HTTP operations.
     * </p>
     * 
     * @return configured HttpClient instance
     */
    @Bean
    public HttpClient getModernHttpClient() {
        return HttpClient.newBuilder()
                .version(HttpClient.Version.HTTP_2)
                .connectTimeout(Duration.ofSeconds(30))
                .build();
    }
}
