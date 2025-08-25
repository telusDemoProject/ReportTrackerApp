package com.mb.app.r.dsp.beans;

import lombok.Data;

import java.util.List;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Model to hold the Market wise data
 * {@link com.mb.app.r.dsp.beans.MarketBean}. functionality
 * 
 * @author jsharma
 *
 */

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MarketBean {

    private String timeZone;
    private String partnerId;
    private List<String> partnerIds;
    private String deeperFilePrefix;
    private String deeperDeviceSuffix;
    @JsonProperty("F002")
    private Map<String, Integer> f002;
    @JsonProperty("F004")
    private Map<String, Integer> f004;
    @JsonProperty("F005")
    private Map<String, Integer> f005;
    @JsonProperty("PMP")
    private Map<String, Integer> pmp;
    @JsonProperty("DEVICE")
    private Map<String, Integer> device;
    @JsonProperty("GEO")
    private Map<String, Integer> geo;
    @JsonProperty("URL")
    private Map<String, Integer> url;
}
