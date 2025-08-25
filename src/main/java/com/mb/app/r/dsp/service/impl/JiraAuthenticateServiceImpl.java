package com.mb.app.r.dsp.service.impl;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

import com.mb.app.r.dsp.service.JiraAuthenticateService;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mb.app.r.dsp.beans.AuthRequestData;
import com.mb.app.r.dsp.beans.RequestData;
import com.mb.app.r.dsp.configuration.AppConfiguration;
import com.mb.app.r.dsp.dao.JiraAuthenticateDAO;

/**
 * Service implementation for Jira API authentication using modern Java features.
 * <p>
 * This service handles authentication with the Jira API, manages credentials
 * from environment variables, and provides token-based authentication with
 * comprehensive error handling and logging.
 * </p>
 * 
 * @author jsharma
 * @version 2.0
 * @since 1.0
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
     * Authenticates with Jira API and retrieves access token.
     * <p>
     * This method loads credentials from environment variables, creates an
     * authentication request, and processes the response to extract the token.
     * Uses modern Optional handling for null safety.
     * </p>
     * 
     * @param requestData the request context containing market information
     * @return authentication token if successful, empty string if no token found, null if authentication failed
     * @throws IOException if there's an error processing the authentication response
     * @throws IllegalStateException if required environment variables are missing
     */
    @Override
    public String authenticate(RequestData requestData) throws IOException {
        log.info("Starting Jira authentication process");
        
        try {
            AuthRequestData authRequest = createAuthRequest();
            
            if (!authRequest.isValid()) {
                throw new IllegalStateException("Invalid authentication credentials from environment variables");
            }
            
            ResponseEntity<Object> authResponse = jiraAuthenticateDAO
                    .fetchRefreshToken(appConfiguration.getAuthURL(), authRequest);
            
            return processAuthResponse(authResponse, requestData)
                    .orElse(null);
                    
        } finally {
            log.info("Jira authentication process completed");
        }
    }
    
    /**
     * Creates authentication request from environment variables.
     * 
     * @return configured AuthRequestData
     * @throws IllegalStateException if required environment variables are missing
     */
    private AuthRequestData createAuthRequest() {
        Map<String, String> env = System.getenv();
        
        String login = Optional.ofNullable(env.get("LOGIN"))
                .filter(s -> !s.isBlank())
                .orElseThrow(() -> new IllegalStateException("LOGIN environment variable is required"));
                
        String password = Optional.ofNullable(env.get("PASS"))
                .filter(s -> !s.isBlank())
                .orElseThrow(() -> new IllegalStateException("PASS environment variable is required"));
        
        // Update configuration for backward compatibility
        appConfiguration.setLogin(login);
        appConfiguration.setPassword(password);
        
        return AuthRequestData.builder()
                .login(login)
                .password(password)
                .tokenExpirationInMinutes("1440")
                .build();
    }
    
    /**
     * Processes authentication response and extracts token.
     * 
     * @param authResponse the HTTP response from authentication API
     * @param requestData the original request context
     * @return Optional containing the token if successful
     */
    private Optional<String> processAuthResponse(ResponseEntity<Object> authResponse, RequestData requestData) {
        if (authResponse.getStatusCode() != HttpStatus.OK) {
            log.error("Authentication failed with status: {}", authResponse.getStatusCode());
            return Optional.empty();
        }
        
        return Optional.ofNullable(authResponse.getBody())
                .filter(LinkedHashMap.class::isInstance)
                .map(LinkedHashMap.class::cast)
                .map(authDataMap -> (String) authDataMap.get("Token"))
                .filter(token -> token != null && !token.isBlank())
                .or(() -> {
                    requestData.getMarketBeanOptional()
                            .ifPresent(marketBean -> 
                                log.info("No token found for partner: {}", marketBean.getPartnerId()));
                    return Optional.empty();
                });
    }

}
