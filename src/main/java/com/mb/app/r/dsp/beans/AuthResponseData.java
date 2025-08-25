package com.mb.app.r.dsp.beans;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.Optional;

/**
 * Model to hold the API authentication response data.
 * <p>
 * This class represents the authentication response structure containing
 * the authentication token received from the API.
 * </p>
 * 
 * @author jsharma
 * @version 2.0
 * @since 1.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AuthResponseData {

    /**
     * The authentication token received from the API.
     */
    @JsonProperty("Token")
    private String token;
    
    /**
     * Gets the authentication token as an Optional.
     * 
     * @return Optional containing the token, empty if null or blank
     */
    public Optional<String> getTokenOptional() {
        return Optional.ofNullable(token)
                .filter(t -> !t.isBlank());
    }
    
    /**
     * Checks if the response contains a valid token.
     * 
     * @return true if token is present and not blank
     */
    public boolean hasValidToken() {
        return getTokenOptional().isPresent();
    }
}
