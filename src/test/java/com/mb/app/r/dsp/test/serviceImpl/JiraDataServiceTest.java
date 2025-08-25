package com.mb.app.r.dsp.test.serviceImpl;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

import com.mb.app.r.dsp.service.JiraAuthenticateService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import com.mb.app.r.dsp.beans.MarketBean;
import com.mb.app.r.dsp.beans.RequestData;
import com.mb.app.r.dsp.service.JiraDataService;
import com.mb.app.r.dsp.service.JiraReportDataService;
import com.mb.app.r.dsp.service.JiraScheduleService;
import com.mb.app.r.dsp.service.impl.JiraDataServiceImpl;

/**
 * The test class is responsible to test
 * {@link JiraDataServiceImpl} methods
 *
 * @author altaftelus
 */
public class JiraDataServiceTest extends BaseTest {

	@MockBean
	private JiraAuthenticateService jiraAuthenticateService;
	@MockBean
	private JiraScheduleService jiraScheduleService;
	@MockBean
	private JiraReportDataService jiraReportDataService;
	@Autowired
	private JiraDataService jiraDataService;

	/**
	 * Method to Test the
	 * {@link JiraDataService#getJiraIDFReportData(RequestData)}
	 * methods of {@link JiraDataService}
	 * 
	 * @throws IOException
	 * @throws org.json.simple.parser.ParseException
	 */
	@Test
	public void testGetJiraIDFReportData() throws IOException, org.json.simple.parser.ParseException {
		MarketBean marketBean = new MarketBean();
		marketBean.setTimeZone("EST5EDT");
		marketBean.setPartnerId("wsc5r0j");
		RequestData requestData = new RequestData();
		requestData.setMarketBean(marketBean);
		requestData.setFileType("F002");
		requestData.setMarketCode("US");
		requestData.setStartDate("2021-03-14");
		requestData.setEndDate("2021-03-14");
		String accessToken = "test_token";
		Mockito.when(jiraAuthenticateService.authenticate(requestData)).thenReturn(accessToken);
		Set<String> downloadedFiles = new LinkedHashSet<>();
		downloadedFiles.add("downloadedFile_test");
		jiraDataService.getJiraIDFReportData(requestData);
	}
	
	/**
	 * Method to Test the
	 * {@link JiraDataService#getJiraDeeperReportData(RequestData)}
	 * methods of {@link JiraDataService}
	 * 
	 * @throws IOException
	 * @throws org.json.simple.parser.ParseException
	 */
	@Test
	public void testGetJiraDeeperReportData() throws IOException, org.json.simple.parser.ParseException {
		MarketBean marketBean = new MarketBean();
		marketBean.setTimeZone("America/New_York");
		marketBean.setPartnerId("wsc5r0j");
		RequestData requestData = new RequestData();
		requestData.setMarketBean(marketBean);
		requestData.setFileType("DEEPER");
		requestData.setMarketCode("US");
		requestData.setParamType("PMP");
		requestData.setStartDate("2021-07-10");
		requestData.setEndDate("2021-07-10");
		String accessToken = "test_token";
		Mockito.when(jiraAuthenticateService.authenticate(requestData)).thenReturn(accessToken);
		Set<String> downloadedFiles = new LinkedHashSet<>();
		downloadedFiles.add("downloadedFile_test");
		jiraDataService.getJiraDeeperReportData(requestData);
	}
	
	/**
	 * Method to Test the
	 * {@link JiraDataService#getJiraDeeperReportDataForUS(RequestData)}
	 * methods of {@link JiraDataService}
	 * 
	 * @throws IOException
	 * @throws org.json.simple.parser.ParseException
	 */
	@Test
	public void testGetJiraDeeperScheduleReportData() throws IOException, org.json.simple.parser.ParseException {
		MarketBean marketBean = new MarketBean();
		marketBean.setTimeZone("America/New_York");
		marketBean.setPartnerId("wsc5r0j");
		Map<String, Integer> geoMap=new LinkedHashMap<>();
		geoMap.put("wsc5r0j", 9001908);
		marketBean.setGeo(geoMap);
		RequestData requestData = new RequestData();
		requestData.setMarketBean(marketBean);
		requestData.setFileType("DEEPER");
		requestData.setMarketCode("US");
		requestData.setParamType("GEO");
		requestData.setStartDate("2021-08-03");
		requestData.setEndDate("2021-08-03");
		String accessToken = "test_token";
		Mockito.when(jiraAuthenticateService.authenticate(requestData)).thenReturn(accessToken);
		Set<String> downloadedFiles = new LinkedHashSet<>();
		downloadedFiles.add("downloadedFile_test");
		jiraDataService.getJiraScheduleReportData(requestData);
	}

}
