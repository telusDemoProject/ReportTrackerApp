package com.mb.app.r.dsp.test;

import com.mb.app.r.dsp.JiraConsole;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.ConfigurableApplicationContext;

//import com.mb.app.r.dsp.JiraDeeperConsole;
import com.mb.app.r.dsp.beans.MarketBean;
import com.mb.app.r.dsp.beans.RequestData;
import com.mb.app.r.dsp.service.JiraDataService;
import com.mb.app.r.dsp.test.serviceImpl.BaseTest;
import com.mb.app.r.dsp.validation.ValidatorService;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.ses.SesClient;

/**
 * @author altaftelus
 *
 */
public class JiraDeeperConsoleTest extends BaseTest {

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
	 * {@link com.mb.app.r.dsp.JiraConsole#run(ConfigurableApplicationContext, String, String, String, String)}
	 * method of {@link com.mb.app.r.dsp.JiraConsole}.
	 * 
	 * 
	 */
	@Test
	public void testRun() {
		final String startDate = "2021-07-05";
		final String endDate = "2021-07-11";
		final String paramType = "PMP";
		final String marketCode = "US";
		Mockito.when(context.getBean(JiraDataService.class)).thenReturn(jiraDataService);
		RequestData requestData = new RequestData();
		MarketBean market = new MarketBean();
		market.setPartnerId("wsps");
		requestData.setMarketBean(market);
		Mockito.when(context.getBean(ValidatorService.class)).thenReturn(validatorService);
		Mockito.when(validatorService.validateMarket(Mockito.any(RequestData.class))).thenReturn(true);
		Mockito.when(validatorService.validateDeeperParam(Mockito.any(RequestData.class))).thenReturn(true);
		Mockito.doNothing().when(jiraDataService).getJiraDeeperReportData(requestData);
		JiraConsole jiraDeeperConsole = new JiraConsole();
		jiraDeeperConsole.run(context, startDate, endDate, paramType, marketCode);
	}

}
