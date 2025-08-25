package com.mb.app.r.dsp.beans;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 
 * Model to hold the API request parameters data
 * {@link com.mb.app.r.dsp.beans.AuthResponseData}
 * 
 * @author jsharma
 */
@Data
@EqualsAndHashCode(callSuper = false)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AuthResponseData {

    @JsonProperty("Token")
    private String token;
    
}
