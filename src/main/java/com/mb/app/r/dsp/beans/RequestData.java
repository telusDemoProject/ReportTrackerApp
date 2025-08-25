package com.mb.app.r.dsp.beans;

import java.util.List;
import java.util.Set;

import lombok.Data;

/**
 * 
 * Model to hold the API request parameters data
 * {@link com.mb.app.r.dsp.beans.RequestData}
 * 
 * @author jsharma
 */
@Data
public class RequestData {

    private String startDate;
    private String endDate;
    private String paramType;
    private String fileType;
    private String fileName;
    private String marketCode;
    private String reportData;
    private Integer campaignId;
    private MarketBean marketBean;
    private String token;
    private Set<String> downloadedfiles;
    private boolean isPartnerAvailable;
    private String scriptType;
    private List<Integer> scheduleIds;
    
}
