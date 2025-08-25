package com.mb.app.r.dsp.service;

import org.springframework.util.MultiValueMap;

/**
 * Provides Common Http Services functionality.
 *
 * @author gsingh5
 */
public interface HttpService {

    /**
     * Provides a wrapper for restTemplate get method.
     *
     * @param url
     *            the url
     * @param headers
     *            request headers            
     * @return the object
     */
    Object get(String url, MultiValueMap<String, String> headers);

    /**
     * Provides a wrapper for restTemplate post method.
     *
     * @param object
     *            the object
     * @param url
     *            the url
     * @param headers
     *            request headers
     * @return the object
     */
    Object post(Object object, String url, String token);
    
	/**
	 * Provides a wrapper for restTemplate delete method.
	 *
	 * @param url     the url
	 * @param headers
	 * @return the object
	 */
	Object delete(String url, MultiValueMap<String, String> headers);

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
	Object post(Object object, String url, MultiValueMap<String, String> headers);

}
