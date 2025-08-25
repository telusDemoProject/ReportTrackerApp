package com.mb.app.r.dsp.dao;

import org.springframework.http.ResponseEntity;

/**
 * TRAS DAO Interface to fetch report related data
 * 
 * @author jsharma
 *
 */
public interface JiraReportDAO {

    /**
     * 
     * Used to fetch the report status
     * 
     * @param reportStatusURL
     *            http URL to fetch the report download URL
     * @param requestParam
     *            http request parameters
     * @param token
     * 
     * @return ResponseEntity<String> 
     *        String response of report api call.
     * 
     */
    public ResponseEntity<Object> getJiraReport(String reportStatusURL, String requestParam, String token);

    
    
    /**
     * Used to fetch the report status
     * 
     * @param reportStatusURL
     * @param token
     * 
     * @return String response of report api call.
     */
    public ResponseEntity<String> getJiraIDFReportStatus(String reportStatusURL, String token );

    /**
	 * Used to delete the scheduleId for on the fly report
	 * 
	 * @param reportStatusURL
	 */
    public ResponseEntity<String> deleteScheduleId(String url, String token);
}
