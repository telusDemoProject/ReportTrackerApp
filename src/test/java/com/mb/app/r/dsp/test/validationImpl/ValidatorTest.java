package com.mb.app.r.dsp.test.validationImpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import com.mb.app.r.dsp.beans.RequestData;
import com.mb.app.r.dsp.constant.ApplicationConstant;
import com.mb.app.r.dsp.test.serviceImpl.BaseTest;
import com.mb.app.r.dsp.util.DateUtil;
import com.mb.app.r.dsp.validation.ValidatorService;


public class ValidatorTest extends BaseTest {

    @MockBean
    private DateUtil dateUtil;

    @Autowired
    private ValidatorService<RequestData> validatorService;

    /**
     * 
     * Method to Test the

     * .
     * 
     * @throws java.text.ParseException
     * 
     * 
     */
    @Test
    public void testValidateDailyDate() throws java.text.ParseException {
        final String endDate = "2018-01-25";
        final String startDate="2018-01-25";
        RequestData requestData = new RequestData();
        requestData.setEndDate(endDate);
        requestData.setStartDate(startDate);
        boolean isValidDate = validatorService.validateDailyDate(requestData);
        assertTrue(isValidDate);

    }

    /**
     * 
     * Method to Test the
     * .
     * 
     * @throws java.text.ParseException
     * 
     * 
     */
    @Test
    public void testValidateDailyDateParseException() throws java.text.ParseException {
        final String date = "22018sdg";
        RequestData requestData = new RequestData();
        requestData.setEndDate(date);
        requestData.setStartDate(date);
        assertThrows(java.time.format.DateTimeParseException.class, () -> {
            validatorService.validateDailyDate(requestData);
        });
    }
    
    /**
     * 
     * Method to Test the
     * 
     */
    @Test
    public void testValidateMarket() {
        final String marketCode="US";
        RequestData requestData = new RequestData();
        requestData.setMarketCode(marketCode);
        requestData.setFileType(ApplicationConstant.DEEPER);
        boolean isValidDate = validatorService.validateMarket(requestData);
        assertTrue(isValidDate);
    }
    
    /**
     * 
     * Method to Test the
     * 
     */
    @Test
    public void testValidateMarketElseCondition() {
        final String marketCode="USSS";
        RequestData requestData = new RequestData();
        requestData.setMarketCode(marketCode);
        requestData.setFileType(ApplicationConstant.DEEPER);
        boolean isValidDate = validatorService.validateMarket(requestData);
		assertFalse(isValidDate);
    }
    
    /**
     * 
     * Method to Test the
     * 
     */
    @Test
    public void testValidateDeeperParamGEO() {
        final String paramType="GEO";
        RequestData requestData = new RequestData();
        requestData.setParamType(paramType);
        boolean isValidDate = validatorService.validateDeeperParam(requestData);
        assertTrue(isValidDate);
    }
    
    /**
     * 
     * Method to Test the
     * 
     */
    @Test
    public void testValidateDeeperParamDEVICE() {
        final String paramType="DEVICE";
        RequestData requestData = new RequestData();
        requestData.setParamType(paramType);
        boolean isValidDate = validatorService.validateDeeperParam(requestData);
        assertTrue(isValidDate);
    }
    
    /**
     * 
     * Method to Test the
     *
     * 
     */
    @Test
    public void testValidateDeeperParamURL() {
        final String paramType="URL";
        RequestData requestData = new RequestData();
        requestData.setParamType(paramType);
        boolean isValidDate = validatorService.validateDeeperParam(requestData);
        assertTrue(isValidDate);
    }
    
    /**
     * 
     * Method to Test the
     * 
     */
    @Test
    public void testInvalidateDeeperParam() {
        final String paramType="GEOO";
        RequestData requestData = new RequestData();
        requestData.setFileType(paramType);
        boolean isValidDate = validatorService.validateDeeperParam(requestData);
        assertFalse(isValidDate);
    }

    /**
     * 
     * Method to Test the

     * 
     */
    @Test
    public void testValidateIdfReportType() {
        final String reportType="F002";
        RequestData requestData = new RequestData();
        requestData.setFileType(reportType);
        boolean isValidIdfReportType = validatorService.validateIdfReportType(requestData);
        assertTrue(isValidIdfReportType);
    }
    
    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.validation.impl.ValidatorImpl#validateIdfReportType(RequestData)}
     * method of {@link com.mb.app.r.dsp.validation.impl.ValidatorImpl}
     * 
     */
    @Test
    public void testWrongValidateIdfReportType() {
    	final String reportType="F200";
        RequestData requestData = new RequestData();
        requestData.setFileType(reportType);
        boolean isValidIdfReportType = validatorService.validateIdfReportType(requestData);
        assertTrue(isValidIdfReportType==false);
    }
    
    /**
	 * 
	 * Method to test the
	 * 
	 */
    @Test
    public void testValidateScheduleIds() {
        final String scheduleIds = "123, 456,789";
        RequestData requestData = new RequestData();
        boolean isValidQueryIds = validatorService.validateScheduleIds(requestData, scheduleIds);
        assertTrue(isValidQueryIds);
    }
}
