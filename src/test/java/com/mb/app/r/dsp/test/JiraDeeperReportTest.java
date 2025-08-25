package com.mb.app.r.dsp.test;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.ConfigurableApplicationContext;
import com.mb.app.r.dsp.JiraDeeperReport;
import com.mb.app.r.dsp.beans.MarketBean;
import com.mb.app.r.dsp.beans.RequestData;
import com.mb.app.r.dsp.service.JiraDataService;
import com.mb.app.r.dsp.test.serviceImpl.BaseTest;
import com.mb.app.r.dsp.validation.ValidatorService;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.ses.SesClient;

public class JiraDeeperReportTest extends BaseTest {

	@MockBean
	ConfigurableApplicationContext context;

	@MockBean
	JiraDataService jiraDataService;

	@MockBean
	private ValidatorService<RequestData> validatorService;

	@MockBean
	private S3Client s3Client;

	@MockBean
	private SesClient sesClient;

	/**
	 * 
	 * Method to Test the
	 * {@link com.mb.app.r.dsp.JiraDeeperReport#run(ConfigurableApplicationContext, String, String[])}
	 * method of {@link com.mb.app.r.dsp.JiraDeeperReport}.
	 * 
	 */
	@Test
	public void testRun() {
		final String[] args = { "US", "PMP" };
		Mockito.when(context.getBean(JiraDataService.class)).thenReturn(jiraDataService);
		RequestData requestData = new RequestData();
		MarketBean market = new MarketBean();
		market.setPartnerId("wsps");
		requestData.setMarketBean(market);
		Mockito.when(context.getBean(ValidatorService.class)).thenReturn(validatorService);
		Mockito.when(validatorService.validateMarket(Mockito.any(RequestData.class))).thenReturn(true);
		Mockito.when(validatorService.validateDeeperParam(Mockito.any(RequestData.class))).thenReturn(true);
		Mockito.doNothing().when(jiraDataService).getJiraDeeperReportData(requestData);
		JiraDeeperReport jiraDeeperReport = new JiraDeeperReport();
		jiraDeeperReport.run(context, args);
	}

	/**
	 * 
	 * Method to Test the
	 * {@link com.mb.app.r.dsp.JiraDeeperReport#run(ConfigurableApplicationContext, String, String[])}
	 * method of {@link com.mb.app.r.dsp.JiraDeeperReport} .
	 * 
	 * 
	 */
	@Test
	public void testRunWithNoArgs() {
		final String[] args = {};
		Mockito.when(context.getBean(JiraDataService.class)).thenReturn(jiraDataService);
		RequestData requestData = new RequestData();
		MarketBean market = new MarketBean();
		market.setPartnerId("wsps");
		requestData.setMarketBean(market);
		Mockito.when(context.getBean(ValidatorService.class)).thenReturn(validatorService);
		Mockito.when(validatorService.validateMarket(Mockito.any(RequestData.class))).thenReturn(true);
		Mockito.when(validatorService.validateDeeperParam(Mockito.any(RequestData.class))).thenReturn(true);
		Mockito.doNothing().when(jiraDataService).getJiraDeeperReportData(requestData);
		JiraDeeperReport jiraDeeperReport = new JiraDeeperReport();
		jiraDeeperReport.run(context, args);
	}

	/**
	 * 
	 * Method to Test the
	 * {@link com.mb.app.r.dsp.JiraDeeperReport#run(ConfigurableApplicationContext, String, String[])}
	 * method of {@link com.mb.app.r.dsp.JiraDeeperReport} .
	 * 
	 * 
	 */
	@Test
	public void testRunWithOneArgs() {
		final String[] reportType = { "US" };
		Mockito.when(context.getBean(JiraDataService.class)).thenReturn(jiraDataService);
		RequestData requestData = new RequestData();
		MarketBean market = new MarketBean();
		market.setPartnerId("wsps");
		requestData.setMarketBean(market);
		Mockito.when(context.getBean(ValidatorService.class)).thenReturn(validatorService);
		Mockito.when(validatorService.validateMarket(Mockito.any(RequestData.class))).thenReturn(true);
		Mockito.when(validatorService.validateDeeperParam(Mockito.any(RequestData.class))).thenReturn(true);
		Mockito.doNothing().when(jiraDataService).getJiraDeeperReportData(requestData);
		JiraDeeperReport jiraDeeperReport = new JiraDeeperReport();
		jiraDeeperReport.run(context, reportType);
	}

}
