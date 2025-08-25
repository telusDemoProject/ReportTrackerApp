package com.mb.app.r.dsp.dao.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mb.app.r.dsp.beans.AuthRequestData;
import com.mb.app.r.dsp.configuration.AppConfiguration;
import com.mb.app.r.dsp.dao.JiraAuthenticateDAO;
import com.mb.app.r.dsp.service.HttpService;

/**
 * DAO implementation to retrieve the report data.
 * 
 *
 */

@Repository
public class JiraAuthenticateDAOImpl implements JiraAuthenticateDAO {

    @Autowired
    AppConfiguration appConfiguration;

    @Autowired
    HttpService httpService;

    @Autowired
    ObjectMapper objectMapper;

    /**
     * 
     * Used to fetch the campaign data
     * 
     * @param authURI
     * @param requestData
     *            object of {@link com.mb.app.r.dsp.beans.RequestData}
     * 
     * @return ResponseEntity<String> String response of auth api.
     * 
     */
    @SuppressWarnings("unchecked")
    @Override
    public ResponseEntity<Object> fetchRefreshToken(String authURI, AuthRequestData authRequestData) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        return (ResponseEntity<Object>) httpService.post(authRequestData,authURI, headers);
    }

}
