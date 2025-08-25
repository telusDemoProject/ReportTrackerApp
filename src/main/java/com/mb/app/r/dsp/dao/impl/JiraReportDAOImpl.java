package com.mb.app.r.dsp.dao.impl;

import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import com.mb.app.r.dsp.configuration.AppConfiguration;
import com.mb.app.r.dsp.dao.JiraReportDAO;
import com.mb.app.r.dsp.service.HttpService;

/**
 * DAO implementation to retrieve the report data.
 * 
 * @author jsharma
 *
 */

@Repository
public class JiraReportDAOImpl implements JiraReportDAO {

    @Autowired
    AppConfiguration appConfiguration;

    @Autowired
    HttpService httpService;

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
    @Override
    public ResponseEntity<Object> getJiraReport(String reportStatusURL, String requestParam,String token ) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON_UTF8);
        headers.set("Accept-Charset", StandardCharsets.UTF_8.name());
        headers.add("ttd-auth", token);
        return (ResponseEntity<Object>) httpService.post(requestParam,reportStatusURL, headers);
    }
    
    /**
     * Used to fetch the report status
     * 
     * @param reportStatusURL
     * @param token
     * 
     * @return String response of report api call.
     */
    @Override
    public ResponseEntity<String> getJiraIDFReportStatus(String reportStatusURL, String token ) {
    	HttpHeaders headers = new HttpHeaders();
        headers.add("ttd-auth", token);
        headers.setContentType(MediaType.APPLICATION_JSON_UTF8);
        return (ResponseEntity<String>) httpService.get(reportStatusURL, headers);
    }

    /**
	 * Used to delete the scheduleId for on the fly report
	 * 
	 * @param requestData
	 */
	@Override
	public ResponseEntity<String> deleteScheduleId(String url, String token) {
		HttpHeaders headers = new HttpHeaders();
        headers.add("ttd-auth", token);
        return (ResponseEntity<String>)httpService.delete(url, headers);
	}

}
