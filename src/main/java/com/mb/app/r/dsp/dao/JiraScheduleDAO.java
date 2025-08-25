package com.mb.app.r.dsp.dao;

import org.springframework.http.ResponseEntity;

public interface JiraScheduleDAO {

	/**
	 * Used to fetch the report schedule id
	 * 
	 * @param scheduleURL
	 * @param requestParam
	 * @param token
	 * 
	 * @return JSON response of report schedule id in String format
	 */
	public ResponseEntity<Object> getScheduleId(String scheduleURL, String requestParam, String token);

}
