package com.mb.app.r.dsp.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mb.app.r.dsp.beans.MarketBean;
import com.mb.app.r.dsp.beans.RequestData;
import com.mb.app.r.dsp.constant.ApplicationConstant;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.map.HashedMap;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.HttpClientBuilder;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.*;
import java.nio.charset.Charset;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.zip.GZIPOutputStream;

/**
 * Utility Class for Common Operations.
 * 
 * @author gsingh5
 * 
 */




@Slf4j
public class CommonUtil {

    private static String USERNAME="username";;

    private static String PASSWORD="password";
    private CommonUtil() {

    }

    /**
     * Method is used to populate the market specification file
     * 
     * @param fileLocation
     *            location of the file
     * @param requestData
     *            Object of {@link com.mb.app.r.dsp.beans.RequestData}
     * 
     * @return MarketBean
     */
    @SuppressWarnings("unchecked")
	public static MarketBean loadMarketSpecification(String fileLocation, RequestData requestData) {
        JSONObject jsonObject = null;
        MarketBean marketBean = null;
        log.info("Starting to authenticate for Tradedesk");
        Map<String, String> envData = System.getenv();
        String auth = envData.get("AUTH");
        try {
            log.debug("Application trying to load market specification file from '{}' ", fileLocation);
            JSONParser parser = new JSONParser();
            JSONObject authData = StringUtils.isNotEmpty(auth) ? (JSONObject) (parser.parse(auth)) : null;

            Object obj = parser.parse(new FileReader(fileLocation));
            jsonObject = (JSONObject) obj;
            JSONObject marketData = (JSONObject) jsonObject.get(requestData.getMarketCode());
            List<Map<String ,Map<String,String>>> authList=new ArrayList<>();
            if (null != marketData) {
                marketBean = new MarketBean();
                marketBean.setTimeZone((String) marketData.get("timezone"));
                marketBean.setPartnerId((String) marketData.get("partnerid"));
                marketBean.setPartnerIds((List<String>) marketData.get("partnerids"));
                marketBean.setDeeperFilePrefix((String) marketData.get("deeperFilePrefix"));
                marketBean.setDeeperDeviceSuffix((String) marketData.get("deeperDeviceSuffix"));
                marketBean.setF002((Map<String, Integer>) marketData.get("F002"));
                marketBean.setF004((Map<String, Integer>) marketData.get("F004"));
                marketBean.setF005((Map<String, Integer>) marketData.get("F005"));
                marketBean.setPmp((Map<String, Integer>) marketData.get("PMP"));
                marketBean.setDevice((Map<String, Integer>) marketData.get("DEVICE"));
                marketBean.setGeo((Map<String, Integer>) marketData.get("GEO"));
                marketBean.setUrl((Map<String, Integer>) marketData.get("URL"));
                Map<String ,Map<String,String>> authMap=null;
                Map<String,String> credMap=null;
                if(authData!=null) {
                    authMap=new HashedMap();
                    for(String partnerId:marketBean.getPartnerIds()){
                        JSONObject cred = (JSONObject) authData.get(partnerId );
                        if(cred!=null){
                            credMap=new HashedMap();
                            credMap.put(USERNAME,(String)cred.get(USERNAME));
                            credMap.put(PASSWORD,(String)cred.get(PASSWORD));
                            authMap.put(partnerId, credMap);
                        }
                    }
                    if(null!=authMap) {
                        authList.add(authMap);
                    }
                }

              //  marketBean.setAuth(authList);
            }
            log.debug("market specification file '{}' loaded successfully for application.", fileLocation);
        } catch (IOException | org.json.simple.parser.ParseException e) {
            log.error("Error while loading marketspecification.json file :" + e);
        }catch(Exception e) {
            log.error("Error " +e);
        }
        return marketBean;
    }

    /**
	 * Method is used to populate the market specification file
	 * 
	 * @param fileLocation location of the file
	 * @param
	 * 
	 * @return MarketBean
	 */
	public static String loadScheduleParam(String fileLocation) {
		String scheduleParam = null;
		try {
			log.info("Application trying to load schedule param file from '{}' ", fileLocation);
			final StringBuilder sb = new StringBuilder();
			String line;
			try (BufferedReader br = new BufferedReader(new FileReader(fileLocation))) {
				while ((line = br.readLine()) != null) {
					sb.append(line.trim());
				}
			}
			scheduleParam = sb.toString();
			log.info("schedule param file '{}' loaded successfully for application.", fileLocation);
		} catch (IOException e) {
			log.error("Error while loading createIDFReportparam.json file :" + e);
		}
		return scheduleParam;
	}
	
    /**
     * Method is used to generate the output file name
     *
     * @param sDate
     *            Start Date
     * @param eDate
     *            End Date
     * @param fileType
     *            type of the file i.e. Daily(F002) or Monthly(F001)
     * @param marketCode
     * @param fileExtn
     * 
     * @return the formatted file name
     * 
     */
    public static String getOutputFileName(String sDate, String eDate, String fileType, String paramType, String marketCode, String fileExtn) throws ParseException {
        SimpleDateFormat dateFormat = new SimpleDateFormat(ApplicationConstant.DATE_FORMAT);
        SimpleDateFormat dateFormatForFileName = new SimpleDateFormat(ApplicationConstant.DATE_FORMAT_FILE_NAME);
        SimpleDateFormat dateFormatWithTimeForFileName = new SimpleDateFormat(ApplicationConstant.DATETIME_FORMAT_FILE_NAME);
        Date startDate;
        Date endDate;
        Date currentDate;
        StringBuilder fileName = new StringBuilder();
        currentDate = new Date();
        startDate = dateFormat.parse(sDate);
        endDate = dateFormat.parse(eDate);
        fileName.append(ApplicationConstant.FILE_OUTPUT_DIR + ApplicationConstant.FILE_SEPERATOR);
		if (paramType != null && ApplicationConstant.DEEPER.equals(fileType)) {
			fileName.append(ApplicationConstant.FILE_NAME_PREFIX + "_" + paramType + "_");
		} else {
			fileName.append(ApplicationConstant.FILE_NAME_PREFIX + "_" + fileType + "_");
		}
        fileName.append(dateFormatWithTimeForFileName.format(currentDate) + "_");
        fileName.append(dateFormatForFileName.format(startDate) + "_");
        fileName.append(dateFormatForFileName.format(endDate) + "_");
        fileName.append(marketCode);
        fileName.append(fileExtn);
        return fileName.toString();
    }

    /**
     * Method is used to populate the headers from headers.json file
     * 
     * @param fileLocation
     *            location of the file
     * @param reportType
     *            type of the report to be generated
     *
     * @return JSONArray Array of header field names
     * @throws org.json.simple.parser.ParseException
     */
    public static Map<String, String> loadHeaders(String fileLocation, String reportType) {
        Map<String, String> headers = null;
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            log.info("Application trying to load headers file from '{}' ", fileLocation);
            JSONParser parser = new JSONParser();
            Object obj = parser.parse(new FileReader(fileLocation));
            JSONObject jsonObject = (JSONObject) obj;
            JSONObject jsonDeeperObject = (JSONObject) jsonObject.get(reportType);
            if (jsonDeeperObject != null) {
                headers = objectMapper.readValue(jsonDeeperObject.toString(), new TypeReference<Map<String, String>>() {
                });
            }
            log.info("headers file '{}' loaded successfully for application.", fileLocation);
        } catch (IOException | org.json.simple.parser.ParseException e) {
            log.error("Error while loading headers.json file :" + e);
        }
        return headers;
    }

    /**
     * Method is used to load the request parameters for report URL
     * 
     * @param ids
     * @param requestData
     * @param fileLocation
     *
     * @return the final request parameters JSON string
     * 
     * @throws IOException
     *             , org.json.simple.parser.ParseException
     * 
     */
    @SuppressWarnings("unchecked")
    public static String loadRequestParamsReportURL(List<String> ids, RequestData requestData, String fileLocation) {
        String requestParams = null;
        StringBuilder sbReportScheduleName = null;
        try {
            log.debug("Application trying to load request params file from '{}' ", fileLocation);
            JSONParser jsonParser = new JSONParser();
            JSONObject jsonObject;
            jsonObject = (JSONObject) jsonParser.parse(new FileReader(fileLocation));
            sbReportScheduleName = new StringBuilder();
            if (requestData.isPartnerAvailable()) {
                jsonObject.put("PartnerIds", ids);
                sbReportScheduleName.append(requestData.getMarketBean().getDeeperFilePrefix());
                sbReportScheduleName.append(requestData.getFileType().equalsIgnoreCase("DEVICE")?requestData.getMarketBean().getDeeperDeviceSuffix():requestData.getFileType());
            } else {
                jsonObject.put("AdvertiserIds", ids);
                sbReportScheduleName.append(ApplicationConstant.PREFIX_REPORT_FORMAT);
                sbReportScheduleName.append(requestData.getFileType());
            }
            jsonObject.put("ReportScheduleNameContains", sbReportScheduleName.toString());
            jsonObject.put("ExecutionSpansStartDate", requestData.getEndDate());
            jsonObject.put("ExecutionSpansEndDate", requestData.getEndDate());
            requestParams = jsonObject.toString();
            log.debug("request params file '{}' loaded successfully for application.", fileLocation);
        } catch (IOException | org.json.simple.parser.ParseException e) {
            log.error("Error while loading requestparam.json file '{}'!", e);
        }
        return requestParams;
    }
    
    /**
     * Method is used to load the request parameters for report URL
     * 
     * @param fileLocation
     * 
     * @return the final request parameters JSON string
     * 
     */
	public static String loadIDFRequestParamsReportURL(String fileLocation) {
		String requestParams = null;
		try {
			log.debug("Application trying to load idf request params file from '{}' ", fileLocation);
			JSONParser jsonParser = new JSONParser();
			JSONObject jsonObject;
			jsonObject = (JSONObject) jsonParser.parse(new FileReader(fileLocation));
			requestParams = jsonObject.toString();
			log.debug("request params file '{}' loaded successfully for application.", fileLocation);
		} catch (IOException | org.json.simple.parser.ParseException e) {
			log.error("Error while loading requestparam.json file '{}'!", e);
		}
		return requestParams;
	}

    /**
     * Method is used to download the report file
     * 
     * @param downloadURL
     * @param inputDownloadFileName
     * @param token
     * 
     * @return boolean
     * 
     */
    public static boolean downloadReport(String downloadURL, String inputDownloadFileName, String token) {
        log.info("Started downloading the report");
        boolean isDownloadedCompleted = false;
        HttpGet request = new HttpGet(downloadURL);
        HttpResponse response = null;
        try {
            int timeout = 30;
            request.addHeader("ttd-auth", token);
            RequestConfig config = RequestConfig.custom().setConnectTimeout(timeout * 1000).setConnectionRequestTimeout(timeout * 1000).build();
            HttpClient apacheClient = HttpClientBuilder.create().setDefaultRequestConfig(config).build();
            response = apacheClient.execute(request);
            int responseCode = response.getStatusLine().getStatusCode();
            if (responseCode == 200) {
                log.debug("Sending 'GET' request to URL to download the for report in getDownloadedReport");
                long size = response.getEntity().getContentLength();
                InputStream is = response.getEntity().getContent();
                if (is != null) {
                    StringBuilder fileName = new StringBuilder(ApplicationConstant.FILE_OUTPUT_DIR + ApplicationConstant.FILE_SEPERATOR);
                    fileName.append(inputDownloadFileName);
                    isDownloadedCompleted = writeStreamDataToFile(fileName.toString(), is, size);
                }
            }
        } catch (IOException ex) {
            log.error("Error occured while downloading report " + ex);
        }
        log.info("Ended downloading the report");
        return isDownloadedCompleted;
    }

    /**
     * Method is used to write the stream data to report file
     * 
     * @param fileName
     * @param iStream
     * @param streamSize
     * 
     * @return boolean
     * 
     */
    public static boolean writeStreamDataToFile(String fileName, InputStream iStream, long streamSize) {
        boolean isDownloadedCompleted = false;
        File file = new File(fileName);
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(iStream, Charset.forName("UTF-8")));
                OutputStreamWriter oSteamWriter = new OutputStreamWriter(new FileOutputStream(file.getAbsoluteFile()), "UTF-8");
                BufferedWriter bufferWriter = new BufferedWriter(oSteamWriter);) {
            String line = "";
            long reportSize = 0l;
            double sumCount = 0;
            long global = 0;
            StringBuilder result = new StringBuilder();
            long chunkCount = 0;
            long chunkSize = 500L;
            while ((line = reader.readLine()) != null && line.length() > 0) {
                reportSize = reportSize + 1;
                result.append(line + "\n");
                if (chunkCount > chunkSize) {
                    bufferWriter.write(result.toString());
                    result.setLength(0);
                    chunkCount = 0;
                }
                chunkCount++;
                sumCount += line.length();
                long percentage = (long) (sumCount / streamSize * 100);
                long perct = percentage;
                if (global != perct && percentage % 25 == 0) {
                    log.info("downloaded " + (int) (sumCount / streamSize * 100) + "%" + " of the report...........");
                    global = perct;
                }
            }
            log.info("downloaded 100% of the report...........");
            bufferWriter.write(result.toString());
            isDownloadedCompleted = true;
            log.info("Original file " + fileName + " has been downloaded.");
        } catch (IOException e) {
            log.error("Error occured while downloading report " + e);
        }
        return isDownloadedCompleted;
    }

    /**
     * Method is used to create the zip file
     * 
     * @param zipFileName
     *            zip file name
     * @param fileName
     *
     * @return boolean
     */
    public static void createZipFile(String zipFileName, String fileName) {
        byte[] buffer = new byte[1024];
        try {
            FileOutputStream fos = new FileOutputStream(zipFileName);
            GZIPOutputStream gos = new GZIPOutputStream(fos);
            FileInputStream in = new FileInputStream(fileName);
            int len;
            while ((len = in.read(buffer)) > 0) {
                gos.write(buffer, 0, len);
            }
            in.close();
            gos.close();
        } catch (Exception ex) {
            log.error("Error occured while creating gzip file due to exception " + ex);
        }
    }

}
