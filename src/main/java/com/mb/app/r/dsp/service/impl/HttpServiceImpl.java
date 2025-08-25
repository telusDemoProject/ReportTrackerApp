package com.mb.app.r.dsp.service.impl;

import java.nio.charset.Charset;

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

/**
 * Provides implementation of {@link com.mb.app.r.dsp.service.HttpService}
 * for Http Services functionality
 * 
 * @author gsingh5
 *
 */
@Slf4j
@Service("httpService")
public class HttpServiceImpl implements HttpService {

    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private AppConfiguration appConfiguration;

    /**
     * Provides a wrapper for restTemplate get method.
     *
     * @param url
     *            the url
     * @return the object
     */
    @Override
	public Object get(String url, MultiValueMap<String, String> headers) {
		HttpEntity<?> httpEntity = new HttpEntity<>(headers);
		ResponseEntity<String> responseEntity = null;
		for (int i = 1; i <= appConfiguration.getRetryCount(); i++) {
			try {
				log.info(url.contains("?") ? url.substring(0, url.indexOf("?")) : url);
				responseEntity = restTemplate.exchange(url, HttpMethod.GET, httpEntity, String.class);
				break;
			} catch (HttpClientErrorException | HttpServerErrorException e) {
				log.error("" + e);
				log.error("Error Message : {}", e.getResponseBodyAsString());
				log.debug("         " + e.getStatusCode());
				try {
					Thread.sleep(15000);
				} catch (InterruptedException ie) {
					log.error("" + ie);
				}
				log.info("Exception attempt no :" + i + " occured for report status operation");
			} catch (ResourceAccessException e) {
				log.error("" + e);
			}
		}
		return responseEntity;
	}

    /**
     * Provides a wrapper for restTemplate post method.
     *
     * @param object
     *            the object
     * @param url
     *            the url
     * @param headers
     * @return the object
     */
    @Override
	public Object post(Object object, String url, String token) {
		HttpHeaders headers = new HttpHeaders();
	    headers.add("ttd-auth", token);
		headers.add("Content-Type", "application/json; charset=utf-8");
    	HttpEntity<?> httpEntity = new HttpEntity<>(object, headers);
        ResponseEntity<Object> responseEntity = null;
        try {
        	log.info(url.contains("?")?url.substring(0,url.indexOf("?")):url);
        	log.info(url.equals(appConfiguration.getAuthURL())?"":httpEntity.getBody().toString());
            HttpComponentsClientHttpRequestFactory factory = new HttpComponentsClientHttpRequestFactory();
            factory.setReadTimeout(appConfiguration.getMaxResponseWaitTime()); // setting timeout as read timeout
            factory.setConnectTimeout(appConfiguration.getMaxResponseWaitTime());
            restTemplate.setRequestFactory(factory);
            restTemplate.getMessageConverters().add(0, new StringHttpMessageConverter(Charset.forName("UTF-8")));
            responseEntity = restTemplate.exchange(url, HttpMethod.POST, httpEntity, Object.class);
        } catch (HttpClientErrorException | HttpServerErrorException e) {
            log.error("" + e);
            log.error("Error Message : {}", e.getResponseBodyAsString());
            log.debug("         " + e.getStatusCode());
        }

        return responseEntity;

    }
	
	@Override
    public Object post(Object object, String url, MultiValueMap<String, String> headers) {
    	HttpEntity<?> httpEntity = new HttpEntity<>(object, headers);
        ResponseEntity<Object> responseEntity = null;
        try {
        	log.info(url.contains("?")?url.substring(0,url.indexOf("?")):url);
        	log.info(url.equals(appConfiguration.getAuthURL())?"":httpEntity.getBody().toString());
            HttpComponentsClientHttpRequestFactory factory = new HttpComponentsClientHttpRequestFactory();
            factory.setReadTimeout(appConfiguration.getMaxResponseWaitTime()); // setting timeout as read timeout
            factory.setConnectTimeout(appConfiguration.getMaxResponseWaitTime());
            restTemplate.setRequestFactory(factory);
            restTemplate.getMessageConverters().add(0, new StringHttpMessageConverter(Charset.forName("UTF-8")));
            responseEntity = restTemplate.exchange(url, HttpMethod.POST, httpEntity, Object.class);
        } catch (HttpClientErrorException | HttpServerErrorException e) {
            log.error("" + e);
            log.error("Error Message : {}", e.getResponseBodyAsString());
            log.debug("         " + e.getStatusCode());
        }

        return responseEntity;

    }

	/**
	 * Provides a wrapper for restTemplate delete method.
	 *
	 * @param url     the url
	 * @param headers
	 * 
	 * @return the object
	 */
	@Override
	public Object delete(String url, MultiValueMap<String, String> headers) {
		HttpEntity<?> httpEntity = new HttpEntity<>(headers);
		ResponseEntity<String> responseEntity = null;
		try {
			log.info(url.contains("?") ? url.substring(0, url.indexOf("?")) : url);
			responseEntity = restTemplate.exchange(url, HttpMethod.DELETE, httpEntity, String.class);
		} catch (HttpClientErrorException | HttpServerErrorException e) {
			log.error("" + e);
			log.error("Error Message : {}", e.getResponseBodyAsString());
			log.debug("         " + e.getStatusCode());
		} catch (ResourceAccessException e) {
			log.error("" + e);
		}
		return responseEntity;
	}
}
