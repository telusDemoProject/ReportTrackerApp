package com.mb.app.r.dsp.service.impl;

import com.mb.app.r.dsp.dto.WeatherResponseDTO;
import com.mb.app.r.dsp.service.WeatherReportDataService;
import com.mb.app.r.dsp.util.AWSUtil;
import com.mb.app.r.dsp.util.CsvExporter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;

import static com.mb.app.r.dsp.util.AWSUtil.uploadToS3;

@Slf4j
@Service
public class WeatherReportDataServiceImpl implements WeatherReportDataService {
    @Autowired
    CsvExporter csvExporter;
    File reportCSVFile;
    @Autowired
    AWSUtil awsUtil;
    @Value("${aws.s3.region}")
    private String region;

    @Override
    public void generateWeatherReport(WeatherResponseDTO response) {
        log.info("Weather for " + response.getCity() + " on " + response.getDate());
        log.info("Temperature: " + response.getCurrent().getTemperature());
        log.info("Humidity: " + response.getCurrent().getHumidity());
        log.info("Description: " + response.getCurrent().getDescription());
        log.info("Wind Speed: " + response.getCurrent().getWindSpeed());
        log.info("AQI: " + response.getCurrent().getAqi());
        try {
            reportCSVFile  =  csvExporter.exportToCsv(response);
            log.info("CSV file exported: " + reportCSVFile.getName());
        } catch (Exception e) {
            log.error("Error exporting CSV: " + e.getMessage());
        }
        try {
             String s3Key = "weather-reports/" + reportCSVFile.getName();
             log.info("S3 Key: " + s3Key);
            uploadFileToS3(s3Key, reportCSVFile);
        } catch (Exception e) {
            log.error("Error uploading to S3: " + e.getMessage());
        }
    }

    private void uploadFileToS3(String fileName, File reportCSVFile) throws Exception {
        log.info("Uploading file to S3: " + fileName);
        try {
            awsUtil.uploadToS3Bucket(reportCSVFile, fileName, awsUtil.getS3Client(region));
        } catch (Exception e) {
            log.error("Error uploading to S3: " + e.getMessage());
        }
    }
}
