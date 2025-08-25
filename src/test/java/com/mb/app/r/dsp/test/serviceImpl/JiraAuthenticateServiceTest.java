package com.mb.app.r.dsp.test.serviceImpl;

import java.io.IOException;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.mb.app.r.dsp.beans.AuthRequestData;
import com.mb.app.r.dsp.beans.RequestData;
import com.mb.app.r.dsp.dao.JiraAuthenticateDAO;
import com.mb.app.r.dsp.util.FileUtil;

/**
 * The test class is responsible to test JiraAuthenticateService method
 * {@link com.mb.app.r.dsp.dao.impl.JiraAuthenticateServiceImpl} .
 *
 * @author jsharma
 */
public class JiraAuthenticateServiceTest extends BaseTest{
    
    @MockBean
    FileUtil fileUtil;
    
    @MockBean
    JiraAuthenticateDAO jiraAuthenticateDAO;
    
    @Autowired
    com.mb.app.r.dsp.service.JiraAuthenticateService jiraAuthenticateService;
    
    
    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.dao.impl.JiraAuthenticateDAOImpl#fetchRefreshToken()}
     * method of
     * {@link com.mb.app.r.dsp.dao.impl.JiraAuthenticateDAOImpl}
     * .
     *
     * @throws IOException
     *             the exception
     */
    @Test
    public void testFetchToken() throws IOException{
	final String authURI = "http://test.com/auth";
	final String responseEntity= fileUtil.fileDataToString("authresponse.json");
	ResponseEntity<Object> response = new ResponseEntity<Object>(responseEntity, HttpStatus.OK);
	Mockito.when(jiraAuthenticateDAO.fetchRefreshToken(Mockito.any(String.class), Mockito.any(AuthRequestData.class))).thenReturn(response);
	//jiraAuthenticateService.authenticate(new RequestData());
    }
    
    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.dao.impl.JiraAuthenticateDAOImpl#fetchRefreshToken()}
     * method of
     * {@link com.mb.app.r.dsp.dao.impl.JiraAuthenticateDAOImpl}
     * .
     *
     * @throws IOException
     *             the exception
     */
    @Test
    public void testFetchTokenWithNull() throws IOException{
	final String authURI = "http://test.com/auth";
	final String responseEntity= fileUtil.fileDataToString("authresponse.json");
	ResponseEntity<Object> response = new ResponseEntity<Object>(responseEntity, HttpStatus.BAD_REQUEST);
	Mockito.when(jiraAuthenticateDAO.fetchRefreshToken(Mockito.any(String.class), Mockito.any(AuthRequestData.class))).thenReturn(response);
	try {
		jiraAuthenticateService.authenticate(new RequestData());
	} catch (IllegalStateException e) {
		// Expected exception when environment variables are missing
	}
    }

}
