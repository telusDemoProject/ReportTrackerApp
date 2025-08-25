package com.mb.app.r.dsp.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import lombok.Data;
import java.util.Optional;
import java.time.Duration;
import java.net.URI;

/**
 * Configuration class for application properties.
 * <p>
 * This class holds all configuration properties loaded from the constants.properties file,
 * including AWS credentials, email settings, API URLs, and retry configurations.
 * </p>
 * 
 * @author gsingh5
 * @version 2.0
 * @since 1.0
 */
@Data
@Configuration
@PropertySource("file:files/constants.properties")
@Component
@ConfigurationProperties
@EnableConfigurationProperties
public class AppConfiguration {

    /**
     * AWS S3 bucket name for file storage.
     */
    @Value("${s3Bucket}")
    private String s3Bucket;

    /**
     * AWS S3 access key for authentication.
     */
    @Value("${s3AccessKey}")
    private String s3AccessKey;

    /**
     * AWS S3 secret key for authentication.
     */
    @Value("${s3SecretKey}")
    private String s3SecretKey;

    /**
     * Email address used as sender for notifications.
     */
    @Value("${emailFrom}")
    private String emailFrom;

    /**
     * Email address used as recipient for notifications.
     */
    @Value("${emailTo}")
    private String emailTo;

    /**
     * Subject line for error notification emails.
     */
    @Value("${emailErrorSubject}")
    private String emailErrorSubject;

    /**
     * Subject line for success notification emails.
     */
    @Value("${emailSuccessSubject}")
    private String emailSuccessSubject;

    /**
     * AWS SES access key for email service authentication.
     */
    @Value("${awsSESAccessKey}")
    private String awsSESAccessKey;

    /**
     * AWS SES secret key for email service authentication.
     */
    @Value("${awsSESSecretKey}")
    private String awsSESSecretKey;

    /**
     * URL for authentication API endpoint.
     */
    @Value("${authURL}")
    private String authURL;
    
    /**
     * Login username for API authentication.
     */
    @Value("${login}")
    private String login;
    
    /**
     * Password for API authentication.
     */
    @Value("${password}")
    private String password;
    
    /**
     * URL for IDF report status API endpoint.
     */
    @Value("${idfReportStatusURL}")
    private String idfReportStatusURL;
    
    /**
     * URL for report by partner API endpoint.
     */
    @Value("${reportByPartnerURL}")
    private String reportByPartnerURL;
    
    /**
     * Retry interval in milliseconds between failed requests.
     */
    @Value("${retryInterval}")
    private int retryInterval;
    
    /**
     * Maximum number of retry attempts for failed requests.
     */
    @Value("${retryCount}")
    private int retryCount;
    
    /**
     * Maximum response wait time in milliseconds.
     */
    @Value("${maxResponseWaitTime}")
    private Integer maxResponseWaitTime;
    
    /**
     * Gets the authentication URL as a URI.
     * 
     * @return Optional containing URI, empty if authURL is null or invalid
     */
    public Optional<URI> getAuthURI() {
        return Optional.ofNullable(authURL)
                .filter(url -> !url.isBlank())
                .map(url -> {
                    try {
                        return URI.create(url);
                    } catch (Exception e) {
                        return null;
                    }
                })
                .filter(uri -> uri != null);
    }
    
    /**
     * Gets the retry interval as a Duration.
     * 
     * @return Duration representing the retry interval
     */
    public Duration getRetryIntervalDuration() {
        return Duration.ofMillis(retryInterval);
    }
    
    /**
     * Gets the maximum response wait time as a Duration.
     * 
     * @return Optional containing Duration, empty if maxResponseWaitTime is null
     */
    public Optional<Duration> getMaxResponseWaitDuration() {
        return Optional.ofNullable(maxResponseWaitTime)
                .map(Duration::ofMillis);
    }
    
    /**
     * Validates if all required AWS S3 configuration is present.
     * 
     * @return true if S3 bucket, access key, and secret key are all configured
     */
    public boolean isS3ConfigurationValid() {
        return Optional.ofNullable(s3Bucket).filter(s -> !s.isBlank()).isPresent() &&
               Optional.ofNullable(s3AccessKey).filter(s -> !s.isBlank()).isPresent() &&
               Optional.ofNullable(s3SecretKey).filter(s -> !s.isBlank()).isPresent();
    }
    
    /**
     * Validates if all required email configuration is present.
     * 
     * @return true if email from, to, and AWS SES credentials are all configured
     */
    public boolean isEmailConfigurationValid() {
        return Optional.ofNullable(emailFrom).filter(s -> !s.isBlank()).isPresent() &&
               Optional.ofNullable(emailTo).filter(s -> !s.isBlank()).isPresent() &&
               Optional.ofNullable(awsSESAccessKey).filter(s -> !s.isBlank()).isPresent() &&
               Optional.ofNullable(awsSESSecretKey).filter(s -> !s.isBlank()).isPresent();
    }
}
