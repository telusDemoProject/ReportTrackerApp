package com.mb.app.r.dsp.util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.Map;
import java.util.Set;

import lombok.extern.slf4j.Slf4j;

import com.mb.app.r.dsp.beans.RequestData;
import com.mb.app.r.dsp.constant.ApplicationConstant;

/**
 * Utility Class for CSV Operations.
 * 
 * @author jsharma
 * 
 */
@Slf4j
public class CSVUtil {
    static BufferedWriter bw;

    private CSVUtil() {

    }

    /**
     * Method is used to merge the list of excel files and write in CSV
     *
     * @param filesList
     *            list of files that need to be merged
     * @param requestData
     * 
     * @return boolean true if files merged successfully false if some error
     *         occurs
     * 
     * 
     */
	/**
	 * Merges a set of CSV files into a single file.
	 *
	 * @param filesList   set of file names to merge
	 * @param requestData request data containing output file name and type
	 * @return true if files merged successfully, false otherwise
	 * @throws IOException if an I/O error occurs
	 */
	public static boolean mergeFiles(Set<String> filesList, RequestData requestData, String headersFileLocation) throws IOException {
		log.info("Report merge process started.");
		try (PrintWriter pWriter = new PrintWriter(requestData.getFileName())) {
			boolean processHeader = false;
			Map<String, String> headersMap = CommonUtil.loadHeaders(headersFileLocation, requestData.getFileType());
			if (headersMap == null) {
				log.error("Headers map is null for fileType '{}'. Please check headersmapping.json and fileType in requestData.", requestData.getFileType());
				throw new IllegalStateException("Headers map is null for fileType: " + requestData.getFileType());
			}
			for (String fName : filesList) {
				log.info("Started merge process for report {}", fName);
				try (BufferedReader inputCSVReader = new BufferedReader(new InputStreamReader(new FileInputStream(fName), ApplicationConstant.UTF_8))) {
					String line;
					String[] firstLine = null;
					if ((line = inputCSVReader.readLine()) != null)
						firstLine = line.split(",");
					if (!processHeader && firstLine != null) {
						String headerrow = processHeaderRow(headersMap, firstLine);
						processHeader = true;
						pWriter.write(headerrow);
						pWriter.write("\n");
					}
					inputCSVReader.lines().forEach(l -> {
						pWriter.write(l);
						pWriter.write("\n");
					});
				}
				log.info("Ended merge process for report {}", fName);
			}
		} catch (FileNotFoundException e) {
			log.error("Error occurred while creating CSV file!!!", e);
			return false;
		}
		log.info("Csv file created successfully:");
		log.info("Report merge process completed.");
		return true;
	}
    
    /**
	 * Method is used to merge the list of excel files and write in CSV
	 *
	 * @param filesList   list of files that need to be merged
	 * @param requestData
	 * 
	 * @return boolean true if files merged successfully false if some error occurs
	 * 
	 * 
	 */
	/**
	 * Merges a set of IDF files into a single CSV file, adding market code and entity location.
	 *
	 * @param filesList   set of file names to merge
	 * @param requestData request data containing output file name and market code
	 * @return true if files merged successfully, false otherwise
	 * @throws IOException if an I/O error occurs
	 */
	public static boolean mergeIdfFiles(Set<String> filesList, RequestData requestData) throws IOException {
		log.info("Report merge process started.");
		try (PrintWriter pWriter = new PrintWriter(requestData.getFileName())) {
			int fileCount = 0;
			for (String fName : filesList) {
				File file = new File(fName);
				if (file.length() != 0) {
					fileCount++;
					log.info("Started merge process for report {}", fName);
					try (BufferedReader inputCSVReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), ApplicationConstant.UTF_8))) {
						String line;
						int lineNo = 0;
						while ((line = inputCSVReader.readLine()) != null) {
							lineNo++;
							if (lineNo == 1) {
								line = line.concat(",cad_entity_location");
							} else {
								line = line.concat("," + requestData.getMarketCode());
							}
							if (fileCount > 1 && lineNo == 1)
								continue;
							pWriter.write(line);
							pWriter.write("\n");
						}
					}
					log.info("Ended merge process for report {}");
				}
			}
		} catch (FileNotFoundException e) {
			log.error("Error occurred while creating CSV file!!!", e);
			return false;
		}
		log.info("Csv file created successfully:");
		log.info("Report merge process completed.");
		return true;
	}


    /**
     * Method is used update the headers from English
     *
     * @param headersMap
     *            English headers map
     * @param firstRowList
     *            Chinese headers list
     * 
     * @return List<ArrayList<String>>
     * 
     */
	/**
	 * Updates the headers from English to mapped values.
	 *
	 * @param headersMap    English headers map
	 * @param firstRowList  headers list
	 * @return processed header row as a string
	 */
	public static String processHeaderRow(Map<String, String> headersMap, String[] firstRowList) {
		StringBuilder headersList = new StringBuilder();
		for (String header : firstRowList) {
			if (headersMap.get(header) != null) {
				headersList.append(headersMap.get(header)).append(",");
			} else {
				log.info("header element doesn't match for header: {}", header);
				break;
			}
		}
		return headersList.substring(0, headersList.lastIndexOf(","));
	}

}
