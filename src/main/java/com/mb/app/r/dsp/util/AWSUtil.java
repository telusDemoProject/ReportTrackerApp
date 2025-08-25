package com.mb.app.r.dsp.util;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import com.amazonaws.AmazonServiceException;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.Protocol;
import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.PutObjectResult;
import com.amazonaws.services.simpleemail.AmazonSimpleEmailService;
import com.amazonaws.services.simpleemail.AmazonSimpleEmailServiceClientBuilder;
import com.amazonaws.services.simpleemail.model.Body;
import com.amazonaws.services.simpleemail.model.Content;
import com.amazonaws.services.simpleemail.model.Destination;
import com.amazonaws.services.simpleemail.model.Message;
import com.amazonaws.services.simpleemail.model.SendEmailRequest;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class AWSUtil {

	private AmazonS3 s3Client;

	@Value("${aws.s3.bucket.name}")
	private String bucketName;

	@Value("${aws.s3.region}")
	private String region;

	@Value("${aws.access.key.id}")
	private  String accessKeyId;

	@Value("${aws.secret.access.key}")
	private  String secretAccessKey;

	/**
	 * @param s3Region
	 * @return
	 */
	public  AmazonS3 getS3Client(String s3Region) {
		if (s3Client == null) {
			BasicAWSCredentials awsCredentials = new BasicAWSCredentials(accessKeyId, secretAccessKey);

			ClientConfiguration clientConfig = new ClientConfiguration();
			clientConfig.setProtocol(Protocol.HTTP);
			clientConfig.setUseGzip(false);
			clientConfig.setConnectionTimeout(120000);
			clientConfig.setSocketTimeout(120000);
			clientConfig.setMaxConnections(10);
			clientConfig.setMaxErrorRetry(3);
			clientConfig.setUseReaper(false);

			s3Client = AmazonS3ClientBuilder.standard()
					.withRegion(region)
					.withCredentials(new AWSStaticCredentialsProvider(awsCredentials))
					.withClientConfiguration(clientConfig)
					.build();
		}
		return s3Client;
	}

	public static PutObjectResult uploadToS3(String zipFileName, String uploadFileName, String s3filePath,
			final AmazonS3 s3Client) {
		PutObjectResult putObjectResult = null;
    	log.info("Going to upload {} to S3 bucket {}", uploadFileName, s3filePath.toString());
		
		File file = new File(zipFileName);
		if (!file.exists()) {
			log.error("File not found: {}", zipFileName);
			return null;
		}
		
		try {
        	putObjectResult = s3Client.putObject(s3filePath.toString(), uploadFileName, file);
        	log.info("{}", putObjectResult);
        	log.info("Uploaded {} to S3 bucket {}", uploadFileName, s3filePath.toString());
        } catch (AmazonServiceException e) {
            log.error(e.getErrorMessage());
            log.error(e.getMessage());
        }
		return putObjectResult;
	}
	
	/**
	 * @param sesRegion
	 * @return
	 */
	public static AmazonSimpleEmailService getSESClient(Regions sesRegion) {
		AmazonSimpleEmailService sesClient = AmazonSimpleEmailServiceClientBuilder.standard()
				.withRegion(sesRegion)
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
	public static void sendEmail(final AmazonSimpleEmailService sesClient, String emailSubject, String emailBodyMessage,
			String sourceEmail, String destinationEmails) {
		Destination destination = new Destination();

        List<String> addToList = new ArrayList<>();
		String[] destinationEmailArray = destinationEmails.split(",",-1);
		for(int i=0;i<destinationEmailArray.length;i++){
			addToList.add(destinationEmailArray[i]);
		}
        destination.setToAddresses(addToList);
        
        Message message = new Message();
        
		Content contentSubject = new Content(emailSubject);
        message.setSubject(contentSubject);
        Body body = new Body();        
		Content contentBody = new Content(emailBodyMessage);
        body.setText(contentBody);
        message.setBody(body);
        
		SendEmailRequest ser = new SendEmailRequest(sourceEmail,destination, message);
        log.info("{}", ser);
        try {
			sesClient.sendEmail(ser);
		} catch (Exception e1) {
			log.error(e1.getMessage());
		}
	}

	public void uploadToS3Bucket(File file, String fileName, AmazonS3 s3Client) {
		if (!file.exists()) {
			log.error("File not found: {}", file.getAbsolutePath());
			throw new RuntimeException("File not found: " + file.getAbsolutePath());
		}
		
		PutObjectRequest request = new PutObjectRequest(bucketName, fileName, file);

		// Retry logic for connection issues
		int maxRetries = 3;
		for (int i = 0; i < maxRetries; i++) {
			try {
				s3Client.putObject(request);
				System.out.println("File uploaded to S3: s3://" + bucketName + "/" + fileName);
				return;
			} catch (Exception e) {
				if (i == maxRetries - 1) {
					throw e;
				}
				System.out.println("S3 upload attempt " + (i + 1) + " failed, retrying...");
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
