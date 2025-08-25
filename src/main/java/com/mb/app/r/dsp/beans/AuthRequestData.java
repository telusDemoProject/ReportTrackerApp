package com.mb.app.r.dsp.beans;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 
 * Model to hold the API request parameters data
 * {@link com.mb.app.r.dsp.beans.AuthRequestData}
 * 
 * @author jsharma
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class AuthRequestData {

    @JsonProperty("Login")
    private String login;
    @JsonProperty("Password")
    private String password;
    @JsonProperty("TokenExpirationInMinutes")
    private String tokenExpirationInMinutes;
    
}
