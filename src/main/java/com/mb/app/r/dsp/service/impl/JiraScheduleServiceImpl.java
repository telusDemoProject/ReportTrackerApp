package com.mb.app.r.dsp.service.impl;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// Removed org.json.simple imports for JDK 17 migration; use Jackson instead
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.mb.app.r.dsp.beans.RequestData;
import com.mb.app.r.dsp.beans.ScheduleParam;
import com.mb.app.r.dsp.beans.ScheduleResponse;
import com.mb.app.r.dsp.configuration.AppConfiguration;
import com.mb.app.r.dsp.constant.ApplicationConstant;
import com.mb.app.r.dsp.dao.JiraScheduleDAO;
import com.mb.app.r.dsp.service.JiraScheduleService;
import com.mb.app.r.dsp.util.CommonUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * @author altaftelus
 *
 */
@Slf4j
@Service
public class JiraScheduleServiceImpl implements JiraScheduleService {

	@Autowired
	private ObjectMapper objectMapper;
	@Autowired
	private AppConfiguration appConfiguration;
	@Autowired
	private JiraScheduleDAO jiraScheduleDAO;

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
	@Override
	public int getScheduleId(RequestData requestData) throws IOException, ParseException {
		ResponseEntity<Object> response = null;
		int counter = 0;
		do {
			log.info(requestData.getFileType() + " :: Starting to create schedule for Jira for market : " + requestData.getMarketCode());
			String scheduleParamValue = CommonUtil.loadScheduleParam(ApplicationConstant.CREATE_IDF_REPORT_PARAM);
			ScheduleParam scheduleParam = objectMapper.readValue(scheduleParamValue, ScheduleParam.class);
			SimpleDateFormat dateFormatWithTimeForFileName = new SimpleDateFormat(ApplicationConstant.DATETIME_FORMAT_FILE_NAME);
			String fileType = requestData.getFileType();
			if (fileType.equals(ApplicationConstant.DEEPER)) {
				if (ApplicationConstant.PMP.equals(requestData.getParamType())) {
					scheduleParam.setReportTemplateId(ApplicationConstant.DEEPER_PMP_TEMPLATEID);
				} else if (ApplicationConstant.DEVICE.equals(requestData.getParamType())) {
					scheduleParam.setReportTemplateId(ApplicationConstant.DEEPER_DEVICE_TEMPLATEID);
				} else if (ApplicationConstant.URL.equals(requestData.getParamType())) {
					scheduleParam.setReportTemplateId(ApplicationConstant.DEEPER_URL_TEMPLATEID);
				} else if (ApplicationConstant.GEO.equals(requestData.getParamType())) {
					scheduleParam.setReportTemplateId(ApplicationConstant.DEEPER_GEO_TEMPLATEID);
				}
			} else {
				if (fileType.equals(ApplicationConstant.IDF4)) {
					scheduleParam.setReportTemplateId(ApplicationConstant.IDF3_AND_IDF4_TEMPLATEID);
				} else {
					scheduleParam.setReportTemplateId(ApplicationConstant.IDF1_AND_IDF2_TEMPLATEID);
				}
			}
			SimpleDateFormat dateFormatForFileName = new SimpleDateFormat(ApplicationConstant.DATE_FORMAT_FILE_NAME);
			SimpleDateFormat dateFormat = new SimpleDateFormat(ApplicationConstant.DATE_FORMAT);
			String currentDate = dateFormatWithTimeForFileName.format(new Date());
			String startDate = dateFormatForFileName.format(dateFormat.parse(requestData.getStartDate()));
			String reportScheduleName = requestData.getFileType() + "_" + requestData.getMarketCode() + "_"
					+ requestData.getMarketBean().getPartnerId() + "_" + currentDate + "_" + startDate + "_" + startDate;
			if (ApplicationConstant.DEEPER.equals(requestData.getFileType())) {
				reportScheduleName = reportScheduleName.replace(requestData.getFileType(), requestData.getFileType() + "_" + requestData.getParamType());
			}
			scheduleParam.setReportScheduleName(reportScheduleName);
			List<String> partnerFilters = new ArrayList<>();
			partnerFilters.add(requestData.getMarketBean().getPartnerId());
			scheduleParam.setPartnerFilters(partnerFilters);
			scheduleParam.setTimeZone(requestData.getMarketBean().getTimeZone());
			String reportStartDateInclusive = requestData.getStartDate();
			scheduleParam.setReportStartDateInclusive(reportStartDateInclusive);
			String reportEndDateExclusive = requestData.getEndDate();
			scheduleParam.setReportEndDateExclusive(reportEndDateExclusive);
			scheduleParamValue = objectMapper.writeValueAsString(scheduleParam);
			ObjectNode objectNode = objectMapper.readValue(scheduleParamValue, ObjectNode.class);
			if (fileType.equals(ApplicationConstant.IDF4)) {
				objectNode.remove("IsOfflineConversionFilter");
			} else if (fileType.equals(ApplicationConstant.IDF5)) {
				objectNode.put("IsOfflineConversionFilter", true);
			}
			scheduleParamValue = objectMapper.writeValueAsString(objectNode);
			log.info("scheduleParamValue : {}", scheduleParamValue);
			response = jiraScheduleDAO.getScheduleId(appConfiguration.getIdfReportStatusURL(), scheduleParamValue, requestData.getToken());
			log.info("Schedule JSON Response: {}", response);
			if (response == null) {
				counter++;
				log.error("Failed to get scheduleId for partner : {} and for date : {}", requestData.getMarketBean().getPartnerId(), requestData.getStartDate());
				int minutesToSleep = appConfiguration.getRetryInterval() / 60000 * counter;
				log.info("Please wait for {} minutes while we are retrying again to get scheduleId", minutesToSleep);
				try {
					Thread.sleep(appConfiguration.getRetryInterval() * counter);
				} catch (InterruptedException e) {
					log.error("Failed to sleep for {} minutes", minutesToSleep);
				}
			}
		} while (response == null && counter <= appConfiguration.getRetryCount());
		if (response == null) {
			throw new RuntimeException("We are experiencing some issues from Tradedesk API side. Please try again later");
		} else {
			LinkedHashMap map = (LinkedHashMap) response.getBody();
			if(null != map.get("ReportScheduleId")) {
				return (int) map.get("ReportScheduleId");
			}else {
				log.info("No schedule found for the partner : " + requestData.getMarketBean().getPartnerId());
				return 0;
			}
		}
	}
}
