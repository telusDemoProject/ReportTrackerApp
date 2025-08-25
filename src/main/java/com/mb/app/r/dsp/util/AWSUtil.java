package com.mb.app.r.dsp.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectResponse;
import software.amazon.awssdk.services.ses.SesClient;
import software.amazon.awssdk.services.ses.model.*;

import java.io.File;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

/**
 * Modern AWS utility class using AWS SDK v2 and JDK 17 features.
 * <p>
 * This utility provides methods for S3 operations and SES email services
 * using the modern AWS SDK v2 with enhanced performance, security, and
 * better integration with modern Java features.
 * </p>
 * 
 * @author gsingh5
 * @version 2.0
 * @since 1.0
 */
@Slf4j
@Component
public class AWSUtil {

	private S3Client s3Client;

	/**
	 * S3 bucket name for file storage.
	 */
	@Value("${aws.s3.bucket.name}")
	private String bucketName;

	/**
	 * AWS region for services.
	 */
	@Value("${aws.s3.region}")
	private String region;

	/**
	 * AWS access key ID.
	 */
	@Value("${aws.access.key.id}")
	private String accessKeyId;

	/**
	 * AWS secret access key.
	 */
	@Value("${aws.secret.access.key}")
	private String secretAccessKey;

	/**
	 * Creates and configures an S3 client using AWS SDK v2.
	 * <p>
	 * Uses default credentials provider chain and modern configuration
	 * with enhanced performance and security features.
	 * </p>
	 * 
	 * @param s3Region the AWS region for S3 operations
	 * @return configured S3Client instance
	 * @throws IllegalArgumentException if region is invalid
	 */
	public S3Client getS3Client(String s3Region) {
		if (s3Client == null) {
			try {
				Region awsRegion = Optional.ofNullable(s3Region)
						.filter(r -> !r.isBlank())
						.map(Region::of)
						.orElse(Region.of(region));

				AwsBasicCredentials awsCredentials = AwsBasicCredentials.create(accessKeyId, secretAccessKey);
				s3Client = S3Client.builder()
						.region(awsRegion)
						.credentialsProvider(StaticCredentialsProvider.create(awsCredentials))
						.overrideConfiguration(config -> config
								.apiCallTimeout(Duration.ofMinutes(2))
								.apiCallAttemptTimeout(Duration.ofSeconds(30))
								.retryPolicy(retry -> retry.numRetries(3)))
						.build();
			} catch (Exception e) {
				log.error("Failed to create S3 client for region: {}", s3Region, e);
				throw new IllegalArgumentException("Invalid AWS region: " + s3Region, e);
			}
		}
		return s3Client;
	}

	/**
	 * Uploads a file to S3 using AWS SDK v2.
	 * 
	 * @param zipFileName local file path to upload
	 * @param uploadFileName S3 object key
	 * @param s3filePath S3 bucket path
	 * @param s3Client configured S3 client
	 * @return PutObjectResponse if successful, null if failed
	 */
	public static PutObjectResponse uploadToS3(String zipFileName, String uploadFileName, String s3filePath,
			final S3Client s3Client) {
		log.info("Uploading {} to S3 bucket {}", uploadFileName, s3filePath);
		
		File file = new File(zipFileName);
		if (!file.exists()) {
			log.error("File not found: {}", zipFileName);
			return null;
		}
		
		try {
			PutObjectRequest request = PutObjectRequest.builder()
					.bucket(s3filePath)
					.key(uploadFileName)
					.build();
					
			PutObjectResponse response = s3Client.putObject(request, RequestBody.fromFile(file));
			log.info("Successfully uploaded {} to S3", uploadFileName);
			return response;
		} catch (Exception e) {
			log.error("Failed to upload file to S3: {}", e.getMessage(), e);
			return null;
		}
	}
	
	/**
	 * Creates an SES client using AWS SDK v2.
	 * 
	 * @param sesRegion the AWS region for SES operations
	 * @return configured SES client
	 */
	public static SesClient getSESClient(Region sesRegion) {
		SesClient sesClient = SesClient.builder()
				.region(sesRegion)
				.credentialsProvider(DefaultCredentialsProvider.create())
				.build();
		log.debug("Created SES client for region: {}", sesRegion);
		return sesClient;
	}

	/**
	 * Sends email using SES with AWS SDK v2.
	 * 
	 * @param sesClient configured SES client
	 * @param emailSubject email subject line
	 * @param emailBodyMessage email body content
	 * @param sourceEmail sender email address
	 * @param destinationEmails comma-separated recipient emails
	 */
	public static void sendEmail(final SesClient sesClient, String emailSubject, String emailBodyMessage,
			String sourceEmail, String destinationEmails) {
		
		List<String> recipients = Stream.of(destinationEmails.split(","))
				.map(String::trim)
				.filter(email -> !email.isBlank())
				.toList();
		
		try {
			SendEmailRequest request = SendEmailRequest.builder()
					.source(sourceEmail)
					.destination(Destination.builder()
							.toAddresses(recipients)
							.build())
					.message(software.amazon.awssdk.services.ses.model.Message.builder()
							.subject(Content.builder().data(emailSubject).build())
							.body(software.amazon.awssdk.services.ses.model.Body.builder()
									.text(Content.builder().data(emailBodyMessage).build())
									.build())
							.build())
					.build();
					
			SendEmailResponse response = sesClient.sendEmail(request);
			log.info("Email sent successfully. Message ID: {}", response.messageId());
		} catch (Exception e) {
			log.error("Failed to send email: {}", e.getMessage(), e);
		}
	}

	/**
	 * Uploads a file to S3 bucket with retry logic.
	 * 
	 * @param file the file to upload
	 * @param fileName the S3 object key
	 * @param s3Client configured S3 client
	 * @throws RuntimeException if upload fails after retries
	 */
	public void uploadToS3Bucket(File file, String fileName, S3Client s3Client) {
		validateFile(file);
		
		PutObjectRequest request = PutObjectRequest.builder()
				.bucket(bucketName)
				.key(fileName)
				.build();

		int maxRetries = 3;
		for (int attempt = 1; attempt <= maxRetries; attempt++) {
			try {
				s3Client.putObject(request, RequestBody.fromFile(file.toPath()));
				log.info("File uploaded to S3: s3://{}/{}", bucketName, fileName);
				return;
			} catch (Exception e) {
				if (attempt == maxRetries) {
					log.error("Failed to upload file after {} attempts", maxRetries, e);
					throw new RuntimeException("S3 upload failed after retries", e);
				}
				log.warn("S3 upload attempt {} failed, retrying...", attempt);
				try {
					Thread.sleep(Duration.ofSeconds(2).toMillis());
				} catch (InterruptedException ie) {
					Thread.currentThread().interrupt();
					throw new RuntimeException("Upload interrupted", ie);
				}
			}
		}
	}
	
	/**
	 * Validates file existence and readability.
	 */
	private void validateFile(File file) {
		if (!file.exists()) {
			throw new IllegalArgumentException("File not found: " + file.getAbsolutePath());
		}
		if (!file.canRead()) {
			throw new IllegalArgumentException("File not readable: " + file.getAbsolutePath());
		}
	}
}
