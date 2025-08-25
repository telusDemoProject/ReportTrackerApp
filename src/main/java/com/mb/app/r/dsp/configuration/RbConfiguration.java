package com.mb.app.r.dsp.configuration;

import org.apache.commons.httpclient.HttpClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Utility class used for creating singleton object of many utility classes
 * which are being used in this application.We are using @bean annotation to
 * make available every class object into spring container.
 * 
 * @author gsingh5
 *
 */

@Configuration
public class RbConfiguration {

    /**
     * Initialize the rest template.
     *
     * @return the rest template
     */
    @Bean
    public RestTemplate initRestTemplate() {
        RestTemplate restTemplate = new RestTemplate();
        restTemplate.getMessageConverters().add(new MappingJackson2HttpMessageConverter());
        return restTemplate;
    }

    /**
     * Bean is returning object mapper object
     * 
     * @return a Fresh object of type ObjectMapper
     */
    @Bean
    public ObjectMapper getObjectMapper() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        mapper.disable(DeserializationFeature.FAIL_ON_IGNORED_PROPERTIES);
        return mapper;
    }

    /**
     * Initialize the HttpClient object
     * 
     * @return a Fresh object of type HttpClient
     */
    @Bean
    public HttpClient getHttpClient() {
        return new HttpClient();
    }
}
