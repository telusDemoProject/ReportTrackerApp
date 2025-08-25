package com.mb.app.r.dsp.dao;

import org.springframework.http.ResponseEntity;

import com.mb.app.r.dsp.beans.AuthRequestData;

/**
 * TRAS DAO Interface to authenticate.
 * 
 * @author gsingh5
 *
 */
public interface JiraAuthenticateDAO {

    /**
     * 
     * Used to fetch the auth token
     * 
     * @param authURI
     * @param authrequestData
     *            Object of {@link com.mb.app.r.dsp.beans.AuthRequestData}
     * 
     * @return ResponseEntity<String> 
     *        String response of auth api.
     * 
     */
    public ResponseEntity<Object> fetchRefreshToken(String authURI, AuthRequestData authrequestData);

}
