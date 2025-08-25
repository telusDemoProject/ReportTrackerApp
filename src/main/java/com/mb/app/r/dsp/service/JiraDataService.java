package com.mb.app.r.dsp.service;

import com.mb.app.r.dsp.beans.RequestData;

/**
 * Provides business logic and fetch report data functionality
 * 
 *
 */

public interface JiraDataService {

    /**
     * 
     * Used to fetch the report data, apply business logic and place the file on FTP
     * 
     * @param requestData
     * 
     * @return void
     * 
     */
    public void getJiraIDFReportData(RequestData requestData);
    
    /**
     * 
     * Used to fetch the report data by scheduleIds, apply business logic and place the file on FTP
     * 
     * @param requestData
     * 
     * @return void
     * 
     */
    public void getJiraIDFReportDataByScheduleId(RequestData requestData);
    
    /**
     * 
     * Used to fetch the deeper report data, apply business logic and place the file on FTP
     * 
     * @param requestData
     * 
     * @return void
     * 
     */
    public void getJiraDeeperReportData(RequestData requestData);
    
    /**
     * 
     * Used to fetch the deeper report data for US GEO, apply business logic and place the file on FTP
     * 
     * @param requestData
     * 
     * @return void
     * 
     */
    public void getJiraScheduleReportData(RequestData requestData);

}
