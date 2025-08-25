package com.mb.app.r.dsp.test.daoImpl;

import java.io.IOException;

import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.mb.app.r.dsp.beans.AuthRequestData;
import com.mb.app.r.dsp.dao.JiraAuthenticateDAO;
import com.mb.app.r.dsp.service.HttpService;
import com.mb.app.r.dsp.test.serviceImpl.BaseTest;
import com.mb.app.r.dsp.util.FileUtil;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.ses.SesClient;

/**
 * The test class is responsible to test JiraAuthenticateDAO method
 * {@link com.mb.app.r.dsp.dao.impl.JiraAuthenticateDAOImpl} .
 *
 * @author jsharma
 */
public class JiraAuthenticateDAOTest extends BaseTest{
    @MockBean
    private S3Client s3Client;
    
    @MockBean
    private SesClient sesClient;
    
    @MockBean
    HttpService httpService;
    @Autowired
    JiraAuthenticateDAO jiraAuthenticateDAO;
    
    /**
     * 
     * Method to Test the
     *
     * method of
     * {@link com.mb.app.r.dsp.dao.impl.JiraAuthenticateDAOImpl}
     * .
     *
     * @throws IOException
     *             the exception
     */
    @Test
    public void testFetchToken() throws IOException{
	AuthRequestData requestData = new AuthRequestData();
	requestData.setLogin("test");
	requestData.setPassword("test123");
	requestData.setTokenExpirationInMinutes("1234");
	final String authURI = "http://test.com/auth";
	final String responseEntity= FileUtil.fileDataToString("authresponse.json");
	ResponseEntity<Object> response = new ResponseEntity<Object>(responseEntity, HttpStatus.OK);
	Mockito.when(httpService.post(AuthRequestData.class, authURI, StringUtils.EMPTY)).thenReturn(response);
	jiraAuthenticateDAO.fetchRefreshToken(authURI, requestData);
    }

}
