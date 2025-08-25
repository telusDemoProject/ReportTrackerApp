package com.mb.app.r.dsp.service.impl;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.io.IOException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mb.app.r.dsp.beans.RequestData;

import com.mb.app.r.dsp.configuration.AppConfiguration;
import com.mb.app.r.dsp.constant.ApplicationConstant;

import com.mb.app.r.dsp.service.JiraDataService;
import com.mb.app.r.dsp.service.JiraAuthenticateService;

import com.mb.app.r.dsp.service.JiraReportDataService;
import com.mb.app.r.dsp.service.JiraScheduleService;

import com.mb.app.r.dsp.util.CommonUtil;
import com.mb.app.r.dsp.util.DateUtil;

import lombok.extern.slf4j.Slf4j;

/**
 * Provides business logic and fetch report data functionality.
 *
 * <p>
 * Modernized for JDK 17: uses Stream API, Optional, and improved logging.
 * </p>
 */
@Slf4j
@Service
public class JiraDataServiceImpl implements JiraDataService {
	@Autowired
	JiraAuthenticateService jiraAuthenticateService;
	@Autowired
	JiraReportDataService jiraReportService;
	@Autowired
	ObjectMapper objectMapper;
	@Autowired
	AppConfiguration appConfiguration;
	@Autowired
	private JiraScheduleService jiraScheduleService;

	/**
     * Used to fetch the report data, apply business logic and place the file on FTP.
     *
     * @param requestData the request data
     */
	@Override
	public void getJiraIDFReportData(RequestData requestData) {
		log.info("Jira IDF report process started");
		try {
			// Load and set MarketBean before any access
			requestData.setMarketBean(CommonUtil.loadMarketSpecification(ApplicationConstant.MARKET_FILE_LOCATION, requestData));
			Optional<String> accessTokenOpt = Optional.ofNullable(jiraAuthenticateService.authenticate(requestData));
			if (accessTokenOpt.isPresent()) {
				String accessToken = accessTokenOpt.get();
				String originalStartDate = requestData.getStartDate();
				String originalEndDate = requestData.getEndDate();
				requestData.setToken(accessToken);
				requestData.setFileName(CommonUtil.getOutputFileName(
					requestData.getStartDate(),
					requestData.getEndDate(),
					requestData.getFileType(),
					requestData.getParamType(),
					requestData.getMarketCode(),
					".csv"
				));

				int daysBetween = DateUtil.daysBetweenTwoDates(requestData.getStartDate(), requestData.getEndDate());
				List<Integer> scheduleIds =
					java.util.stream.IntStream.rangeClosed(0, daysBetween)
						.mapToObj(i -> {
							String startDate = DateUtil.getNDaysAfterGivenDate(requestData.getStartDate(), i == 0 ? 0 : 1);
							String endDate = DateUtil.getNDaysAfterGivenDate(startDate, 1);
							requestData.setStartDate(startDate);
							requestData.setEndDate(endDate);
							return requestData.getMarketBean().getPartnerIds().stream()
								.peek(partnerId -> log.info("Fetching scheduleId for partner : {} & for date : {} to {}", partnerId, startDate, endDate))
								.map(partnerId -> {
									requestData.getMarketBean().setPartnerId(partnerId);
									try {
										return jiraScheduleService.getScheduleId(requestData);
									} catch (IOException | java.text.ParseException ex) {
										log.error("Error getting scheduleId for partner {}: {}", partnerId, ex.getMessage(), ex);
										return null;
									}
								})
								.collect(Collectors.toList());
						})
						.flatMap(List::stream)
						.collect(Collectors.toList());

				log.info("List of all generated scheduledIds: {}", scheduleIds);
				requestData.setScheduleIds(scheduleIds);
				boolean isCompleted = jiraReportService.getJiraIDFReportStatus(requestData);
				if (isCompleted) {
					requestData.setStartDate(originalStartDate);
					requestData.setEndDate(originalEndDate);
					requestData.setDownloadedfiles(jiraReportService.getDownloadUrlsForIDF(requestData));
					jiraReportService.mergeAndUpload(requestData);
					if (requestData.getScriptType().equals(ApplicationConstant.SCRIPT_TYPE_MANUAL)) {
						jiraReportService.deleteScheduleId(requestData);
					}
				} else {
					log.info(requestData.getFileType() + " :: After maximum retries we are getting IsCompleted as 'false' from Jira API. The process is abandoned for IDF Report for market : " + requestData.getMarketCode());
				}
			} else {
				log.info("Authentication failed for market " + requestData.getMarketCode());
			}
		} catch (Exception e) {
			log.error("Error occurred while fetching report data: ", e);
		}
		log.info("Jira IDF :" + requestData.getFileType() + " report process completed successfully: ");
	}

	/**
     * 
     * Used to fetch the report data by scheduleIds, apply business logic and place the file on FTP
     * 
     * @param requestData
     * 
     * @return void
     * 
     */
	@Override
	public void getJiraIDFReportDataByScheduleId(RequestData requestData) {
		log.info("Jira IDF report process by scheduleId started: ");
		try {
			String accessToken = jiraAuthenticateService.authenticate(requestData);
			if (null != accessToken) {
				requestData.setToken(accessToken);
				requestData.setFileName(CommonUtil.getOutputFileName(requestData.getStartDate(), requestData.getEndDate(), requestData.getFileType(),
						requestData.getParamType(), requestData.getMarketCode(), ".csv"));
				log.info("List of all scheduledIds: {}", requestData.getScheduleIds());
				boolean isCompleted = jiraReportService.getJiraIDFReportStatus(requestData);
				if (isCompleted) {
					requestData.setDownloadedfiles(jiraReportService.getDownloadUrlsForIDF(requestData));
					jiraReportService.mergeAndUpload(requestData);
					if (requestData.getScriptType().equals(ApplicationConstant.SCRIPT_TYPE_MANUAL)) {
						jiraReportService.deleteScheduleId(requestData);
					}
				} else {
					log.info(requestData.getFileType() + " :: After maximum retries we are getting IsCompleted as 'false' from Jira API. The process is abandoned for IDF Report for market : " + requestData.getMarketCode());
				}
			} else {
				log.info("Authentication failed for market " + requestData.getMarketCode());
			}
		} catch (Exception e) {
			log.error("Error occurred while fetching report data: ", e);
		}
		log.info("Jira IDF :" + requestData.getFileType() + " report process completed successfully: ");
	}
	
	/**
     * 
     * Used to fetch the deeper report data, apply business logic and place the file on FTP
     * 
     * @param requestData
     * 
     * @return void
     * 
     */
	@Override
	public void getJiraDeeperReportData(RequestData requestData) {
		log.info("Jira Deeper report process started: ");
		try {
			String accessToken = jiraAuthenticateService.authenticate(requestData);
			if (null != accessToken) {
				requestData.setToken(accessToken);
				requestData.setFileName(CommonUtil.getOutputFileName(requestData.getStartDate(), requestData.getEndDate(), requestData.getFileType(),
						requestData.getParamType(), requestData.getMarketCode(), ".csv"));
				List<Integer> scheduleIds = new ArrayList<>();
				int daysBetweenTwoDates = DateUtil.daysBetweenTwoDates(requestData.getStartDate(), requestData.getEndDate());
				for (int i = 0; i <= daysBetweenTwoDates; i++) {
					String startDate = DateUtil.getNDaysAfterGivenDate(requestData.getStartDate(), i == 0 ? 0 : 1);
					String endDate = DateUtil.getNDaysAfterGivenDate(startDate, 1);
					requestData.setStartDate(startDate);
					requestData.setEndDate(endDate);
					for (String partnerId : requestData.getMarketBean().getPartnerIds()) {
						log.info("Fetching scheduleId for partner : {} & for date : {}", partnerId, startDate);
						requestData.getMarketBean().setPartnerId(partnerId);
						int scheduleId = jiraScheduleService.getScheduleId(requestData);
						scheduleIds.add(scheduleId);
					}
				}
				log.info("List of all generated scheduledIds: {}", scheduleIds);
				requestData.setScheduleIds(scheduleIds);
				boolean isCompleted = jiraReportService.getJiraIDFReportStatus(requestData);
				if (isCompleted) {
					requestData.setDownloadedfiles(jiraReportService.getDownloadUrlsForIDF(requestData));
					jiraReportService.mergeAndUpload(requestData);
					if (requestData.getScriptType().equals(ApplicationConstant.SCRIPT_TYPE_MANUAL)) {
						jiraReportService.deleteScheduleId(requestData);
					}
				} else {
					log.info(requestData.getFileType() + " :: After maximum retries we are getting IsCompleted as 'false' from Jira API. The process is abandoned for IDF Report for market : " + requestData.getMarketCode());
				}
			} else {
				log.info("Authentication failed for market " + requestData.getMarketCode());
			}
		} catch (Exception e) {
			log.error("Error occurred while fetching report data: ", e);
		}
		log.info("Jira IDF :" + requestData.getFileType() + " report process completed successfully: ");
	}
	
	/**
     * 
     * Used to fetch the deeper report data for US GEO, apply business logic and place the file on FTP
     * 
     * @param requestData
     * 
     * @return void
     * 
     */
	@Override
	public void getJiraScheduleReportData(RequestData requestData) {
		log.info("Jira Deeper report process started: ");
		try {
			String accessToken = jiraAuthenticateService.authenticate(requestData);
			if (null != accessToken) {
				requestData.setToken(accessToken);
				requestData.setFileName(CommonUtil.getOutputFileName(requestData.getStartDate(), requestData.getEndDate(), requestData.getFileType(),
						requestData.getParamType(), requestData.getMarketCode(), ".csv"));
				List<Integer> scheduleIds = new ArrayList<>();
				Map<String, Integer> schedulesMap = null;
				String paramType = requestData.getParamType();
				if (ApplicationConstant.IDF2.equals(paramType)) {
					schedulesMap = requestData.getMarketBean().getF002();
				} else if (ApplicationConstant.IDF4.equals(paramType)) {
					schedulesMap = requestData.getMarketBean().getF004();
				} else if (ApplicationConstant.IDF5.equals(paramType)) {
					schedulesMap = requestData.getMarketBean().getF005();
				} else if (ApplicationConstant.PMP.equals(paramType)) {
					schedulesMap = requestData.getMarketBean().getPmp();
				} else if (ApplicationConstant.DEVICE.equals(paramType)) {
					schedulesMap = requestData.getMarketBean().getDevice();
				} else if (ApplicationConstant.GEO.equals(paramType)) {
					schedulesMap = requestData.getMarketBean().getGeo();
				} else if (ApplicationConstant.URL.equals(paramType)) {
					schedulesMap = requestData.getMarketBean().getUrl();
				}
				List<String> partnerIds = new ArrayList<>();
				if (schedulesMap == null) {
					log.error("Currently we did not integrated " + requestData.getParamType() + " report type for market " + requestData.getMarketCode());
				} else {
					for (Map.Entry<String, Integer> entry : schedulesMap.entrySet()) {
						partnerIds.add(entry.getKey());
						Integer value = Integer.parseInt(entry.getValue() + "");
						scheduleIds.add(value);
					}
					log.info("List of all scheduledIds: {}", scheduleIds);
					requestData.getMarketBean().setPartnerIds(partnerIds);
					requestData.setScheduleIds(scheduleIds);
					requestData.setDownloadedfiles(jiraReportService.getDownloadUrlsForIDF(requestData));
					if (!requestData.getDownloadedfiles().isEmpty()) {
						boolean hasMergedAndUploaded = jiraReportService.mergeAndUpload(requestData);
						if (!hasMergedAndUploaded) {
							log.info(requestData.getFileType()
									+ " :: After maximum retries we are getting IsCompleted as 'false' from Jira API. The process is abandoned for IDF Report for market : "
									+ requestData.getMarketCode());
						}
					}
				}
			} else {
				log.info("Authentication failed for market " + requestData.getMarketCode());
			}
		} catch (Exception e) {
			log.error("Error occurred while fetching report data: ", e);
		}
		log.info("Jira IDF :" + requestData.getFileType() + " report process completed successfully: ");
	}
	
}
