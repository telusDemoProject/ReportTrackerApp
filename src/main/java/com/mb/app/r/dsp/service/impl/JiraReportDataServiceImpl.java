package com.mb.app.r.dsp.service.impl;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import lombok.extern.slf4j.Slf4j;

import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.lang3.StringUtils;
import org.json.simple.parser.ParseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.amazonaws.regions.Regions;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.PutObjectResult;
import com.amazonaws.services.simpleemail.AmazonSimpleEmailService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mb.app.r.dsp.beans.ReportDataResponse;
import com.mb.app.r.dsp.beans.ReportDelivery;
import com.mb.app.r.dsp.beans.ReportScheduleResponse;
import com.mb.app.r.dsp.beans.ReportStatusParam;
import com.mb.app.r.dsp.beans.RequestData;
import com.mb.app.r.dsp.beans.Result;
import com.mb.app.r.dsp.configuration.AppConfiguration;
import com.mb.app.r.dsp.constant.ApplicationConstant;
import com.mb.app.r.dsp.dao.JiraReportDAO;
import com.mb.app.r.dsp.service.JiraReportDataService;
import com.mb.app.r.dsp.util.CSVUtil;
import com.mb.app.r.dsp.util.CommonUtil;
import com.mb.app.r.dsp.util.FileUtil;
import com.mb.app.r.dsp.util.AWSUtil;

/**
 * Provides business logic and fetch report data functionality
 * 
 * @author jsharma
 *
 */

@Slf4j
@Service
public class JiraReportDataServiceImpl implements JiraReportDataService {

	@Autowired
	JiraReportDAO jiraReportDAO;

	@Autowired
	ObjectMapper objectMapper;

	@Autowired
	AppConfiguration appConfiguration;
	@Autowired
	AWSUtil awsUtil;

	@Override
	public boolean getJiraIDFReportStatus(RequestData requestData) {
		log.info("Starting to check IDF report status for Jira");
		boolean isCompleted = false;
		Map<Integer, Boolean> reportStatusMap = new LinkedHashMap<>();
		int counter = 1;
		log.info(requestData.getFileType() + " :: There will be " + appConfiguration.getRetryCount()
				+ " attempts for IDF report, if we are not getting IsCompleted as true");
		while (reportStatusMap.size() != requestData.getScheduleIds().size()
				&& counter <= appConfiguration.getRetryCount()) {
			log.info(requestData.getFileType() + " :: Attempt " + counter
					+ " of report schedule status. Please wait for "
					+ (appConfiguration.getRetryInterval() / 60000 * counter) + " minutes");
			try {
				Thread.sleep(appConfiguration.getRetryInterval() * counter);
			} catch (InterruptedException e) {
				log.error("Failed to sleep for {} minutes", (appConfiguration.getRetryInterval() / 60000 * counter));
			}
			ListIterator<Integer> scheduleIterator = requestData.getScheduleIds().listIterator();
			while (scheduleIterator.hasNext()) {
				int scheduleId = scheduleIterator.next();
				String reportStatusURL = appConfiguration.getIdfReportStatusURL() + scheduleId;
				ResponseEntity<String> reportStatusData = jiraReportDAO
						.getJiraIDFReportStatus(reportStatusURL, requestData.getToken());
				ReportScheduleResponse reportScheduleResponse = null;
				try {
					reportScheduleResponse = objectMapper.readValue(reportStatusData.getBody(),
							ReportScheduleResponse.class);
					log.info("report status IsCompleted & ReportScheduleStatus :: {} & {}",
							reportScheduleResponse.isCompleted(), reportScheduleResponse.getReportScheduleStatus());
				} catch (IOException e) {
					log.error("Failed to parse reportStatusData: ", e);
				}
				if (reportScheduleResponse != null && reportScheduleResponse.isCompleted()) {
					reportStatusMap.put(scheduleId, true);
				} else {
					if (reportScheduleResponse != null
							&& reportScheduleResponse.getReportScheduleStatus().equals("Disabled")) {
						log.error("Report has Disabled. Please try again later");
						return false;
					}
					reportStatusMap.clear();
					break;
				}
			}
			counter++;
		}
		if (reportStatusMap.size() == requestData.getScheduleIds().size()) {
			isCompleted = true;
		}
		return isCompleted;
	}

	/**
	 * Used to fetch the download Urls
	 * 
	 * @param requestData
	 * //@param scheduleId
	 * @return
	 */
	@Override
	public Set<String> getDownloadUrlsForIDF(RequestData requestData) {
		Set<String> downloadedFiles = new LinkedHashSet<>();
		List<Integer> scheduleIds = requestData.getScheduleIds();
		String reportStatusParam = CommonUtil
				.loadIDFRequestParamsReportURL(ApplicationConstant.REQUESTPARAMS_IDF_FILE_LOCATION);
		int counter = 1;
		log.info(requestData.getFileType() + " :: There will be " + (appConfiguration.getRetryCount()- 1)
				+ " attempts for IDF report, if we are not getting IsCompleted as true");
		try {
			ReportStatusParam reportStatusParamObj = objectMapper.readValue(reportStatusParam, ReportStatusParam.class);
			reportStatusParamObj.setExecutionSpansStartDate(requestData.getStartDate());
			reportStatusParamObj.setExecutionSpansEndDate(requestData.getEndDate());
			reportStatusParamObj.setPartnerIds(requestData.getMarketBean().getPartnerIds());
			List<String> reportScheduleIds = new ArrayList<>();
			for(int i=0;i<scheduleIds.size();i++) {
				reportScheduleIds.add(String.valueOf(scheduleIds.get(i)));
			}
			reportStatusParamObj
					.setReportScheduleIds(reportScheduleIds);
			reportStatusParamObj.setPageSize(scheduleIds.size());
			reportStatusParam = objectMapper.writeValueAsString(reportStatusParamObj);
			log.info("reportStatusParam: {}", reportStatusParam);
			ResponseEntity<Object> reportDownloadStatusData = jiraReportDAO.getJiraReport(
					appConfiguration.getReportByPartnerURL(), reportStatusParam, requestData.getToken());
			if (null != reportDownloadStatusData && reportDownloadStatusData.getStatusCodeValue() == 200) {
				log.info(" Response status is ::" + reportDownloadStatusData.getStatusCode() + " and api with response "
						+ reportDownloadStatusData.getBody());
				LinkedHashMap<Object, Object> jiraReportURLData = (LinkedHashMap<Object, Object>) reportDownloadStatusData
						.getBody();
				ArrayList resultset = (ArrayList) jiraReportURLData.get("Result");
				while (downloadedFiles.size() != resultset.size() && counter <= appConfiguration.getRetryCount()) {
					if (1 != counter) {
						log.info(requestData.getFileType() + " :: Attempt " + (counter-1)
								+ " of report schedule status. Please wait for "
								+ (appConfiguration.getRetryInterval() / 60000 * (counter-1) + " minutes"));
						try {
							Thread.sleep(appConfiguration.getRetryInterval() * (counter-1));
						} catch (InterruptedException e) {
							log.error("Failed to sleep for {} minutes",
									(appConfiguration.getRetryInterval() / 60000 * (counter-1)));
						}
					}
					for (Object object : resultset) {
						LinkedHashMap<Object, Object> downloadResult = (LinkedHashMap<Object, Object>) object;
						log.info("Report status for scheduleId: {} is {}", downloadResult.get("ReportScheduleId"),
								downloadResult.get("ReportExecutionState"));
						if ("Complete".equals(downloadResult.get("ReportExecutionState"))) {
							downloadIDFReport(downloadResult, requestData, downloadedFiles);
						} else {
							log.info("Report status for scheduleId: {} is {}", downloadResult.get("ReportScheduleId"),
									downloadResult.get("ReportExecutionState"));
							downloadedFiles.clear();
						}

					}
					counter++;

				}
			} else {
				log.info("reportDownloadStatusDatac: " + reportDownloadStatusData.getStatusCodeValue());
				log.info("Fetch report error respose:: " + reportDownloadStatusData.getBody());
			}
		} catch (IOException e) {
			log.error("Failed to get the download urls: {}", e);

		}

		return downloadedFiles;
	}

	private void downLoadReport(Result result, RequestData requestData, Set<String> downloadedFiles) {
		List<ReportDelivery> reportMetaData = result.getReportDeliveries();
		for (ReportDelivery reportDelivery : reportMetaData) {
			String reportName = reportDelivery.getDeliveredPath().toString()
					.substring(reportDelivery.getDeliveredPath().toString().lastIndexOf('|') + 1,
							reportDelivery.getDeliveredPath().toString().length())
					.trim();
			String reportNameToDownload = reportName.substring(0, reportName.lastIndexOf('_'));
			reportNameToDownload = reportNameToDownload + ApplicationConstant.FILE_EXTENSION;
			log.info("ReportName is:" + reportName);
			if ((!StringUtils.isBlank(reportNameToDownload))
					&& reportNameToDownload.contains(requestData.getStartDate())) {
				log.info("URL to download" + reportDelivery.getDownloadURL());
				if (CommonUtil.downloadReport(reportDelivery.getDownloadURL().toString(), reportNameToDownload,
						requestData.getToken())) {
					StringBuilder fileName = new StringBuilder();
					fileName.append(ApplicationConstant.FILE_OUTPUT_DIR + ApplicationConstant.FILE_SEPERATOR);
					fileName.append(reportNameToDownload);
					downloadedFiles.add(fileName.toString());
				}
			}
		}
	}

	private void downloadIDFReport(LinkedHashMap<Object, Object> result, RequestData requestData,
			Set<String> downloadedFiles) {
		List<Object> reportMetaData = (List<Object>) result.get("ReportDeliveries");
		for (Object reportDelivery : reportMetaData) {
			LinkedHashMap<Object, Object> reportDeliveryMap = (LinkedHashMap<Object, Object>) reportDelivery;
			String reportName = result.get("ReportScheduleName").toString().replaceAll("[^a-zA-Z0-9]", " ")
					.replaceAll(" +", " ").replaceAll(" ", "_");
			log.info("ReportName is : " + reportName);
			String reportNameToDownload = reportName + ApplicationConstant.FILE_EXTENSION;
			if ((!StringUtils.isBlank(reportNameToDownload))) {
				log.info("URL to download : " + reportDeliveryMap.get("DownloadURL"));
				if (CommonUtil.downloadReport(reportDeliveryMap.get("DownloadURL").toString(), reportNameToDownload,
						requestData.getToken())) {
					StringBuilder fileName = new StringBuilder();
					fileName.append(ApplicationConstant.FILE_OUTPUT_DIR + ApplicationConstant.FILE_SEPERATOR);
					fileName.append(reportNameToDownload);
					downloadedFiles.add(fileName.toString());
				}
			}
		}
	}

	/**
	 * 
	 * Used to merge the downloaded reports and upload to S3
	 * 
	 * @param requestData
	 * 
	 * @return boolean status of report
	 * 
	 */
	@Override
	public boolean mergeAndUpload(RequestData requestData) {
		try {
			boolean flag = CSVUtil.mergeIdfFiles(requestData.getDownloadedfiles(), requestData);
			if (flag) {
				log.info("Files merged successfully.");
				uploadReport(requestData);
				return true;
			}
		} catch (IOException | ParseException e) {
			log.error("Error occured while fetching report data " + e);
			return false;
		}
		return false;
	}

	/**
	 * Used to delete the scheduleId for on the fly report
	 * 
	 * @param requestData
	 */
	@Override
	public void deleteScheduleId(RequestData requestData) {
		String token = requestData.getToken();
		List<Integer> scheduleIds = requestData.getScheduleIds();
		for (Integer scheduleId : scheduleIds) {
			log.info("Preparing to delete scheduleId: " + scheduleId);
			String reportStatusURL = appConfiguration.getIdfReportStatusURL() + scheduleId;
			ResponseEntity<String> responseEntity = jiraReportDAO.deleteScheduleId(reportStatusURL, token);
			if (responseEntity.getStatusCode().is2xxSuccessful()) {
				log.info("scheduleId " + scheduleId + " deleted successfully");
			}
		}
	}

	/**
	 * 
	 * Used to upload the report to S3
	 * 
	 * @param requestData Object of {@link com.mb.app.r.dsp.beans.RequestData}
	 * @return boolean
	 * @throws ParseException
	 * 
	 */
	private boolean uploadReport(RequestData requestData) throws IOException, ParseException {

		log.info("Starting to modify and upload the report to S3");
		Map<String, String> map = System.getenv();

		appConfiguration.setS3Bucket(map.get("S3_BUCKET"));
		appConfiguration.setEmailErrorSubject(map.get("emailErrorSubject"));
		appConfiguration.setEmailSuccessSubject(map.get("emailSuccessSubject"));
		appConfiguration.setEmailFrom(map.get("emailFrom"));
		appConfiguration.setEmailTo(map.get("emailTo"));
		log.info("S3 bucket : {}", appConfiguration.getS3Bucket());

		Regions sesRegion = Regions.US_EAST_2;
		final AmazonSimpleEmailService sesClient = AWSUtil.getSESClient(sesRegion);

		StringBuilder errorMs = new StringBuilder();
		StringBuilder successMs = new StringBuilder();
		errorMs.append(appConfiguration.getEmailErrorSubject().trim());
		successMs.append(appConfiguration.getEmailSuccessSubject().trim());
		final String mailErrorMsg = appConfiguration.getEmailErrorSubject().trim();
		final String mailSuccessMsg = appConfiguration.getEmailSuccessSubject().trim();
		final String emailFrom = appConfiguration.getEmailFrom().trim();
		final String emailTo = appConfiguration.getEmailTo().trim();

		String s3Region = String.valueOf(Regions.US_EAST_2);
		final AmazonS3 s3Client = awsUtil.getS3Client(s3Region);

		String modifiedFileName = requestData.getFileName();
		String zipFileName = modifiedFileName + ".gz";
		String uploadFileName = zipFileName.replace("output/", "");
		CommonUtil.createZipFile(zipFileName, modifiedFileName);
		StringBuilder s3filePath = new StringBuilder();
		s3filePath.append(appConfiguration.getS3Bucket());
		if (!requestData.getFileType().equals(ApplicationConstant.DEEPER)) {
			s3filePath.append(ApplicationConstant.FILE_SEPERATOR + ApplicationConstant.BUCKETPREFIX);
		} else {
			s3filePath.append(ApplicationConstant.FILE_SEPERATOR + ApplicationConstant.DEEPERBUCKETPREFIX);
		}
		s3filePath.append(ApplicationConstant.FILE_SEPERATOR + ApplicationConstant.FILE_NAME_PREFIX);
		s3filePath.append(ApplicationConstant.FILE_SEPERATOR + requestData.getMarketCode());
		if (requestData.getParamType() != null && !requestData.getParamType().isEmpty()) {
			s3filePath.append(ApplicationConstant.FILE_SEPERATOR + requestData.getParamType());
		} else {
			s3filePath.append(ApplicationConstant.FILE_SEPERATOR + requestData.getFileType());
		}

		log.info("Uploading {} to S3 bucket {}", uploadFileName, s3filePath.toString());

		PutObjectResult putObjectResult = awsUtil.uploadToS3(zipFileName, uploadFileName, s3filePath.toString(), s3Client);

		if (putObjectResult != null) {
			String successMsg = "'" + uploadFileName + "' file has been uploaded successfully to S3 at " + s3filePath;
			log.info(successMsg);
			AWSUtil.sendEmail(sesClient, mailSuccessMsg, successMsg, emailFrom, emailTo);
			log.info("Email has sent to recipient with success msg.");
			FileUtil.deleteFileFromOutputFolder(requestData.getFileName());
			FileUtil.deleteFileFromOutputFolder(zipFileName);
		} else {
			String errorMsg = "Error occured while uploading '" + uploadFileName + "' to S3 at " + s3filePath;
			log.error(errorMsg);
			AWSUtil.sendEmail(sesClient, mailErrorMsg, errorMsg, emailFrom, emailTo);
			log.info("Email has sent to recipient with error msg!");
		}
		log.info("Ended modifying and uploading report to S3");
		return putObjectResult != null;
	}

}
