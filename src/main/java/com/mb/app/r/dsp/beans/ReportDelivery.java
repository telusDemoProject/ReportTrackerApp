package com.mb.app.r.dsp.beans;

import lombok.Data;
import lombok.EqualsAndHashCode;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Model to hold the Body part of the response data
 * {@link com.mb.app.r.dsp.beans.ReportDelivery}. functionality
 * 
 * @author jsharma
 *
 */
@Data
@EqualsAndHashCode(callSuper = false)
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({ "ReportDestination", "DeliveredPath", "DeliveredUTC", "DownloadURL", "DownloadURLExpirationUTC" })
public class ReportDelivery {

    @JsonProperty("ReportDestination")
    private String reportDestination;
    @JsonProperty("DeliveredPath")
    private String deliveredPath;
    @JsonProperty("DeliveredUTC")
    private String deliveredUTC;
    @JsonProperty("DownloadURL")
    private String downloadURL;
    @JsonProperty("DownloadURLExpirationUTC")
    private String downloadURLExpirationUTC;
}
