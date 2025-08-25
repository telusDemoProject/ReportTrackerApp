package com.mb.app.r.dsp.service.impl;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

import com.mb.app.r.dsp.service.JiraAuthenticateService;
import lombok.extern.slf4j.Slf4j;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mb.app.r.dsp.beans.AuthRequestData;
import com.mb.app.r.dsp.beans.AuthResponseData;
import com.mb.app.r.dsp.beans.RequestData;
import com.mb.app.r.dsp.configuration.AppConfiguration;
import com.mb.app.r.dsp.dao.JiraAuthenticateDAO;

/**
 *  Provides implementation to authenticate and fetch token for the Jira API
 * 
 * @author jsharma
 *
 */

@Slf4j
@Service
public class JiraAuthenticateServiceImpl implements JiraAuthenticateService {

    @Autowired
    JiraAuthenticateDAO jiraAuthenticateDAO;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    AppConfiguration appConfiguration;


    /**
     * 
     * Used to fetch the report status like completed or not
     * 
     * @param reportId
     *            report Id
     * 
     * @return boolean status of report
     * @throws IOException
     * 
     * 
     */
    @Override
    public String authenticate(RequestData requestData) throws IOException {
        log.info("Starting to authenticate for Jira");
        
        Map <String, String> map = System.getenv();
        appConfiguration.setLogin(map.get("LOGIN"));
        appConfiguration.setPassword(map.get("PASS"));
        
        AuthRequestData authrequestData = new AuthRequestData();
        authrequestData.setLogin(appConfiguration.getLogin());
        authrequestData.setPassword(appConfiguration.getPassword());
        authrequestData.setTokenExpirationInMinutes("1440");
        AuthResponseData authResponseData;
        ResponseEntity<Object> authResponse = jiraAuthenticateDAO.fetchRefreshToken(appConfiguration.getAuthURL(), authrequestData);
        if(authResponse.getStatusCode()==HttpStatus.OK){
            LinkedHashMap authDataMap=(LinkedHashMap)authResponse.getBody();
            if(null != authDataMap.get("Token")) {
				return (String) authDataMap.get("Token");
			}else {
				log.info("No schedule found for the partner : " + requestData.getMarketBean().getPartnerId());
				return StringUtils.EMPTY;
			}
            //return authResponseData.getToken();
        }
        log.info("Ended to authenticate for Jira");
        return null;
    }


}
