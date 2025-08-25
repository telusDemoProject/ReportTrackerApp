package com.mb.app.r.dsp.beans;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.Optional;
import java.time.Duration;

/**
 * Model to hold the API authentication request parameters.
 * <p>
 * This class represents the authentication request data structure used for API authentication,
 * containing login credentials and token expiration settings.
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
public class AuthRequestData {

    /**
     * The login username for authentication.
     */
    @JsonProperty("Login")
    private String login;
    
    /**
     * The password for authentication.
     */
    @JsonProperty("Password")
    private String password;
    
    /**
     * The token expiration time in minutes as a string.
     */
    @JsonProperty("TokenExpirationInMinutes")
    private String tokenExpirationInMinutes;
    
    /**
     * Gets the login username as an Optional.
     * 
     * @return Optional containing the login username, empty if null or blank
     */
    public Optional<String> getLoginOptional() {
        return Optional.ofNullable(login).filter(s -> !s.isBlank());
    }
    
    /**
     * Gets the password as an Optional.
     * 
     * @return Optional containing the password, empty if null
     */
    public Optional<String> getPasswordOptional() {
        return Optional.ofNullable(password);
    }
    
    /**
     * Converts token expiration minutes to Duration.
     * 
     * @return Optional containing Duration, empty if tokenExpirationInMinutes is null or invalid
     */
    public Optional<Duration> getTokenExpirationDuration() {
        return Optional.ofNullable(tokenExpirationInMinutes)
                .filter(s -> !s.isBlank())
                .map(s -> {
                    try {
                        return Duration.ofMinutes(Long.parseLong(s));
                    } catch (NumberFormatException e) {
                        return null;
                    }
                })
                .filter(duration -> duration != null);
    }
    
    /**
     * Validates if all required fields are present and valid.
     * 
     * @return true if login and password are not null or blank
     */
    public boolean isValid() {
        return getLoginOptional().filter(s -> !s.isBlank()).isPresent() &&
               getPasswordOptional().filter(s -> !s.isBlank()).isPresent();
    }
}
