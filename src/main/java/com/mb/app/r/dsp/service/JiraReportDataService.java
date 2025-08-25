package com.mb.app.r.dsp.service;

import java.io.IOException;
import java.util.List;
import java.util.Set;
import org.json.simple.parser.ParseException;
import com.mb.app.r.dsp.beans.RequestData;

/**
 * Provides business logic and fetch report data functionality
 * 
 * @author jsharma
 *
 */

public interface JiraReportDataService {

	/**
	 * Used to fetch the report status like completed or not
	 * 
	 * @param requestData     {@link com.mb.app.r.dsp.beans}
	 * 
	 * @return true/false
	 * 
	 */
	public boolean getJiraIDFReportStatus(RequestData requestData);

	/**
	 * Used to fetch the download Urls
	 * 
	 * @param requestData
	 * @return
	 */
	public Set<String> getDownloadUrlsForIDF(RequestData requestData);

	/**
	 * 
	 * Used to merge the downloaded reports and upload to S3
	 * 
	 * @param requestData
	 * 
	 * @return boolean status of report
	 * 
	 */
	boolean mergeAndUpload(RequestData requestData);

	/**
	 * Used to delete the scheduleId for on the fly report
	 * 
	 * @param requestData
	 */
	public void deleteScheduleId(RequestData requestData);

}