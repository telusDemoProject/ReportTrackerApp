package com.mb.app.r.dsp.test.daoImpl;

import java.io.IOException;

import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.mb.app.r.dsp.beans.ReportStatusParam;
import com.mb.app.r.dsp.dao.JiraReportDAO;
import com.mb.app.r.dsp.service.HttpService;
import com.mb.app.r.dsp.test.serviceImpl.BaseTest;
import com.mb.app.r.dsp.util.FileUtil;

/**
 * The test class is responsible to test JiraReportDAO method
 * {@link com.mb.app.r.dsp.dao.impl.JiraReportDAOImpl} .
 *
 * @author jsharma
 */
public class JiraReportDAOTest extends BaseTest{
    
    @MockBean
    HttpService httpService;
    @Autowired
    JiraReportDAO jiraReportDAO;
    
    /**
     * 
     * Method to Test the
     *
     * method of
     * {@link com.mb.app.r.dsp.dao.impl.JiraReportDAOImpl}
     * .
     *
     * @throws IOException
     *             the exception
     */
    @Test
    public void testReportData() throws IOException{
	final String reportURI = "http://test.com/report";
	final String token ="wxx-ee";
	final String responseEntity= FileUtil.fileDataToString("authresponse.json");
	ResponseEntity<String> response = new ResponseEntity<String>(responseEntity, HttpStatus.OK);
	Mockito.when(httpService.post(ReportStatusParam.class, reportURI, StringUtils.EMPTY)).thenReturn(response );
	String requestParam = StringUtils.EMPTY;
	jiraReportDAO.getJiraReport(reportURI, requestParam, token);
    }

}
