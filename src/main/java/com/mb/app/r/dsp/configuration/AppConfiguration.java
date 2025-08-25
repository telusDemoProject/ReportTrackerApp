package com.mb.app.r.dsp.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

import lombok.Data;

/**
 * Model to store constants.properties file details
 * 
 * @author gsingh5
 *
 */

@Data
@Configuration
@PropertySource("file:files/constants.properties")
@Component
public class AppConfiguration {

    @Value("${s3Bucket}")
    private String s3Bucket;

    @Value("${s3AccessKey}")
    private String s3AccessKey;

    @Value("${s3SecretKey}")
    private String s3SecretKey;

    @Value("${emailFrom}")
    private String emailFrom;

    @Value("${emailTo}")
    private String emailTo;

    @Value("${emailErrorSubject}")
    private String emailErrorSubject;

    @Value("${emailSuccessSubject}")
    private String emailSuccessSubject;

    @Value("${awsSESAccessKey}")
    private String awsSESAccessKey;

    @Value("${awsSESSecretKey}")
    private String awsSESSecretKey;

    @Value("${authURL}")
    private String authURL;
    
    @Value("${login}")
    private String login;
    
    @Value("${password}")
    private String password;
    
    @Value("${idfReportStatusURL}")
    private String idfReportStatusURL;
    
    @Value("${reportByPartnerURL}")
    private String reportByPartnerURL;
    
    @Value("${retryInterval}")
    private int retryInterval;
    
    @Value("${retryCount}")
    private int retryCount;
    
    @Value("${maxResponseWaitTime}")
    private Integer maxResponseWaitTime;
}
