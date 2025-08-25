package com.mb.app.r.dsp.test.util;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.MockBean;

import com.mb.app.r.dsp.beans.RequestData;
import com.mb.app.r.dsp.configuration.AppConfiguration;
import com.mb.app.r.dsp.constant.ApplicationConstant;
import com.mb.app.r.dsp.util.CommonUtil;

public class CommonUtilTest {

    @MockBean
    AppConfiguration appConfiguration;

    /**
     * Test private constructors.
     *
     * @throws InstantiationException
     *             the instantiation exception
     * @throws IllegalAccessException
     *             the illegal access exception
     * @throws IllegalArgumentException
     *             the illegal argument exception
     * @throws InvocationTargetException
     *             the invocation target exception
     */
    @Test
    public void testPrivateConstructors() throws InstantiationException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
	final Constructor<?>[] constructors = CommonUtil.class.getDeclaredConstructors();
	for (Constructor<?> constructor : constructors) {
	    assertTrue(Modifier.isPrivate(constructor.getModifiers()));
	    constructor.setAccessible(true);
	    constructor.newInstance();
	}
    }

    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.CommonUtil#loadMarketSpecification(String, RequestData)}
     * method of {@link com.mb.app.r.dsp.util.CommonUtil} .
     * 
     */
    @Test
    public void testLoadMarketSpecification() {
	final String fileLocation = "src/test/resources/marketspecification.json";
	RequestData requestData = new RequestData();
	requestData.setMarketCode("US");
	CommonUtil.loadMarketSpecification(fileLocation, requestData);
    }

    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.CommonUtil#loadRequestParams(String)}
     * method of {@link com.mb.app.r.dsp.util.CommonUtil} .
     * 
     */
    @Test
    public void testLoadMarketSpecificationParseException() {
	final String fileLocation = "src/test/resources/parseexception.json";
	RequestData requestData = new RequestData();
	requestData.setMarketCode("US");
	CommonUtil.loadMarketSpecification(fileLocation, requestData);
    }

    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.CommonUtil#loadRequestParamsReportURL(String)}
     * method of {@link com.mb.app.r.dsp.util.CommonUtil} .
     * 
     * @throws org.json.simple.parser.ParseException
     * @throws IOException
     * 
     */
    @Test
    public void testLoadRequestParamsReportURL() {
	final String fileLocation = "src/test/resources/requestparam-idf.json";
	final List<String> advertiserIds = new ArrayList<>();
	advertiserIds.add("Test-ID");
	RequestData requestData = new RequestData();
	requestData.setStartDate("2018-10-11");
	CommonUtil.loadRequestParamsReportURL(advertiserIds,requestData, fileLocation);
    }

    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.CommonUtil#loadRequestParamsReportURL(String)}
     * method of {@link com.mb.app.r.dsp.util.CommonUtil} .
     * 
     * @throws org.json.simple.parser.ParseException
     * @throws IOException
     * 
     */
    @Test
    public void testLoadRequestParamsReportURLParseException() {
	final String fileLocation = "src/test/resources/parseexception.json";
	final List<String> advertiserIds = new ArrayList();
	advertiserIds.add("Test-ID");
	RequestData requestData = new RequestData();
	requestData.setStartDate("2018-10-11");
	CommonUtil.loadRequestParamsReportURL(advertiserIds,requestData, fileLocation);
    }

    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.CommonUtil#getOutputFileName(String, String, String)}
     * method of {@link com.mb.app.r.dsp.util.FileUtil} .
     * 
     * @throws ParseException
     * 
     */
    @Test
    public void testGetOutputFileName() throws IOException, ParseException {
	final String sDate = "2018-01-01";
	final String eDate = "2018-01-01";
	final String marketCode = "US";
	final String fileType = "DEEPER";
	final String paramType = "PMP";
	SimpleDateFormat dateFormatForFileName = new SimpleDateFormat(ApplicationConstant.DATETIME_FORMAT_FILE_NAME);
	Date currentDate = new Date();
	final String fileName = "output/TRAS_PMP_" + dateFormatForFileName.format(currentDate) + "_180101_180101_US.csv";
	assertTrue(CommonUtil.getOutputFileName(sDate, eDate, fileType, paramType, marketCode, ".csv").equalsIgnoreCase(fileName));
    }

    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.CommonUtil#loadHeaders(String)} method
     * of {@link com.mb.app.r.dsp.util.CommonUtil} .
     * 
     */
    @Test
    public void testLoadHeaders() {
    final String fileLocation = "files/headersmapping.json";
	final String reportType = "GEO";
	Map<String, String> headersMap = CommonUtil.loadHeaders(fileLocation, reportType);
	assertTrue(headersMap.size() > 0);
    }

    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.CommonUtil#loadHeaders(String)} method
     * of {@link com.mb.app.r.dsp.util.CommonUtil} .
     * 
     */
    @Test
    public void testLoadHeadersParseException() {
    final String fileLocation = "src/test/resources/parseexception.json";
	final String reportType = "GEO";
	Map<String, String> headersMap = CommonUtil.loadHeaders(fileLocation, reportType);
    assertNull(headersMap, "Headers map should be null when parse exception occurs");
    }
    

    /**
     * 
     * Method to Test the
     * {@link com.mb.app.r.dsp.util.CommonUtil#createZipFile(String, String)}
     * method of {@link com.mb.app.r.dsp.util.CommonUtil} .
     * 
     */
    @Test
    public void testCreateZipFile() {
        final String fileName = "src/test/resources/SampleReport.csv";
        final String zipFileName=fileName+".gz";
        CommonUtil.createZipFile(zipFileName, fileName);
        File file=new File(zipFileName);
        file.delete();
    }

}
