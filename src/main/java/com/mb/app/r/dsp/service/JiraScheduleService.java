package com.mb.app.r.dsp.service;

import java.io.IOException;
import java.text.ParseException;
import com.mb.app.r.dsp.beans.RequestData;

public interface JiraScheduleService {

	/**
	 * Used to fetch the schedule id
	 * 
	 * @param requestData
	 * 
	 * @return scheduleId
	 * 
	 * @throws IOException
	 * @throws ParseException
	 */
	public int getScheduleId(RequestData requestData) throws IOException, ParseException;
	
}
