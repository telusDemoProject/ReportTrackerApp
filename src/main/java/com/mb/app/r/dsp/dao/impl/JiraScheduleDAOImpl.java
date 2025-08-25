package com.mb.app.r.dsp.dao.impl;

import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpServerErrorException;
import com.mb.app.r.dsp.dao.JiraScheduleDAO;
import com.mb.app.r.dsp.service.HttpService;

@Repository
public class JiraScheduleDAOImpl implements JiraScheduleDAO {

	@Autowired
	private HttpService httpService;

	/**
	 * Used to fetch the report schedule id response
	 * 
	 * @param scheduleURL
	 * @param requestParam
	 * @param token
	 * 
	 * @return JSON response of report schedule id in String format
	 */
	@Override
	public ResponseEntity<Object> getScheduleId(String scheduleURL, String requestParam, String token) throws HttpServerErrorException {
		String responseValue = null;
		HttpHeaders headers = new HttpHeaders();
        headers.add("ttd-auth", token);
		ResponseEntity<Object> response = (ResponseEntity<Object>) httpService.post(requestParam, scheduleURL, token);
		return response;
	}
}
