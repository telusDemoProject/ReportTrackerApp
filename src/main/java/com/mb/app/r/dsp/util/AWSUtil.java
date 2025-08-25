package com.mb.app.r.dsp.util;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectResponse;
import software.amazon.awssdk.services.s3.model.S3Exception;
import software.amazon.awssdk.services.ses.SesClient;
import software.amazon.awssdk.services.ses.model.Body;
import software.amazon.awssdk.services.ses.model.Content;
import software.amazon.awssdk.services.ses.model.Destination;
import software.amazon.awssdk.services.ses.model.Message;
import software.amazon.awssdk.services.ses.model.SendEmailRequest;
import software.amazon.awssdk.services.ses.model.SendEmailResponse;
import software.amazon.awssdk.services.ses.model.SesException;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class AWSUtil {

	private S3Client s3Client;

	@Value("${aws.s3.bucket.name}")
	private String bucketName;

	@Value("${aws.s3.region}")
	private String region;

	@Value("${aws.access.key.id}")
	private String accessKeyId;

	@Value("${aws.secret.access.key}")
	private String secretAccessKey;

	/**
	 * @param s3Region
	 * @return
	 */
	public S3Client getS3Client(String s3Region) {
		if (s3Client == null) {
			AwsBasicCredentials awsCreds = AwsBasicCredentials.create(accessKeyId, secretAccessKey);
			s3Client = S3Client.builder()
					.region(Region.of(s3Region))
					.credentialsProvider(StaticCredentialsProvider.create(awsCreds))
					.build();
		}
		return s3Client;
	}

	/**
	 * Uploads a file to S3 bucket.
	 *
	 * @param zipFileName   the file to upload
	 * @param uploadFileName the name to use in S3
	 * @param s3filePath    the S3 path
	 * @param s3Client      the AmazonS3 client
	 * @return the PutObjectResult if successful, null otherwise
	 */
	public static PutObjectResponse uploadToS3(String zipFileName, String uploadFileName, String s3filePath,
			final S3Client s3Client) {
		PutObjectResponse putObjectResponse = null;
		log.info("Going to upload {} to S3 bucket {}", uploadFileName, s3filePath);
		File file = new File(zipFileName);
		if (!file.exists()) {
			log.error("File not found: {}", zipFileName);
			return null;
		}
		try {
			PutObjectRequest putObjectRequest = PutObjectRequest.builder()
					.bucket(s3filePath)
					.key(uploadFileName)
					.build();
			putObjectResponse = s3Client.putObject(putObjectRequest, file.toPath());
			log.info("{}", putObjectResponse);
			log.info("Uploaded {} to S3 bucket {}", uploadFileName, s3filePath);
		} catch (S3Exception e) {
			log.error("S3Exception: {}", e.awsErrorDetails().errorMessage());
			log.error("Exception: {}", e.getMessage());
		}
		return putObjectResponse;
	}
	
	/**
	 * @param sesRegion
	 * @return
	 */
	/**
	 * Gets an Amazon SES client for the given region.
	 *
	 * @param sesRegion the AWS region
	 * @return the AmazonSimpleEmailService client
	 */
	public static SesClient getSESClient(String sesRegion) {
		SesClient sesClient = SesClient.builder()
				.region(Region.of(sesRegion))
				.build();
		log.info("{}", sesClient);
		return sesClient;
	}

	/**
	 * @param sesClient
	 * @param emailSubject
	 * @param emailBodyMessage
	 * @param sourceEmail
	 * @param destinationEmails
	 */
	/**
	 * Sends an email using Amazon SES.
	 *
	 * @param sesClient         the SES client
	 * @param emailSubject      the email subject
	 * @param emailBodyMessage  the email body
	 * @param sourceEmail       the sender's email
	 * @param destinationEmails comma-separated recipient emails
	 */
	public static void sendEmail(final SesClient sesClient, String emailSubject, String emailBodyMessage,
			String sourceEmail, String destinationEmails) {
		Destination destination = Destination.builder()
				.toAddresses(destinationEmails.split(","))
				.build();

		Content contentSubject = Content.builder().data(emailSubject).build();
		Content contentBody = Content.builder().data(emailBodyMessage).build();
		Body body = Body.builder().text(contentBody).build();
		Message message = Message.builder().subject(contentSubject).body(body).build();

		SendEmailRequest ser = SendEmailRequest.builder()
				.source(sourceEmail)
				.destination(destination)
				.message(message)
				.build();
		log.info("{}", ser);
		try {
			SendEmailResponse response = sesClient.sendEmail(ser);
			log.info("SES sendEmail response: {}", response.messageId());
		} catch (SesException e1) {
			log.error("SES sendEmail exception: {}", e1.awsErrorDetails().errorMessage());
		}
	}

	/**
	 * Uploads a file to the configured S3 bucket with retry logic.
	 *
	 * @param file     the file to upload
	 * @param fileName the name to use in S3
	 * @param s3Client the AmazonS3 client
	 */
	public void uploadToS3Bucket(File file, String fileName, S3Client s3Client) {
		if (!file.exists()) {
			log.error("File not found: {}", file.getAbsolutePath());
			throw new RuntimeException("File not found: " + file.getAbsolutePath());
		}

		PutObjectRequest request = PutObjectRequest.builder()
				.bucket(bucketName)
				.key(fileName)
				.build();

		// Retry logic for connection issues
		int maxRetries = 3;
		for (int i = 0; i < maxRetries; i++) {
			try {
				s3Client.putObject(request, file.toPath());
				log.info("File uploaded to S3: s3://{}/{}", bucketName, fileName);
				return;
			} catch (S3Exception e) {
				if (i == maxRetries - 1) {
					throw e;
				}
				log.warn("S3 upload attempt {} failed, retrying...", i + 1);
				try {
					Thread.sleep(2000);
				} catch (InterruptedException ie) {
					Thread.currentThread().interrupt();
					throw new RuntimeException(ie);
				}
			}
		}
	}
}
