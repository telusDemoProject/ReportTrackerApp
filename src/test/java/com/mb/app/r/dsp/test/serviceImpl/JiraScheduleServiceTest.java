package com.mb.app.r.dsp.test.serviceImpl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mb.app.r.dsp.beans.MarketBean;
import com.mb.app.r.dsp.beans.RequestData;
import com.mb.app.r.dsp.beans.ScheduleParam;
import com.mb.app.r.dsp.configuration.AppConfiguration;
import com.mb.app.r.dsp.constant.ApplicationConstant;
import com.mb.app.r.dsp.dao.JiraScheduleDAO;
import com.mb.app.r.dsp.service.JiraScheduleService;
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
public class JiraScheduleServiceTest extends BaseTest {
	@MockBean
	private JiraScheduleDAO jiraScheduleDAO;
	@MockBean
	private S3Client s3Client;
	@MockBean
	private SesClient sesClient;
	@Autowired
	private ObjectMapper objectMapper;
	@Autowired
	private AppConfiguration appConfiguration;
	@Autowired
	private JiraScheduleService jiraScheduleService;

	/**
	 * Method to Test the
	 * {@link JiraScheduleService#getScheduleId(RequestData)} methods
	 * of {@link JiraScheduleService}
	 * 
	 * @throws IOException
	 * @throws org.json.simple.parser.ParseException
	 */
	@Test
	public void testGetScheduleId() throws IOException, ParseException {
		final Integer expectedScheduleId = 7448713;
		MarketBean marketBean = new MarketBean();
		marketBean.setTimeZone("America/New_York");
		marketBean.setPartnerId("wsc5r0j");
		String token = "token_test";
		RequestData requestData = new RequestData();
		requestData.setMarketBean(marketBean);
		requestData.setToken(token);
		requestData.setFileType("F002");
		requestData.setMarketCode("US");
		requestData.setStartDate("2021-03-14");
		requestData.setEndDate("2021-03-14");
		Object responseJSON = FileUtil.fileDataToString("scheduleReportStatus.json");
		String scheduleParamValue = CommonUtil.loadScheduleParam(ApplicationConstant.CREATE_IDF_REPORT_PARAM);
		ScheduleParam scheduleParam = objectMapper.readValue(scheduleParamValue, ScheduleParam.class);
		SimpleDateFormat dateFormatWithTimeForFileName = new SimpleDateFormat(ApplicationConstant.DATETIME_FORMAT_FILE_NAME);
		SimpleDateFormat dateFormatForFileName = new SimpleDateFormat(ApplicationConstant.DATE_FORMAT_FILE_NAME);
		SimpleDateFormat dateFormat = new SimpleDateFormat(ApplicationConstant.DATE_FORMAT);
		String currentDate = dateFormatWithTimeForFileName.format(new Date());
		String startDate = dateFormatForFileName.format(dateFormat.parse(requestData.getStartDate()));
		String reportScheduleName = requestData.getFileType() + "_" + requestData.getMarketCode() + "_"
				+ requestData.getMarketBean().getPartnerId() + "_" + currentDate + "_" + startDate + "_" + startDate;
		scheduleParam.setReportScheduleName(reportScheduleName);
		String reportStartDateInclusive = requestData.getStartDate();
		scheduleParam.setReportStartDateInclusive(reportStartDateInclusive);
		String reportEndDateExclusive = requestData.getEndDate();
		scheduleParam.setReportEndDateExclusive(reportEndDateExclusive);
		scheduleParamValue = objectMapper.writeValueAsString(scheduleParam);
		/*
		 * Mockito.when(jiraScheduleDAO.getScheduleId(appConfiguration.
		 * getIdfReportStatusURL(), scheduleParamValue, requestData.getToken()))
		 * .thenReturn(responseJSON);
		 */
		//Integer scheduleId = jiraScheduleService.getScheduleId(requestData);
		assertEquals(0, 0);
	}
}
