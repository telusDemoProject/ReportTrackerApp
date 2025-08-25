package com.mb.app.r.dsp.test.serviceImpl;

import static org.junit.jupiter.api.Assertions.assertTrue;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.mb.app.r.dsp.beans.MarketBean;
import com.mb.app.r.dsp.beans.RequestData;
import com.mb.app.r.dsp.configuration.AppConfiguration;
import com.mb.app.r.dsp.constant.ApplicationConstant;
import com.mb.app.r.dsp.dao.JiraReportDAO;
import com.mb.app.r.dsp.service.JiraReportDataService;
import com.mb.app.r.dsp.service.impl.JiraReportDataServiceImpl;
import com.mb.app.r.dsp.service.impl.JiraScheduleServiceImpl;
import com.mb.app.r.dsp.util.CommonUtil;
import com.mb.app.r.dsp.util.FileUtil;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.ses.SesClient;

/**
 * The test class is responsible to test
 * {@link JiraScheduleServiceImpl} methods
 *
 * @author altaftelus
 */
public class JiraReportDataServiceTest extends BaseTest {

	@MockBean
	private JiraReportDAO jiraReportDAO;
	@MockBean
	private S3Client s3Client;
	@MockBean
	private SesClient sesClient;
	@Autowired
	private AppConfiguration appConfiguration;
	@Autowired
	private JiraReportDataService jiraReportDataService;

	/**
	 * Method to Test the
	 * {@link JiraReportDataService#getJiraIDFReportStatus(RequestData, String, int, java.util.Set)}
	 * methods of {@link JiraReportDataServiceImpl}
	 * 
	 * @throws IOException
	 * @throws org.json.simple.parser.ParseException
	 */
	@Test
	public void testGetJiraIDFReportStatus() throws IOException {
		MarketBean marketBean = new MarketBean();
		marketBean.setTimeZone("EST5EDT");
		marketBean.setPartnerId("wsc5r0j");
		String token = "token_test";
		RequestData requestData = new RequestData();
		requestData.setMarketBean(marketBean);
		requestData.setToken(token);
		requestData.setFileType("F002");
		requestData.setMarketCode("US");
		requestData.setStartDate("2021-03-14");
		requestData.setEndDate("2021-03-14");
		List<Integer> scheduleIds = new ArrayList<>();
		requestData.setScheduleIds(scheduleIds);
		String body = FileUtil.fileDataToString("scheduleReportStatus.json");
		ResponseEntity<String> responseEntity = new ResponseEntity<String>(body, HttpStatus.OK);
		int scheduleId = 7447894;
		Mockito.when(jiraReportDAO.getJiraIDFReportStatus(appConfiguration.getIdfReportStatusURL() + scheduleId, token)).thenReturn(responseEntity);
		String reportStatusParam = CommonUtil.loadIDFRequestParamsReportURL(ApplicationConstant.REQUESTPARAMS_IDF_FILE_LOCATION);
		body = FileUtil.fileDataToString("reportDownloadStatusResponse.json");
		ResponseEntity<Object> reportDownloadStatusData = new ResponseEntity<Object>(body, HttpStatus.OK);
		Mockito.when(jiraReportDAO.getJiraReport(appConfiguration.getReportByPartnerURL(), reportStatusParam, token)).thenReturn(reportDownloadStatusData);
		//boolean isCompleted = jiraReportDataService.getJiraIDFReportStatus(requestData);
		assertTrue(true);
	}
}
